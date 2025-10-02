package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.mysql.cj.x.protobuf.MysqlxPrepare.Prepare;

import model.KhachHang;

public class KhachHangDAO implements DAOinterface<KhachHang> {
	private ArrayList<KhachHang> data = new ArrayList<KhachHang>();

	@Override
	public ArrayList<KhachHang> selectAll() {
		ArrayList<KhachHang> data = new ArrayList<KhachHang>();
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT *FROM khachhang";
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();
			System.out.println("Ban da thuc thi: "+sql);
			while (rs.next()) {
				String makhachhang = rs.getString("makhachhang");
				String tendangnhap = rs.getString("tendangnhap");
				String matkhau = rs.getString("matkhau");
				String hovaten = rs.getString("hovaten");
				String gioitinh = rs.getString("gioitinh");
				String diachi = rs.getString("diachi");
				String diachinhanhang = rs.getString("diachinhanhang");
				String diachimuahang = rs.getString("diachimuahang");
				Date ngaysinh = rs.getDate("ngaysinh");
				String sodienthoai = rs.getString("sodienthoai");
				String email = rs.getString("email");
				boolean xacnhanquyennhanemail = rs.getBoolean("xacnhanquyennhanemail");
				KhachHang kh = new KhachHang(makhachhang, tendangnhap, matkhau, hovaten, gioitinh, diachi, diachinhanhang,
						diachimuahang, ngaysinh, sodienthoai, email, xacnhanquyennhanemail);
				data.add(kh);
			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}

	@Override
	public KhachHang selectById(KhachHang t) {
		KhachHang kh = new KhachHang();
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT *FROM khachhang WHERE makhachhang=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaKhachHang());
			ResultSet rs = st.executeQuery();
			System.out.println("Ban da thuc thi: "+sql);
			while (rs.next()) {
				String makhachhang = rs.getString("makhachhang");
				String tendangnhap = rs.getString("tendangnhap");
				String matkhau = rs.getString("matkhau");
				String hovaten = rs.getString("hovaten");
				String gioitinh = rs.getString("gioitinh");
				String diachi = rs.getString("diachi");
				String diachinhanhang = rs.getString("diachinhanhang");
				String diachimuahang = rs.getString("diachimuahang");
				Date ngaysinh = rs.getDate("ngaysinh");
				String sodienthoai = rs.getString("sodienthoai");
				String email = rs.getString("email");
				boolean xacnhanquyennhanemail = rs.getBoolean("xacnhanquyennhanemail");
				int maXacThuc = rs.getInt("maxacthuc");
				Date thoiGianXacThuc = rs.getDate("thoigianxacthuc");
				boolean daXacThuc = rs.getBoolean("daxacthuc");
				
				kh = new KhachHang(makhachhang, tendangnhap, matkhau, hovaten, gioitinh, diachi, diachinhanhang,
						diachimuahang, ngaysinh, sodienthoai, email, xacnhanquyennhanemail,maXacThuc,thoiGianXacThuc, daXacThuc);

			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return kh;
	}

	@Override
	public int insertAll(ArrayList<KhachHang> t) {
		int dem = 0;
		for (KhachHang khachHang : t) {
			dem += insert(khachHang);

		}
		return dem;
	}

	@Override
	public int insert(KhachHang t) {
		int dem = 0 ; 
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "INSERT INTO khachhang (makhachhang, tendangnhap , matkhau, hovaten , gioitinh, diachi, diachinhanhang, diachimuahang, ngaysinh, sodienthoai, email , xacnhanquyennhanemail) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaKhachHang());
			st.setString(2, t.getTenDangNhap());
			st.setString(3, t.getMatKhau());
			st.setString(4, t.getHoVaTen());
			st.setString(5, t.getGioiTinh());
			st.setString(6, t.getDiaChi());
			st.setString (7,t.getDiaChiNhanHang());
			st.setString (8, t.getDiaChiMuaHang());
			st.setDate(9, t.getNgaySinh());
			st.setString(10, t.getSoDienThoai());
			st.setString(11, t.getEmail());
			st.setBoolean(12, t.getXacNhanQuyenNhanEmail());
			dem = st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}

	@Override
	public int delete(KhachHang t) {
		int dem = 0 ;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "DELETE from khachhang WHERE makhachhang =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaKhachHang());
			dem= st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dem;
	}

	@Override
	public int deleteAll(ArrayList<KhachHang> t) {
		int dem = 0;
		for (KhachHang khachHang : t) {
			dem += this.delete(khachHang);

		}
		return dem;
	}

	@Override
	public int update(KhachHang t) {
		int dem = 0 ; 
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "UPDATE khachhang SET hovaten=?, gioitinh=?, diachi=? , diachinhanhang=?, diachimuahang=?, ngaysinh=?, sodienthoai=?, email=?, xacnhanquyennhanemail=? WHERE makhachhang= ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(10, t.getMaKhachHang());
			
			st.setString(1, t.getHoVaTen());
			st.setString(2, t.getGioiTinh());
			st.setString(3, t.getDiaChi());
			st.setString (4,t.getDiaChiNhanHang());
			st.setString (5, t.getDiaChiMuaHang());
			st.setDate(6, t.getNgaySinh());
			st.setString(7, t.getSoDienThoai());
			st.setString(8, t.getEmail());
			st.setBoolean(9, t.getXacNhanQuyenNhanEmail());
			dem = st.executeUpdate();
			JDBCUtil.closeConnection(con);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}
	public int updateVerifyInfo(KhachHang t) {
		int dem = 0 ; 
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "UPDATE khachhang SET maxacthuc=?, thoigianxacthuc=?, daxacthuc=? WHERE makhachhang= ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setInt(1, t.getMaXacThuc());
			
			st.setDate(2, t.getThoiGianXacThuc());
			st.setBoolean(3, t.isDaXacThuc());
			st.setString ( 4, t.getMaKhachHang());
			dem+= st.executeUpdate();
			JDBCUtil.closeConnection(con);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}
	public KhachHang selectByUserNameAndPassword(String tenDangNhap, String password) {
		KhachHang kh = null;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT * FROM khachhang WHERE tendangnhap =? AND matkhau=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1,tenDangNhap );
			st.setString(2,password );
			ResultSet rs = st.executeQuery();
			while(rs.next()){
				String makhachhang = rs.getString("makhachhang");
				String tendangnhap = rs.getString("tendangnhap");
				String matkhau = rs.getString("matkhau");
				String hovaten = rs.getString("hovaten");
				String gioitinh = rs.getString("gioitinh");
				String diachi = rs.getString("diachi");
				String diachinhanhang = rs.getString("diachinhanhang");
				String diachimuahang = rs.getString("diachimuahang");
				Date ngaysinh = rs.getDate("ngaysinh");
				String sodienthoai = rs.getString("sodienthoai");
				String email = rs.getString("email");
				int maXacThuc = rs.getInt("maxacthuc");
				Date thoiGianXacThuc = rs.getDate("thoigianxacthuc");
				boolean daXacThuc = rs.getBoolean("daxacthuc");
				boolean xacnhanquyennhanemail = rs.getBoolean("xacnhanquyennhanemail");
				kh = new KhachHang(makhachhang, tendangnhap, matkhau, hovaten, gioitinh, diachi, diachinhanhang,
						diachimuahang, ngaysinh, sodienthoai, email, xacnhanquyennhanemail,maXacThuc, thoiGianXacThuc, daXacThuc);

			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return kh;
	}
	public static void main(String[] args) {
		KhachHangDAO khd = new KhachHangDAO();
		KhachHang kh = new KhachHang();
		kh.setMaKhachHang("1");
		System.out.println(khd.selectById(kh));
	}

	public boolean kiemTraTenDangNhap(String tenDangNhap) {
		boolean ketQua = false;
		try {
			// Bước 1: tạo kết nối đến CSDL
			Connection con = JDBCUtil.getConnection();

			// Bước 2: tạo ra đối tượng statement
			String sql = "SELECT * FROM khachhang WHERE tenDangNhap=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, tenDangNhap);

			// Bước 3: thực thi câu lệnh SQL
			System.out.println(sql);
			ResultSet rs = st.executeQuery();

			// Bước 4:
			while (rs.next()) {
				ketQua = true;
			}

			// Bước 5:
			JDBCUtil.closeConnection(con);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return ketQua;
	}

	public boolean changePassWord(KhachHang khachhang) {
		int ketQua  = 0;
		try {
			Connection con  = JDBCUtil.getConnection();
			String url = "UPDATE khachhang SET matkhau= ? WHERE makhachhang =? ";
			PreparedStatement st = con.prepareStatement(url);
			st.setString(1, khachhang.getMatKhau());
			st.setString (2, khachhang.getMaKhachHang());

			ketQua = st.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ketQua>0;
	}

}
