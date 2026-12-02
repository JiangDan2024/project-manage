package com.plm.project.vo;

import com.plm.project.entity.Dept;
import lombok.Data;

import java.util.List;

@Data
public class DeptVo extends Dept{
    private List<DeptVo> children;
}
