방탈출 대기 리드미. 오늘 다 구현끝내고 간다.

2026-6-11(목) 13:41 시작

version 1 - 초기 readme 기능 구현 리스트 작

## 기능 구현 리스트

- **예약**
- [ ] Reservation Domain
    - [ ] 이름, ReservationTime, ReservationTheme을 가짐
    - [ ] 이름은 2자부터 10자까지 검증
- [ ] Reservation Table
    - [ ] id, name, reservationTime_id, theme_id 를 가짐
- [ ] ReservationDao
    - [ ] create, find, findById, update, delete를 가짐
- [ ] ReservationService
    - [ ] create, find, findById, update, delete를 가짐
- [ ] ReservationController
    - [ ] PostMapping, GetMapping, Put, Delete를 가짐


- **예약 시간**
- [ ] ReservationTime Domain
    - [ ] LocalDateTime을 가짐
- [ ] ReservationTime Table
    - [ ] id, date, time을 가짐
- [ ] ReservationTimeDao
    - [ ] create, find, findById, update, deleteById를 가짐
- [ ] ReservationTimeService
    - [ ] create, find, findById, update, delete, deleteById를 가짐
- [ ] ReservationTimeController
    - [ ] PostMapping, GetMapping, Put, Delete를 가짐


- **테마**
- [ ] ReservationTheme Domain
    - [ ] name, script, url 을 가짐
- [ ] ReservationTheme Table
    - [ ] id, name, script, url을 가짐
- [ ] ReservationThemeDao
    - [ ] findAll, findById, update, deleteById 생성
- [ ] ReservationThemeService
    - [ ] create, findAll, findById, update, deleteById 생성
- [ ] ReservationThemeController
    - [ ] create, findAll, findById, update, deleteById 생성


- **예외처리**
- [ ] 이미 그 시간대에 사용자가 있으면 보내지 못함. (422)
- [ ] 지난 날짜/시간에 예약하려 하면 보내지 못함. (422)
- [ ] 지난 날짜/시간에 업데이트

> TDD는 일단 좀 어려우니까 흠. 패스를 좀 해야할 듯? 
