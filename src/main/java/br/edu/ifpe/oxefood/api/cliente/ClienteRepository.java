package br.edu.ifpe.oxefood.api.cliente;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
    List<Cliente> findByNomeContainingIgnoreCaseOrderByNomeAsc(String nome);
    
    @Query(value = "SELECT c FROM Cliente c WHERE c.cpf = :cpf")
    List<Cliente> consultarPorCpf(String cpf);

    @Query(value = "SELECT c FROM Cliente c WHERE c.nome ilike %:nome% AND c.cpf = :cpf")
    List<Cliente> consultarPorNomeECpf(String nome, String cpf);
}
