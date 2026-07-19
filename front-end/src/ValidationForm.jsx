import { useState } from "react";

function ValidationForm() {
  const [value, setValue] = useState("");
  const [error, setError] = useState("");
  const [success, setSuccess] = useState("");

  const handleSubmit = async () => {
    setError("");
    setSuccess("");
    try {
      const res = await fetch("http://localhost:8080/api/validate", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ value }),
      });

      const text = await res.text();

      if (!res.ok) {
        setError(text);
      } else {
        setSuccess(text);
      }
    } catch (err) {
      setError("Could not reach server.");
    }
  };

  return (
    <div>
      <input
        placeholder="Input UEN"
        value={value}
        onChange={(e) => setValue(e.target.value)}
      />
      <button onClick={handleSubmit}>Submit</button>

      {error && (
        <p style={{ color: "red", whiteSpace: "pre-line" }}>{error}</p>
      )}
      {success && (
        <p style={{ color: "green", whiteSpace: "pre-line" }}>{success}</p>
      )}
    </div>
  );
}

export default ValidationForm;