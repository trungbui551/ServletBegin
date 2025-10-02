<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<style>
.red {
	color: red;
}
</style>

<meta charset="UTF-8">
<title>Nhập thông tin Đăng ký</title>
<script
	src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.8/dist/umd/popper.min.js"
	integrity="sha384-I7E8VVD/ismYTF4hNIPjVp/Zjvgyol6VFvRkX/vR+Vc4jQkC+hVqc2pM8ODewa9r"
	crossorigin="anonymous"></script>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.5/dist/js/bootstrap.min.js"
	integrity="sha384-VQqxDN0EQCkWoxt/0vsQvZswzTHUVOImccYmSyhJTp7kGtPed0Qcx8rK9h9YEgx+"
	crossorigin="anonymous"></script>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.5/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-SgOJa3DmI69IUzQ2PVdRZhwQ+dy64/BUtbMJw1MZ8t5HZApcHrRKUc4W0kG879m7"
	crossorigin="anonymous">
<style>
body {
	background: linear-gradient(to right, #fceabb, #f8b500);
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}

.container {
	max-width: 500px;
	margin-top: 50px;
	background-color: white;
	padding: 30px;
	border-radius: 20px;
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
	animation: fadeIn 1s ease-in-out;
}

.form-label {
	font-weight: 600;
	color: #333;
}

.form-control {
	border-radius: 10px;
	border: 1px solid #ccc;
	transition: all 0.3s ease;
}

.form-control:focus {
	border-color: #f8b500;
	box-shadow: 0 0 5px rgba(248, 181, 0, 0.7);
}

.btn-primary {
	background-color: #f8b500;
	border-color: #f8b500;
	font-weight: bold;
	border-radius: 10px;
	transition: background-color 0.3s ease;
}

.btn-primary:hover {
	background-color: #dca300;
	border-color: #dca300;
}

@
keyframes fadeIn {from { opacity:0;
	transform: translateY(-20px);
}

to {
	opacity: 1;
	transform: translateY(0);
}
}
</style>

</head>
<body>
	<%@ include file="../header.jsp"%>
	<%
	String baoLoi = request.getAttribute("baoLoi") + "";
	baoLoi = (baoLoi.equals("null")) ? "" : baoLoi;

	String tenDangNhap = request.getAttribute("tenDangNhap") + "";
	tenDangNhap = (tenDangNhap.equals("null")) ? "" : tenDangNhap;

	String hoVaTen = request.getAttribute("hoVaTen") + "";
	hoVaTen = (hoVaTen.equals("null")) ? "" : hoVaTen;

	String gioiTinh = request.getAttribute("gioiTinh") + "";
	gioiTinh = (gioiTinh.equals("null")) ? "" : gioiTinh;

	String ngaySinh = request.getAttribute("ngaySinh") + "";
	ngaySinh = (ngaySinh.equals("null")) ? "" : ngaySinh;

	String diaChiKhachHang = request.getAttribute("diaChiKhachHang") + "";
	diaChiKhachHang = (diaChiKhachHang.equals("null")) ? "" : diaChiKhachHang;

	String diaChiMuaHang = request.getAttribute("diaChiMuaHang") + "";
	diaChiMuaHang = (diaChiMuaHang.equals("null")) ? "" : diaChiMuaHang;

	String diaChiNhanHang = request.getAttribute("diaChiNhanHang") + "";
	diaChiNhanHang = (diaChiNhanHang.equals("null")) ? "" : diaChiNhanHang;

	String dienThoai = request.getAttribute("dienThoai") + "";
	dienThoai = (dienThoai.equals("null")) ? "" : dienThoai;

	String email = request.getAttribute("email") + "";
	email = (email.equals("null")) ? "" : email;

	String dongYNhanMail = request.getAttribute("dongYNhanMail") + "";
	dongYNhanMail = (dongYNhanMail.equals("null")) ? "" : dongYNhanMail;
	%>
	<div class="container">
		<form action="<%=request.getContextPath()%>/khach-hang" method="post">
			<input type="hidden" name="hanhDong" value="dangKy" />
			<h1 style="font-size: 50; color: red">ĐĂNG KÝ THÀNH VIÊN</h1>
			<table>
				<tbody>
					<tr>
						<td colspan='2'><b class="tieude">THÔNG TIN ĐĂNG NHẬP</b></td>
					</tr>
					<tr>
						<td>Tên Đăng Nhập:<span class="red">*</span></td>
						<td><input type="text" name="tenDangNhap" id="tenDangNhap"
							value="<%=tenDangNhap%>" required /></td>
					</tr>

					<tr>
						<td>Mật Khẩu<span class="red">*</span></td>
						<td><input type="password" name="matKhau" id="matKhau" /></td>
					</tr>
					<tr>
						<td>Nhập lại mật khẩu:<span class="red">*</span></td>
						<td><label for="idrepassword"><input type="password"
								name="repassword" id="idrepassword" /><span id="msg"
								class="red" onkeyup="passwordChecking()"></span></label></td>
					</tr>

					<td colspan="2" class="tieude"><b>THÔNG TIN CÁ NHÂN</b></td>
					<tr>
						<td>Họ Tên:<span class="red">*</span></td>
						<td><input type="text" name="hoten" id="idHoTen"
							value="<%=hoVaTen%>"></td>
					</tr>
					<tr>
						<td>Giới tính:</td>
						<td><select name="gioiTinh" id="gioiTinh">
								<option></option>
								<option value="Nam"
									<%=(gioiTinh.equals("Nam")) ? "selected='selected'" : ""%>>Nam</option>
								<option value="Nữ"
									<%=(gioiTinh.equals("Nữ")) ? "selected='selected'" : ""%>>Nữ</option>
								<option value="Khác"
									<%=(gioiTinh.equals("Khác")) ? "selected='selected'" : ""%>>Khác</option>
						</select></td>

					</tr>
					<tr>
						<td>Email<span class="red">*</span></td>
						<td><input type="email" name="email" id="email"></td>
					</tr>
					<tr>
						<td>NgaySinh</td>
						<td><input type="date" name="ngaySinh" id="NgaySimh" /></td>
					</tr>
					<tr>
						<td>Số điện thoại</td>
						<td><input type="tel" name="soDienThoai" id="SoDienThoai"
							value="<%=ngaySinh%>" /></td>
					</tr>

					<tr>
						<td><strong class="tieude"> ĐỊA CHỈ</strong></td>
						<td><input type="text" name="diaChi" id="diaChi"
							value="<%=diaChiKhachHang%>"></td>
					</tr>
					<tr>
						<td>Địa chỉ mua hàng</td>
						<td><input type="text" name="diaChiMuaHang"
							id="diaChiMuaHang" value="<%=diaChiMuaHang%>"></td>
					</tr>
					<tr>
						<td>Địa nhận hàng</td>
						<td><input type="text" name="diaChiNhanHang"
							id="diaChiNhanHang" value="<%=diaChiNhanHang%>"></td>
					</tr>
					<tr>
						<td>Đồng ý nhận email</td>
						<td><input type="checkbox" name="xacNhanQuyenNhanEmail"
							id="xacNhanQuyenNhanEmail" value="<%=dongYNhanMail%>" required /></td>
					</tr>

					<tr>
						<td colspan="2"><input type="reset" value="Reset"
							class="dangky"> <input type="submit" value="Đăng Ký"
							class="dangky" id="dangKy"></td>
					</tr>

				</tbody>
			</table>
		</form>
	</div>
	<script type="text/javascript">
		function passwordChecking() {
			password = document.getElementById("matKhau").value;
			passwordafter = document.getElementById("idrepassword").value;
			if (password !== passwordafter) {
				document.getElementById("msg").innerHTML = "Mật khẩu không khớp!";
				return false;
			} else {
				document.getElementById("msg").innerHTML = "";
				return true;
			}
		}
	</script>
	<%@include file="../footer.jsp"%>
</body>
</html>