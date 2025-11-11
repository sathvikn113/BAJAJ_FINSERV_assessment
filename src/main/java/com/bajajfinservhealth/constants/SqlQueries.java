package com.bajajfinservhealth.constants;

public class SqlQueries {

    /**
     * Question 1 (Odd Registration Number):
     * Find the highest salary that was credited to an employee,
     * but only for transactions that were NOT made on the 1st day of any month.
     * 
     * Returns: SALARY, NAME (first + last), AGE, DEPARTMENT_NAME
     */
    public static final String QUESTION_1_HIGHEST_SALARY_NOT_FIRST_DAY = 
        "SELECT p.AMOUNT as SALARY, " +
        "CONCAT(e.FIRST_NAME, ' ', e.LAST_NAME) as NAME, " +
        "TIMESTAMPDIFF(YEAR, e.DOB, CURDATE()) as AGE, " +
        "d.DEPARTMENT_NAME " +
        "FROM PAYMENTS p " +
        "JOIN EMPLOYEE e ON p.EMP_ID = e.EMP_ID " +
        "JOIN DEPARTMENT d ON e.DEPARTMENT = d.DEPARTMENT_ID " +
        "WHERE DAY(p.PAYMENT_TIME) != 1 " +
        "ORDER BY p.AMOUNT DESC " +
        "LIMIT 1";
    
    private SqlQueries() {
        // Utility class - prevent instantiation
    }
}