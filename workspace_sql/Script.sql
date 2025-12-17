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
 * UNION, 10인 경우와 20인 경우 집합으로 다루어 출력 12/15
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

/*
 * UPPER, LOWER, INITCAP함수 사용하여 대소문자로 변경
 */
SELECT ENAME, UPPER(ENAME), LOWER(ENAME), INITCAP(ENAME) FROM EMP;

SELECT 1 FROM DUAL; --임시 테이블(권한이 있어야 사용 할 수 있음)
SELECT UPPER('aBc') FROM DUAL; --대소문자 변경 직관적으로 보여짐, 숫자 X
SELECT LOWER('aBc') FROM DUAL; --대소문자 변경 직관적으로 보여짐, 숫자 X
SELECT UPPER(LOWER('aBc')) FROM DUAL; --이중 O
/*
 * 이름에 AM이 들어가는 사람, UPPER과 LOWER이 자주 쓰이는 이유?
 */
SELECT * FROM EMP
WHERE ENAME LIKE UPPER('%aM%'); --대소문자 구분 없이 검색 가능
SELECT * FROM EMP
WHERE LOWER(ENAME) LIKE LOWER('%aM%'); --대소문자 구분 없이 검색 가능

/*
 * LENGTH, 사원 이름의 길이가 5 이상인 행 출력하기
 */
SELECT ENAME, LENGTH(ENAME) FROM EMP
WHERE
	LENGTH(ENAME) >= 5;

/*
 * LENGTH와 LENGTHB(문자열 데이터 길이가 아닌 바이트 수) 비교하기
 */
SELECT  LENGTH('한글'), LENGTHB('한글') FROM DUAL;

SELECT LENGTH('a'), LENGTH('한'), LENGTHB('a'), LENGTHB('한') FROM DUAL; --LENGTHB: ㅎ,ㅏ,ㄴ이므로 3비트, 12/16

/*
 * SUBSTR, 문자열 추출
 */
SELECT JOB, SUBSTR(JOB, 1, 2), SUBSTR(JOB, 3, 2), SUBSTR(JOB, 5) FROM EMP;
/*
 * SUBSTR, 사원 이름을 두 번째부터 3글자만 출력
 */
SELECT ENAME, SUBSTR(ENAME, 2, 3) FROM EMP; --이름을 같이 보여주면서 추출 결과가 나옴
SELECT SUBSTR(ENAME, 2, 3) FROM EMP;
SELECT ENAME, SUBSTR(ENAME, -3, 2) FROM EMP; --음수인 경우, 뒤에서부터 3글자!

SELECT * FROM EMP
WHERE LANGHT(ENAME);
/*
 * REPLACE, 대상의 글자를 바꿔줌(동일한 글자 "모두"(앞부분만X))
 */
SELECT 
	'A-B-C',
	REPLACE('A-B-C', '-',' '),
	REPLACE('A-B-C', '-'),
	REPLACE('A-B-C', '-','')
FROM EMP;
/*
 * REPLACE, 사원 이름의 A를 abc로 교체
 */
SELECT 
	ENAME,--이 표시는 단순 원본 같이 출력
	REPLACE(ENAME, 'A', 'abc')
FROM EMP;
--모자르면 채우고 넘치면 자름 즉, 두번째 값의 길이로 만들어줌
SELECT 
	LPAD(ENAME, 10, '#'),
	LPAD(ENAME, 5, '#') 
FROM EMP;

/*
 * 문제1, ENAME에서 앞 두글자만 출력
 */
SELECT 
	SUBSTR(ENAME, 1, 2),--경우의 수 1이건 문자
	LPAD(ENAME, 2, ' '),--경우의 수 2
	REPLACE(ENAME, SUBSTR(ENAME, 3), '') --경우의 수3 원본에서 3번째부터 끝까지 문자를 없애자
FROM EMP;

