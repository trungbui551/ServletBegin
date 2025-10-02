package controller;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.sql.Date;
import java.util.Calendar;
import java.util.Random;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import database.KhachHangDAO;
import model.KhachHang;
import util.Email;
import util.SoNgauNhien;
import util.mahoa;

/**
 * Servlet implementation class KhachHangController
 */
@WebServlet("/khach-hang")
public class KhachHangController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public KhachHangController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String hanhDong  = request.getParameter("hanhDong");
		if (hanhDong== null) {
			response.sendRedirect("index.jsp"); // hoặc trang mặc định
		    return;
		}
		if (hanhDong.equals("dangNhap")) {
			dangNhap(request, response);
		}else if (hanhDong.equals("dangXuat")) {
			dangXuat(request, response);
		}else if (hanhDong.equals("dangKy")) {
			dangKy(request, response);
		}else if (hanhDong.equals("doiMatKhau")) {
			doiMatKhau(request, response);
		}else if (hanhDong.equals("thayDoiThongTin" )) {
			thayDoiThongTin(request, response);
		}else if (hanhDong.equals("xac-thuc")) {
			xacThuc(request, response);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");
		doGet(request, response);
	}
	public void dangNhap(HttpServletRequest request, HttpServletResponse response) {
		try {
			String tenDangNhap = request.getParameter("tenDangNhap");
			String password = request.getParameter("password");
			password= mahoa.toSHAI(password);
			KhachHangDAO khd = new KhachHangDAO();
			KhachHang kh = khd.selectByUserNameAndPassword(tenDangNhap, password);
			String url="";
			if (kh!= null) {
				HttpSession	session = request.getSession();
				if(kh.isDaXacThuc()) {
					session.setAttribute("khachHang", kh);
					url = "/index.jsp";
					System.out.println(kh.toString());
				}else {
					request.setAttribute("baoLoi", "Vui lòng kiểm tra gmail để xác thực tài khoản trước khi đăng nhập!");
					url = "/khachhang/dangnhap.jsp";
				}
				
			}else {
				System.out.println("----------");
				request.setAttribute("baoLoi", "Tên đăng nhập hoặc tài khoản không đúng");
				url = "/khachhang/dangnhap.jsp";
			}
			RequestDispatcher rd = getServletContext().getRequestDispatcher(url);
			rd.forward(request, response);
		} catch (ServletException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void dangXuat (HttpServletRequest request, HttpServletResponse response) {
		try {
			HttpSession session = request.getSession();
			// hủy bỏ session 
			session.invalidate();
			String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
			+ request.getContextPath();
			response.sendRedirect(url+"/index.jsp");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
public void dangKy(HttpServletRequest request, HttpServletResponse response) {
	try {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");
		String tenDangNhap = request.getParameter("tenDangNhap");
		String matKhau = request.getParameter("matKhau");

		String email = request.getParameter("email");
		String hoTen = request.getParameter("hoten");
		String gioiTinh = request.getParameter("gioiTinh");
		String ngaySinh = request.getParameter("ngaySinh");
		String soDienThoai = request.getParameter("soDienThoai");
		String diaChi = request.getParameter("diaChi");
		String diaChiMuaHang = request.getParameter("diaChiMuaHang");
		String diaChiNhanHang = request.getParameter("diaChiNhanHang");
		String xacNhanQuyenNhanEmail = request.getParameter("xacNhanQuyenNhanEmail");
		matKhau = mahoa.toSHAI(matKhau);
		request.setAttribute("tenDangNhap", tenDangNhap);		
		request.setAttribute("hoVaTen", hoTen);
		request.setAttribute("gioiTinh", gioiTinh);
		request.setAttribute("ngaySinh", ngaySinh);
		request.setAttribute("diaChiKhachHang", diaChi);
		request.setAttribute("diaChiMuaHang", diaChiMuaHang);
		request.setAttribute("diaChiNhanHang", diaChiNhanHang);
		request.setAttribute("dienThoai", soDienThoai);
		request.setAttribute("dongYNhanMail", xacNhanQuyenNhanEmail);
		String url = "";
		
		String baoLoi = "";
		KhachHangDAO khachHangDAO = new KhachHangDAO();

		if(khachHangDAO.kiemTraTenDangNhap(tenDangNhap)) {
			baoLoi +="Tên đăng nhập đã tồn tại, vui lòng chọn tên đăng nhập khác.<br/>";
		}
		
		
		
		request.setAttribute("baoLoi", baoLoi);
		
		
		if(baoLoi.length()>0) {
			url = "/khachhang/dangky.jsp";
		}else {
			Random rd = new Random();
			String maKhachHang = System.currentTimeMillis() + rd.nextInt(1000) +"";
			KhachHang kh = new KhachHang(maKhachHang, tenDangNhap, matKhau, hoTen, gioiTinh, diaChi, diaChiNhanHang, diaChiMuaHang, Date.valueOf(ngaySinh), soDienThoai, email, xacNhanQuyenNhanEmail!=null);
		
			if(khachHangDAO.insert(kh)>0) {
				//day so xac thuc 
				int  daySoXacThuc = SoNgauNhien.getSoNgauNhien();
				// quy dinh thoi gian hieu luc
				Date today = new Date(new java.util.Date().getTime());
				Calendar c =  Calendar.getInstance();
				c.setTime(today);
				c.add(Calendar.MINUTE, 1);
				Date thoGianHieuLucXacThuc = new Date(c.getTimeInMillis());

				// Trang thai xac thuc = false		 			
				boolean trangThaiXacThuc = false;
				kh.setMaXacThuc(daySoXacThuc);
				kh.setThoiGianXacThuc(thoGianHieuLucXacThuc);
				kh.setDaXacThuc(trangThaiXacThuc);
				System.out.println("da chay vao day");
				if (khachHangDAO.updateVerifyInfo(kh)>0) {
					System.out.println("sssss--------------------");
					// gui Email cho khach hang
					Email e = new Email();
					e.sendEmail(kh.getEmail(), "Xin mời xác thực tài khoản!", getNoiDung(kh));
				}
			}
			url = "/khachhang/thanhcong.jsp";
		}
		RequestDispatcher rd = getServletContext().getRequestDispatcher(url);
		rd.forward(request, response);
	} catch (UnsupportedEncodingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (ServletException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}

private void xacThuc(HttpServletRequest request, HttpServletResponse response) {
	try {
		String maKhachHang = request.getParameter("maKhachHang");
		String maXacThuc = request.getParameter("maXacThuc");
		int maXacThucTaiKhoan = Integer.parseInt(maXacThuc);
		KhachHangDAO khachHangDAO = new KhachHangDAO();
		
		KhachHang kh = new KhachHang();
		kh.setMaKhachHang(maKhachHang);
		KhachHang khachHang = khachHangDAO.selectById(kh);
		
		String msg = "";
		if (khachHang != null) {
			// Kiem tra ma xac thuc co giong nhau hay khong? // Kiem tra xem ma xac thuc con hieu luc hay khong?
			if(khachHang.getMaXacThuc()==maXacThucTaiKhoan) {
				// Thanh Cong
				khachHang.setDaXacThuc(true);
				khachHangDAO.updateVerifyInfo(khachHang);
				msg ="Xác thực thành công!";
			}else {
				// That Bai
				msg ="Xác thực không thành công!";
			}
		}else {
			msg ="Tài khoản không tồn tại!";
		}
		String url = "/khachhang/thongbao.jsp";
		request.setAttribute("baoLoi", msg);
		RequestDispatcher rd = getServletContext().getRequestDispatcher(url);
		rd.forward(request, response);
	} catch (ServletException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}}
public void doiMatKhau(HttpServletRequest request, HttpServletResponse response) {
	try {
		String matkhaucu = request.getParameter("oldpassword");
		String matkhaumoi = request.getParameter("newpassword");
		String matkhaumoinhaplai= request.getParameter("renewpassword");
		String makhaucu_sha1 = mahoa.toSHAI(matkhaucu);
		
		String url = "/khachhang/doimatkhau.jsp";
		String baoloi = "";
		HttpSession session = request.getSession();
		Object obj = session.getAttribute("khachHang");
		KhachHang khachhang = null ;
		if (obj!=null)
			khachhang = (KhachHang)obj;
		if (khachhang == null) {
			baoloi = "bạn chưa đăng nhập vào hệ thống";
			
		}
		else if (matkhaumoi.equals(matkhaucu)) {
			baoloi = "Vui lòng nhập mật khẩu mới khác so với mật khẩu cũ";
		}
		else {
			String matkhaumoi_sha1 = mahoa.toSHAI(matkhaumoi);
			khachhang.setMatKhau(matkhaumoi_sha1);
			KhachHangDAO khd = new KhachHangDAO();
			if (khd.changePassWord(khachhang)) {
				baoloi = "Đã thay đổi mật khẩu thành công";
				url = "/khachhang/thaydoimatkhauthanhcong.jsp";
			}else {
				baoloi= "Không thể thay đổi mật khẩu";
			}
			
		}
		request.setAttribute("baoLoi", baoloi);
		RequestDispatcher rd = getServletContext().getRequestDispatcher(url);
		rd.forward(request, response);
	} catch (ServletException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public void thayDoiThongTin(HttpServletRequest request, HttpServletResponse response) {
	try {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html;charset=UTF-8");

		String email = request.getParameter("email");
		String hoTen = request.getParameter("hoten");
		String gioiTinh = request.getParameter("gioiTinh");
		String ngaySinh = request.getParameter("ngaySinh");
		String soDienThoai = request.getParameter("soDienThoai");
		String diaChi = request.getParameter("diaChi");
		String diaChiMuaHang = request.getParameter("diaChiMuaHang");
		String diaChiNhanHang = request.getParameter("diaChiNhanHang");
		String xacNhanQuyenNhanEmail = request.getParameter("xacNhanQuyenNhanEmail");

		request.setAttribute("email", email);
		request.setAttribute("hoVaTen", hoTen);
		request.setAttribute("gioiTinh", gioiTinh);
		request.setAttribute("ngaySinh", ngaySinh);
		request.setAttribute("diaChiKhachHang", diaChi);
		request.setAttribute("diaChiMuaHang", diaChiMuaHang);
		request.setAttribute("diaChiNhanHang", diaChiNhanHang);
		request.setAttribute("dienThoai", soDienThoai);
		request.setAttribute("dongYNhanMail", xacNhanQuyenNhanEmail);
		String url = "";
		
		String baoLoi = "";
		KhachHangDAO khachHangDao = new KhachHangDAO();
		request.setAttribute("baoLoi", baoLoi);
		if (baoLoi.length()>0) {
			url = "/khachhang/thaydoithongtin.jsp";
		}else {
			Object obj = request.getSession().getAttribute("khachHang");
			KhachHang khachHang = null;
			if (obj != null ) {
				khachHang = (KhachHang) obj ;
			}
			if (khachHang!= null) {
				String maKhachHang = khachHang.getMaKhachHang();
				KhachHang kh = new KhachHang(khachHang.getMaKhachHang(), "", "", hoTen, gioiTinh, diaChi, diaChiNhanHang, diaChiMuaHang, khachHang.getNgaySinh(), soDienThoai, email, khachHang.getXacNhanQuyenNhanEmail());
				khachHangDao.update(kh);
				KhachHang kh2 = khachHangDao.selectById(kh);
				request.getSession().setAttribute("khachHang", kh2);
				url = "/khachhang/thanhcong.jsp";
			}
		}
		RequestDispatcher rq = request.getServletContext().getRequestDispatcher(url);
		rq.forward(request, response);
	} catch (UnsupportedEncodingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (ServletException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	} catch (IOException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
public static String getNoiDung(KhachHang kh) {
	String link = "http://localhost:8080/bai4_bootstrap/khach-hang?hanhDong=xac-thuc&maKhachHang="+kh.getMaKhachHang()+"&maXacThuc="+kh.getMaXacThuc();
	String noiDung = "<p>TITV.vn xin ch&agrave;o bạn <strong>"+kh.getHoVaTen()+"</strong>,</p>\r\n"
			+ "<p>Vui l&ograve;ng x&aacute;c thực t&agrave;i khoản của bạn bằng c&aacute;ch nhập m&atilde; <strong>"+kh.getMaXacThuc()+"</strong>, hoặc click trực tiếp v&agrave;o đường link sau đ&acirc;y:</p>\r\n"
			+ "<p><a href=\""+link+"\">"+link+"</a></p>\r\n"
			+ "<p>Đ&acirc;y l&agrave; email tự động, vui l&ograve;ng kh&ocirc;ng phản hồi email n&agrave;y.</p>\r\n"
			+ "<p>Tr&acirc;n trọng cảm ơn.</p>";
	return noiDung;
}
}
