# 🧭 똑똑하게 여행하며 공유하는 모두의 전국 여행 플래너

이 프로젝트는 **사용자가 회원가입 및 로그인하여 직접 전국 관광지를 검색하고, 나만의 여행 계획을 세우며, 핫플레이스와 여행 정보를 공유**할 수 있는 웹 애플리케이션입니다.

## 김지원의 기여

- 관광지 검색, 여행 일정, 게시판을 처리하는 Servlet·JSP 소스를 공개 저장소에 정리했습니다. 일정 요청을 받는 컨트롤러에서 서비스와 DAO까지 이어지는 구조를 확인할 수 있습니다. [일정 요청 처리](https://github.com/xixvivji/trip/blob/4ec901625ecf09f3829bb5ac0789a32cf451f0b9/src/main/java/com/ssafy/controller/TripPlanServlet.java)
- 관광지 검색부터 여행 경로 저장까지 실행 화면을 캡처해 기능별로 정리했습니다. 클래스와 유스케이스 다이어그램도 함께 올렸습니다. [실행 화면 등록 기록](https://github.com/xixvivji/trip/commit/20d62d5af1a20148d9a72fb8c8e4d19bd7695d40)

![전국 여행 플래너의 메인 화면](<images/메인화면.png>)

---

## ✨ 구현 기능

1. **메인 페이지 및 메뉴구성**

   깔끔한 UI 구성으로 상단바의 로그인 버튼을 통해 다양한 서비스를 이용할 수 있게 구성했다.

2. **관광지 정보 조회(필수 기능적 요구사항: F01,02,03)**

   지역별 관광지를 수집하여 다양한 정보를 조회할 수 있다.

3. **회원관리 페이지(필수 기능적 요구사항: F07,08)**

   회원가입, 로그인, 로그아웃, 비밀번호 찾기를 활용하여 사용자는 편리하게 회원 정보 관리를 할 수 있다.

4. **여행 계획 경로 설정(추가 기능적 요구사항: F04)**

   조회한 관광지를 활용하여 여행 계획, 여행 경로를 저장할 수 있다. 

5. **회원 주도의 hotplace 등록(추가 기능적 요구사항: F05)**

   다녀온 여행 중 기억에 남는 스토리를 담아 나만의 핫플 자랑하기 기능을 사용할 수 있다. 

6. **공유 게시판(추가 기능적 요구사항: F10)**

   여행 정보 공유 게시판을 활용하여 여행지에 대한 게시글 작성, 삭제, 조회 등을 할 수 있다.
   

---   


## 🛠 기술 스택

* **언어:** Java
* **프레임워크:** Servlet / JSP 기반
* **웹 컨테이너:** Apache Tomcat
* **패턴:** MVC (Controller → Service → DAO → DTO → JSP)
* **DB 연동:** JDBC
* **DBMS:** MySQL
* **템플릿:** JSP
* **서버:** Tomcat WAR

---


## 📦 폴더 구조

```

trip_Web_BackendPJT_gwangju_04_jiwon_kitaek/
├── src/main/java/com/ssafy
│   ├── controller/                 
│   │   ├── AttractionServlet.java
│   │   ├── AuthServlet.java
│   │   ├── BoardServlet.java
│   │   ├── FindPwServlet.java
│   │   ├── HotplaceServlet.java
│   │   ├── LoginServlet.java
│   │   ├── LogoutServlet.java
│   │   ├── ProfileServlet.java
│   │   ├── SearchServlet.java
│   │   ├── SignupServlet.java
│   │   ├── TourApiServlet.java
│   │   └── TripPlanServlet.java
│   │
│   ├── filter/                     
│   │   └── CorsFilter.java
│   │
│   ├── model/dao/                  
│   │   ├── AttractionDao.java
│   │   ├── BoardPostDao.java
│   │   ├── ContentTypeDao.java
│   │   ├── GugunDao.java
│   │   ├── HotplaceDao.java
│   │   ├── SidoDao.java
│   │   ├── TripPlanDao.java
│   │   ├── TripPlanDaoImpl.java
│   │   ├── TripPlanPlaceDao.java
│   │   ├── TripPlanPlaceDaoImpl.java
│   │   └── UserDao.java
│   │
│   ├── model/dto/                  
│   │   ├── Attraction.java
│   │   ├── BoardPost.java
│   │   ├── ContentType.java
│   │   ├── Gugun.java
│   │   ├── Hotplace.java
│   │   ├── Sido.java
│   │   ├── TripPlan.java
│   │   ├── TripPlanPlace.java
│   │   └── User.java
│   │
│   ├── model/service/              
│   │   ├── AttractionService.java
│   │   ├── AttractionServiceImpl.java
│   │   ├── BoardService.java
│   │   ├── ContentTypeService.java
│   │   ├── GugunService.java
│   │   ├── HotplaceService.java
│   │   ├── SidoService.java
│   │   ├── TourApiService.java
│   │   ├── TripPlanService.java
│   │   ├── TripPlanServiceImpl.java
│   │   └── UserService.java
│   │
│   └── util/
│       └── DBUtil.java             
│
├── src/main/webapp/
│   ├── index.jsp
│   └── WEB-INF/views/             
│       ├── board.jsp
│       ├── editProfile.jsp
│       ├── findpw.jsp
│       ├── hotplace.jsp
│       ├── login.jsp
│       ├── profile.jsp
│       ├── search.jsp
│       ├── signup.jsp
│       ├── tripplan.jsp
│       ├── tripplan_detail.jsp
│       └── tripplan_list.jsp
│
└── src/main/webapp/WEB-INF/web.xml 


```

---


## 🖼️ 실행 화면


   ### **메인 화면**

  ![trip capture](images/메인화면.png)
   


  ### **관광지 정보 조회 (필수기능 F01, 02, 03)**


  ![trip capture](images/관광지검색.png)


  ### **회원 관리 페이지 (필수기능 F07, 08)**


  ![trip capture](images/회원가입1.png)


  ![trip capture](images/회원가입2.png)


  ![trip capture](images/회원정보수정.png)


  ![trip capture](images/비밀번호찾기.png)


  ### **여행 계획 경로 설정 (추가기능 F04)**


  ![trip capture](images/여행계획경로설정.png)


  ![trip capture](images/여행계획경로완료.png)


  ### **나만의 핫플 자랑하기 (추가기능 F05)**


  ![trip capture](images/나만의핫플자랑하기1.png)


  ![trip capture](images/나만의핫플자랑하기2.png)


  ### **공유 게시판 (추가기능 F10)**


  ![trip capture](images/공유게시판.png)
