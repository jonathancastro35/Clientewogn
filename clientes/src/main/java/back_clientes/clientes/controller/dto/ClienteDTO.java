package back_clientes.clientes.controller.dto;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClienteDTO {

    private Integer td_clientes_id;
    private String identificador;
    private String org_id;
    private String client_id;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fecha_creacion;

    private String usuario_creacion;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime fecha_actualizacion;

    private String usuario_actualizacion;
    private String estado;
    private String tipo_persona;
    private String nombre_tipo_persona;
    private String tipo_identificacion_identif;
    private String nombre_tipo_identificacion;
    private String identificacion;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_expedicion_documento;

    private String razonsocial;
    private String primer_nombre;
    private String segundo_nombre;
    private String primer_apellido;
    private String segundo_apellido;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fecha_nacimiento;

    private String genero_identif;
    private String nombre_genero;
    private String estado_civil_identif;
    private String nombre_estado_civil;
    private String e_mail;
    private String movil;
    private String es_empleado;
    private String nivel_riesgo_identif;
    private String nombre_nivel_riesgo;
    private String clasificacion_identif;
    private String nombre_clasificacion;
    private String es_principal;
    private String pais_expedicion_identif;
    private String nombre_pais_expedicion;

}


    

    