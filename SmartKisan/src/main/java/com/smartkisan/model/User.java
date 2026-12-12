package com.smartkisan.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name="users")
public class User {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @NotBlank @Size(max=80) @Column(nullable=false)
    private String name;
    @Email @NotBlank @Size(max=120) @Column(nullable=false, unique=true)
    private String email;
    @NotBlank @Size(min=6,max=100) @Column(nullable=false)
    private String password;
    @Enumerated(EnumType.STRING) @Column(nullable=false,length=30)
    private Role role=Role.FARMER;
    @Column(nullable=false) private boolean enabled=true;

    public User() {}
    public User(String name,String email,String password,Role role){
        this.name=name; this.email=email; this.password=password; this.role=role;
    }
    public Long getId(){return id;} public String getName(){return name;}
    public String getEmail(){return email;} public String getPassword(){return password;}
    public Role getRole(){return role;} public boolean isEnabled(){return enabled;}
    public void setId(Long v){id=v;} public void setName(String v){name=v;}
    public void setEmail(String v){email=v;} public void setPassword(String v){password=v;}
    public void setRole(Role v){role=v;} public void setEnabled(boolean v){enabled=v;}
}
