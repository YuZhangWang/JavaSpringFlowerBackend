/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:13:32
 * @link: https://yuzhang.wang/
 */

package com.flower.core.service;

import org.apache.ibatis.annotations.Param;

import com.flower.core.po.Goods;

public interface GoodsService
{
    public int insert(Goods goods);

    public Goods findGoodById(Integer id);
}
