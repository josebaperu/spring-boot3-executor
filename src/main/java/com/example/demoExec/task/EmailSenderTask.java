package com.example.demoExec.task;

import com.example.demoExec.controller.DownController;
import com.example.demoExec.model.MailQueue;
import com.example.demoExec.repository.MailQueueRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.*;

@Component
public class EmailSenderTask {
    Logger LOG  = LoggerFactory.getLogger(EmailSenderTask.class);

    ExecutorService executorService = Executors.newCachedThreadPool();
    @Autowired
    MailQueueRepository mailQueueRepository;

    @Scheduled(cron = "0 * * * * *") // Runs every minute
    public void reportCurrentTime() throws InterruptedException, ExecutionException {
        List<MailQueue> toProcess = mailQueueRepository.findAllByState("NONSTARTED");
        LOG.info("size is {}", toProcess.size());
        toProcess.forEach( c -> c.setState("PROCESSING"));
        mailQueueRepository.saveAll(toProcess);
        Collection<Callable<MailQueue>> tasks = new ArrayList<>();

        toProcess.forEach( mailQueue -> {
            tasks.add(() -> {
                Thread.sleep(1000);
                mailQueue.setPath(UUID.randomUUID().toString());
                return mailQueue;
            });

        });


        // Invoke all tasks and wait for their completion
        List<Future<MailQueue>> futures = executorService.invokeAll(tasks);

        // Process results in the order of submission
        for (Future<MailQueue> future : futures) {
            MailQueue mailQueue = future.get();
            LOG.info("email is {} and url {}", mailQueue.getEmail(), mailQueue.getPath());
            mailQueue.setState("PROCESSED");
            mailQueueRepository.save(mailQueue);
        }

        //executorService.();
    }
}
