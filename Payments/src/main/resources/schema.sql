CREATE UNIQUE INDEX payment_status_ids
ON payment (customer_id, status)