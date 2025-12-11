package com.dowson.testdemo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 书籍表
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Getter
@Setter
@TableName("book")
public class Book implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 书籍ID
     */
    @TableId(value = "book_id", type = IdType.AUTO)
    private Long bookId;

    /**
     * 书籍名称
     */
    @TableField("book_name")
    private String bookName;

    /**
     * 分类ID
     */
    @TableField("category_id")
    private Integer categoryId;

    /**
     * 作者ID
     */
    @TableField("author_id")
    private Long authorId;

    /**
     * ISBN编号（唯一）
     */
    @TableField("isbn")
    private String isbn;

    /**
     * 售价（元）
     */
    @TableField("price")
    private BigDecimal price;

    /**
     * 库存数量
     */
    @TableField("stock")
    private Integer stock;

    /**
     * 书籍封面URL
     */
    @TableField("cover")
    private String cover;

    /**
     * 出版日期
     */
    @TableField("publish_date")
    private LocalDate publishDate;

    /**
     * 销量
     */
    @TableField("sales")
    private Integer sales;

    /**
     * 书籍简介
     */
    @TableField("intro")
    private String intro;
}
