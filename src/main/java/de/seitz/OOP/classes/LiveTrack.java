package de.seitz.OOP.classes;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;
import java.util.UUID;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder // Wichtig für Vererbung!
public class LiveTrack extends Track {
    private String venue;
    //
    private String[] featureArray;
    private List<String> featureList;
}


