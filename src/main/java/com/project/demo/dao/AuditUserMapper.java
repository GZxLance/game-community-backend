package com.project.demo.dao;

import com.project.demo.dao.base.BaseMapper;
import com.project.demo.entity.AuditUser;
import org.apache.ibatis.annotations.Mapper;

/**
 * 审核用户：(AuditUser)Mapper接口
 *
 */
@Mapper
public interface AuditUserMapper extends BaseMapper<AuditUser>{

}
