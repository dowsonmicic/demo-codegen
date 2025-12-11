package com.dowson.testdemo.service.impl;

import com.dowson.testdemo.entity.OrderInfo;
import com.dowson.testdemo.mapper.OrderInfoMapper;
import com.dowson.testdemo.service.OrderInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 订单表 服务实现类
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Service
public class OrderInfoServiceImpl extends ServiceImpl<OrderInfoMapper, OrderInfo> implements OrderInfoService {

}
