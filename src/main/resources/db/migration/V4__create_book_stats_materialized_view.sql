CREATE MATERIALIZED VIEW book_stats_mv AS
SELECT 
    b.category AS category,
    COUNT(*) AS total_books,
    SUM(b.available_copies) AS total_available_copies,
    SUM(CASE WHEN b.state != 'GOOD' THEN 1 ELSE 0 END) AS books_not_good
FROM book b
WHERE b.deleted = false
GROUP BY b.category;