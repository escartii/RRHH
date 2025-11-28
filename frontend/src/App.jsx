import ListadoEmpleados from './empleados/ListadoEmpleados'
import AgregarEmpleado from './empleados/AgregarEmpleado.jsx'
import Navegacion from './Header/Navegacion.jsx'
import { BrowserRouter, Routes, Route } from 'react-router-dom'

function App() {

  return (
    <>
    <BrowserRouter>
      <Navegacion/>
      <Routes>
        <Route path='/' element={<ListadoEmpleados/>}/>
        <Route path='/agregar' element={<AgregarEmpleado/>}/>
      </Routes>
    </BrowserRouter>
    </>
  )
}

export default App
