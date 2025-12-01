package tn.esprit.tp_foyer.Dto;

import tn.esprit.tp_foyer.Entities.TypeChambre;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.tp_foyer.Entities.TypeChambre;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChambreDto {
        private Long idChambre;
        private Long numeroChambre;
        private TypeChambre typeC;
        private Long blocId;
        private String blocNom;
        private Integer nombreReservations;
}
