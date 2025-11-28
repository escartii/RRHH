package gm.rh.Controlador;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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

import gm.rh.modelo.Empleado;
import gm.rh.servicio.IEmpleadoServicio;

@RestController
@RequestMapping("/rh")
@CrossOrigin(origins = "*")
public class EmpleadoControlador {

    private static final Logger logger = LoggerFactory.getLogger(EmpleadoControlador.class);

    @Autowired
    private IEmpleadoServicio empleadoServicio;

    @GetMapping("/empleados")
    public List<Empleado> listarEmpleados() {
        return empleadoServicio.listarEmpleados();
    }

    @GetMapping("/empleados/{id}")
    public ResponseEntity<Empleado> buscarEmpleadoPorId(@PathVariable Long id) {
        Empleado empleado = empleadoServicio.buscarEmpleadoPorId(id);
        if (empleado != null) {
            return ResponseEntity.ok(empleado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/empleados")
    public ResponseEntity<Empleado> agregarEmpleado(@RequestBody Empleado empleado) {
        // LOGGING PARA DEPURAR
        logger.info("===== DATOS RECIBIDOS =====");
        logger.info("Empleado completo: {}", empleado);
        logger.info("ID: {}", empleado.getIdEmpleado());
        logger.info("Nombre: {}", empleado.getNombre());
        logger.info("Departamento: {}", empleado.getDepartamento());
        logger.info("Sueldo: {}", empleado.getSueldo());
        logger.info("===========================");
        
        empleado.setIdEmpleado(null);
        Empleado nuevoEmpleado = empleadoServicio.guardarEmpleado(empleado);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEmpleado);
    }

    @PutMapping("/empleados/{id}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Long id, @RequestBody Empleado empleado) {
        Empleado empleadoExistente = empleadoServicio.buscarEmpleadoPorId(id);
        if (empleadoExistente != null) {
            empleado.setIdEmpleado(id);
            return ResponseEntity.ok(empleadoServicio.guardarEmpleado(empleado));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/empleados/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Long id) {
        Empleado empleado = empleadoServicio.buscarEmpleadoPorId(id);
        if (empleado != null) {
            empleadoServicio.eliminarEmpleado(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}