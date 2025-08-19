package back_clientes.clientes.persistence.impl;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import back_clientes.clientes.entity.Clientes;
import back_clientes.clientes.persistence.IClienteDAO;
import back_clientes.clientes.repository.ClienteRepository;

@Component
public class IUsuarioDAOImpl implements IClienteDAO{

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public Optional<Clientes> findByEmail(String e_mail) {
        return clienteRepository.findByEmail(e_mail);
    }

    @Override
    public Optional<Clientes> findBytd_clientes_id(Integer td_clientes_id) {
        return clienteRepository.findBytd_clientes_id(td_clientes_id);
    }

    @Override
    public void save(Clientes cliente) {
        clienteRepository.save(cliente);
    }

    @Override
    public boolean deleteById(Integer td_clientes_id) {
          if(clienteRepository.findBytd_clientes_id(td_clientes_id).isPresent()){
            clienteRepository.deleteById(td_clientes_id);
            return true;
        }
        return false;
    }

    @Override
    public void updateById(Integer td_clientes_id, Clientes cliente) {
         if(clienteRepository.findBytd_clientes_id(td_clientes_id).isPresent()){
            clienteRepository.save(cliente);
        }
    }

    @Override
    public List<Clientes> findAll() {
        return (List<Clientes>) clienteRepository.findAll();
    }
    
}
