import{useState, useEffect} from "react";

export default function Dashboard({ refreshKey, onSelect }){
    const[jobs, setJobs] = useState([]);
    const[resumes, setResumes] = useState([]);
    const[jobId, setJobId] = useState(null);
    const[resumeId, setResumeId] = useState(null);

    useEffect(() => {
        fetch("/api/job/jobList").then((response) => response.json()).then(setJobs);
        //we use ".then" so that as soon as we fetch the job
        //from the backend, we can use 
        // that respoonse to set the job in the dashboard
        //same deal with the resumes 

        fetch("/api/resume/resumeList").then((response) => response.json()).then(setResumes);
   
    }, [refreshKey]); //causes list to reload after a successful POST
    useEffect(() => {
        onSelect(jobId, resumeId);
    }, [jobId, resumeId]); 
    //when the user select a job and resume, those id values are 
    //updated to be displayed and used for match scores and skill lists

    const handleDeleteJob = async () => {
        if(jobId == null) return; 

        const response = await fetch(`/api/job/delete/${jobId}`, {
            method: "DELETE"
        });

        if(response.ok){
            setJobs(currentJobs => 
                currentJobs.filter(job => job.jobId !== jobId)
            );
            setJobId(null);
        }
};
    const handleDeleteResume = async () => {
        if(resumeId == null) return; 

        const response = await fetch(`/api/resume/delete/${resumeId}`, {
            method: "DELETE"
        });

        if(response.ok){
            setResumes(currentResumes => 
                currentResumes.filter(resume => resume.resumeId !== resumeId)
            );
            setResumeId(null);
        }
    };
        
    return(
        <div >
            <div style={{display: "flex", flexDirection: "row"}}>

            <div style={{flex: 1, minWidth: 0}}>
            <h2>Jobs</h2>
            <div className="list">
            {jobs.map((job) => (
             <label key={job.jobId} className="card">
                <input type="radio" name="job" onChange={() => setJobId(job.jobId)}/>
                <div>
                <strong>Job #{job.jobId}</strong>
                <p>{job.preview}</p>
                </div>
             </label>    
            ))}
            </div>
            </div>

            <div style={{flex:1, minWidth: 0}}>
            <h2>Resumes</h2>
            <div className="list">
            {resumes.map((resume) => (
           <label key={resume.resumeId} className="card">
             <input type="radio" name="resume" onChange={() => setResumeId(resume.resumeId)}/>
              <div>
              <strong>Resume #{resume.resumeId}</strong>
              <p>{resume.preview}</p>
              </div>
              </label>
            ))}
            </div>
            </div>
            
            </div>

            <div className="buttonArea" >
            <div style={{flex: 1}}>
            <button className="buttons" onClick={handleDeleteJob}>
                Delete Selected Job
            </button>
            </div>
            <div style={{flex: 1}}>
            <button className="buttons" onClick={handleDeleteResume}>
                Delete Selected Resume
            </button>
            </div>
            </div>
        </div>
    );
}