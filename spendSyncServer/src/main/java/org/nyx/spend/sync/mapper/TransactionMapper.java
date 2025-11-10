package org.nyx.spend.sync.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.nyx.spend.sync.domain.model.Transaction;

@Mapper
public interface TransactionMapper {
    @Select("select * from transaction where id = #{id}")
    public Transaction selectById(String id);
}
