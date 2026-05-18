package spring.boot.nubank.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Contato {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private Long id;

    private String telefone;
    private String email;

    @ManyToOne
    private Cliente cliente;

}
