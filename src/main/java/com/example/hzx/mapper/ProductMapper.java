package com.example.hzx.mapper;

import com.example.hzx.entity.Product;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface ProductMapper {

    @Select("select  * from product")
    public List<Product> getProducts();
}
