CREATE OR REPLACE VIEW book_summary_view AS
SELECT
    b.id AS book_id,
    b.name AS book_name,
    b.category AS category,
    b.state AS state,
    b.available_copies AS available_copies,
    CONCAT(a.name, ' ', a.surname) AS author_full_name,
    c.name AS author_country
FROM book b
JOIN author a ON b.author_id = a.id
JOIN country c ON a.country_id = c.id
WHERE b.deleted = false;