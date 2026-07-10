# Write your MySQL query statement below
-- Part 1: Extract all available prices from store1
SELECT product_id, 'store1' AS store, store1 AS price
FROM Products
WHERE store1 IS NOT NULL

UNION

-- Part 2: Extract all available prices from store2
SELECT product_id, 'store2' AS store, store2 AS price
FROM Products
WHERE store2 IS NOT NULL

UNION

-- Part 3: Extract all available prices from store3
SELECT product_id, 'store3' AS store, store3 AS price
FROM Products
WHERE store3 IS NOT NULL;

