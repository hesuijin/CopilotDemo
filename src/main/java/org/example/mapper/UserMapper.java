package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.model.User;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Mapper
public interface UserMapper {

    @Insert("INSERT INTO users (username, email, password, full_name, phone, status, role, enabled, created_at, updated_at) " +
            "VALUES (#{username}, #{email}, #{password}, #{fullName}, #{phone}, #{status}, #{role}, #{enabled}, #{createdAt}, #{updatedAt})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Update("UPDATE users SET username=#{username}, email=#{email}, password=#{password}, full_name=#{fullName}, " +
            "phone=#{phone}, status=#{status}, role=#{role}, enabled=#{enabled}, updated_at=#{updatedAt} WHERE id=#{id}")
    int update(User user);

    @Delete("DELETE FROM users WHERE id=#{id}")
    int deleteById(Long id);

    @Select("SELECT * FROM users WHERE id=#{id}")
    @Results(id = "userResultMap", value = {
            @Result(property = "id", column = "id"),
            @Result(property = "username", column = "username"),
            @Result(property = "email", column = "email"),
            @Result(property = "password", column = "password"),
            @Result(property = "fullName", column = "full_name"),
            @Result(property = "phone", column = "phone"),
            @Result(property = "status", column = "status"),
            @Result(property = "role", column = "role"),
            @Result(property = "enabled", column = "enabled"),
            @Result(property = "createdAt", column = "created_at"),
            @Result(property = "updatedAt", column = "updated_at")
    })
    Optional<User> selectById(Long id);

    @Select("SELECT * FROM users WHERE username=#{username}")
    @ResultMap("userResultMap")
    Optional<User> selectByUsername(String username);

    @Select("SELECT * FROM users WHERE email=#{email}")
    @ResultMap("userResultMap")
    Optional<User> selectByEmail(String email);

    @Select("SELECT * FROM users ORDER BY id DESC")
    @ResultMap("userResultMap")
    List<User> selectAll();

    @Select("SELECT COUNT(*) FROM users WHERE username=#{username}")
    boolean existsByUsername(String username);

    @Select("SELECT COUNT(*) FROM users WHERE email=#{email}")
    boolean existsByEmail(String email);

    // XML Mapped Methods
    List<User> selectByCondition(Map<String, Object> condition);

    int batchInsert(List<User> users);

    int updateStatus(@Param("id") Long id, @Param("status") Integer status);

    int countByRole(@Param("role") String role);
}