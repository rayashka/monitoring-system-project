package com.monitoring.repository;

import com.monitoring.model.entity.MonitoredApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<MonitoredApplication, Long> {
    List<MonitoredApplication> findByCreatedBy_Id(Long userId);
    
    @Query("SELECT a FROM MonitoredApplication a WHERE a.name LIKE %:name%")
    List<MonitoredApplication> findByNameContaining(@Param("name") String name);
}