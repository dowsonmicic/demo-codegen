package com.dowson.testdemo.service.impl;

import com.dowson.testdemo.entity.OrderItem;
import com.dowson.testdemo.mapper.OrderItemMapper;
import com.dowson.testdemo.service.OrderItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 订单项表 服务实现类
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem> implements OrderItemService {

}
