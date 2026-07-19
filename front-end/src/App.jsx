import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import heroImg from './assets/hero.png'
import './App.css'
import ValidationForm from "./ValidationForm";
import WeatherForecast from "./WeatherForecast.jsx";

function App() {
  const [count, setCount] = useState(0)

  return (
    <>
      <section id="center">
        <div className="hero">
          <img src={heroImg} className="base" width="170" height="179" alt="" />
          <img src={reactLogo} className="framework" alt="React logo" />
          <img src={viteLogo} className="vite" alt="Vite logo" />
        </div>
        <div>
          <h1>ST Engineering Assignment</h1>
          <p>
            Validation assignment on the left and API assignment on the right.
          </p>
        </div>
      </section>

      <section id="assignments">
        <div id="docs">
          <ValidationForm />
        </div>
          <WeatherForecast />
      </section>

      <section id="spacer"></section>
    </>
  )
}

export default App
