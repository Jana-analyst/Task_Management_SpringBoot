package com.project.TaskManagement.Repository;

import com.project.TaskManagement.Models.ActivityEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityEventRepository extends JpaRepository<ActivityEvent,Long> {

    List<ActivityEvent> findByTaskId(Long taskId);
}
