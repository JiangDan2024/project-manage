package com.plm.project.entity;

import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.plm.project.validator.CreateGroup;
import com.plm.project.validator.UpdateGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;

/**
 * 部门表(Dept)实体类
 *
 * @author makejava
 * @since 2026-10-23 14:34:48
 */
@Data
@TableName(value = "sys_dept")
public class Dept implements Serializable {
    private static final long serialVersionUID = 854060644467262851L;
    /**
     * 部门id
     */
    @TableId("dept_id")
    @NotNull(message = "更新时，部门ID不应为空",groups = UpdateGroup.class)
    @Null(message = "新增时，部门ID应为空",groups = CreateGroup.class)
    private Long deptId;
    /**
     * 父部门id
     */
    @NotNull(message = "父部门不应该为空",groups = CreateGroup.class)
    private Long parentId;
    /**
     * 祖级列表
     */
    private String ancestors;
    /**
     * 部门名称
     */
    @NotBlank(message = "部门名称不能为空",groups = CreateGroup.class)
    private String deptName;
    /**
     * 显示顺序
     */
    private Integer orderNum=0;
    /**
     * 负责人
     */
    private String leader;
    /**
     * 联系电话
     */
    private String phone;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 部门状态（0正常 1停用）
     */
    private String status="0";
    /**
     * 删除标志（0代表存在 2代表删除）
     */
    @TableLogic(value = "0",delval = "2")
    private String delFlag="0";
    /**
     * 创建者
     */
    private String createBy;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 更新者
     */
    private String updateBy;
    /**
     * 更新时间
     */
    private Date updateTime;

}

