package de.seitz.OOP.classes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder // Wichtig für Vererbung!
public class User {
        String name;
        String email;
        UUID id;
}
