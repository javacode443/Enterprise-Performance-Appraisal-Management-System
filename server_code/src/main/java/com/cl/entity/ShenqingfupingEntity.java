package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 申请复评
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email 
 * @date 2023-12-30 01:50:33
 */
@TableName("shenqingfuping")
public class ShenqingfupingEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShenqingfupingEntity() {
		
	}
	
	public ShenqingfupingEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 项目名称
	 */
					
	private String xiangmumingcheng;
	
	/**
	 * 考核类别
	 */
					
	private String kaoheleibie;
	
	/**
	 * 项目图片
	 */
					
	private String xiangmutupian;
	
	/**
	 * 项目说明
	 */
					
	private String xiangmushuoming;
	
	/**
	 * 自评评分
	 */
					
	private Integer zipingpingfen;
	
	/**
	 * 自评依据
	 */
					
	private String zipingyiju;
	
	/**
	 * 员工账号
	 */
					
	private String yuangongzhanghao;
	
	/**
	 * 员工姓名
	 */
					
	private String yuangongxingming;
	
	/**
	 * 企业名称
	 */
					
	private String qiyemingcheng;
	
	/**
	 * 互评分数
	 */
					
	private String hupingfenshu;
	
	/**
	 * 互评依据
	 */
					
	private String hupingyiju;
	
	/**
	 * 互评员工
	 */
					
	private String hupingyuangong;
	
	/**
	 * 组长账号
	 */
					
	private String zuzhangzhanghao;
	
	/**
	 * 组长姓名
	 */
					
	private String zuzhangxingming;
	
	/**
	 * 小组扣分
	 */
					
	private String xiaozukoufen;
	
	/**
	 * 扣分依据
	 */
					
	private String koufenyiju;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 回复内容
	 */
					
	private String shhf;
	
	/**
	 * 领导账号
	 */
					
	private String lingdaozhanghao;
	
	/**
	 * 领导姓名
	 */
					
	private String lingdaoxingming;
	
	/**
	 * 领导评分
	 */
					
	private String lingdaopingfen;
	
	/**
	 * 评分依据
	 */
					
	private String pingfenyiju;
	
	/**
	 * 分数统计
	 */
					
	private String fenshutongji;
	
	/**
	 * 考核结果
	 */
					
	private String kaohejieguo;
	
	/**
	 * 复核依据
	 */
					
	private String fuheyiju;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：项目名称
	 */
	public void setXiangmumingcheng(String xiangmumingcheng) {
		this.xiangmumingcheng = xiangmumingcheng;
	}
	/**
	 * 获取：项目名称
	 */
	public String getXiangmumingcheng() {
		return xiangmumingcheng;
	}
	/**
	 * 设置：考核类别
	 */
	public void setKaoheleibie(String kaoheleibie) {
		this.kaoheleibie = kaoheleibie;
	}
	/**
	 * 获取：考核类别
	 */
	public String getKaoheleibie() {
		return kaoheleibie;
	}
	/**
	 * 设置：项目图片
	 */
	public void setXiangmutupian(String xiangmutupian) {
		this.xiangmutupian = xiangmutupian;
	}
	/**
	 * 获取：项目图片
	 */
	public String getXiangmutupian() {
		return xiangmutupian;
	}
	/**
	 * 设置：项目说明
	 */
	public void setXiangmushuoming(String xiangmushuoming) {
		this.xiangmushuoming = xiangmushuoming;
	}
	/**
	 * 获取：项目说明
	 */
	public String getXiangmushuoming() {
		return xiangmushuoming;
	}
	/**
	 * 设置：自评评分
	 */
	public void setZipingpingfen(Integer zipingpingfen) {
		this.zipingpingfen = zipingpingfen;
	}
	/**
	 * 获取：自评评分
	 */
	public Integer getZipingpingfen() {
		return zipingpingfen;
	}
	/**
	 * 设置：自评依据
	 */
	public void setZipingyiju(String zipingyiju) {
		this.zipingyiju = zipingyiju;
	}
	/**
	 * 获取：自评依据
	 */
	public String getZipingyiju() {
		return zipingyiju;
	}
	/**
	 * 设置：员工账号
	 */
	public void setYuangongzhanghao(String yuangongzhanghao) {
		this.yuangongzhanghao = yuangongzhanghao;
	}
	/**
	 * 获取：员工账号
	 */
	public String getYuangongzhanghao() {
		return yuangongzhanghao;
	}
	/**
	 * 设置：员工姓名
	 */
	public void setYuangongxingming(String yuangongxingming) {
		this.yuangongxingming = yuangongxingming;
	}
	/**
	 * 获取：员工姓名
	 */
	public String getYuangongxingming() {
		return yuangongxingming;
	}
	/**
	 * 设置：企业名称
	 */
	public void setQiyemingcheng(String qiyemingcheng) {
		this.qiyemingcheng = qiyemingcheng;
	}
	/**
	 * 获取：企业名称
	 */
	public String getQiyemingcheng() {
		return qiyemingcheng;
	}
	/**
	 * 设置：互评分数
	 */
	public void setHupingfenshu(String hupingfenshu) {
		this.hupingfenshu = hupingfenshu;
	}
	/**
	 * 获取：互评分数
	 */
	public String getHupingfenshu() {
		return hupingfenshu;
	}
	/**
	 * 设置：互评依据
	 */
	public void setHupingyiju(String hupingyiju) {
		this.hupingyiju = hupingyiju;
	}
	/**
	 * 获取：互评依据
	 */
	public String getHupingyiju() {
		return hupingyiju;
	}
	/**
	 * 设置：互评员工
	 */
	public void setHupingyuangong(String hupingyuangong) {
		this.hupingyuangong = hupingyuangong;
	}
	/**
	 * 获取：互评员工
	 */
	public String getHupingyuangong() {
		return hupingyuangong;
	}
	/**
	 * 设置：组长账号
	 */
	public void setZuzhangzhanghao(String zuzhangzhanghao) {
		this.zuzhangzhanghao = zuzhangzhanghao;
	}
	/**
	 * 获取：组长账号
	 */
	public String getZuzhangzhanghao() {
		return zuzhangzhanghao;
	}
	/**
	 * 设置：组长姓名
	 */
	public void setZuzhangxingming(String zuzhangxingming) {
		this.zuzhangxingming = zuzhangxingming;
	}
	/**
	 * 获取：组长姓名
	 */
	public String getZuzhangxingming() {
		return zuzhangxingming;
	}
	/**
	 * 设置：小组扣分
	 */
	public void setXiaozukoufen(String xiaozukoufen) {
		this.xiaozukoufen = xiaozukoufen;
	}
	/**
	 * 获取：小组扣分
	 */
	public String getXiaozukoufen() {
		return xiaozukoufen;
	}
	/**
	 * 设置：扣分依据
	 */
	public void setKoufenyiju(String koufenyiju) {
		this.koufenyiju = koufenyiju;
	}
	/**
	 * 获取：扣分依据
	 */
	public String getKoufenyiju() {
		return koufenyiju;
	}
	/**
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：回复内容
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：回复内容
	 */
	public String getShhf() {
		return shhf;
	}
	/**
	 * 设置：领导账号
	 */
	public void setLingdaozhanghao(String lingdaozhanghao) {
		this.lingdaozhanghao = lingdaozhanghao;
	}
	/**
	 * 获取：领导账号
	 */
	public String getLingdaozhanghao() {
		return lingdaozhanghao;
	}
	/**
	 * 设置：领导姓名
	 */
	public void setLingdaoxingming(String lingdaoxingming) {
		this.lingdaoxingming = lingdaoxingming;
	}
	/**
	 * 获取：领导姓名
	 */
	public String getLingdaoxingming() {
		return lingdaoxingming;
	}
	/**
	 * 设置：领导评分
	 */
	public void setLingdaopingfen(String lingdaopingfen) {
		this.lingdaopingfen = lingdaopingfen;
	}
	/**
	 * 获取：领导评分
	 */
	public String getLingdaopingfen() {
		return lingdaopingfen;
	}
	/**
	 * 设置：评分依据
	 */
	public void setPingfenyiju(String pingfenyiju) {
		this.pingfenyiju = pingfenyiju;
	}
	/**
	 * 获取：评分依据
	 */
	public String getPingfenyiju() {
		return pingfenyiju;
	}
	/**
	 * 设置：分数统计
	 */
	public void setFenshutongji(String fenshutongji) {
		this.fenshutongji = fenshutongji;
	}
	/**
	 * 获取：分数统计
	 */
	public String getFenshutongji() {
		return fenshutongji;
	}
	/**
	 * 设置：考核结果
	 */
	public void setKaohejieguo(String kaohejieguo) {
		this.kaohejieguo = kaohejieguo;
	}
	/**
	 * 获取：考核结果
	 */
	public String getKaohejieguo() {
		return kaohejieguo;
	}
	/**
	 * 设置：复核依据
	 */
	public void setFuheyiju(String fuheyiju) {
		this.fuheyiju = fuheyiju;
	}
	/**
	 * 获取：复核依据
	 */
	public String getFuheyiju() {
		return fuheyiju;
	}

}
