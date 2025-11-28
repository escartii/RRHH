package gm.rh.servicio;

import gm.rh.modelo.Empleado;
import java.util.List;

public interface IEmpleadoServicio {
    
    List<Empleado> listarEmpleados();
    
    Empleado buscarEmpleadoPorId(Long idEmpleado);
    
    Empleado guardarEmpleado(Empleado empleado);
    
    void eliminarEmpleado(Long idEmpleado);
}