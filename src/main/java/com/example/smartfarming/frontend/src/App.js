import React, { useEffect, useState } from "react";
import axios from "axios";

function App() {
  const [crops, setCrops] = useState([]);
  const [market, setMarket] = useState([]);
  const [weather, setWeather] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8080/api/crops")
      .then(res => setCrops(res.data))
      .catch(err => console.log(err));

    axios.get("http://localhost:8080/api/market")
      .then(res => setMarket(res.data))
      .catch(err => console.log(err));

    axios.get("http://localhost:8080/api/weather")
      .then(res => setWeather(res.data))
      .catch(err => console.log(err));
  }, []);

  return (
    <div style={{ padding: "20px", fontFamily: "Arial" }}>
      <h1>Smart Farming Dashboard</h1>

      <h2>Crops</h2>
      <ul>
        {crops.map(crop => (
          <li key={crop.id}>{crop.name} ({crop.season}) - {crop.soilType}</li>
        ))}
      </ul>

      <h2>Market Prices</h2>
      <ul>
        {market.map(m => (
          <li key={m.id}>{m.cropName}: ₹{m.price}</li>
        ))}
      </ul>

      <h2>Weather</h2>
      <ul>
        {weather.map(w => (
          <li key={w.id}>{w.city}: {w.condition}, {w.temperature}°C</li>
        ))}
      </ul>
    </div>
  );
}

export default App;
