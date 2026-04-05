Ex01: 
    - Code size:
        + RechargeService tự tạo ra dependency
        + Nó phụ thuộc chặt (tight coupling) vào InternalPaymentGateway
    - Vì sao:
        + Vi phạm Loose Coupling
        + Khó mở rộng (Open/Closed Principle)
        + Khó test (Unit Test)
        + Vi phạm IoC (Inversion of Control)

Ex02: 
    - Bean PlaySession được Spring quản lý dưới dạng Singleton nên chỉ có một instance duy nhất trong toàn bộ ứng dụng.

    - Biến playTime là biến trạng thái (state) nằm trong Bean này nên sẽ bị chia sẻ cho tất cả các request/máy.

    - Khi nhiều máy cùng gọi addTime(), tất cả đều cập nhật chung một biến playTime, dẫn đến việc thời gian chơi bị cộng dồn lẫn nhau.

    - Kết quả là hệ thống không phân biệt được thời gian riêng của từng máy, gây ra hiện tượng tính tiền sai.

Ex02: 
1. Dữ liệu đầu vào (Input)
    username (String): tên tài khoản người dùng
    foodName (String): tên món ăn (ví dụ: "Mì xào bò")
    quantity (int): số lượng món cần đặt
2. Kết quả mong đợi (Output)
    Thành công:
    "Đặt món thành công"
    Thất bại:
    "Người dùng không tồn tại"
    "Hết món trong kho"
    "Số dư không đủ"
3. Thiết kế logic xử lý (Flow)
    Nhận input từ người dùng (username, foodName, quantity)
    Kiểm tra người dùng có tồn tại hay không
        Nếu không → trả về "Người dùng không tồn tại"
    Kiểm tra số lượng tồn kho của món ăn
        Nếu stock == 0 hoặc < quantity → trả về "Hết món trong kho"
    Lấy giá của món ăn
    Tính tổng tiền: total = price × quantity
    Kiểm tra số dư tài khoản
        Nếu balance < total → trả về "Số dư không đủ"
    Trừ tiền trong tài khoản người dùng
    Giảm số lượng món trong kho
    Trả về "Đặt món thành công"
4. Ghi chú thiết kế
    Sử dụng Dependency Injection để tiêm:
        InventoryRepository (quản lý kho)
        UserAccountRepository (quản lý tài khoản)
    Service chỉ phụ thuộc vào interface → đảm bảo loose coupling
    Logic được tách biệt rõ ràng giữa các tầng


Ex04:

| Tiêu chí | Constructor Injection | Field Injection |
|----------|----------------------|-----------------|
| Tính rõ ràng dependency | Rõ ràng, bắt buộc truyền vào | Không rõ ràng, bị ẩn |
| Khả năng test | Dễ test (truyền mock) | Khó test |
| Tính bất biến (immutability) | Có thể dùng final | Không hỗ trợ |
| Phát hiện lỗi sớm | Lỗi ngay khi khởi tạo | Có thể lỗi runtime |
| Tuân thủ nguyên lý SOLID | Tốt (DIP) | Kém hơn |
| Xử lý lỗi (SMS lỗi) | Dễ kiểm soát logic fallback | Khó kiểm soát hơn |

Ex05: 
