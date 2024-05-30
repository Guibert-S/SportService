package com.example.sportservice.model;

import lombok.*;
import jakarta.persistence.*;
import java.util.Date;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Getter @Setter
@ToString @EqualsAndHashCode
@Table(name = "sports")
public class Sport {
    @Id
    private int sportId;
    private String name;
}
