import { Route, Routes } from 'react-router-dom';
import './App.css';
import Welcome from './Welcome';
import Csv from './csv';
import Pdf from './pdf';

function App() {


  return (
    <><Routes>
      <Route path="/" element={<Welcome/>}></Route>
      <Route path="/csv" element={<Csv></Csv>}></Route>
      <Route path="/pdf" element={<Pdf></Pdf>}></Route> 

    </Routes>

    
 </>
  )
}

export default App
