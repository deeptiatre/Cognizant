-- 12. Event with Maximum Sessions
-- List the event(s) with the highest number of sessions.

SELECT 
    e.event_id,
    e.title AS event_title,
    COUNT(s.session_id) AS session_count
FROM Events e
LEFT JOIN Sessions s ON e.event_id = s.event_id
GROUP BY e.event_id, e.title
HAVING COUNT(s.session_id) = (
    SELECT MAX(session_count)
    FROM (
        SELECT COUNT(session_id) AS session_count
        FROM Events e2
        LEFT JOIN Sessions s2 ON e2.event_id = s2.event_id
        GROUP BY e2.event_id
    ) AS session_counts
);
