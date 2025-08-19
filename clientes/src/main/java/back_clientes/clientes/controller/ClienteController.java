package back_clientes.clientes.controller;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import back_clientes.clientes.controller.dto.ClienteDTO;
import back_clientes.clientes.entity.Clientes;
import back_clientes.clientes.service.IClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    private static final Logger logger = LoggerFactory.getLogger(ClienteController.class);
    private final IClienteService iClienteService;
    
    @Operation(summary = "Listar todos los clientes", description = "Obtiene una lista de todos los clientes registrados")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Clientes encontrados"),
        @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/listar_todos")
    public ResponseEntity<List<ClienteDTO>> findAll() {
        try {
            List<Clientes> clientesList = iClienteService.findAll();

            List<ClienteDTO> clienteDTOList = clientesList.stream()
                .map(cliente -> ClienteDTO.builder()
                    .td_clientes_id(cliente.getTd_clientes_id())
                    .identificador(cliente.getIdentificador())
                    .org_id(cliente.getOrg_id())
                    .client_id(cliente.getClient_id())
                    .fecha_creacion(cliente.getFecha_creacion())
                    .usuario_creacion(cliente.getUsuario_creacion())
                    .fecha_actualizacion(cliente.getFecha_actualizacion())
                    .usuario_actualizacion(cliente.getUsuario_actualizacion())
                    .estado(cliente.getEstado())
                    .tipo_persona(cliente.getTipo_persona())
                    .nombre_tipo_persona(cliente.getNombre_tipo_persona())
                    .tipo_identificacion_identif(cliente.getTipo_identificacion_identif())
                    .nombre_tipo_identificacion(cliente.getNombre_tipo_identificacion())
                    .identificacion(cliente.getIdentificacion())
                    .fecha_expedicion_documento(cliente.getFecha_expedicion_documento())
                    .razonsocial(cliente.getRazonsocial())
                    .primer_nombre(cliente.getPrimer_nombre())
                    .segundo_nombre(cliente.getSegundo_nombre())
                    .primer_apellido(cliente.getPrimer_apellido())
                    .segundo_apellido(cliente.getSegundo_apellido())
                    .fecha_nacimiento(cliente.getFecha_nacimiento())
                    .genero_identif(cliente.getGenero_identif())
                    .nombre_genero(cliente.getNombre_genero())
                    .estado_civil_identif(cliente.getEstado_civil_identif())
                    .nombre_estado_civil(cliente.getNombre_estado_civil())
                    .e_mail(cliente.getE_mail())
                    .movil(cliente.getMovil())
                    .es_empleado(cliente.getEs_empleado())
                    .nivel_riesgo_identif(cliente.getNivel_riesgo_identif())
                    .nombre_nivel_riesgo(cliente.getNombre_nivel_riesgo())
                    .clasificacion_identif(cliente.getClasificacion_identif())
                    .nombre_clasificacion(cliente.getNombre_clasificacion())
                    .es_principal(cliente.getEs_principal())
                    .pais_expedicion_identif(cliente.getPais_expedicion_identif())
                    .nombre_pais_expedicion(cliente.getNombre_pais_expedicion())
                    .build())
                .collect(Collectors.toList());

            return ResponseEntity.ok(clienteDTOList);
        } catch (Exception e) {
            e.printStackTrace(); // Opcional para logging local
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(summary = "Listar cliente por ID", description = "Obtiene un cliente específico por su td_clientes_id")
    @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
    @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
})
@GetMapping("/listarporid/{td_clientes_id}")
public ResponseEntity<ClienteDTO> findById(@PathVariable("td_clientes_id") Integer td_clientes_id) {
    try {
        return iClienteService.findBytd_clientes_id(td_clientes_id)
            .map(cliente -> ResponseEntity.ok(mapToDTO(cliente)))
            .orElseGet(() -> ResponseEntity.notFound().build());
    } catch (Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
}

private ClienteDTO mapToDTO(Clientes cliente) {
    return ClienteDTO.builder()
        .td_clientes_id(cliente.getTd_clientes_id())
        .identificador(cliente.getIdentificador())
        .org_id(cliente.getOrg_id())
        .client_id(cliente.getClient_id())
        .fecha_creacion(cliente.getFecha_creacion())
        .usuario_creacion(cliente.getUsuario_creacion())
        .fecha_actualizacion(cliente.getFecha_actualizacion())
        .usuario_actualizacion(cliente.getUsuario_actualizacion())
        .estado(cliente.getEstado())
        .tipo_persona(cliente.getTipo_persona())
        .nombre_tipo_persona(cliente.getNombre_tipo_persona())
        .tipo_identificacion_identif(cliente.getTipo_identificacion_identif())
        .nombre_tipo_identificacion(cliente.getNombre_tipo_identificacion())
        .identificacion(cliente.getIdentificacion())
        .fecha_expedicion_documento(cliente.getFecha_expedicion_documento())
        .razonsocial(cliente.getRazonsocial())
        .primer_nombre(cliente.getPrimer_nombre())
        .segundo_nombre(cliente.getSegundo_nombre())
        .primer_apellido(cliente.getPrimer_apellido())
        .segundo_apellido(cliente.getSegundo_apellido())
        .fecha_nacimiento(cliente.getFecha_nacimiento())
        .genero_identif(cliente.getGenero_identif())
        .nombre_genero(cliente.getNombre_genero())
        .estado_civil_identif(cliente.getEstado_civil_identif())
        .nombre_estado_civil(cliente.getNombre_estado_civil())
        .e_mail(cliente.getE_mail())
        .movil(cliente.getMovil())
        .es_empleado(cliente.getEs_empleado())
        .nivel_riesgo_identif(cliente.getNivel_riesgo_identif())
        .nombre_nivel_riesgo(cliente.getNombre_nivel_riesgo())
        .clasificacion_identif(cliente.getClasificacion_identif())
        .nombre_clasificacion(cliente.getNombre_clasificacion())
        .es_principal(cliente.getEs_principal())
        .pais_expedicion_identif(cliente.getPais_expedicion_identif())
        .nombre_pais_expedicion(cliente.getNombre_pais_expedicion())
        .build();
    }

    @Operation(summary = "Crear nuevo cliente", description = "Guarda un nuevo cliente en la base de datos")
    @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Cliente creado exitosamente"),
    @ApiResponse(responseCode = "500", description = "Error al guardar el cliente")
    })
    @PostMapping(value = "/crear_cliente", produces = "application/json")
    public ResponseEntity<ClienteDTO> save(@RequestBody ClienteDTO clienteDTO)throws URISyntaxException{
        try {
           
            Clientes cliente = Clientes.builder()
                            .identificador(clienteDTO.getIdentificador())
                            .org_id(clienteDTO.getOrg_id())
                            .client_id(clienteDTO.getClient_id())
                            .fecha_creacion(clienteDTO.getFecha_creacion())
                            .usuario_creacion(clienteDTO.getUsuario_creacion())
                            .fecha_actualizacion(clienteDTO.getFecha_actualizacion())
                            .usuario_actualizacion(clienteDTO.getUsuario_actualizacion())
                            .estado(clienteDTO.getEstado())
                            .tipo_persona(clienteDTO.getTipo_persona())
                            .nombre_tipo_persona(clienteDTO.getNombre_tipo_persona())
                            .tipo_identificacion_identif(clienteDTO.getTipo_identificacion_identif())
                            .nombre_tipo_identificacion(clienteDTO.getNombre_tipo_identificacion())
                            .identificacion(clienteDTO.getIdentificacion())
                            .fecha_expedicion_documento(clienteDTO.getFecha_expedicion_documento())
                            .razonsocial(clienteDTO.getRazonsocial())
                            .primer_nombre(clienteDTO.getPrimer_nombre())
                            .segundo_nombre(clienteDTO.getSegundo_nombre())
                            .primer_apellido(clienteDTO.getPrimer_apellido())
                            .segundo_apellido(clienteDTO.getSegundo_apellido())
                            .fecha_nacimiento(clienteDTO.getFecha_nacimiento())
                            .genero_identif(clienteDTO.getGenero_identif())
                            .nombre_genero(clienteDTO.getNombre_genero())
                            .estado_civil_identif(clienteDTO.getEstado_civil_identif())
                            .nombre_estado_civil(clienteDTO.getNombre_estado_civil())
                            .e_mail(clienteDTO.getE_mail())
                            .movil(clienteDTO.getMovil())
                            .es_empleado(clienteDTO.getEs_empleado())
                            .nivel_riesgo_identif(clienteDTO.getNivel_riesgo_identif())
                            .nombre_nivel_riesgo(clienteDTO.getNombre_nivel_riesgo())
                            .clasificacion_identif(clienteDTO.getClasificacion_identif())
                            .nombre_clasificacion(clienteDTO.getNombre_clasificacion())
                            .es_principal(clienteDTO.getEs_principal())
                            .pais_expedicion_identif(clienteDTO.getPais_expedicion_identif())
                            .nombre_pais_expedicion(clienteDTO.getNombre_pais_expedicion())
                            .build();

            iClienteService.save(cliente);

            return ResponseEntity.created(new URI("/api/clientes")).build();
        } catch (Exception e) {
            logger.error("Error al guardar el cleinte", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(summary = "actualizar cliente", description = "Actualiza el cliente en la base de datos")
    @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Cliente actualizado exitosamente"),
    @ApiResponse(responseCode = "500", description = "Error al actualizar el cliente")
    })
    @PutMapping("/actualizar_cliente/{td_clientes_id}")
    public ResponseEntity<ClienteDTO> updateById(@PathVariable("td_clientes_id") Integer td_clientes_id, @RequestBody ClienteDTO clienteDTO) {
        try {
            Optional<Clientes> clienteOptional = iClienteService.findBytd_clientes_id(td_clientes_id);
            if (clienteOptional.isPresent()) {
                Clientes cliente = clienteOptional.get();

                // Verificar si el email ya existe
                Optional<Clientes> otroClienteOptional = iClienteService.findByEmail(clienteDTO.getE_mail());
               if (otroClienteOptional.isPresent()) {
                    Clientes otroCliente = otroClienteOptional.get();
                    if (!otroCliente.getTd_clientes_id().equals(td_clientes_id)) {
                    return ResponseEntity.badRequest().build(); // Ya existe otro cliente con ese email
                    }
                }

                cliente = Clientes.builder()
                       
                            .td_clientes_id(cliente.getTd_clientes_id())
                            .identificador(clienteDTO.getIdentificador())
                            .org_id(clienteDTO.getOrg_id())
                            .client_id(clienteDTO.getClient_id())
                            .fecha_creacion(clienteDTO.getFecha_creacion())
                            .usuario_creacion(clienteDTO.getUsuario_creacion())
                            .fecha_actualizacion(clienteDTO.getFecha_actualizacion())
                            .usuario_actualizacion(clienteDTO.getUsuario_actualizacion())
                            .estado(clienteDTO.getEstado())
                            .tipo_persona(clienteDTO.getTipo_persona())
                            .nombre_tipo_persona(clienteDTO.getNombre_tipo_persona())
                            .tipo_identificacion_identif(clienteDTO.getTipo_identificacion_identif())
                            .nombre_tipo_identificacion(clienteDTO.getNombre_tipo_identificacion())
                            .identificacion(clienteDTO.getIdentificacion())
                            .fecha_expedicion_documento(clienteDTO.getFecha_expedicion_documento())
                            .razonsocial(clienteDTO.getRazonsocial())
                            .primer_nombre(clienteDTO.getPrimer_nombre())
                            .segundo_nombre(clienteDTO.getSegundo_nombre())
                            .primer_apellido(clienteDTO.getPrimer_apellido())
                            .segundo_apellido(clienteDTO.getSegundo_apellido())
                            .fecha_nacimiento(clienteDTO.getFecha_nacimiento())
                            .genero_identif(clienteDTO.getGenero_identif())
                            .nombre_genero(clienteDTO.getNombre_genero())
                            .estado_civil_identif(clienteDTO.getEstado_civil_identif())
                            .nombre_estado_civil(clienteDTO.getNombre_estado_civil())
                            .e_mail(clienteDTO.getE_mail())
                            .movil(clienteDTO.getMovil())
                            .es_empleado(clienteDTO.getEs_empleado())
                            .nivel_riesgo_identif(clienteDTO.getNivel_riesgo_identif())
                            .nombre_nivel_riesgo(clienteDTO.getNombre_nivel_riesgo())
                            .clasificacion_identif(clienteDTO.getClasificacion_identif())
                            .nombre_clasificacion(clienteDTO.getNombre_clasificacion())
                            .es_principal(clienteDTO.getEs_principal())
                            .pais_expedicion_identif(clienteDTO.getPais_expedicion_identif())
                            .nombre_pais_expedicion(clienteDTO.getNombre_pais_expedicion())
                        .build();

                iClienteService.updateById(td_clientes_id, cliente);

                return ResponseEntity.ok(clienteDTO);
            }

            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @Operation(summary = "Eliminar cliente", description = "Elimina un cliente por su ID")
    @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Cliente eliminado exitosamente"),
    @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @DeleteMapping("/eliminar_cliente/{td_clientes_id}")
    public ResponseEntity<Void> deleteById(@PathVariable("td_clientes_id") Integer td_clientes_id) {
    try {
        boolean eliminado = iClienteService.deleteById(td_clientes_id);

        if (eliminado) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }

    } catch (Exception e) {
        logger.error("Error al eliminar el cliente con ID: {}", td_clientes_id, e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
    }

    @Operation(summary = "Buscar cliente por e_mail", description = "Obtiene un cliente específico por su dirección de correo electrónico")
    @ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Cliente encontrado"),
    @ApiResponse(responseCode = "404", description = "Cliente no encontrado"),
    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @PostMapping("/buscar_por_email")
    public ResponseEntity<ClienteDTO> buscarPorEmail(@RequestBody Map<String, String> request) {
    try {
        String e_mail = request.get("e_mail");

        if (e_mail == null || e_mail.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        return iClienteService.findByEmail(e_mail)
                .map(cliente -> ResponseEntity.ok(mapToDTO(cliente)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    } catch (Exception e) {
        logger.error("Error al buscar cliente por e_mail", e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }
}


}
