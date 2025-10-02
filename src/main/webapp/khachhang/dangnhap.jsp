<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Đăng Nhập</title>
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
</head>
<body>
<%
String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
		+ request.getContextPath();
%>
	<!-- Section: Design Block -->

	<section class="text-center">
		<!-- Background image -->
		<div class="p-5 bg-image"
			style="background-image: url('https://mdbootstrap.com/img/new/textures/full/171.jpg'); height: 300px;">
			<img src="<%=url %>/picture/loginbg.jpg" class="d-block w-100" alt="..."
				height="300px" />
		</div>
		<!-- Background image -->

		<div class="card mx-4 mx-md-5 shadow-5-strong bg-body-tertiary"
			style="margin-top: -100px; backdrop-filter: blur(30px);">
			<div class="card-body py-5 px-md-5">

				<div class="row d-flex justify-content-center">
					<div class="col-lg-8">
						<h2 class="fw-bold mb-5">Sign up now</h2>
					
						<%
						String baoLoi = request.getAttribute("baoLoi") + "";
						if (baoLoi.equals("null")) {
							baoLoi = "";
						}
						%>
							<div class ="form-control"><%=baoLoi %></div>
						<form action="<%=request.getContextPath() %>/khach-hang" method="post">
						<input type = "hidden" name = "hanhDong" value = "dangNhap"/>
							<!-- 2 column grid layout with text inputs for the first and last names -->

							<!-- Email input -->
							<div data-mdb-input-init class="form-outline mb-4">
								<label class="form-label" for="tenDangNhap">Tên Đăng
									Nhập</label> <input type="text" id="tenDangNhap" name="tenDangNhap"
									class="form-control" />
							</div>

							<!-- Password input -->
							<div data-mdb-input-init class="form-outline mb-4">
								<label class="form-label" for="password">Mật Khẩu</label> <input
									type="password" id="password" class="form-control"
									name="password" />
							</div>

							<!-- Checkbox -->
							<div class="form-control">
								<a href="<%=request.getContextPath() %>/khachhang/dangky.jsp">Bạn chưa có tài khoản?</a>
							</div>

							<!-- Submit button -->
							<button type="submit" data-mdb-button-init data-mdb-ripple-init
								class="btn btn-primary btn-block mb-4">Sign up</button>

							<!-- Register buttons -->

						</form>
					</div>
				</div>
			</div>
		</div>
	</section>

	<!-- Section: Design Block -->
</body>
</html>