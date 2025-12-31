package com.example.demoExec.controller;


import com.example.demoExec.model.MailQueue;
import com.example.demoExec.repository.MailQueueRepository;
import org.hibernate.service.spi.InjectService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DownController {

    Logger LOG  = LoggerFactory.getLogger(DownController.class);

    @Autowired
    MailQueueRepository mailQueueRepository;
    @GetMapping(value = "/down/{str}")
    public String getTestData(@PathVariable String str) {
        LOG.info("str value is {}", str);
        MailQueue mailQueue= new MailQueue();

        mailQueue.setEmail("email"+ mailQueueRepository.findAll().size());
        mailQueue.setPath("localhost");
        mailQueue.setState("NONSTARTED");
        mailQueueRepository.save(mailQueue);
        return "OK";
    }
}
