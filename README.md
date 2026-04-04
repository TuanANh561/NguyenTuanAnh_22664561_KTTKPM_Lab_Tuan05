Trả lời bài 4:
So sánh ưu nhược điểm
Event Choreography (dùng ActiveMQ)

Ưu điểm:
Loose coupling, các service giao tiếp qua event → dễ mở rộng (scaling tốt).
Không có điểm trung tâm → tăng khả năng chịu lỗi (resilience cao).
Phù hợp kiến trúc microservices phân tán.

Nhược điểm:
Khó theo dõi luồng workflow (flow bị phân tán).
Debug và maintain phức tạp khi hệ thống lớn.
Dễ bị “event spaghetti” nếu không quản lý tốt.

---------------
Event Orchestration (có Orchestrator)

Ưu điểm:
Luồng xử lý rõ ràng, tập trung trong orchestrator.
Dễ debug, dễ kiểm soát logic nghiệp vụ.
Phù hợp workflow phức tạp, nhiều bước phụ thuộc.

Nhược điểm:
Tight coupling hơn (các service phụ thuộc orchestrator).
Orchestrator có thể trở thành bottleneck.
Khả năng chịu lỗi kém hơn (single point of failure nếu không thiết kế HA).


## Chọn mô hình phù hợp (scaling + resilience)

Nếu hệ thống cần mở rộng tốt và chịu lỗi cao thì nên chọn Event Choreography (ActiveMQ) vì:

* Không có một điểm trung tâm nên tránh bị nghẽn hệ thống.
* Mỗi service có thể tự scale độc lập.
* Nếu một service gặp lỗi, các phần khác vẫn có thể tiếp tục hoạt động.

Ngược lại, nếu cần quản lý luồng xử lý rõ ràng và dễ debug thì Event Orchestration sẽ phù hợp hơn.

👉Với bài toán đặt đơn thực phẩm có khả năng phát triển lớn và nhiều người dùng, Event Choreography là lựa chọn hợp lý hơn vì đảm bảo hệ thống chạy ổn định và dễ mở rộng.

