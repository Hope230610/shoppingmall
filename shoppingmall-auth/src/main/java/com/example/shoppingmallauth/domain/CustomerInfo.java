package com.example.shoppingmallauth.domain;


import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Schema(name="CustomerInfo对象", description="用户信息表")
public class CustomerInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(name = "用户ID")
    @TableId(value = "customer_id", type = IdType.AUTO)
    private Integer customerId;

    @Schema(name = "用户名")
    private String username;

    @Schema(name = "密码")
    private String password;

    @Schema(name = "用户身份，0顾客，1管理员")
    private Integer role;

    @Schema(name = "用户昵称")
    private String customerName;

    @Schema(name = "用户签名")
    private String signatures;

    @Schema(name = "用户电话")
    private Long phone;

    @Schema(name = "用户邮箱")
    private String email;

    @Schema(name = "用户年龄")
    private Integer age;

    @Schema(name = "用户性别")
    private String sex;

    @Schema(name = "用户头像")
    private String avatar;

    @Schema(name = "用户余额")
    private BigDecimal wallet;

    @Schema(name = "注册时间")
    @TableField(fill = FieldFill.INSERT)
    private Date createTime;

    @Schema(name = "修改时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date updateTime;


}
