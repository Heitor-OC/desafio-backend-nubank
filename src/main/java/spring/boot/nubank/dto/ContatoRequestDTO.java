package spring.boot.nubank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import spring.boot.nubank.entity.Cliente;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContatoRequestDTO {

    private String telefone;
    private String email;

    private Cliente cliente;

}
