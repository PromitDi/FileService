package com.secure.entity;

import com.secure.constants.FileStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Table(name="files")
@Entity
public class FIleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;

    private UUID fileId;

    private String fileName;

    private String fileType;

    private String fileSize;

    @Enumerated(value = EnumType.STRING)
    private FileStatus fileStatus;

    private LocalDate createdDate;

    private String objectKey;

    private boolean isEncrypted;

}
