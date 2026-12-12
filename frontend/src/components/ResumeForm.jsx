import { useState } from "react";

export default function ResumeForm({onResumeProcessed}){
    const [resumeText, setResumeText] = useState("");
    const [result, setResult] = useState(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    async function resumeTextHandler(submission){
    submission.preventDefault();
    setLoading(true);
    setError(null);
    try{
    const resumeResult = await fetch("/api/resume/process",{
    method: "POST",
    headers: {"Content-Type": "application/json"},
    body: JSON.stringify({resumeText: resumeText})

    });
    if(!resumeResult.ok)throw new Error(`Server Returned ${resumeResult.status}`);
        setResult(await resumeResult.text());
        onResumeProcessed();
    }catch(err){
        setError(err.message);
    }finally{
        (setLoading(false));
    
    }

    }
    return(
    <div>
    <form onSubmit={resumeTextHandler}>
        <textarea value={resumeText} onChange={(submission) => setResumeText(submission.target.value)} rows={10} />
        <button style={{width: "5vw"}} type = "submit" disabled={loading || !resumeText.trim}>
            {loading ? "Processing..." : "Process Resume"}

        </button>
        {error && <p>{error}</p>}
        {result && <p>{result}</p>}

        </form>
        </div>  
    );  
}
    