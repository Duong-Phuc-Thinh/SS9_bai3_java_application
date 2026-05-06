# Bai 3 - Ghi nho che do Ban dem

## Phan 1 - Bao cao phan tich I/O va thiet ke giai phap

### Cong cu can dung

- Dung Cookie vi cau hinh giao dien phai duoc luu tren may client va van con sau khi nguoi dung tat trinh duyet, tat may, roi mo lai vao ngay hom sau.
- Khong dung Session vi session duoc luu o phia server va thuong ket thuc khi trinh duyet dong, session het han, hoac server xoa session. Session khong dap ung yeu cau ghi nho toi thieu 30 ngay tren may khach.

### I/O

- Input cua `POST /change-theme`: tham so form `theme`, chi chap nhan `light` hoac `dark`.
- Output cua `POST /change-theme`: header `Set-Cookie` tra ve client voi cookie `theme`, thoi gian song 30 ngay, `Path=/`, `HttpOnly`, `SameSite=Lax`, sau do redirect ve `/`.
- Input cua `GET /`: cookie `theme` do browser gui len neu da ton tai.
- Output cua `GET /`: view `index.jsp`, model gom `theme` va `darkMode` da duoc loc an toan.

### Chan bay du lieu XSS

- Bat co `HttpOnly` cho cookie de JavaScript tren trinh duyet khong doc duoc cookie bang `document.cookie`.
- Khong tin truc tiep gia tri cookie gui tu client. Server chi whitelist hai gia tri hop le la `light` va `dark`; moi gia tri khac deu bi dua ve `light` truoc khi dua vao `Model`.
- Dung them `SameSite=Lax` de giam rui ro cookie bi gui trong mot so ngu canh cross-site khong mong muon.

## Phan 2 - Trien khai

- `ThemeController#changeTheme`: xu ly `@PostMapping("/change-theme")`, tao cookie song 30 ngay va bat `HttpOnly`.
- `ThemeController#home`: xu ly `@GetMapping("/")`, doc cookie bang `@CookieValue`, loc gia tri an toan roi dua vao `Model`.
