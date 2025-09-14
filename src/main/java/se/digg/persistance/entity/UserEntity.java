package se.digg.persistance.entity;

import lombok.Data;

@Data
public class UserEntity {
    //Unique user identifier
    private Long id;
    private String name;
    private String address;
    private String email;
    private String telephone;
}
