import JobForm from './components/JobForm';
import ResumeForm from './components/ResumeForm';
import MatchForm from './components/MatchForm';
import Dashboard from './components/Dashboard';
import { useState } from "react";

export default function App() {
  const[jobId, setJobId] = useState(null);
  const[resumeId, setResumeId] = useState(null);
  const[refreshKey, setRefreshKey] = useState(0);
  const increase = () => setRefreshKey((key) => key + 1);

  return(
    <div>
      <h1>AI Job Filter</h1>
      
      {/* <JobForm onSaved={increase} /> */}
      <JobForm onJobProcessed={() => setRefreshKey(prev => prev + 1)}/>
      {/* <ResumeForm onSaved={increase} /> */}
      <ResumeForm onResumeProcessed={() => setRefreshKey(prev => prev + 1)}/>
      <Dashboard 
        refreshKey={refreshKey}
        onSelect={(job, resume) => {
          setJobId(job);
          setResumeId(resume);
        }}
      />
      <MatchForm jobId={jobId} resumeId={resumeId} />
    </div>
  );
}

