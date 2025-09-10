package com.charge.service;

import java.util.List;

import com.charge.entity.query.ChargedataQuery;
import com.charge.entity.po.Chargedata;
import com.charge.entity.vo.PaginationResultVO;


/**
 * 充电数据表 业务接口
 */
public interface ChargedataService {

	/**
	 * 根据条件查询列表
	 */
	List<Chargedata> findListByParam(ChargedataQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(ChargedataQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<Chargedata> findListByPage(ChargedataQuery param);

	/**
	 * 新增
	 */
	Integer add(Chargedata bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<Chargedata> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<Chargedata> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(Chargedata bean,ChargedataQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(ChargedataQuery param);

	/**
	 * 根据Id查询对象
	 */
	Chargedata getChargedataById(Long id);


	/**
	 * 根据Id修改
	 */
	Integer updateChargedataById(Chargedata bean,Long id);


	/**
	 * 根据Id删除
	 */
	Integer deleteChargedataById(Long id);

}