# 🛒  Toy Project2 - 쇼핑몰 웹 애플리케이션

## 📌 1. 프로젝트 소개
Spring Boot 기반으로 개발한 쇼핑몰 웹 CRUD 구현 프로젝트 입니다..  
스프링 웹 개발과 쇼핑몰의 페이지의 전반적인 흐름과 이해, MyBatis, 상품/회원/주문 등
실무에서 사용하는 도메인 설계 연습을 적용해보는 기본 프로젝트 입니다.

---

## ⚙️ 2. 기술 스택

**Backend**  
- Java 17  
- Spring Boot, Spring MVC  
- MyBatis  
- Spring Security / BCrypt  

**Frontend**  
- Thymeleaf, HTML, CSS, JavaScript  
- Bootstrap  
- Fetch API (Ajax) 비동기 통신  

**Database**  
- H2 (테스트용), Oracle  

**API / 라이브러리**  
- Lombok  

**개발 도구**  
- IntelliJ IDEA, Git / GitHub  ,PostMan

---

## 📂 3. 프로젝트 구조 (간략화)
    toyProject2
    ┣ 📂 src
    ┃ ┣ 📂 main
    ┃ ┃ ┣ 📂 java/com/project/toyProject2
    ┃ ┃ ┃ ┣ 📂 config # 애플리케이션 전반 설정 파일
    ┃ ┃ ┃ ┣ 📂 controller # Controller 계층
    ┃ ┃ ┃ ┣ 📂 repository # Repository 계층
    ┃ ┃ ┃ ┣ 📂 domain # VO, DTO 클래스
    ┃ ┃ ┃ ┣ 📂 util # 공용 유틸 클래스
    ┃ ┃ ┃ ┣ 📂 mapper # MyBatis Mapper 인터페이스
    ┃ ┃ ┃ ┣ 📂 service # 비즈니스 로직 관련 클래스
    ┃ ┃ ┃ ┣ 📂 validation # 입력값 검증 관련 클래스
    ┃ ┃ ┃ ┣ 📂 security # 커스터마이징 클래스
    ┃ ┃ ┃ ┣ 📂 converter # 타입 변환 로직

---

## 📝 4. DataBase 테이블 구조
![테이블관계도](https://github.com/user-attachments/assets/066239a3-3a18-478e-bdf7-b3bb37f641e2)

---

## 🚀 5. 주요 기능
- 회원가입 / 로그인 / 로그아웃
- Validation 적용(아이디/비밀번호 패턴 검사)
- 권한에 따른 상품 등록 / 상세 / 삭제
- 파일 업로드(이미지)
- 상품 목록 페이징
- 리뷰 작성 / 조회 
- 찜하기 기능
- 리뷰 평균 계산
- 장바구니
- 결제 로직 단순 구현

---

## ⚙️ 실행 방법
1. DB 설정: application.properties에서 H2 DB 설정 변경
2. config/WebConfig 클래스 설정: 이미지 저장 경로 변경
3. memberService join 권한 부여 수정 후 회원가입해야 상품 등록 가능
4. MySQL 생성  
5. `mvn spring-boot:run`  
6. 서버 실행 후 접속: http://localhost:8080

## 📝 개선 예정 사항(선택)
- 전역 예외 처리 (@ControllerAdvice)
- 로그인 인증 개선(JWT 또는 Spring Security)
- API 문서화(Swagger)
- AI 기능을 접목한 챗봇
- review 삭제


