import { useState, useEffect } from 'react'
import type { Tour } from './types/Tour'
import { getTours } from './api/tourApi'
import './App.css'
import Sidebar from "./components/Sidebar";
import Header from "./components/Header";
import StatCard from "./components/StatCard";

function App() {

  const [tours, setTours] = useState<Tour[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState<string | null>(null)
  const totalDistance = tours.reduce(
    (sum, tour) => sum + tour.distance, 0
  );
  const totalElevation = tours.reduce(
    (sum, tour) => sum + tour.elevationGain, 0
  );
  const totalDuration = tours.reduce(
    (sum, tour) => sum + (tour.duration ?? 0), 0
  );
  const totalTours = tours.length;

  useEffect(() => {

    const controller = new AbortController()

    async function loadTours() {
      try {
        const data = await getTours(controller.signal)
        setTours(data)
      }
      catch (err) {
        if (!controller.signal.aborted) {
          setError(
            err instanceof Error
              ? err.message
              : 'Something went wrong'
          )
        }
      } finally {
        if (!controller.signal.aborted) {
          setLoading(false)
        }
      }
    }

    loadTours()

    return () => controller.abort()

  }, [])

  return (
    <div className="dashboard-layout">
      <Sidebar />
     <main>
        <Header title="Dashboard" subtitle="Dein nächstes Abenteuer wartet." />
        <div className="stats-grid">
          <StatCard title="Gesamtdistanz" value={totalDistance} unit="km" />
          <StatCard title="Gesamte Touren" value={totalTours} unit="Touren" />
          <StatCard title="Höhenmeter" value={totalElevation} unit="m" />
          <StatCard title="Fahrzeit" value={totalDuration} unit="min" />
        </div>
        <section>
        
          <h2>My Gravel Tours</h2>

            {loading && <p>Loading tours...</p>}

            {error && <p className="error">{error}</p>}

            {!loading && !error && tours.length === 0 && (
              <p>No tours available.</p>
            )}

          <div className="tour-grid">
            {tours.map(tour => (
              <article className="tour-card" key={tour.id}>

                <h3>{tour.name}</h3>
                <p>{tour.description}</p>

                <div className="tour-stats">
                  <div>
                    <span>Distance</span>
                    <strong>
                      {tour.distance.toFixed(2)} km
                    </strong>
                  </div>

                  <div>
                    <span>Elevation</span>
                    <strong>{tour.elevationGain} m</strong>
                  </div>

                  <div>
                    <span>Duration</span>
                    <strong>
                      {tour.duration === null
                        ? 'Unknown'
                        : `${tour.duration} min`}
                    </strong>
                  </div>
                </div>

              </article>
            ))}
          </div>
        </section>
      </main>
    </div>
  )
}

export default App