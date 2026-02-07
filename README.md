# Attendance_Check_AndroidApp
서울특별시 노원구 상계동 603-8에 위치한 제민통합내과정형외과의원에서 사용할 출퇴근 기록 어플입니다.

<br/>

<h2>주요 기능</h2>
<ul>
  <li> NFC Card를 태그할 시 서버에 출퇴근 기록 가능 </li>
  <li> 관리자용 NFC Card를 태그 시 모든 직원의 출퇴근 기록 열람 가능</li>
</ul>
<br/>
<h3>🛠️ Tech Stack</h3>
<ul>
 <li>
  <!--언어 작성 , 파이썬 , C , Java-->
  <h4>Language</h4>
 </li>
</ul>
<div>
 &nbsp&nbsp<img src = "https://img.shields.io/badge/Kotlin-7F52FF.svg?logo=data:image/svg+xml;base64,PHN2ZyB4bWxucz0iaHR0cDovL3d3dy53My5vcmcvMjAwMC9zdmciICB2aWV3Qm94PSIwIDAgNDggNDgiIHdpZHRoPSI0OHB4IiBoZWlnaHQ9IjQ4cHgiPjxwYXRoIGZpbGw9IiNGNDQzMzYiIGQ9Ik0yMy42NSwyNC44OThjLTAuOTk4LTEuNjA5LTEuNzIyLTIuOTQzLTIuNzI1LTUuNDU1QzE5LjIyOSwxNS4yLDMxLjI0LDExLjM2NiwyNi4zNywzLjk5OWMyLjExMSw1LjA4OS03LjU3Nyw4LjIzNS04LjQ3NywxMi40NzNDMTcuMDcsMjAuMzcsMjMuNjQ1LDI0Ljg5OCwyMy42NSwyNC44OTh6Ii8+PHBhdGggZmlsbD0iI0Y0NDMzNiIgZD0iTTIzLjg3OCwxNy4yN2MtMC4xOTIsMi41MTYsMi4yMjksMy44NTcsMi4yOTksNS42OTVjMC4wNTYsMS40OTYtMS40NDcsMi43NDMtMS40NDcsMi43NDNzMi43MjgtMC41MzYsMy41NzktMi44MThjMC45NDUtMi41MzQtMS44MzQtNC4yNjktMS41NDgtNi4yOThjMC4yNjctMS45MzgsNi4wMzEtNS41NDMsNi4wMzEtNS41NDNTMjQuMzExLDExLjYxMSwyMy44NzgsMTcuMjd6Ii8+PGc+PHBhdGggZmlsbD0iIzE1NjVDMCIgZD0iTTMyLjA4NCAyNS4wNTVjMS43NTQtLjM5NCAzLjIzMy43MjMgMy4yMzMgMi4wMSAwIDIuOTAxLTQuMDIxIDUuNjQzLTQuMDIxIDUuNjQzczYuMjI1LS43NDIgNi4yMjUtNS41MDVDMzcuNTIxIDI0LjA1MyAzNC40NjQgMjMuMjY2IDMyLjA4NCAyNS4wNTV6TTI5LjEyOSAyNy4zOTVjMCAwIDEuOTQxLTEuMzgzIDIuNDU4LTEuOTAyLTQuNzYzIDEuMDExLTE1LjYzOCAxLjE0Ny0xNS42MzguMjY5IDAtLjgwOSAzLjUwNy0xLjYzOCAzLjUwNy0xLjYzOHMtNy43NzMtLjExMi03Ljc3MyAyLjE4MUMxMS42ODMgMjguNjk1IDIxLjg1OCAyOC44NjYgMjkuMTI5IDI3LjM5NXoiLz48cGF0aCBmaWxsPSIjMTU2NUMwIiBkPSJNMjcuOTM1LDI5LjU3MWMtNC41MDksMS40OTktMTIuODE0LDEuMDItMTAuMzU0LTAuOTkzYy0xLjE5OCwwLTIuOTc0LDAuOTYzLTIuOTc0LDEuODg5YzAsMS44NTcsOC45ODIsMy4yOTEsMTUuNjMsMC41NzJMMjcuOTM1LDI5LjU3MXoiLz48cGF0aCBmaWxsPSIjMTU2NUMwIiBkPSJNMTguNjg2LDMyLjczOWMtMS42MzYsMC0yLjY5NSwxLjA1NC0yLjY5NSwxLjgyMmMwLDIuMzkxLDkuNzYsMi42MzIsMTMuNjI3LDAuMjA1bC0yLjQ1OC0xLjYzMkMyNC4yNzEsMzQuNDA0LDE3LjAxNCwzNC41NzksMTguNjg2LDMyLjczOXoiLz48cGF0aCBmaWxsPSIjMTU2NUMwIiBkPSJNMzYuMjgxLDM2LjYzMmMwLTAuOTM2LTEuMDU1LTEuMzc3LTEuNDMzLTEuNTg4YzIuMjI4LDUuMzczLTIyLjMxNyw0Ljk1Ni0yMi4zMTcsMS43ODRjMC0wLjcyMSwxLjgwNy0xLjQyNywzLjQ3Ny0xLjA5M2wtMS40Mi0wLjgzOUMxMS4yNiwzNC4zNzQsOSwzNS44MzcsOSwzNy4wMTdDOSw0Mi41MiwzNi4yODEsNDIuMjU1LDM2LjI4MSwzNi42MzJ6Ii8+PHBhdGggZmlsbD0iIzE1NjVDMCIgZD0iTTM5LDM4LjYwNGMtNC4xNDYsNC4wOTUtMTQuNjU5LDUuNTg3LTI1LjIzMSwzLjA1N0MyNC4zNDEsNDYuMTY0LDM4Ljk1LDQzLjYyOCwzOSwzOC42MDR6Ii8+PC9nPjwvc3ZnPg=="/>
</div>

<!-- 빌드 툴 작성 , 아파치 메이븐-->
<ul>
 <li>
  <h4>BuildTool</h4>
 </li>
</ul>
<div>
 &nbsp &nbsp<img src = "https://img.shields.io/badge/Gradle-02303A?logo=gradle"/>
</div>

<!-- Server관련 , Apach-Tomcat , Nginx , Linux-Ubuntu-->
<ul>
 <li>
  <h4>Server</h4>
 </li>
</ul>
<div>
 &nbsp &nbsp<img src = "https://img.shields.io/badge/Apache_Tomcat-ffde59?logo=apachetomcat&logoColor=FFFFFF"/>
  &nbsp&nbsp<img src = "https://img.shields.io/badge/Nginx-2db400?logo=nginx"/>
  &nbsp&nbsp<img src = "https://img.shields.io/badge/Linux_Ubuntu_Server-DE4815?logo=ubuntu"/>            
</div>
<ul>
 <li>
  <h4>DevOptions</h4>
 </li>
</ul>
<div>
 &nbsp &nbsp<img src = "https://img.shields.io/badge/Git-f05033?logo=git&logoColor=FFFFFF"/>&nbsp<img src = "https://img.shields.io/badge/GitHub-000000?logo=github&logoColor=FFFFFF"/>
</div>






