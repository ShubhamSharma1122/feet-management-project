package com.fleezy.reposistory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fleezy.constant.UserRoleType;
import com.fleezy.entity.User;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<User, Integer> {

    @Modifying
    @Query("UPDATE User u SET u.userName = :userName, u.userRole = :userRole WHERE u.userId = :userId")
    void updateUser(Integer userId, String userName,UserRoleType userRole);


}
