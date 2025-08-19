package back_clientes.clientes.entity;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Entity
@Table(name = "Clientes", schema = "wogcn")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Clientes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer td_clientes_id;

    @Column(name = "identificador", length = 60)
    private String identificador;

    @Column(name = "org_id", length = 60)
    private String org_id;

    @Column(name = "client_id", length = 50)
    private String client_id;

    @Column(name = "fecha_creacion")
    private LocalDateTime fecha_creacion;

    @Column(name = "usuario_creacion", length = 20)
    private String usuario_creacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fecha_actualizacion;

    @Column(name = "usuario_actualizacion", length = 20)
    private String usuario_actualizacion;

    @Column(name = "estado", length = 20)
    private String estado;

    @Column(name = "tipo_persona", length = 2)
    private String tipo_persona;

    @Column(name = "nombre_tipo_persona", length = 60)
    private String nombre_tipo_persona;

    @Column(name = "tipo_identificacion_identif", length = 60)
    private String tipo_identificacion_identif;

    @Column(name = "nombre_tipo_identificacion", length = 60)
    private String nombre_tipo_identificacion;

    @Column(name = "identificacion", length = 25)
    private String identificacion;

    @Column(name = "fecha_expedicion_documento")
    private LocalDate fecha_expedicion_documento;

    @Column(name = "razonsocial", length = 300)
    private String razonsocial;

    @Column(name = "primer_nombre", length = 80)
    private String primer_nombre;

    @Column(name = "segundo_nombre", length = 50)
    private String segundo_nombre;

    @Column(name = "primer_apellido", length = 50)
    private String primer_apellido;

    @Column(name = "segundo_apellido", length = 50)
    private String segundo_apellido;

    @Column(name = "fecha_nacimiento")
    private LocalDate fecha_nacimiento;

    @Column(name = "genero_identif", length = 60)
    private String genero_identif;

    @Column(name = "nombre_genero", length = 60)
    private String nombre_genero;

    @Column(name = "estado_civil_identif", length = 60)
    private String estado_civil_identif;

    @Column(name = "nombre_estado_civil", length = 60)
    private String nombre_estado_civil;

    @Column(name = "e_mail", length = 120, unique = true)
    private String e_mail;

    @Column(name = "movil", length = 20)
    private String movil;

    @Column(name = "es_empleado", length = 1)
    private String es_empleado;

    @Column(name = "nivel_riesgo_identif", length = 60)
    private String nivel_riesgo_identif;

    @Column(name = "nombre_nivel_riesgo", length = 60)
    private String nombre_nivel_riesgo;

    @Column(name = "clasificacion_identif", length = 60)
    private String clasificacion_identif;

    @Column(name = "nombre_clasificacion", length = 60)
    private String nombre_clasificacion;

    @Column(name = "es_principal", length = 1)
    private String es_principal;

    @Column(name = "pais_expedicion_identif", length = 60)
    private String pais_expedicion_identif;

    @Column(name = "nombre_pais_expedicion", length = 120)
    private String nombre_pais_expedicion;

}
