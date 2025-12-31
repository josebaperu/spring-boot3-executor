package com.example.demoExec.repository;

import com.example.demoExec.model.MailQueue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MailQueueRepository extends JpaRepository<MailQueue,Long> {
    List<MailQueue> findAllByState(String state);
}
