package com.example.spring.q8;

import java.util.Date;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class BaseballRepository {

    private NamedParameterJdbcTemplate template;

    public BaseballRepository(NamedParameterJdbcTemplate template) {
        this.template = template;
    }

    private static final RowMapper<BaseballDomain> baseballDomainRowMapper = (rs, i) -> {
        Integer id = rs.getInt("t_id");
        String name = rs.getString("t_name");
        Date date = rs.getDate("established_date");
        String stadium = rs.getStadium("s_name");
        return new BaseballDomain(id, name, date,stadium);
    };

    public List<BaseballDomain> findAll() {
        String sql = "SELECT t.id,t.name,established_date,s.name\r\n" + //
                        "FROM teams AS t\r\n" + //
                        "INNER JOIN\r\n" + //
                        "stadiums AS s\r\n" + //
                        "ON\r\n" + //
                        "t.stadium_id = s.id\r\n" + //
                        "ORDER BY established_date;";

        List<BaseballDomain> baseballDomainList = template.query(sql, baseballDomainRowMapper);

        return baseballDomainList;
    }

    public BaseballDomain load(Integer id) {
        // 未実装
        return null;
    }

    public BaseballDomain save(BaseballDomain baseballDomain) {
        // 未実装
        return null;
    }

    public BaseballDomain delete(Integer id) {
        // 未実装
        return null;
    }
}
