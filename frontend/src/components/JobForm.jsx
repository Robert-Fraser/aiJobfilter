import { useState } from 'react'


export default function JobForm() {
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
  }catch(err){
    setError(err.message);
  }finally{
    setLoading(false);
  }
}
  return(
    <div>
    <form onSubmit={jobTextHandler}>
      <textarea value={jobText} onChange={(submission) => setJobText(submission.target.value)} rows={10} /> {/* put the job text in the text box and makes it so that upon clicking the submission button, the text in the text area is set tot eh jobb text in the backend. */}
      <button type = "submit" disabled={loading || !jobText.trim}>
        {loading ? "Processing..." : "Process Job"} {/* "?" acts as an if statement. ie if loading is true, the first option will represent the button text, if false, the second will represent */}
        
      </button>
      {error && <p>{error}</p>} {/*If the error occurs and the error has a message string, it will be displayed using a paragraph*/}
      {result && <p>{result}</p>}
      {/* {result && <ul>{result.skills.map((skill) => <li key={skill}>{skill}</li>)}</ul>}  */}
      {/*if the result is null, react does not render anything. once the result becomes an object, we are able to move the the other side of the &&
      the "map" method call is able to loop through the array of skills sent back to the server
      for every skill item in the array, we transform it into an html list item
      react requires unique key identifiers when creating items in a loop.*/}
    </form>
    </div>
  );
}
