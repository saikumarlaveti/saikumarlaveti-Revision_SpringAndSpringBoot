
package com.Model;

import java.util.Set;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "Security_Users")
@Data
public class UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer uuid;

    @Column(length = 20, unique = true, nullable = false)
    private String name;

    @Column(length = 255, nullable = false)
    private String pwd;

    @Column(length = 40, nullable = false)
    private String email;

    private Boolean status = true;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "Security_Roles",
        joinColumns = @JoinColumn(
            name = "USER_ID",
            referencedColumnName = "uuid"
        )
    )
    @Column(name = "role")
    private Set<String> roles;
}
