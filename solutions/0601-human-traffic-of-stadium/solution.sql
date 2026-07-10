# Write your MySQL query statement below
SELECT DISTINCT s1.id, s1.visit_date, s1.people
FROM Stadium s1
INNER JOIN Stadium s2 ON s2.people >= 100
INNER JOIN Stadium s3 ON s3.people >= 100
WHERE s1.people >= 100
  AND (
      -- Case 1: s1 is the start of a 3-row consecutive chain
      (s2.id = s1.id + 1 AND s3.id = s1.id + 2)
      OR 
      -- Case 2: s1 is the middle of a 3-row consecutive chain
      (s2.id = s1.id - 1 AND s3.id = s1.id + 1)
      OR 
      -- Case 3: s1 is the end of a 3-row consecutive chain
      (s2.id = s1.id - 1 AND s3.id = s1.id - 2)
  )
ORDER BY s1.visit_date ASC;

