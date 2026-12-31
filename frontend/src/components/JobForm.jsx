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
    <div style={{flex: 1}}>

    <form onSubmit={jobTextHandler}>

      

      <div className="pasteArea">
      <textarea
      className="textBoxStyle" 
      placeholder="Paste job description here" 
      value={jobText} 
      onChange={(submission) => setJobText(submission.target.value)} 
      /> 
      </div>
      

      <div className="buttonArea">
      
      <button className="buttons" style={{width: "12vw", flex:1}} type = "submit" disabled={loading || !jobText.trim}>
        {loading ? "Processing..." : "Process Job   "} 
        
      </button>

      </div>

      

      {error && <p>{error}</p>} 
      {result && <p>{result}</p>}
      
    </form>
    </div>
  );
}
