package com.dowson.testdemo.service.impl;

import com.dowson.testdemo.entity.Author;
import com.dowson.testdemo.mapper.AuthorMapper;
import com.dowson.testdemo.service.AuthorService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 作者表 服务实现类
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Service
public class AuthorServiceImpl extends ServiceImpl<AuthorMapper, Author> implements AuthorService {

}
