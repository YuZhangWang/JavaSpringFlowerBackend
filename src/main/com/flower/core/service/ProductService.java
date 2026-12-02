/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:13:32
 * @link: https://yuzhang.wang/
 */

package com.flower.core.service;

import java.util.List;

import com.flower.core.po.Product;

public interface ProductService
{
    // 添加商品
    public int addProduct(String productName, double price, String talkTo, String picture);

    // 查看所有商品
    public List<Product> findProducts();

    // 删除商品
    public int delProduct(Integer id);

    // 查看单个商品
    public Product getProductById(Integer id);

    // 修改商品
    public int updateProduct(Product product);

    // 得到商品数量
    public int findProductCount();
}
