package com.example.demoExec.model;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Entity
@Data
@Table(name = "mailQueue")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MailQueue {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Getter
    @Setter
    private String email;
    @Getter
    @Setter
    private String path;
    @Getter
    @Setter
    private String state;
}