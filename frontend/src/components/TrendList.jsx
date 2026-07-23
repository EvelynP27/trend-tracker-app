/*
 * Displays ranked trending topics.
 *
 * Allows users to select a topic and view
 * additional trend analytics.
 */
function TrendList({
                       trends,
                       onSelect
                   }) {

    return (

        <div>

            {
                trends.map(trend => (

                    <button
                        key={trend.id}
                        onClick={() =>
                            onSelect(
                                trend.keyword
                            )
                        }
                    >

                        {trend.keyword}

                    </button>

                ))
            }

        </div>

    );
}

export default TrendList;