package com.plm.project.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.plm.project.common.AuditEntityType;
import com.plm.project.common.BizCodeEnume;
import com.plm.project.common.annotation.Change;
import com.plm.project.common.annotation.DeleteChange;
import com.plm.project.common.annotation.QueryChange;
import com.plm.project.entity.Dept;
import com.plm.project.entity.User;
import com.plm.project.exception.LoginNameExistException;
import com.plm.project.service.UserService;
import com.plm.project.utils.ExcelUtils;
import com.plm.project.validator.CreateGroup;
import com.plm.project.validator.UpdateGroup;
import com.plm.project.vo.RoleVo;
import com.plm.project.vo.UserVo;
import com.plm.project.vo.excel.UserExcelVo;
import com.plm.project.vo.snapshot.UserSnapshotVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.plm.project.common.R;
import com.plm.project.vo.query.UserQueryVo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;

/**
 * 用户信息表(User)表控制层
 *
 * @author makejava
 * @since 2026-10-23 14:36:21
 */
@RestController
@RequestMapping("/sys/user")
public class UserController {
    /**
     * 服务对象
     */
    @Autowired
    private UserService userService;

    /**
     * 分页查询
     *
     * @param user 筛选条件
     * @return 查询结果
     */
    @QueryChange(entityName = AuditEntityType.USER, entityClass = UserVo.class)
    @GetMapping("/list")
    public R<IPage<UserVo>> queryByPage(UserQueryVo user) {
        return R.ok(this.userService.queryByPage(user));
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("info/{id}")
    public R<User> queryById(@PathVariable("id") Long id) {
        return R.ok(this.userService.info(id));
        //测试sa-token的session在其他地方取出
//        User user = StpUtil.getSession().getModel("user", User.class);
//        return R.ok(user);
    }

    /**
     * 新增数据
     *
     * @param user 实体
     * @return 新增结果
     */
    @PostMapping("/add")
    public R add(@Validated(CreateGroup.class) @RequestBody UserVo user) {
        try {
            return R.ok(this.userService.add(user));
        }catch (LoginNameExistException error){
            return R.error(BizCodeEnume.USER_EXIST_EXCEPTION.getCode(),BizCodeEnume.USER_EXIST_EXCEPTION.getMessage(),error.getMessage());
        }
    }

    /**
     * 编辑数据
     *
     * @param user 实体
     * @return 编辑结果
     */
    @Change(oldEntity = UserSnapshotVo.class,newEntity = UserVo.class,entityName = AuditEntityType.USER)
    @PutMapping("/edit")
    public R edit(@Validated(UpdateGroup.class) @RequestBody UserVo user) {
        return R.ok(this.userService.edit(user));
    }

    /**
     * 根据用户ID获取关联的角色，返回角色分页
     * @param user
     * @return
     */
    @GetMapping("/getAuthRole")
    public R<IPage<RoleVo>> getAuthRole(UserQueryVo user) {
        return R.ok(this.userService.getAuthRole(user));
    }

    /**
     *
     * @param user
     * @return
     */
    @Change(oldEntity = UserSnapshotVo.class,newEntity = UserVo.class,entityName = AuditEntityType.USER)
    @PostMapping("/authRoles")
    public R<Boolean> authRoles(@RequestBody UserVo user) {

        return R.ok(this.userService.authRoles(user));
    }

    /**
     * 修改状态
     * @param user
     * @return
     */
    @Change(oldEntity = UserSnapshotVo.class,newEntity = User.class,entityName = AuditEntityType.USER)
    @PutMapping("/changeStatus")
    public R<Boolean> changeStatus(@RequestBody User user) {
       return R.ok(this.userService.changeStatus(user));
    }
    /**
     * 删除数据
     *
     * @param ids 主键
     * @return 删除是否成功
     */
    @DeleteChange(entityName = AuditEntityType.USER)
    @DeleteMapping("delete")
    public R deleteByIds(@RequestParam List<Long> ids) {
        return R.ok(this.userService.deleteByIds(ids));
    }

    /**
     * 导出表格
     * @param query
     * @param response
     */
    @PostMapping("/export")
    public void exportExcel(@RequestBody UserQueryVo query, HttpServletResponse response){
        if(query==null){
            query=new UserQueryVo();
        }
        //查询数据
        IPage<UserVo> iPage = this.userService.queryByPage(query);
        List<UserVo> records = iPage.getRecords();

        //扁平化对象
        List<UserExcelVo> userExcelVos = records.stream().map(vo->{
            UserExcelVo userExcelVo = new UserExcelVo();
            BeanUtils.copyProperties(vo,userExcelVo);
            Dept dept = vo.getDept();
            if (dept!=null){
                userExcelVo.setDeptName(dept.getDeptName());
            }
            return userExcelVo;
        }).toList();

        //导出表格
        ExcelUtils excelUtils = new ExcelUtils();

        excelUtils.exportExcel(userExcelVos,"用户表", UserExcelVo.class,"template/user-template.xlsx",response);
    }

    @PostMapping("/import")
    public R<String> importExcel(@RequestPart("file") MultipartFile file){

        return R.ok(this.userService.importExcel(file,true));
    }
}

