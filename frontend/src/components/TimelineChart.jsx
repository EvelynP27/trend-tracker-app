import {
    LineChart,
    Line,
    XAxis,
    YAxis,
    Tooltip,
    CartesianGrid,
    Legend,
    ResponsiveContainer
} from "recharts";

/*
 * Displays historical trend activity over time.
 *
 * Visualizes mention volume and sentiment changes
 * using a dual-axis line chart.
 */
function TimelineChart({ data }) {

    const formattedData =
        data.map(snapshot => ({
            ...snapshot,
            time: new Date(
                snapshot.timestamp
            ).toLocaleTimeString([], {
                hour: "2-digit",
                minute: "2-digit"
            })
        }));

    return (

        <ResponsiveContainer
            width="100%"
            height={350}
        >

            <LineChart
                data={formattedData}
            >

                <CartesianGrid />

                <XAxis
                    dataKey="time"
                />

                <YAxis
                    yAxisId="mentions"
                />

                <YAxis
                    yAxisId="sentiment"
                    orientation="right"
                    domain={[0, 1]}
                />

                <Tooltip />

                <Legend />

                <Line
                    yAxisId="mentions"
                    type="monotone"
                    dataKey="mentionCount"
                    name="Mentions"
                    stroke="#2563eb"
                    strokeWidth={2}
                />

                <Line
                    yAxisId="sentiment"
                    type="monotone"
                    dataKey="sentimentScore"
                    name="Sentiment"
                    stroke="#16a34a"
                    strokeWidth={2}
                />

            </LineChart>

        </ResponsiveContainer>

    );
}

export default TimelineChart;