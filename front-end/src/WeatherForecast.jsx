import { useState, useEffect } from "react";

function WeatherForecast() {
  const [forecasts, setForecasts] = useState([]);
  const [selectedArea, setSelectedArea] = useState("");
  const [result, setResult] = useState("");
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    fetch("http://localhost:8080/api/weather")
      .then((res) => {
        if (!res.ok) throw new Error("Failed to fetch weather data.");
        return res.json();
      })
      .then((json) => {
        const items = json.data.items[0].forecasts;
        setForecasts(items);
        setLoading(false);
      })
      .catch((err) => {
        setError(err.message);
        setLoading(false);
      });
  }, []);

  const handleChange = (e) => {
    const area = e.target.value;
    setSelectedArea(area);
    const match = forecasts.find((f) => f.area === area);
    setResult(match ? match.forecast : "");
  };

  if (loading) return <p>Loading weather data...</p>;
  if (error) return <p style={{ color: "red" }}>{error}</p>;

  return (
    <div>
      <h2>Weather Forecast</h2>

      <select value={selectedArea} onChange={handleChange}>
        <option value="">Select an area</option>
        {forecasts.map((f) => (
          <option key={f.area} value={f.area}>
            {f.area}
          </option>
        ))}
      </select>

      {result && (
        <p>
          <strong>{selectedArea}:</strong> {result}
        </p>
      )}
    </div>
  );
}

export default WeatherForecast;