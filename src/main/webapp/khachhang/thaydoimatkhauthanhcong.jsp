<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Thành công</title>
<head>
  <style>
    body {
      margin: 0;
      padding: 0;
      background: #0f0f0f;
      color: #00ffe7;
      font-family: 'Orbitron', sans-serif;
      display: flex;
      justify-content: center;
      align-items: center;
      height: 100vh;
      overflow: hidden;
    }

    h1 {
      font-size: 2.5em;
      text-align: center;
      text-shadow: 0 0 5px #00ffe7, 0 0 10px #00ffe7, 0 0 20px #00ffe7;
      animation: flicker 2s infinite;
    }

    @keyframes flicker {
      0%, 19%, 21%, 23%, 25%, 54%, 56%, 100% {
        opacity: 1;
      }
      20%, 24%, 55% {
        opacity: 0.3;
      }
    }

    /* Hiệu ứng đường viền ánh sáng động */
    body::before {
      content: '';
      position: absolute;
      top: -50%;
      left: -50%;
      width: 200%;
      height: 200%;
      background: linear-gradient(120deg, #00ffe7, #0066ff, #00ffe7);
      animation: rotate 10s linear infinite;
      z-index: 0;
      opacity: 0.05;
    }

    @keyframes rotate {
      0% {
        transform: rotate(0deg);
      }
      100% {
        transform: rotate(360deg);
      }
    }

    h1 {
      position: relative;
      z-index: 1;
    }

    /* Import font Orbitron nếu bạn dùng online */
    @import url('https://fonts.googleapis.com/css2?family=Orbitron:wght@500&display=swap');
  </style>
</head>

</head>
<body>
<h1>Thay đổi mật khẩu thành công!</h1>
<script>
		setTimeout(function() {
			window.location.href = 'dangnhap.jsp';
		}, 3000);
	</script>
</body>
</html>