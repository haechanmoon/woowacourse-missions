방탈출 대기 리드미. 오늘 다 구현끝내고 간다.

2026-6-11(목) 13:41 시작

version 1 - 초기 readme 기능 구현 리스트 작

## 기능 구현 리스트

- **예약**
- [x] Reservation Domain
    - [x] 이름, ReservationTime, ReservationTheme을 가짐
    - [x] 이름은 2자부터 10자까지 검증
- [x] Reservation Table
    - [x] id, name, date, reservationTime_id, theme_id 를 가짐
- [ ] ReservationDao
    - [ ] create, find, findById, update, delete를 가짐
- [ ] ReservationService
    - [ ] create, find, findById, update, delete를 가짐
- [ ] ReservationController
    - [ ] PostMapping, GetMapping, Put, Delete를 가짐


- **예약 시간**
- [x] ReservationTime Domain
    - [x] LocalDateTime을 가짐
- [x] ReservationTime Table
    - [x] id, time을 가짐
- [x] ReservationTimeDao
    - [x] create, find, findById, update, deleteById를 가짐
- [ ] ReservationTimeService
    - [ ] create, find, findById, update, delete, deleteById를 가짐
- [ ] ReservationTimeController
    - [ ] PostMapping, GetMapping, Put, Delete를 가짐


- **테마**
- [x] ReservationTheme Domain
    - [x] name, script, url 을 가짐
- [x] ReservationTheme Table
    - [x] id, name, script, url을 가짐
- [x] ReservationThemeDao
    - [x] findAll, findById, update, deleteById 생성
- [ ] ReservationThemeService
    - [ ] create, findAll, findById, update, deleteById 생성
- [ ] ReservationThemeController
    - [ ] create, findAll, findById, update, deleteById 생성


- **예외처리**
- [ ] 이미 그 시간대에 사용자가 있으면 보내지 못함. (422)
- [ ] 지난 날짜/시간에 예약하려 하면 보내지 못함. (422)
- [ ] 지난 날짜/시간에 업데이트

## 막힌부분

- `ReservationTimeDao` 테스트 먼저 만들 때 뭐부터 만들어야할 지 좀 막막하긴했음 --> save와 findAll 그냥 같이 쓰기로 함.
- `ReservationTimeDao` save와 find 할 때 jdbcTemplate이거 문법 쓸 지 몰라서 좀 배꼈음. 어쩔 수 없는 듯. 외우진 말래.
