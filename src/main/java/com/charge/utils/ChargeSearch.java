package com.charge.utils;

import com.charge.entity.po.Chargedata;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

@Slf4j
public class ChargeSearch {

    public static List<Chargedata> Search() {
        final List<Chargedata> chargeDataList = new ArrayList<>();

        //创建一个Playwright实例，控制浏览器
        try (Playwright playwright = Playwright.create()) {
            //               启动一个Chromium浏览器实例                                      在可见模式下启动
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            //创建一个新的浏览器上下文
            BrowserContext context = browser.newContext();
            //在这个上下文中打开一个新页面
            Page page = context.newPage();
            //导航到需要的页面
            page.navigate(
                    "https://passport.didichuxing.com/common/pc-login/v3/index.html?appid=120769&role=11&source=70001&redirectUrl=https%3A%2F%2Fgw.am.xiaojukeji.com%2Fepower-atreus%2Fapi%2Fuser%2FsetCookie%3FredirectUrl%3Dhttps%253A%252F%252Fhuichong.xiaojukeji.com%252Fdashboard#/");
            page.locator(".phone-number").click();//点击手机号输入框
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("请输入手机号")).press("NumLock");
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("请输入手机号")).fill("19516512506");
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("请输入密码")).click();
            page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("请输入密码")).fill("123456test");
            page.locator("div")
                    .filter(new Locator.FilterOptions().setHasText(Pattern.compile("^我同意 《隐私政策声明》 网络异常，请刷新再试$")))
                    .locator("span").first().click();
            page.waitForTimeout(5000);// 增加等待时间到5秒
            page.getByText("登录", new Page.GetByTextOptions().setExact(true)).click();

            // 等待导航完成
            page.waitForURL("https://huichong.xiaojukeji.com/dashboard", new Page.WaitForURLOptions().setTimeout(60000));

            // 显式等待公司名称出现
            page.getByText("海南安可充充电科技有限公司").waitFor(new Locator.WaitForOptions().setTimeout(60000));
            page.getByText("海南安可充充电科技有限公司").click();
            page.locator("span").filter(new Locator.FilterOptions().setHasText("全部场站")).first().click();
            page.getByText("海口中海国际充电站").click();

            page.waitForTimeout(1000); // 等待页面刷新

            /**
             * 定位并获取下拉框选中的充电站名称
             */
            Locator stationSpan = page.locator(
                    "#root > section > header > div.sc-ktPPKK.vmTIo > div.ant-select.ant-select-lg.ant-select-borderless.sc-gmgFlS.jmAsuJ.ant-select-single.ant-select-show-arrow.ant-select-show-search > div > span.ant-select-selection-item > div > span");
            // 等待这个元素在5000毫秒内变为可见状态，确保元素已经加载完成
            stationSpan.waitFor(new Locator.WaitForOptions().setTimeout(30000));
            // 获取这个元素的文本内容，即下拉框中选中的充电站名称
            String stationName = stationSpan.innerText();

            // 定义要提取的标签文本列表
            List<String> labelTexts = new ArrayList<>();
            labelTexts.add("今日充电量（度）");
            labelTexts.add("今日订单量（单）");
            labelTexts.add("今日订单总额（元）");
            labelTexts.add("今日服务费收入（元）");

            List<String> todayValueList = new ArrayList<>();
            for (String labelText : labelTexts) {
                System.out.println(labelText);
                // 定位“今日”标签元素
                Locator todayLabelLocator = page.locator(".todayDataWrap-hgtOV6 .todayDataItem-b19z20 .label-n3nnzC")
                        .filter(new Locator.FilterOptions().setHasText(labelText));
                todayLabelLocator.waitFor(new Locator.WaitForOptions().setTimeout(30000));

                // 定位“今日”相邻的数值元素
                Locator todayValueLocator = todayLabelLocator.locator("+ .value-YlpiDE");
                String todayValue = todayValueLocator.textContent().trim();
                String newValue = todayValue.replace(",", "");
                System.out.println(labelText + "：" + newValue);

                todayValueList.add(newValue);
            }
            browser.close();

            Chargedata chargedata = new Chargedata();
            chargedata.setChargeName(stationName);
            chargedata.setPower(Double.parseDouble(todayValueList.get(0)));
            chargedata.setTimes(Integer.parseInt(todayValueList.get(1)));
            chargedata.setTotalAmount(Double.parseDouble(todayValueList.get(2)));
            chargedata.setServiceFee(Double.parseDouble(todayValueList.get(3)));
            chargedata.setDate(new Date());


            System.out.println("最终数据:" + chargedata);

            chargeDataList.add(chargedata);
        }catch (Exception e){
            log.error("错误信息:{}",e.getMessage());
        }

        return chargeDataList;
    }
}
