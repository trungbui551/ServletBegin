<%@page import="model.KhachHang"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<script
	src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.8/dist/umd/popper.min.js"
	integrity="sha384-I7E8VVD/ismYTF4hNIPjVp/Zjvgyol6VFvRkX/vR+Vc4jQkC+hVqc2pM8ODewa9r"
	crossorigin="anonymous"></script>
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/js/bootstrap.min.js"
	integrity="sha384-RuyvpeZCxMJCqVUGFI0Do1mQrods/hhxYlcVfGPOfQtPJh0JCw12tUAZ/Mv10S7D"
	crossorigin="anonymous"></script>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.6/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-4Q6Gf2aSP4eDXB8Miphtr37CMZZQ5oXLH2yaXMJ2w8e2ZtHTl7GptT4jmndRuHDT"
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

<meta charset="UTF-8">
<title>Đổi mật khẩu</title>
</head>
<body>
<jsp:include page="../header.jsp"></jsp:include>
	<%
	Object obj = session.getAttribute("khachHang");
	KhachHang kh = null;
	if (obj != null) {
		kh = (KhachHang) obj;
		if (kh == null) {
	%>
	<h1>Bạn chưa đăng nhâp vào hệ thống, vui lòng Đăng nhập</h1>
	<%
	} else {
	String baoloi = request.getAttribute("baoLoi") + "";
	if (baoloi.equals("null")) {
		baoloi = "";

	}
	%><div class="container">
		<form action="<%=request.getContextPath() %>/khach-hang" action="post">
		<input type = "hidden" name = "hanhDong" value = "doiMatKhau"/>
			<div class="mb-3">
				<label for="oldpassword" class="form-label">Mật khẩu cũ:</label> <input
					type="password" class="form-control" id="oldpassword"
					aria-describedby="oldpassword" name="oldpassword">

			</div>
			<div class="mb-3">
				<label for="newpassword" class="form-label">Nhập mật khẩu
					mới:</label> <input type="password" class="form-control" id="mewpassword"
					name="newpassword">
			</div>
			<div class="mb-3 ">
				<label for="newpassword" class="form-label">Nhập lại mật
					khẩu mới:</label> <input type="password" class="form-control"
					id="remewpassword" name="renewpassword">
					<span id="msg" class="red" onkeyup="passwordChecking()"></span>
			</div>
			<div>
				<span style="color: red"><%=baoloi%></span>
			</div>
			<button type="submit" class="btn btn-primary"onclick= "">Xác nhận</button>
		</form>
	</div>
	<%
	}
	}
	%>
<script>
function passwordChecking(){
	var matkhaumoi= document.getElementById("newpassword").value;
	var matkhaumoi1= document.getElementById("renewpassword").value;
	var msg=document.getElementById("msg").value;
	if (matkhaumoi.localeCompare(matkhaumoi1)==0){
		msg.innerHTML="Mật khẩu không khớp";
	}else{
		msg.innerHTML = "";
	}
	
}
</script>
<jsp:include page="../footer.jsp"></jsp:include>
</body>
</html>