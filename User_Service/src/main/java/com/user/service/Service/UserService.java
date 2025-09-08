package com.user.service.Service;

import com.user.service.Entity.UserEntity;

import java.util.List;

public interface UserService {

    UserEntity saveUser(UserEntity user);

    List<UserEntity> getAllUser();

    UserEntity getUser(String UserId);
}
