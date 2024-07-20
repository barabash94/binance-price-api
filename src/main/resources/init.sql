CREATE OR REPLACE FUNCTION format_symbol()
RETURNS TRIGGER AS $$
BEGIN

    IF length(NEW.symbol) = 7 THEN

        NEW.symbol := substring(NEW.symbol FROM 1 FOR 3) || '-' || substring(NEW.symbol FROM 4);
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER before_insert_or_update_price
BEFORE INSERT OR UPDATE ON price
FOR EACH ROW
EXECUTE FUNCTION format_symbol();