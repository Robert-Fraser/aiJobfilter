import { useState, useEffect } from "react";

export default function MatchForm({jobId, resumeId}){
    const[skills, setSkills] = useState([]);
    const[loading, isLoading] = useState(false);
    const[error, setError] = useState(null);

    console.log("MatchForm ids: ", jobId, resumeId);

    useEffect(() =>{
        if(jobId == null || resumeId == null) return; 

        const controller = new AbortController(); //allows us to recieve the request signal, and abort it when we are done
        isLoading(true);

        const params = new URLSearchParams({jobId, resumeId});

        fetch(`/api/matching/ListScore?${params}`, {signal: controller.signal})//links signal to specific request, if abort is called the request is canceled
        .then((res) => {
            if(!res.ok) throw new Error(`Status ${res.status}`);
            return res.json();
        })
        .then(setSkills)
        .catch((err) => {
            if(err.name !== "AbortError") setError(err.message);
        })
        .finally(() => isLoading(false));
        return () => controller.abort();

        
    }, [jobId, resumeId]);

    if(jobId==null||resumeId==null)
        return <p>Submit a job and resume first.</p>
    if (loading) return <p>Loading...</p>;
    if(error) return <p>Error: {error}</p>;
    return <pre>{JSON.stringify(skills,null,2)}</pre>;
    
}
/*
Software engineering firm. Required skills: Java, 
SQL, JavaScript, Python, React, MongoDB. 
*/