/*
 * 문제2★, ename의 앞 두글자만 원본을 출력하고 나머지는 4개의 *로 표시
 */
--전체 6글자로 해야 뒷 글자를 4 *로 맞춘다는 생각
SELECT 
	RPAD(SUBSTR(ENAME, 1, 2), 6, '*') --문자이므로 ENAME자리에 씀, 6은 문자의 길이!★
FROM EMP;

--문제3
--    ename의 앞 두글자만 원본을 출력하고
--    나머지는 *로 출력
--     단, 전체 길이는 원래 이름의 길이만큼
--    WARD >> WA**, SMITH >> SM***
SELECT
	SUBSTR(ENAME, 1, 2),
	RPAD(SUBSTR(ENAME, 1, 2), LENGTH(ENAME), '*')
FROM EMP;
/*
 * ||, 문자열을 합치는 방법
 */
SELECT 'ab' || 'cd' FROM DUAL;

--문제4, 앞 두글자만 * 처리(뒤에 3번째 글자부터 끝까지 * 대상)★
SELECT
	LPAD(SUBSTR(ENAME, 3), LENGTH(ENAME), '*')
FROM EMP;
--TRIM
SELECT  '[' || '_ _ORACLE_ _' || ']'
FROM DUAL;
--ROUND함수(반올림)
SELECT 
	ROUND(14.46),
	ROUND(14.46, 0),
	ROUND(14.46, 1), --예상 결과값: 14.5
	ROUND(14.46, -1)
FROM EMP;
--TRUNC(지정된 숫자의 특정 위치에서 버림 한 값을 반환)
SELECT 
	TRUNC(14.46),
	TRUNC(14.46, 0),
	TRUNC(14.46, 1),
	TRUNC(14.46, -1)
FROM EMP;
--올림처리, 내림처리
SELECT 
	CEIL(3.14),
	FLOOR(3.14),
	CEIL(-3.14), --올림이므로 -4가 아닌 -3.14 -> -3
	FLOOR(-3.14), -- 내림이므로 
	TRUNC(-3.14) --버림이므로 잘라내서 -3표기
FROM EMP;
--MOD함수(나머지)
SELECT 
	MOD(15, 6)
FROM DUAL;
SELECT 
	MOD(15, 0) --MOD의 경우 0으로 나눠도 값이 나옴
FROM DUAL;

SELECT  15/6 FROM DUAL; --몫, 15/0의 경우 에러남

SELECT 
	MOD(6, 3), 
	MOD(7, 3), 
	MOD(8, 3), 
	MOD(9, 3)
FROM DUAL;

--날짜
SELECT  SYSDATE FROM DUAL; --시스템의 지금 시간(시간이 안 맞는 이유는 강사님 서버가 영국 시간임)
--날짜 형식 지정하여 SYSDATE 출력하기
SELECT 
	TO_CHAR(SYSDATE, 'YYYY/MM/DD HH24:MI:SS') AS 현재날짜시간
FROM DUAL;
--날짜(한글)
SELECT 
	TO_CHAR(SYSDATE, 'YYYY"년" MM "월" DD "일"') --한글 년/월/일의 경우 ""
FROM EMP;

--1981년 6월 1일 이후에 입사한 사원 정보 출력하기
SELECT * FROM EMP
WHERE HIREDATE > TO_DATE('1981/06/01', 'YYYY/MM/DD');
--MVL함수를 사용하여 출력하기(값이 NULL일 경우 지정한 다른 값으로 대체해 주는 함수)
SELECT SAL, COMM, 
	NVL(COMM, 0), 
	SAL+NVL(COMM, 0),
	SAL+COMM,
	NVL(TO_CHAR(COMM), 'N/A') --하나의 데이터만 가능 숫자면 숫자 문자면 문자
