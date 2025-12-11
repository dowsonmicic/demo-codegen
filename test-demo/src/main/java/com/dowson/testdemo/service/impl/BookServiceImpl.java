package com.dowson.testdemo.service.impl;

import com.dowson.testdemo.entity.Book;
import com.dowson.testdemo.mapper.BookMapper;
import com.dowson.testdemo.service.BookService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 书籍表 服务实现类
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Service
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService {

}
