UPDATE health_measurements
SET unit = CASE LOWER(unit)
    WHEN 'mmhg' THEN 'mmHg'
    WHEN '°c' THEN '°C'
    WHEN '°f' THEN '°F'
    WHEN 'mg/dl' THEN 'mg/dL'
    WHEN 'g/dl' THEN 'g/dL'
    WHEN 'mmol/l' THEN 'mmol/L'
END
WHERE LOWER(unit) IN ('mmhg', '°c', '°f', 'mg/dl', 'g/dl', 'mmol/l');
