package back_clientes.clientes.service.impl;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import back_clientes.clientes.entity.Clientes;
import back_clientes.clientes.persistence.IClienteDAO;
import back_clientes.clientes.service.IClienteService;

@Service
public class IClienteServiceImpl implements IClienteService{

    @Autowired
    private IClienteDAO iClienteDAO;

    @Override
    public Optional<Clientes> findByEmail(String e_mail) {
        return iClienteDAO.findByEmail(e_mail);
    }

    @Override
    public Optional<Clientes> findBytd_clientes_id(Integer td_clientes_id) {
        return iClienteDAO.findBytd_clientes_id(td_clientes_id);
    }

    @Override
    public void save(Clientes cliente) {
        iClienteDAO.save(cliente);
    }

    @Override
    public boolean deleteById(Integer td_clientes_id) {
       return iClienteDAO.deleteById(td_clientes_id);
    }

    @Override
    public void updateById(Integer td_clientes_id, Clientes cliente) {
        iClienteDAO.updateById(td_clientes_id, cliente);
    }

    @Override
    public List<Clientes> findAll() {
        return iClienteDAO.findAll();
    }
    
}
