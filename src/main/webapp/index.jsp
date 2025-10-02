<%@page import="model.KhachHang"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trang chủ</title>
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
</head>
</head>
<body>

	<!--  navbar -->
	<%@include file ="header.jsp" %>
	<!-- end navbar -->
	<!--  Page Content -->
	<div class="container">
		<div class="row">
			<!--  Left Mẹnu -->
			<div class="col-lg-3">
				<ul class="list-group">
					<li class="list-group-item list-group-item-action">Hàng hiệu</li>
					<li class="list-group-item list-group-item-action">Second Hand</li>
					<li class="list-group-item list-group-item-action">Siêu sale</li>
					<li class="list-group-item list-group-item-action">Hàng cao
						cấp</li>
					<li class="list-group-item list-group-item-action">Persional
						Designs</li>
				</ul>
			</div>
			<!--  End Leftmenu -->
			<!--  Right Menu -->
			<div class="col-lg-9">
				<div id="carouselExampleFade" class="carousel slide carousel-fade">
					<div class="carousel-inner">
						<div class="carousel-item active">
							<img src="picture/banner 1.jpg" class="d-block w-100" alt="..."
								height="300px">
						</div>
						<div class="carousel-item">
							<img src="picture/banner3.jpg" class="d-block w-100" alt="..."
								height="300px">
						</div>
						<div class="carousel-item">
							<img src="picture/banner2.jpg" class="d-block w-100" alt="..."
								height="300px">
						</div>
					</div>
					<button class="carousel-control-prev" type="button"
						data-bs-target="#carouselExampleFade" data-bs-slide="prev">
						<span class="carousel-control-prev-icon" aria-hidden="true"></span>
						<span class="visually-hidden">Previous</span>
					</button>
					<button class="carousel-control-next" type="button"
						data-bs-target="#carouselExampleFade" data-bs-slide="next">
						<span class="carousel-control-next-icon" aria-hidden="true"></span>
						<span class="visually-hidden">Next</span>
					</button>
				</div>
			</div>
			<!--  End Right Menu -->

		</div>
		<!--  Products -->
		<hr />
		<div class="row">
			<div class="col-12 col-sm-6 col-md-6 col-lg-3 mb-5 mr-5 px-8">
				<div class="card" style="width: 18rem;">
					<img src="picture/polo.jpg" class="card-img-top" alt="...">
					<div class="card-body">
						<h5 class="card-title">Polo Thanh Lịch</h5>
						<p class="card-text">"Áo polo cổ bẻ thời trang, chất liệu
							thoáng mát, form chuẩn tôn dáng – dễ dàng phối đồ cho mọi hoàn
							cảnh từ công sở đến dạo phố."</p>
					</div>
					<ul class="list-group list-group-flush">
						<li class="list-group-item"><b>10$</b></li>

					</ul>
					<div class="card-body">
						<a href="#" class="card-link">Xem chi tiết</a>
					</div>
				</div>
			</div>
			<div class="col-12 col-sm-6 col-md-6 col-lg-3 mb-5 mr-5 px-8">
				<div class="card" style="width: 18rem;">
					<img src="picture/suit.jpg" class="card-img-top" alt="...">
					<div class="card-body">
						<h5 class="card-title">Suit Sang Trọng</h5>
						<p class="card-text">"Áo suit lịch lãm với thiết kế tinh tế,
							chất vải cao cấp, form chuẩn tôn dáng – lựa chọn hoàn hảo cho
							công sở, sự kiện và những dịp quan trọng."</p>
					</div>
					<ul class="list-group list-group-flush">
						<li class="list-group-item"><b>50$</b></li>

					</ul>
					<div class="card-body">
						<a href="#" class="card-link">Xem chi tiết</a>
					</div>
				</div>
			</div>
			<div class="col-12 col-sm-6 col-md-6 col-lg-3 mb-5 px-8">
				<div class="card" style="width: 18rem;">
					<img src="picture/vay.jpg" class="card-img-top" alt="...">
					<div class="card-body">
						<h5 class="card-title">Váy Dạ Hội</h5>
						<p class="card-text">"Váy dạ hội sang trọng, thiết kế tinh
							xảo, tôn dáng quyến rũ với chất liệu cao cấp – giúp bạn tỏa sáng
							trong mọi bữa tiệc và sự kiện đặc biệt."</p>
					</div>
					<ul class="list-group list-group-flush">
						<li class="list-group-item"><b>40$</b></li>

					</ul>
					<div class="card-body">
						<a href="#" class="card-link">Xem chi tiết</a>
					</div>
				</div>
			</div>

			<div class="col-12 col-sm-6 col-md-6 col-lg-3 mb-5 mr-5 px-8">
				<div class="card" style="width: 18rem;">
					<img src="picture/quanau.jpg" class="card-img-top" alt="...">
					<div class="card-body">
						<h5 class="card-title">Quần Âu lịch lãm</h5>
						<p class="card-text">"Quần âu thiết kế chỉn chu, phom dáng
							đứng đắn, chất liệu cao cấp mềm mại – dễ dàng tạo điểm nhấn tinh
							tế cho phong cách hàng ngày hay môi trường chuyên nghiệp."</p>
					</div>
					<ul class="list-group list-group-flush">
						<li class="list-group-item"><b>69$</b></li>

					</ul>
					<div class="card-body">
						<a href="#" class="card-link">Xem chi tiết</a>
					</div>
				</div>
			</div>
		</div>
		<!--  End Products -->
		<!--  End Page Content -->
		<!-- footer -->
		<%@include file="footer.jsp" %>
	</div>
</body>
</html>