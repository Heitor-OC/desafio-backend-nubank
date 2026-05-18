package spring.boot.nubank.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import spring.boot.nubank.entity.Contato;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClienteRequestDTO {

    private String nome;
    private List<Contato> contatos;

}
