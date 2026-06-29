BEGIN
  FOR c IN (SELECT customer_id, loan_interest FROM customers) LOOP
    IF c.age > 60 THEN
      UPDATE customers SET loan_interest = loan_interest * 0.99 WHERE customer_id = c.customer_id;
    END IF;
  END LOOP;
END;
/
