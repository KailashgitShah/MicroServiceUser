package com.user.service.Repositories;


import com.user.service.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository  extends  JpaRepository<UserEntity ,String> {
}
