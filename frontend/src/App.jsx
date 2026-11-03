import JobForm from './components/JobForm';
import ResumeForm from './components/ResumeForm';
import MatchForm from './components/MatchForm'

export default function App() {
  
  return(
    <div>
      <h1>AI Job Filter</h1>
      
      <JobForm />
      <ResumeForm />
      <MatchForm />
    </div>
  );
}

