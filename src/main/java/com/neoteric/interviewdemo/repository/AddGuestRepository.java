package com.neoteric.interviewdemo.repository;

import com.neoteric.interviewdemo.entity.AddGuestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddGuestRepository extends JpaRepository<AddGuestEntity, Long> {
    // This interface will automatically inherit methods for CRUD operations
    // from JpaRepository, such as save(), findById(), findAll(), deleteById(), etc.
}
