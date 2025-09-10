package com.charge.entity.po;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.math.BigDecimal;
import java.util.Date;
import com.charge.entity.enums.DateTimePatternEnum;
import com.charge.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 充电数据表
 */
public class Chargedata implements Serializable {


	/**
	 * 自增主键
	 */
	private Long id;

	/**
	 * 充电桩名字
	 */
	private String chargeName;

	/**
	 * 充电电量（度）
	 */
	private Double power;

	/**
	 * 充电次数（单）
	 */
	private Integer times;

	/**
	 * 订单应收金额（元）
	 */
	private Double totalAmount;

	/**
	 * 订单应收电费（元）
	 */
	private Double electricityFee;

	/**
	 * 订单应收服务费（元）
	 */
	private Double serviceFee;

	/**
	 * 时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private Date date;


	public void setId(Long id){
		this.id = id;
	}

	public Long getId(){
		return this.id;
	}

	public void setChargeName(String chargeName){
		this.chargeName = chargeName;
	}

	public String getChargeName(){
		return this.chargeName;
	}

	public void setPower(Double power){
		this.power = power;
	}

	public Double getPower(){
		return this.power;
	}

	public void setTimes(Integer times){
		this.times = times;
	}

	public Integer getTimes(){
		return this.times;
	}

	public void setTotalAmount(Double totalAmount){
		this.totalAmount = totalAmount;
	}

	public Double getTotalAmount(){
		return this.totalAmount;
	}

	public void setElectricityFee(Double electricityFee){
		this.electricityFee = electricityFee;
	}

	public Double getElectricityFee(){
		return this.electricityFee;
	}

	public void setServiceFee(Double serviceFee){
		this.serviceFee = serviceFee;
	}

	public Double getServiceFee(){
		return this.serviceFee;
	}

	public void setDate(Date date){
		this.date = date;
	}

	public Date getDate(){
		return this.date;
	}

	@Override
	public String toString (){
		return "自增主键:"+(id == null ? "空" : id)+"，充电桩名字:"+(chargeName == null ? "空" : chargeName)+"，充电电量（度）:"+(power == null ? "空" : power)+"，充电次数（单）:"+(times == null ? "空" : times)+"，订单应收金额（元）:"+(totalAmount == null ? "空" : totalAmount)+"，订单应收电费（元）:"+(electricityFee == null ? "空" : electricityFee)+"，订单应收服务费（元）:"+(serviceFee == null ? "空" : serviceFee)+"，时间:"+(date == null ? "空" : DateUtil.format(date, DateTimePatternEnum.YYYY_MM_DD.getPattern()));
	}
}
