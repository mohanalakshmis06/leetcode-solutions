# Write your MySQL query statement below
WITH FirstPositive AS (
    -- Step 1: Find the very first positive test date for each patient
    SELECT 
        patient_id, 
        MIN(test_date) AS first_pos_date
    FROM covid_tests
    WHERE result = 'Positive'
    GROUP BY patient_id
),
FirstNegativeAfter AS (
    -- Step 2: Find the earliest negative test occurring after that first positive
    SELECT 
        fp.patient_id, 
        MIN(ct.test_date) AS first_neg_date
    FROM FirstPositive fp
    JOIN covid_tests ct ON fp.patient_id = ct.patient_id
    WHERE ct.result = 'Negative' AND ct.test_date > fp.first_pos_date
    GROUP BY fp.patient_id
)
-- Step 3: Join with the Patients table to get names and calculate recovery time
SELECT 
    p.patient_id, 
    p.patient_name, 
    p.age,
    DATEDIFF(fn.first_neg_date, fp.first_pos_date) AS recovery_time
FROM Patients p
JOIN FirstPositive fp ON p.patient_id = fp.patient_id
JOIN FirstNegativeAfter fn ON p.patient_id = fn.patient_id
ORDER BY recovery_time ASC, p.patient_name ASC;

