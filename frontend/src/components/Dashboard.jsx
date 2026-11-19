import{useState, useEffect} from "react";

export default function Dashboard({ refreshKey, onSelect }){
    const[job, setJobs] = useState([]);
    const[resume, setResumes] = useState([]);
    const[jobId, setJobId] = useState(null);
    const[resumeId, setResumeId] = useState(null);

    useEffect(() => {
        fetch("/api/job").then((response) => response.json()).then(setJobs);
        //we use ".then" so that as soon as we fetch the job
        //from the backend, we can use 
        // that respoonse to set the job in the dashboard
        //same deal with the resumes 

        fetch("/api/resume").then((response) => response.json()).then(setResumes);
    }, [refreshKey]); //causes list to reload after a successful POST
    useEffect(() => {
        onSelect(jobId, resumeId);
    }, [jobId, resumeId]); 
    //when the user select a job and resume, those id values are 
    //updated to be displayed and used for match scores and skill lists

    return(
        <div>
            <h2>Jobs</h2>
            {job.map((jobs) => (
             <label key={job.jobId} style={{display: "block"}}>
                <input type="radio" name="job" onChange={() => setJobId(job.jobId)}/>
                #{job.jobId}: {job.preview}
             </label>   
            ))}
            <h2>Resumes</h2>
            {resume.map((resumes) => (
           <label key={resume.resumeId} style={{display:"block"}}>
             <input type="radio" name="resume" onChange={() => setResumeId(resume.resumeId)}/>
              #{resume.resumeId}: {resume.preview}
              </label>
            ))}
        </div>
    );
}