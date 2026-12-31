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
    <div style={{flex: 1}}>
    
    <form onSubmit={resumeTextHandler}>
        

        <div className="pasteArea">
        <textarea 
        className="textBoxStyle"
        placeholder="Paste your resume here"
        value={resumeText} 
        onChange={(submission) => setResumeText(submission.target.value)} 
        rows={12} 
        style={{}}
        />
        </div>
        
        <div className="buttonArea">
        <button className="buttons" style={{width: "12vw", flex:1}} type = "submit" disabled={loading || !resumeText.trim}>
            {loading ? "Processing..." : "Process Resume"}

        </button>
        </div>
        
        
        {error && <p>{error}</p>}
        {result && <p>{result}</p>}

        </form>
        </div>  
    );  
}
    