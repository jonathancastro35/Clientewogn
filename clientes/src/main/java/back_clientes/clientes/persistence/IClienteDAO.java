package back_clientes.clientes.persistence;
import java.util.List;
import java.util.Optional;

import back_clientes.clientes.entity.Clientes;


public interface IClienteDAO {
Optional<Clientes> findByEmail(String e_mail);
Optional<Clientes> findBytd_clientes_id(Integer td_clientes_id);
void save(Clientes cliente);
boolean deleteById(Integer td_clientes_id);
void updateById(Integer td_clientes_id, Clientes cliente);
List<Clientes> findAll();
}

    
    

