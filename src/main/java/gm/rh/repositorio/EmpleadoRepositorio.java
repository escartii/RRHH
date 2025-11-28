package gm.rh.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import gm.rh.modelo.Empleado;

@Repository
public interface EmpleadoRepositorio extends JpaRepository<Empleado, Long> {
    
    List<Empleado> findByNombre(String nombre);
    
    List<Empleado> findByNombreContainingIgnoreCase(String nombre);
    
    // CAMBIADO DE departamentos a departamento
    List<Empleado> findByDepartamento(String departamento);
    
    List<Empleado> findByDepartamentoContainingIgnoreCase(String departamento);
    
    List<Empleado> findBySueldoGreaterThan(Double sueldo);
    
    List<Empleado> findBySueldoLessThan(Double sueldo);
    
    List<Empleado> findBySueldoBetween(Double sueldoMin, Double sueldoMax);
    
    List<Empleado> findByDepartamentoAndSueldoGreaterThan(String departamento, Double sueldo);
    
    List<Empleado> findAllByOrderBySueldoDesc();
    
    List<Empleado> findAllByOrderByNombreAsc();
}