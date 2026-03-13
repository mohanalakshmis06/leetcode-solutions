WITH AllIDs AS (
    SELECT requester_id AS id FROM RequestAccepted
    UNION ALL
    SELECT accepter_id AS id FROM RequestAccepted
),
RankedCounts AS (
    SELECT
        id,
        COUNT(*) AS num,
        RANK() OVER (ORDER BY COUNT(*) DESC) AS rnk
    FROM
        AllIDs
    GROUP BY
        id
)
SELECT
    id,
    num
FROM
    RankedCounts
WHERE
    rnk = 1;

