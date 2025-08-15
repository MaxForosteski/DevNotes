import { Login } from '@components/login';
import { NotesList } from '@components/notesList';
import { Routes, Route } from 'react-router-dom';

function App() {
  return (
    <Routes>
      <Route path='/login' element={<Login />} />
      <Route path='/Notes' element={<NotesList />} />
    </Routes>
  );
}

export default App
