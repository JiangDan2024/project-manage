package com.plm.project.entity;

import java.util.Date;
import java.io.Serializable;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.plm.project.common.annotation.ExcelDict;
import com.plm.project.common.component.CommonStringStringConverter;
import com.plm.project.validator.CreateGroup;
import com.plm.project.validator.UpdateGroup;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import lombok.Data;
import com.baomidou.mybatisplus.annotation.TableName;
import org.apache.fesod.sheet.annotation.ExcelProperty;

/**
 * 角色信息表(Role)实体类
 *
 * @author makejava
 * @since 2026-10-23 14:35:20
 */
@Data
@TableName(value = "sys_role")
public class Role implements Serializable {
    private static final long serialVersionUID = -49627574701863885L;
    /**
     * 角色ID
     */
    @ExcelProperty("角色编号")
    @TableId(value = "role_id",type = IdType.AUTO)
    @NotNull(message = "更新时角色ID不应为空",groups = UpdateGroup.class)
    @Null(message = "新增时角色ID不应有值",groups = CreateGroup.class)
    private Long roleId;
    /**
     * 角色名称
     */
    @ExcelProperty("角色名称")
    @NotBlank(message = "角色名称不应为空",groups = CreateGroup.class)
    private String roleName;
    /**
     * 角色权限字符串
     */
    @ExcelProperty("权限字符")
    @NotBlank(message = "权限字符不应为空",groups = CreateGroup.class)
    private String roleKey;
    /**
     * 显示顺序
     */
    @ExcelProperty("角色顺序")
    @NotNull(message = "角色顺序不应为空",groups = CreateGroup.class)
    private Integer roleSort;
    /**
     * 角色状态（0正常 1停用）
     */
    @ExcelDict("status")
    @ExcelProperty(value = "状态",converter = CommonStringStringConverter.class)
    private String status="0";
    /**
     * 删除标志（0代表存在 2代表删除）
     */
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
    /**
     * 备注
     */
    private String remark;

}

