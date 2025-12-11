package com.dowson.testdemo.service.impl;

import com.dowson.testdemo.entity.BookCategory;
import com.dowson.testdemo.mapper.BookCategoryMapper;
import com.dowson.testdemo.service.BookCategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 书籍分类表 服务实现类
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Service
public class BookCategoryServiceImpl extends ServiceImpl<BookCategoryMapper, BookCategory> implements BookCategoryService {

}
