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
       {jobs.map((job) => (
        <div key={job.jobId}>
        #{job.jobId}: {job.preview}{" "}
        <button onClick={() => viewJob(job.jobId)}>View</button>
        {openJob?.jobId === job.jobId && (
            <>
            <pre style={{ whiteSpace: "pre-wrap"}}>{openJob.rawJob}</pre>
            <button onClick={() => setOpenJob(null)}>Close</button>
            </>
        )}
        
        </div>
       ))}
       <h2>Resumes</h2>
       {resumes.map((resume) => (
        <div key={resume.resumeId}>
        #{resume.resumeId}: {resume.preview}{" "}
        <button onClick={() => viewResume(resume.resumeId)}>View</button>
        {openResume?.resumeId === resume.resumeId && (
            <>
            <pre Style={{ whiteSpace: "pre-wrap"}}>{openResume.rawResume}</pre>
            <button onClick={() => setOpenResume(null)}>Close</button>
            </>
        )}
        </div>
       ))}
       </div>
    );
}