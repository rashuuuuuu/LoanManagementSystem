package com.rashmita.bankservice.security.repositories;
import com.rashmita.bankservice.security.entities.Role;
import com.rashmita.bankservice.security.entities.RoleEnum;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends CrudRepository<Role, Integer> {
    Optional<Role> findByName(RoleEnum name);
}
