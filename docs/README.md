## 백엔드 트랙 과제 - 학점 계산기
15기 아기사자 민경희

### 구현할 기능
- Application / class
    - 프로그램에서 main의 역할로 사용자에게 정보를 입력받고 CourseManager 클래스에게 과목 추가학점 및 평점 계산, 출력을 요청한다.
- Course / class
    - 과목의 정보가 담기는 클래스이다.
    - 속성은 name, credit, grade 이렇게 세가지 데이터를 담을 수 있고 생성자와 getter로 다른 클레스들과 상호작용한다.
- AddCourses / class 
    - ArrayList를 이용하여 전공/교양 각각의 정보를 담았다.
    - addM, addE: 각각 전공, 교양 데이터를 추가하였다. 
        - 추가하는 과정에서 throw문법을 사용하여 글자 1-10사이 조건과 학점 1~4사이 조건, 성적 A+~NP조건을 확인하여 예외처리를 진행하였다.
- PrintCourses / class
    - printCourse(): 과목 목록을 forEach문법을 통해 출력하였다.
    - printCredit(int totalCredit): 취득학점 출력
    - printMajorGrade(double sumMajorGrade, int size): 평점평균 및 전공 평점평균 출력
- CalculateCourses / class
    - creditCalcualate(): F/NP가 아닌 과목들의 취득학점의 합을 계산하여 출력하였다.
    - gradePointCalculate(): P/NP가 아닌 과목들의 학점의 합과 그중에서도 전공인 평점의 합계를 따로 계산하였다. 
        - calculateGrade 라는 함수를 선언하여 평점을 숫자로 환산하여 과목 성적 가중치를 구하였다. 
    - 평점 평균과 전공 평점평균을 출력 클레스 호출하였다.
- GradeCalculater / Interface
    - CourseManager에서 사용되는 계산하는 메서드 creditCalculate(이수학점 계산), gradePointCalculate(평점 평균 계산)를 선언해두었다.