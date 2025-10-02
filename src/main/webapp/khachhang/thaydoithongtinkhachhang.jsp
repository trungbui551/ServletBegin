<%@page import="model.KhachHang"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thay đổi thông tin</title>
<style>
body {
	background: linear-gradient(to right, #ffecd2, #fcb69f);
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
	padding: 20px;
	margin: 0;
}

h1 {
	text-align: center;
	color: #ff4e50;
	font-size: 40px;
	margin-bottom: 30px;
	animation: fadeInDown 1s ease-in-out;
}

form {
	background-color: white;
	max-width: 700px;
	margin: auto;
	padding: 30px;
	border-radius: 20px;
	box-shadow: 0 8px 25px rgba(0, 0, 0, 0.15);
	animation: fadeInUp 1s ease-in-out;
}

table {
	width: 100%;
	border-spacing: 15px;
}

td {
	padding: 5px;
}

input[type="text"], input[type="password"], input[type="email"], input[type="tel"],
	input[type="date"], select {
	width: 100%;
	padding: 10px;
	border: 1px solid #ccc;
	border-radius: 12px;
	transition: all 0.3s ease-in-out;
}

input[type="text"]:focus, input[type="password"]:focus, input[type="email"]:focus,
	input[type="tel"]:focus, input[type="date"]:focus, select:focus {
	border-color: #fcb69f;
	box-shadow: 0 0 5px rgba(255, 105, 135, 0.5);
	outline: none;
}

.tieude {
	font-size: 18px;
	color: #ff4e50;
	text-transform: uppercase;
	display: block;
	margin-top: 20px;
	margin-bottom: 10px;
}

.red {
	color: red;
	font-weight: bold;
}

.dangky {
	background-color: #ff6f61;
	color: white;
	padding: 10px 20px;
	border: none;
	border-radius: 10px;
	margin-right: 10px;
	cursor: pointer;
	font-weight: bold;
	transition: background-color 0.3s ease;
}

.dangky:hover {
	background-color: #e8505b;
}

#msg {
	display: inline-block;
	margin-left: 10px;
	font-size: 0.9em;
}

@
keyframes fadeInDown {from { opacity:0;
	transform: translateY(-20px);
}

to {
	opacity: 1;
	transform: translateY(0);
}

}
@
keyframes fadeInUp {from { opacity:0;
	transform: translateY(20px);
}

to {
	opacity: 1;
	transform: translateY(0);
}
}
</style>

</head>
<body>
	<%
	Object obj = session.getAttribute("khachHang");
	KhachHang kh = null;
	if (obj != null)
		kh = (KhachHang) obj;
	if (kh == null) {
	%>
	<h1>Bạn chưa đăng nhập. Vui lòng quay lại trang chủ</h1>
	<%
	} else {
	String baoLoi = request.getAttribute("baoLoi") + "";
	baoLoi = (baoLoi.equals("null")) ? "" : baoLoi;
	String hoVaTen = kh.getHoVaTen();
	String gioiTinh = kh.getGioiTinh();
	String email = kh.getEmail();
	String soDienThoai = kh.getSoDienThoai();
	String ngaySinh = kh.getNgaySinh().toString();
	String diaChiKhachHang = kh.getDiaChi();
	String diaChiMuaHang = kh.getDiaChiMuaHang();
	String diaChiNhanHang = kh.getDiaChiNhanHang();
	boolean dongYNhanMail = kh.getXacNhanQuyenNhanEmail();
	%>
	<form action="<%=request.getContextPath() %>/khach-hang" method="post">
	<input type = "hidden" name = "hanhDong" value = "thayDoiThongTin">
		<h1 style="font-size: 50; color: red">Thay đổi thông tin</h1>
		<table>
			<tbody>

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
					<td><input type="email" name="email" id="email" value ="<%=email%>"></td>
				</tr>
				<tr>
					<td>NgaySinh</td>
					<td><input type="date" name="ngaySinh" id="NgaySimh" value ="<%=ngaySinh %>" /></td>
				</tr>
				<tr>
					<td>Số điện thoại</td>
					<td><input type="tel" name="soDienThoai" id="SoDienThoai"
						value="<%=soDienThoai%>" /></td>
				</tr>

				<tr>
					<td><strong class="tieude"> ĐỊA CHỈ</strong></td>
					<td><input type="text" name="diaChi" id="diaChi"
						value="<%=diaChiKhachHang%>"></td>
				</tr>
				<tr>
					<td>Địa chỉ mua hàng</td>
					<td><input type="text" name="diaChiMuaHang" id="diaChiMuaHang"
						value="<%=diaChiMuaHang%>"></td>
				</tr>
				<tr>
					<td>Địa nhận hàng</td>
					<td><input type="text" name="diaChiNhanHang"
						id="diaChiNhanHang" value="<%=diaChiNhanHang%>"></td>
				</tr>
				<tr>
					<td>Đồng ý nhận email</td>
					<td><input type="checkbox" name="xacNhanQuyenNhanEmail"
						id="xacNhanQuyenNhanEmail" <%=(dongYNhanMail?"checked":"")%> /></td>
				</tr>

				<tr>
					<td colspan="2"><input type="reset" value="Reset"
						class="dangky"> <input type="submit" value="Xác Nhận"
						class="dangky" id="dangKy"></td>
				</tr>

			</tbody>
		</table>
	</form>
	<%
	}
	%>


</body>
</html>