package com.charge.controller;

import java.util.List;

import com.charge.entity.query.ChargedataQuery;
import com.charge.entity.po.Chargedata;
import com.charge.entity.vo.ResponseVO;
import com.charge.service.ChargedataService;
import com.charge.utils.ChargeSearch;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 充电数据表 Controller
 */
@RestController("chargedataController")
@RequestMapping("/chargedata")
@Slf4j
public class ChargedataController extends ABaseController{

	@Resource
	private ChargedataService chargedataService;

	@RequestMapping("/test")
	public ResponseVO test(){
		List<Chargedata> chargeData = ChargeSearch.Search();
		return getSuccessResponseVO(chargeData);
	}
}