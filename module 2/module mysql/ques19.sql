-- 19. Completed Events with Feedback Summary
-- For completed events, show total registrations and average feedback rating.

SELECT 
    e.event_id,
    e.title AS event_title,
    COALESCE(reg.total_registrations, 0) AS total_registrations,
    ROUND(feed.average_rating, 2) AS average_rating
FROM Events e
LEFT JOIN (
    SELECT event_id, COUNT(registration_id) AS total_registrations
    FROM Registrations
    GROUP BY event_id
) reg ON e.event_id = reg.event_id
LEFT JOIN (
    SELECT event_id, AVG(rating) AS average_rating
    FROM Feedback
    GROUP BY event_id
) feed ON e.event_id = feed.event_id
WHERE e.status = 'completed';
