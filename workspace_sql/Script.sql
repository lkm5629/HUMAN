SELECT * FROM emp;

SELECT empno, ename, deptno FROM emp;

SELECT 
	sal,
	ename,
	123,
	'문자eng123'
FROM emp;

SELECT deptno FROM emp;
SELECT DISTINCT deptno FROM emp;
SELECT DISTINCT job FROM emp;

SELECT ename, sal, sal*12+comm, comm FROM emp;
SELECT ename, sal, sal*12+comm AS "ann sal", comm FROM emp;

SELECT ename AS 이름 FROM emp;

SELECT ename AS name FROM emp;

SELECT * FROM emp order BY sal;
SELECT * FROM emp ORDER BY sal desc;
SELECT * FROM emp ORDER BY empno DESC;

SELECT * FROM emp
ORDER BY deptno asc, sal desc, empno;

SELECT DISTINCT job FROM emp;

SELECT empno AS "EMPLOYEE_NO" ,ENAME AS "EMPLOYEE_NAME" FROM EMP
ORDER BY DEPTNO DESC, ENAME;

SELECT * FROM EMP
WHERE DEPTNO = 30;

SELECT * FROM emp
WHERE DEPTNO = 30
	AND JOB = 'SALESMAN';

SELECT * FROM EMP
WHERE EMPNO = 7499
	AND DEPTNO = 30;

SELECT * FROM EMP
WHERE MGR = 7839
	AND DEPTNO = 20;

-- 한줄주석
/* 
 * 범위 주석
 */

SELECT * FROM EMP
WHERE DEPTNO = 30
	OR JOB = 'CLERK';

SELECT * FROM EMP
WHERE 
	(DEPTNO = 30
	OR
	DEPTNO = 20);

SELECT * FROM EMP
WHERE SAL >= 3000;

SELECT * FROM EMP
WHERE SAL >= 2500 AND JOB = 'ANALYST';

SELECT * FROM EMP
WHERE SAL != 3000;

SELECT * FROM EMP
WHERE sal <> 3000;
	

SELECT * FROM EMP
WHERE NOT sal <= 3000; --3000보다 작은 것이 아니다(NOT)


/*퀴즈1
 * 급여가 1500 이상이고 3000 미만인 사원을 출력(이고 ~ 3000미만)
 */
SELECT * FROM emp
WHERE sal >= 1500
and sal < 3000;
/*퀴즈2
 * job이 CLERK 이거나 급여가 2000 초과 이면서 부서번호 10번인 사원 출력(대소문자 구별)
 */
SELECT * FROM EMP
WHERE 
	(job = 'CLERK'
	OR sal > 2000)
	AND deptno = 10;
/*퀴즈3
 * deptno가 10 또는 20인 모든 사원 -> IN으로 변형 -> NOT IN으로 변경
 */
SELECT * FROM emp
WHERE DEPTNO NOT IN(10, 20);
/* 퀴즈4
 * 부서번호가 20또는 30인 사원 중에서 급여가  2000~3000 사이(포함)인 사람의 연봉이 작은 순으로 출력.
 * 단, 연봉이 같은 경우 이름이 빠른 순으로 정렬하여 출력
 */
SELECT * FROM emp
WHERE 
	(deptno = 20 OR DEPTNO = 30)
	AND (sal >= 2000 AND sal <= 3000)
ORDER BY sal, ename;

/*
 * ~에서 ~ 사이 
 * EX)2000~3000 사이(포함)인
 */
SELECT * FROM EMP
WHERE (SAL BETWEEN 2000 AND 3000); --BETWEEN AND는 한 세트이므로 가로로 묶어 있다고 생각!

/*
 * 2000이상이고 3000이하의 반대는
 *  * 2000 >= SAL AND SAL <= 3000
 * 2000 미만이거나 3000초과
 * NOT ( * 2000 >= SAL AND SAL <= 3000)
 * 2000 < SAL OR SAL > 3000 (NOT 없애고 작성 한 버전 AND까지 반대로)
 */
SELECT * FROM EMP
WHERE (SAL NOT BETWEEN 2000 AND 3000);

SELECT * FROM EMP
WHERE (SAL NOT BETWEEN 2000 AND 3000)
AND DEPTNO = 30; --AND 포함 작성

SELECT * FROM EMP
WHERE ENAME LIKE 'S%'; --S로 시작하는 이름

SELECT * FROM EMP
WHERE ENAME LIKE '_L%'; --사원이름의 두번째 글자가 L인 데이터

SELECT * FROM EMP
WHERE ENAME LIKE '%N'; --N으로 끝나는 이름

