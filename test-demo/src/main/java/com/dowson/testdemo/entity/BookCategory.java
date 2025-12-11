package com.dowson.testdemo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 书籍分类表
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Getter
@Setter
@TableName("book_category")
public class BookCategory implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 分类ID
     */
    @TableId(value = "category_id", type = IdType.AUTO)
    private Integer categoryId;

    /**
     * 分类名称（如小说、科技、教辅）
     */
    @TableField("category_name")
    private String categoryName;

    /**
     * 父分类ID（0=一级分类）
     */
    @TableField("parent_id")
    private Integer parentId;

    /**
     * 排序值（越小越靠前）
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 分类描述
     */
    @TableField("description")
    private String description;
}
