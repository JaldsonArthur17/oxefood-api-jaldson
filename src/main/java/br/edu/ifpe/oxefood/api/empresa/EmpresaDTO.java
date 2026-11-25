package br.edu.ifpe.oxefood.api.empresa;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaDTO {

    @NotBlank(message = "O email é de preenchimento obrigatório")
    @Email(message = "O e-mail informado não é válido")
    private String email;

    @NotBlank(message = "A senha é de preenchimento obrigatório")
    private String password;

    private Long id;

    private String site;
   
    private String cnpj;
    
    private String inscricaoEstadual;

    private String nomeEmpresarial;

    private String nomeFantasia;
    
    private String fone;
    
    private String foneAlternativo;

}