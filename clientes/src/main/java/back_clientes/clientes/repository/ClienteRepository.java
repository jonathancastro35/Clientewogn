package back_clientes.clientes.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import back_clientes.clientes.entity.Clientes;


@Repository
public interface ClienteRepository extends JpaRepository<Clientes, Integer>{

    @Query("SELECT u FROM Clientes u WHERE u.e_mail = :e_mail")
    Optional<Clientes> findByEmail(@Param("e_mail") String e_mail);

    @Query("SELECT u FROM Clientes u WHERE u.td_clientes_id = :td_clientes_id")
    Optional<Clientes> findBytd_clientes_id(@Param("td_clientes_id") Integer td_clientes_id);
    
}
