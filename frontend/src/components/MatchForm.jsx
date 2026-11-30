import { useState, useEffect } from "react";

export default function MatchForm({jobId, resumeId}){
    const[outcome, setOutcome] = useState(null);
    const[loading, isLoading] = useState(false);
    const[error, setError] = useState(null);

    

    useEffect(() =>{
        if(jobId == null || resumeId == null) return; 

        const controller = new AbortController(); //allows us to recieve the request signal, and abort it when we are done
        isLoading(true);
        setError(null);

        const params = new URLSearchParams({jobId, resumeId});

        fetch(`/api/matching/ListScore?${params}`, {signal: controller.signal})//links signal to specific request, if abort is called the request is canceled
        .then(async (res) => {
            if(!res.ok) {
                const body = await res.json().catch(() => null);
                throw new Error(body?.message ?? `Status ${res.status}`);
            }
            return res.json();
        })
        .then(setOutcome)
        .catch((err) => {
            if(err.name !== "AbortError") setError(err.message);
        })
        .finally(() => isLoading(false));
        return () => controller.abort();

        
    }, [jobId, resumeId]);

    if(jobId==null||resumeId==null)
        return <p>Select a Job and Resume to see the Match</p>
    if (loading) return <p>Loading...</p>;
    if(error) return <p>Error: {error}</p>;
    if(!outcome) return null;

    const score = Number(outcome.matchScore);
    const scoreIsNumber = Number.isFinite(score);
    const matched = outcome.matchList ?? []; //returns list unless its null or undefined, in which case it returns an empty array.
    const missing = outcome.missingList;
    const barColor = score >= 70 ? "#4caf50" : score >= 40 ? "#ffb300" : "#e53935";
    
    return (
        <div style={{ maxWidth: 500, margin: "0 auto", textAlign: "left"}}>
            {scoreIsNumber ? (
                <>
                <h2>Match score: {Math.round(score)}%</h2>
                <div style={{background: "#333", borderRadius: 8, height: 12}}>
                <div
                    style={{
                        width: `${Math.min(score, 100)}%`,
                        background: barColor,
                        height: "100%",
                        borderRadius: 8,
                    }}
                    />
                </div>
                </>
             ) : (
        <p>Score unavailable (the backend returned text instead of a number).</p>
    )}
    <h3>Matched skills ({matched.length})</h3>
    <SkillChips skills={matched} color="#2e7d32" />

    {missing && ( //will show a && b or if both arent present since theres no missing skills, no list will be shown
        <>
        <h3>Missing skills ({missing.length})</h3>
        <SkillChips skills={missing} color="#c62828" />
        </>
    )}
            

        </div>
    );
}
function SkillChips({skills, color}){
    if(skills.length === 0) return <p>None</p>;
    return (
        <div style={{ idsplay: "flex", flexWrap: "wrap", gap: 6}}>
            {skills.map((skill) => (
                <span
                    key={skill}
                    style={{ background: color, color: "white", padding: "4px 10px", borderRadius: 12}}
                    >
                        {skill}
                    </span>
            ))}
        </div>
    );
}

/*
Software engineering firm. Required skills: Java, 
SQL, JavaScript, Python, React, MongoDB. 
*/