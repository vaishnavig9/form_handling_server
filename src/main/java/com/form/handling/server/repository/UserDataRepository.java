package com.form.handling.server.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.form.handling.server.entity.UserData;

@Repository
public interface UserDataRepository extends JpaRepository<UserData, Long>{

}