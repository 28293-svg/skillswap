package com.skillswap.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
@Getter
@Setter  // ADD THIS
public class Trade {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    private String user1;
    private String user2;
    private String skill1;
    private String skill2;
    private Integer hours1;
    private Integer hours2;
    private String status = "PROPOSED";
    private LocalDateTime createdAt = LocalDateTime.now();

    // ADD THESE SETTERS IF @Data NOT WORKING
    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getStatus() {
        return this.status;
    }

    public Trade() {}

    public Trade(String user1, String user2, String skill1, String skill2, Integer hours1, Integer hours2) {
        this.user1 = user1;
        this.user2 = user2;
        this.skill1 = skill1;
        this.skill2 = skill2;
        this.hours1 = hours1;
        this.hours2 = hours2;
    }
}