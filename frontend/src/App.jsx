import JobForm from './components/JobForm';
import ResumeForm from './components/ResumeForm';
import MatchForm from './components/MatchForm';
import Dashboard from './components/Dashboard';
import Repository from './components/Repository';
import {BrowserRouter, Routes, Route, NavLink} from 'react-router';
import { useState } from "react";


export default function App() {
  const[jobId, setJobId] = useState(null);
  const[resumeId, setResumeId] = useState(null);
  const[refreshKey, setRefreshKey] = useState(0);
  const increase = () => setRefreshKey((key) => key + 1);

  return(
    <BrowserRouter>
    <div>
    <h1>AI Job Filter</h1>
      <nav>
        <NavLink to="/">DashBoard</NavLink>{'  |  '}
        <NavLink to="/repository">Repository</NavLink>
      </nav>
    <Routes>
    <Route path="/" element={
      <>
      <div style={{display: "flex"}}>
      <JobForm onJobProcessed={increase}/>
      
      <ResumeForm onResumeProcessed={increase}/>
      </div>
      <Dashboard 
        refreshKey={refreshKey}
        onSelect={(job, resume) => {
          setJobId(job);
          setResumeId(resume);
        }}
      />
      <MatchForm jobId={jobId} resumeId={resumeId} />
      </>
    }/> 
    <Route path="/repository" element={<Repository refreshKey={refreshKey}/>}/> 
    </Routes>
    </div>
    </BrowserRouter>
  );
}

