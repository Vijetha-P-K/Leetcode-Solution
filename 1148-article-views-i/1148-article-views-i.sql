SELECT DISTINCT viewer_id AS id
FROM Views
WHERE viewer_Id = author_id
ORDER BY id ASC;