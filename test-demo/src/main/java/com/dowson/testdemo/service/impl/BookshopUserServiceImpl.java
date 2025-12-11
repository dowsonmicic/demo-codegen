package com.dowson.testdemo.service.impl;

import com.dowson.testdemo.entity.BookshopUser;
import com.dowson.testdemo.mapper.BookshopUserMapper;
import com.dowson.testdemo.service.BookshopUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Service
public class BookshopUserServiceImpl extends ServiceImpl<BookshopUserMapper, BookshopUser> implements BookshopUserService {

}
