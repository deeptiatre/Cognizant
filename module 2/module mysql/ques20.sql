-- 20. User Engagement Index
-- For each user, calculate how many events they registered for and how many feedbacks they submitted.

SELECT 
    u.user_id,
    u.full_name AS user_name,
    COALESCE(r.events_registered, 0) AS events_registered,
    COALESCE(f.feedbacks_submitted, 0) AS feedbacks_submitted
FROM Users u
LEFT JOIN (
    SELECT user_id, COUNT(registration_id) AS events_registered
    FROM Registrations
    GROUP BY user_id
) r ON u.user_id = r.user_id
LEFT JOIN (
    SELECT user_id, COUNT(feedback_id) AS feedbacks_submitted
    FROM Feedback
    GROUP BY user_id
) f ON u.user_id = f.user_id;
