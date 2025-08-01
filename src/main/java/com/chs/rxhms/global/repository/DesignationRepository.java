package com.chs.rxhms.global.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chs.rxhms.global.entity.Designation;

@Repository
public interface DesignationRepository extends JpaRepository<Designation, Long> {

}
