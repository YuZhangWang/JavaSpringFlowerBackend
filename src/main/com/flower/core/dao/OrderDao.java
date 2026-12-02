/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:13:31
 * @link: https://yuzhang.wang/
 */

package com.flower.core.dao;

import java.util.Date;

import org.apache.ibatis.annotations.Param;

import com.flower.core.po.Orders;

public interface OrderDao
{
    public int insert(Orders orders);
}
