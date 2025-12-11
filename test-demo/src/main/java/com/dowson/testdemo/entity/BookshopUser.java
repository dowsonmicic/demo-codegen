package com.dowson.testdemo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 用户表
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Getter
@Setter
@TableName("bookshop_user")
public class BookshopUser implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @TableId(value = "user_id", type = IdType.AUTO)
    private Long userId;

    /**
     * 用户名
     */
    @TableField("username")
    private String username;

    /**
     * 手机号（唯一）
     */
    @TableField("phone")
    private String phone;

    /**
     * 密码（建议加密存储，示例为MD5加密）
     */
    @TableField("password")
    private String password;

    /**
     * 收货地址
     */
    @TableField("address")
    private String address;

    /**
     * 注册时间
     */
    @TableField("register_time")
    private LocalDateTime registerTime;
}
