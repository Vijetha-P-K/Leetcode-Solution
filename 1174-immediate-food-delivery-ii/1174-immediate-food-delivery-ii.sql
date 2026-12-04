# Write your MySQL query statement below
WITH RankedOrders AS (
    SELECT
        order_date,
        customer_pref_delivery_date,
        ROW_NUMBER() OVER (
            PARTITION BY customer_id
            ORDER BY order_date ASC, delivery_id ASC
        ) AS rn
    FROM Delivery
)
SELECT
    ROUND(
        100.0 * SUM(CASE WHEN order_date = customer_pref_delivery_date THEN 1 ELSE 0 END) / COUNT(*),
        2
    ) AS immediate_percentage
FROM RankedOrders
WHERE rn = 1;