package tn.esprit.tp_foyer.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class BlocDto {

        private Long idBloc;
        private String nomBloc;
        private Long capaciteBloc;
    Long foyerId;

    String foyerNom;
    Integer nombreChambres;

}
