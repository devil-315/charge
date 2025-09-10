package com.charge.entity.query;

import java.math.BigDecimal;
import java.util.Date;


/**
 * 充电数据表参数
 */
public class ChargedataQuery extends BaseParam {


	/**
	 * 自增主键
	 */
	private Long id;

	/**
	 * 充电桩名字
	 */
	private String chargeName;

	private String chargeNameFuzzy;

	/**
	 * 充电电量（度）
	 */
	private BigDecimal power;

	/**
	 * 充电次数（单）
	 */
	private Integer times;

	/**
	 * 订单应收金额（元）
	 */
	private BigDecimal totalAmount;

	/**
	 * 订单应收电费（元）
	 */
	private BigDecimal electricityFee;

	/**
	 * 订单应收服务费（元）
	 */
	private BigDecimal serviceFee;

	/**
	 * 时间
	 */
	private String date;

	private String dateStart;

	private String dateEnd;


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

	public void setChargeNameFuzzy(String chargeNameFuzzy){
		this.chargeNameFuzzy = chargeNameFuzzy;
	}

	public String getChargeNameFuzzy(){
		return this.chargeNameFuzzy;
	}

	public void setPower(BigDecimal power){
		this.power = power;
	}

	public BigDecimal getPower(){
		return this.power;
	}

	public void setTimes(Integer times){
		this.times = times;
	}

	public Integer getTimes(){
		return this.times;
	}

	public void setTotalAmount(BigDecimal totalAmount){
		this.totalAmount = totalAmount;
	}

	public BigDecimal getTotalAmount(){
		return this.totalAmount;
	}

	public void setElectricityFee(BigDecimal electricityFee){
		this.electricityFee = electricityFee;
	}

	public BigDecimal getElectricityFee(){
		return this.electricityFee;
	}

	public void setServiceFee(BigDecimal serviceFee){
		this.serviceFee = serviceFee;
	}

	public BigDecimal getServiceFee(){
		return this.serviceFee;
	}

	public void setDate(String date){
		this.date = date;
	}

	public String getDate(){
		return this.date;
	}

	public void setDateStart(String dateStart){
		this.dateStart = dateStart;
	}

	public String getDateStart(){
		return this.dateStart;
	}
	public void setDateEnd(String dateEnd){
		this.dateEnd = dateEnd;
	}

	public String getDateEnd(){
		return this.dateEnd;
	}

}
