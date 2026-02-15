package com.fleezy.service;

import com.fleezy.dto.UserDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

     void deleteUser(Integer id);
     Page<UserDto> showUsers(Pageable pageable);
     void addUser(UserDto userDto);
     void editUser( UserDto userDto);
}
