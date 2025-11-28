import axios from "axios";
import { use, useEffect, useState } from "react";

export default function ListadoEmpleados() {

    const urlBase = "http://localhost:8080/rh/empleados";

    const [empleados, setEmpleados] = useState([]);

    useEffect(() => {
        cargarEmpleados();
    }, []);

    const cargarEmpleados = async () => {
        try {
            const resultado = await axios.get(urlBase);
            console.log("resultado de cargar empleados", resultado.data)
            setEmpleados(resultado.data);
        } catch (error) {
            console.error("Error al cargar los empleados:", error);
        }
    }

    return (
        <div className="container text-center" style={{ marginTop: "30px" }}>
            <h3>Sistema de Recursos Humanos</h3>

            <div className="d-flex justify-content-center" style={{ marginTop: "20px" }}>
                <table className="table table-striped table-hover align-middle">
                    <thead>
                        <tr>
                            <th>Id</th>
                            <th>Empleado</th>
                            <th>Departamento</th>
                            <th>Sueldo</th>
                        </tr>
                    </thead>
                    <tbody>
                        {
                            // Iterar el array de empleados
                            empleados.map(empleado => (
                                <tr key={empleado.idEmpleado}>
                                    <td>{empleado.idEmpleado}</td>
                                    <td>{empleado.nombre}</td>
                                    <td>{empleado.departamentos}</td>
                                    <td>{parseFloat(empleado.sueldo).toFixed(2)}€</td>
                                </tr>
                            ))
                        }
                    </tbody>
                </table>
            </div>
        </div>
    );
}
