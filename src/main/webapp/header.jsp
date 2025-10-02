<%@page import="model.KhachHang"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<nav class="navbar navbar-expand-lg bg-body-tertiary">
		<div class="container-fluid">
			<a class="navbar-brand" href="#"> <img
				src="<%=request.getContextPath()%>/picture/logo.jpg"
				alt="Logo" height="24" class="d-inline-block align-text-top">
				TrungLoyal
			</a>
			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent"
				aria-controls="navbarSupportedContent" aria-expanded="false"
				aria-label="Toggle navigation">
				<span class="navbar-toggler-icon"></span>
			</button>
			<div class="collapse navbar-collapse" id="navbarSupportedContent">
				<ul class="navbar-nav me-auto mb-2 mb-lg-0">
					<li class="nav-item"><a class="nav-link active"
						aria-current="page" href="#">Trang chủ</a></li>
					<li class="nav-item"><a class="nav-link" href="#">Xu Hướng</a></li>
					<li class="nav-item dropdown"><a
						class="nav-link dropdown-toggle" href="#" role="button"
						data-bs-toggle="dropdown" aria-expanded="false"> Thể Loại</a>
						<ul class="dropdown-menu">
							<li><a class="dropdown-item" href="#">Quần Jeans</a></li>
							<li><a class="dropdown-item" href="#">Áo Polo</a></li>
							<li><hr class="dropdown-divider"></li>
							<li><a class="dropdown-item" href="#">Vest </a></li>
						</ul></li>
					<li class="nav-item"><a class="nav-link disabled"
						aria-disabled="true">Hết Hàng</a></li>
				</ul>
				<form class="d-flex" role="search">
					<input class="form-control me-2" type="search" placeholder="Nhập.."
						aria-label="Search">
					<button class="btn btn-outline-success" type="submit" id="submit">Tìm
						kiếm</button>
						<%
						Object obj = session.getAttribute("khachHang");
						KhachHang kh = null;
						if(obj!= null)
							kh = (KhachHang) obj;
							
						
						if (kh == null){%>
							<a class="btn btn-primary" style="white-space: nowrap;"
						href="<%=request.getContextPath() %>/khachhang/dangnhap.jsp"> Đăng nhập </a>
						<%}else{
						String tenTaiKhoan = kh.getHoVaTen();%>
							
							<ul class="navbar-nav me-auto mb-2 mb-lg-0 bg-infor ">
						<li class="nav-item dropdown dropstart"><a
							class="nav-link dropdown-toggle" href="#" role="button"
							data-bs-toggle="dropdown" aria-expanded="false"> Tài khoản</a>
							<ul class="dropdown-menu">
								<li><a class="dropdown-item" href="#">Đơn hàng của tôi</a></li>
								<li><a class="dropdown-item" href="#">Thông báo</a></li>
								<li><a class="dropdown-item" href="khachhang/thaydoithongtinkhachhang.jsp">Thay đổi thông tin</a></li>
								<li><a class="dropdown-item" href="khachhang/doimatkhau.jsp">Đổi mật khẩu</a></li>
								<li><hr class="dropdown-divider"></li>
								<li><a class="dropdown-item" href="khach-hang?hanhDong=dangXuat">Thoát tài khoản</a></li>
							</ul></li>
					</ul><label for ="submit"><%=tenTaiKhoan %></label>
					<% } %>
						
						
						
				
				</form>
			</div>
		</div>
	</nav>