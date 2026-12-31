import { useEffect, useState } from "react";
export default function Repository(){
    const [jobs, setJobs] = useState([]);
    const [resumes, setResumes] = useState([]);
    const [openJob, setOpenJob] = useState(null);
    const [openResume, setOpenResume] = useState(null);
    
    useEffect(() => {
        fetch("/api/job/jobList").then((res) => res.json()).then(setJobs);
        fetch("/api/resume/resumeList").then((res) => res.json()).then(setResumes);
    }, []);

    const viewJob = async (id) => {
        const response = await fetch(`/api/job/${id}`);
        if(response.ok){
            setOpenJob(await response.json());
        }
    }
    const viewResume = async (id) => {
        const response = await fetch(`/api/resume/${id}`)
        if(response.ok){
            setOpenResume(await response.json());
        }
    }
    return(
    <div>
       <h2>Jobs</h2>
       <div style={{display:"flex", flexDirection: "column", gap: "8px" }}>
       {jobs.map((job) => (
        <div key={job.jobId} className="cardRepo">
        <div className="cardRepoRow">
        <div className="preview">#{job.jobId}: {job.preview}</div>
        <div className="actions">
        <button onClick={() => viewJob(job.jobId)}>View</button>
        <button onClick={() => setOpenJob(null)}>Close</button>
        </div>
        </div>
        {openJob?.jobId === job.jobId && (
            <>
            <pre style={{ whiteSpace: "pre-wrap"}}>{openJob.rawJob}</pre>
            
            </>
            
        )}
        </div>
        
       ))}
       </div>
       <h2>Resumes</h2>
       <div style={{display:"flex", flexDirection: "column", gap: "8px" }}>
       {resumes.map((resume) => (
        <div key={resume.resumeId} className="cardRepo">
        <div className="cardRepoRow">
        <div className="preview">#{resume.resumeId}: {resume.preview}</div>
        <div className="actions">
        <button onClick={() => viewResume(resume.resumeId)}>View</button>
        <button onClick={() => setOpenResume(null)}>Close</button>
        </div>
        </div>
        {openResume?.resumeId === resume.resumeId && (
            <>
            <pre style={{ whiteSpace: "pre-wrap"}}>{openResume.rawResume}</pre>
            
            </>
        )}
        </div>
       ))}
       </div>
       </div>
    );
}