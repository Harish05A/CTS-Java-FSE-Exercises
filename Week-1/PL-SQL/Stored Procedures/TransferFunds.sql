CREATE OR REPLACE PROCEDURE TransferFunds(p_source_id IN NUMBER, p_dest_id IN NUMBER, p_amount IN NUMBER) IS
   v_balance NUMBER;
BEGIN
   SELECT balance INTO v_balance FROM accounts WHERE account_id = p_source_id;
   IF v_balance >= p_amount THEN
      UPDATE accounts SET balance = balance - p_amount WHERE account_id = p_source_id;
      UPDATE accounts SET balance = balance + p_amount WHERE account_id = p_dest_id;
   END IF;
END;
/
