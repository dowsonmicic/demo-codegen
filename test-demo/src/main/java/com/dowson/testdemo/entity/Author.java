package com.dowson.testdemo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 作者表
 * </p>
 *
 * @author Dowson
 * @since 2025-12-10
 */
@Getter
@Setter
@TableName("author")
public class Author implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 作者ID
     */
    @TableId(value = "author_id", type = IdType.AUTO)
    private Long authorId;

    /**
     * 作者姓名
     */
    @TableField("author_name")
    private String authorName;

    /**
     * 性别（1=男，2=女，0=未知）
     */
    @TableField("gender")
    private Boolean gender;

    /**
     * 出生日期
     */
    @TableField("birthday")
    private LocalDate birthday;

    /**
     * 作者简介
     */
    @TableField("intro")
    private String intro;

    /**
     * 作者头像URL
     */
    @TableField("avatar")
    private String avatar;
}
