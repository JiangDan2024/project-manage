package com.plm.project.vo.query;

import lombok.Data;


@Data
public class UserQueryVo extends BaseQueryReq{
    private String phoneNumber;
    private String status;
    private Long userId;
    private Long deptId;
    //开始时间
    private String beginTime;
    //结束时间
    private String endTime;
}
