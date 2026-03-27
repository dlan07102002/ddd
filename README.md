![img.png](img.png)

DDD project

Multiple modules
- package by layer
- package by feature

![img_3.png](img_3.png)

![img_4.png](img_4.png)

Cạm bẫy Cache ?
Summary
application -> domain + infrastructure
domain !->
infrastructure -> domain
controller -> application 

![img_1.png](img_1.png)

- tomcat có thể set threads max
- hystrix netflix
- sentinel alibaba -> Dashboard
- resilience4j: Thư viện giúp quản lý bảo vệ hệ thống global cho DDD...

Các hệ thống nên ứng dụng DDD có các đặc điểm:
- Lưu lượng truy cập cao
- Tính đồng thời cao
- Hiệu suất cao

Resilience4j
Core Modules:
- CircuitBreaker:

![img_2.png](img_2.png)

Khi triển khai bán vé tàu, sẽ có nhiều người mua vé tàu, khi quá tải thì không cho phép người
mua, giống như cơ chế đóng mạch, còn half-open là khi áp lực giảm thì sẽ mở nửa cửa để sẵn sàng
quay lại trạng thái làm việc bình thường.
Thực tế: shopee làm việc với momo, khi momo lỗi, shopee đóng cầu giao không cho thanh toán
bằng momo, khi momo xử lý lại được thì shopee mở lại "half", nếu ok mới về trạng thái
sử dụng toàn phần.
- Bulkhead
- RateLimiter
- Retry
- TimeLimiter
- Cache