FROM EMP;
--DCODE함수
SELECT JOB, SAL, --JOB이
	DECODE(JOB, 
	'MANAGER', SAL*1.1, --정확히 ~라면
	'SALESMEN', SAL*1.05,
	'ANALYST', SAL,
	SAL*1.03) AS UPSAL --위 조건에 없는 경우라면
FROM EMP;
--CASE문, ()를 안 씀 단, END로 마지막에 써줘야 함
SELECT JOB, SAL,
	CASE JOB --CASE는 콤마 안 씀
		WHEN 'MANAGER' THEN SAL*1.1
		WHEN 'SALESMAN' THEN SAL*1.05
		WHEN 'ANALYST' THEN SAL
		ELSE SAL*1.03
	END UPSAL
FROM EMP;

SELECT EMPNO, ENAME, COMM,
	CASE 
	WHEN COMM IS NULL THEN '해당 사항 없음'
	WHEN COMM = 0 THEN '해당 사항 없음'
	WHEN COMM > 0 THEN '해당 사항 없음'
	END AS COMM_TEXT
FROM EMP;

SELECT COMM,
	CASE
		WHEN COMM IS NULL THEN '원래 없어요'
		WHEN COMM = 0 THEN '원래 없어요'
		WHEN COMM > 0 THEN '수당: ' || COMM
	END TEXT
FROM EMP;
--문제1
--사원 이름이 
--다섯 글자 이상 여섯 글자 미만(LENGTH)
--사원 번호 앞 두 자리 외(추출 SUBSTR, *표시 RPAD)
--뒷자리를 *기호로 출력
SELECT EMPNO, 
	RPAD(SUBSTR(ENAME, 1), LENGTH(ENAME), '*') AS MASKIN_ENAME, --AS 뒤에 ''빼기,
	ENAME, --출력 순서대로 나열 
	RPAD(SUBSTR(ENAME, 1, 2), LENGTH(ENAME), '*') AS MASKIN_EMPNO 
FROM  EMP
WHERE LENGTH(ENAME) = 5; --5 이상 6미만은 =5인 것
--문제2
--사원의 하루 급여
--SAL은 월급이므로 월급/21.5(평균 근무일 수), TRUNC 3번째 버림(0, 1, 2 순서이므로)
SELECT EMPNO, ENAME, SAL,
	TRUNC(SAL/21.5, 2) AS DAY_PAY,	--TRUNC 3번째 버림
	ROUND((SAL/21.5)/8, 1) AS TIME_PAY --반올림이므로 ROUND 및 둘째 자리(1)
FROM EMP;
--문제4
--사원 번호가 없을 땐 0000 반환
--WHEN 뒤에는 (참/거짓)이 옴(NULL은 아예 값이 존재X)
--TO_CHAR -> 날짜, 숫자를 문자 데이터로 변경
--TRUNC() -> 숫자 값
SELECT EMPNO, ENAME, MGR,
CASE --조건식을 쓰려면 CASE 뒤에 테이블X
	WHEN  MGR IS NULL THEN '0000' --NULL 값인지 아닌지 확인하는 연산자
	WHEN SUBSTR(TO_CHAR(MGR), 1, 2) = '75' THEN '5555' --STBSTR 문자열 전용 함수
	--문자 추출 = SUBSTR
	WHEN SUBSTR(TO_CHAR(MGR), 1, 2) = '76' THEN '6666'
	WHEN SUBSTR(TO_CHAR(MGR), 1, 2) = '77' THEN '7777'
	WHEN SUBSTR(TO_CHAR(MGR), 1, 2) = '78' THEN '8888'
	WHEN SUBSTR(TO_CHAR(MGR), 1, 2) >= '79' THEN TO_CHAR(MGR) --THEN 뒤엔 문자
END AS CHG_MGR
FROM EMP;
/*
 * 복습
 */
SELECT 
	RPAD('011128-', 14, '*') AS RPAD_JMNO,
	RPAD('010-1234-', 13, '*') AS RPAD_PHONE
FROM DUAL;

