package Models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "TBL_ESTUDANTE")
@Getter
@Setter
@NoArgsConstructor

public class EstudanteModel {
    private Long Id;
    private String Nome;
    private String Email;
    private Integer Idade;

}


