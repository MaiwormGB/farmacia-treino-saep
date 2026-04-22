package farmacia.saep.api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import farmacia.saep.api.models.Cadastro;


@Repository
public interface MedicamentoRepository extends JpaRepository<Cadastro, Integer> {
    
    @Query(value="select * from cadastro where cpf = :cpf", nativeQuery=true)
    public Cadastro findByCpf(String cpf);
}
