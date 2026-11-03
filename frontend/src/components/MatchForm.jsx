import { useState, useEffect } from "react";

export default function MatchForm(){
    const[skills, setSkills] = useState([]);
    const[loading, isLoading] = useState(false);
    const[error, setError] = useState(null);

    useEffect(() =>{
        const controller = new AbortController(); //allows us to recieve the request signal, and abort it when we are done

        fetch("/api/matching/ListScore", {signal: controller.signal})//links signal to specific request, if abort is called the request is canceled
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

        
    }, []);
    if(loading) return <p>Loading...</p>;
    if(error) return <p>Error: {error}</p>

    return (
        <ul>
            {skills.map((item) => (
                <li key={skill.id}>{skill.name}</li>
            ))}
        </ul>
    );
}
/*
Software engineering firm. Required skills: Java, 
SQL, JavaScript, Python, React, MongoDB. 
*/