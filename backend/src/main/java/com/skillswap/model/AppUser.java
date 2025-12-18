
package com.skillswap.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import javax.persistence.*;
import java.util.UUID;

@Entity
@Data
@Getter
@Setter
public class AppUser {  // Class name MUST match file name
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    
    private String username;
    private String email;
    private String skill;
    private Integer credits = 100;

    public AppUser() {}

    public AppUser(String username, String email, String skill) {
        this.username = username;
        this.email = email;
        this.skill = skill;
    }
}