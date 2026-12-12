import { useState } from 'react'


export default function JobForm({onJobProcessed}) {
  const [jobText, setJobText] = useState("");
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  async function jobTextHandler(submission){
    submission.preventDefault();
    setLoading(true);
    setError(null);

try{
    const jobResult = await fetch("/api/job/process", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ jobText: jobText }),
    });
    if(!jobResult.ok) throw new Error(`Server returned ${jobResult.status}`);
    setResult(await jobResult.text());
    onJobProcessed();
  }catch(err){
    setError(err.message);
  }finally{
    setLoading(false);
  }
}
  return(
    <div>
    <form onSubmit={jobTextHandler}>
      <textarea value={jobText} onChange={(submission) => setJobText(submission.target.value)} rows={10} /> 
      <button style={{width: "5vw"}} type = "submit" disabled={loading || !jobText.trim}>
        {loading ? "Processing..." : "Process Job   "} 
        
      </button>
      {error && <p>{error}</p>} 
      {result && <p>{result}</p>}
      
    </form>
    </div>
  );
}