SELECT * FROM EMP
WHERE ENAME LIKE '_____'; --이름이 다섯 글자인 사람(언더바)

SELECT * FROM EMP
WHERE ENAME LIKE '%AM%'; --이름에 AM이 포함 된 사람

SELECT * FROM EMP
WHERE ENAME NOT LIKE '%AM%'; --이름에 AM이 포함 안 된 사람

SELECT * FROM EMP
WHERE ENAME NOT LIKE '%A%';

SELECT * FROM EMP
WHERE ENAME LIKE '%A%S%'; --AS 순서를 유지 하면서 AS를 포함 하는 사람

SELECT * FROM EMP
WHERE COMM = NULL; --NULL만 뽑을 순 없음 비어 있기 때문에

SELECT COMM FROM EMP; --COMM을 EMP에서 보여주기

SELECT * FROM EMP
WHERE COMM IS NULL; --NULL인 셀만 보이는 데이터

SELECT * FROM EMP
WHERE COMM IS NOT NULL;

/*
 * UNION, 10인 경우와 20인 경우 집합으로 다루어 출력
 */
SELECT * FROM EMP
WHERE DEPTNO = 10 --3명 
UNION
SELECT * FROM EMP
WHERE DEPTNO = 20; --5명

/*
 * UNION 사용하여 자료형이 같을 때 출력(숫자나 문자 일치)
 */
SELECT EMPNO, ENAME, SAL, DEPTNO FROM EMP
WHERE DEPTNO = 10
UNION
SELECT SAL, JOB, DEPTNO, SAL FROM EMP
WHERE DEPTNO = 20;

/*
 * UNION ALL, 중복 결과값까지 출력
 */
SELECT EMPNO, ENAME, SAL, DEPTNO FROM EMP
WHERE DEPTNO = 10
UNION ALL
SELECT EMPNO, ENAME, SAL, DEPTNO FROM EMP
WHERE DEPTNO = 20;

/*
 * 문제1, 사원 이름이 S로 끝나는 사원 데이터를 출력 P130
 */
SELECT * FROM EMP
WHERE ENAME LIKE '%S'; --S로 끝난다

/*
 * 문제2, 30번 부서에 근무하는 사원 중에 직책이 
 * SELESMAN인 사원의 사원 번호, .... 부서번호를 출력
 */
SELECT EMPNO, ENAME, JOB, SAL, DEPTNO FROM EMP
WHERE DEPTNO = 30 AND JOB = 'SALESMAN';

/*
 * 문제3, 20, 30번 부서에 근무하는 사원 중 급여가 2000초과인 사원을
 * 다음 두방식의 SELECT문을 사용하여 사원번호, .... 부서번호 출력
 */
SELECT EMPNO, ENAME, JOB, SAL, DEPTNO FROM EMP
WHERE (DEPTNO = 20 OR DEPTNO = 30) AND SAL > 2000; --집합 연산자 X, IN(20, 30)도 가능

SELECT EMPNO, ENAME, JOB, SAL, DEPTNO FROM EMP
WHERE DEPTNO = 20 AND SAL > 2000
UNION ALL --중복도 같이 출력
SELECT EMPNO, ENAME, JOB, SAL, DEPTNO FROM EMP
WHERE DEPTNO = 30 AND SAL > 2000;


/*
 * 문제4, NOT BETWEEN A AND B 연산자를 쓰지 않고 
 * 급여 열이 2000 이상 3000 이하 범위 이외의 값을 가진 데이터만 출력하도록 구문 작성
 */
SELECT * FROM EMP
WHERE NOT (SAL >= 2000 AND SAL <= 3000); --NOT 안 쓰는 방법 = 비교 연산자와 AND -> OR

/*
 * 문제5, 사원 이름에 E가 포함된 30번 부서의 사원 중
 * 급여가 1000~2000 사이가 아닌 사원 이름, 사원 번호, 급여, 부서번호를 출력하는 SQL 구문 작성
 */
SELECT ENAME, EMPNO, SAL, DEPTNO FROM EMP
WHERE ENAME LIKE '%E%' AND DEPTNO = 30
AND SAL NOT BETWEEN 1000 AND 2000;

/*
 * 문제6, 추가 수당이 없고 상급자가 있고 직잭이
 * MANAGER, CLERK인 사원 중에서 사원 이름의 두번째 글자가 L이 아닌
 */
SELECT * FROM EMP
WHERE COMM IS NULL AND MGR IS NOT NULL
AND (JOB = 'MANAGER' OR JOB = 'CLERK') AND ENAME NOT LIKE '_L%'; --두번째 글자 뒤엔 뭐가 올지 모르므로 %
-- OR 대신 JOB IN('MANAGER', 'JOB') 가능










