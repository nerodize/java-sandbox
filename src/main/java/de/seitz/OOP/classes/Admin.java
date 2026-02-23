package de.seitz.OOP.classes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Data
@EqualsAndHashCode(callSuper = true) // Damit Admin-Gleichheit auch den User-Teil prüft
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
class Admin extends User {
    Enum role;
    UUID adminID;
}
