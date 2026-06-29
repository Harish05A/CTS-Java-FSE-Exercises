BEGIN
  FOR r IN (SELECT loan_id, customer_id FROM loans WHERE due_date BETWEEN SYSDATE AND SYSDATE + 30) LOOP
    DBMS_OUTPUT.PUT_LINE('Reminder: Customer ' || r.customer_id || ' has loan due soon (Loan ID: ' || r.loan_id || ')');
  END LOOP;
END;
/
