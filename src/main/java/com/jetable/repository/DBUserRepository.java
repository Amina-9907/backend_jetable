package com.jetable.repository;

import com.jetable.model.DBuser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DBUserRepository extends JpaRepository<DBuser, Integer> {
    public DBuser findByUsername(String username);
}
