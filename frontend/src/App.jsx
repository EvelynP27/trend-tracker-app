import { useState, useEffect } from "react";
import { getTrends, getSignal, getTimeline } from "./api/trends";
import TrendList from "./components/TrendList";
import TimelineChart from "./components/TimelineChart";
import "./App.css";

/*
 * Main dashboard component.
 *
 * Coordinates trend retrieval, trend selection,
 * signal display, and timeline visualization.
 */
function App() {

    const [trends, setTrends] = useState([]);

    const [selected, setSelected] = useState(null);

    const [timeline, setTimeline] = useState([]);

    const [signal, setSignal] = useState(null);

    useEffect(() => {

        const loadTrends = () => {
            getTrends()
                .then(response =>
                    setTrends(response.data)
                );
        };

        loadTrends();

        const interval =
            setInterval(
                loadTrends,
                30000
            );

        return () =>
            clearInterval(interval);

    }, []);

    useEffect(() => {

        if (!selected) {
            return;
        }

        const loadTimeline = async () => {

            const timelineResponse =
                await getTimeline(selected);

            const signalResponse =
                await getSignal(selected);

            setTimeline(
                timelineResponse.data
            );

            setSignal(
                signalResponse.data
            );
        };

        loadTimeline();

        const interval =
            setInterval(
                loadTimeline,
                30000
            );

        return () =>
            clearInterval(interval);

    }, [selected]);

    function selectTrend(keyword) {
        setSelected(keyword);
    }

    return (

        <div className="dashboard">

            <div className="sidebar">

                <h2>
                    Trending Topics
                </h2>

                <TrendList
                    trends={trends}
                    onSelect={selectTrend}
                />

            </div>

            <div className="content">

                {
                    selected && (

                        <>

                            <h1>
                                {selected}
                            </h1>

                            {
                                signal && (

                                    <div>

                                        <h3>
                                            Signal:
                                            {" "}
                                            {signal.recommendation}
                                        </h3>

                                        <p>
                                            Confidence:
                                            {" "}
                                            {signal.confidence}
                                        </p>

                                        <ul>
                                            {
                                                signal.reasons.map(
                                                    reason => (
                                                        <li key={reason}>
                                                            {reason}
                                                        </li>
                                                    )
                                                )
                                            }
                                        </ul>

                                    </div>

                                )
                            }

                            <div className="chart-container">

                                <h2>
                                    Trend Timeline
                                </h2>

                                <TimelineChart
                                    data={timeline}
                                />

                            </div>

                        </>

                    )
                }

            </div>

        </div>

    );
}

export default App;