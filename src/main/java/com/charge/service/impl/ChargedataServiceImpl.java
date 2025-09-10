package com.charge.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.charge.entity.enums.PageSize;
import com.charge.entity.query.ChargedataQuery;
import com.charge.entity.po.Chargedata;
import com.charge.entity.vo.PaginationResultVO;
import com.charge.entity.query.SimplePage;
import com.charge.mappers.ChargedataMapper;
import com.charge.service.ChargedataService;
import com.charge.utils.StringTools;


/**
 * 充电数据表 业务接口实现
 */
@Service("chargedataService")
public class ChargedataServiceImpl implements ChargedataService {

	@Resource
	private ChargedataMapper<Chargedata, ChargedataQuery> chargedataMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<Chargedata> findListByParam(ChargedataQuery param) {
		return this.chargedataMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(ChargedataQuery param) {
		return this.chargedataMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<Chargedata> findListByPage(ChargedataQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<Chargedata> list = this.findListByParam(param);
		PaginationResultVO<Chargedata> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(Chargedata bean) {
		return this.chargedataMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<Chargedata> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.chargedataMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<Chargedata> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.chargedataMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(Chargedata bean, ChargedataQuery param) {
		StringTools.checkParam(param);
		return this.chargedataMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(ChargedataQuery param) {
		StringTools.checkParam(param);
		return this.chargedataMapper.deleteByParam(param);
	}

	/**
	 * 根据Id获取对象
	 */
	@Override
	public Chargedata getChargedataById(Long id) {
		return this.chargedataMapper.selectById(id);
	}

	/**
	 * 根据Id修改
	 */
	@Override
	public Integer updateChargedataById(Chargedata bean, Long id) {
		return this.chargedataMapper.updateById(bean, id);
	}

	/**
	 * 根据Id删除
	 */
	@Override
	public Integer deleteChargedataById(Long id) {
		return this.chargedataMapper.deleteById(id);
	}
}