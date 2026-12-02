-- stored procedure used by CallDemo
USE cosmos;
DELIMITER //
CREATE PROCEDURE getTopper(IN prog VARCHAR(20),
                           OUT topper VARCHAR(50))
BEGIN
    SELECT name INTO topper FROM student
    WHERE program = prog ORDER BY marks DESC LIMIT 1;
END //
DELIMITER ;
