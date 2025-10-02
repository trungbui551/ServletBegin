<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% String thongBao = request.getAttribute("baoLoi")+"";
thongBao = thongBao.equals("null")?"":thongBao;
%>
</body>
<h1><%=thongBao %></h1>
</html>