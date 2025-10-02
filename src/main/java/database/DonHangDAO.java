package database;

import java.awt.print.Printable;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.DonHang;
import model.KhachHang;

public class DonHangDAO implements DAOinterface<DonHang> {

	@Override
	public ArrayList<DonHang> selectAll() {
		ArrayList<DonHang> data = new ArrayList<DonHang>();
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT * FROM donhang";
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String maDonHang = rs.getString("madonhang");
				String maKhachHang = rs.getString("makhachhang");
				String diaChiNguoiMua = rs.getString("diachinguoimua");
				String diaChiNguoiNhan = rs.getString("diachinguoinhanhang");
				String trangThai = rs.getString("trangthai");
				String hinhThucThanhToan = rs.getString("hinhthucthanhtoan");
				String trangThaiThanhToan = rs.getString("trangthaithanhtoan");
				double soTienThanhToan = rs.getDouble("sotienthanhtoan");
				double soTienDaThanhToan = rs.getDouble("sotiendathanhtoan");
				double soTienConThieu = rs.getDouble("sotienconthieu");
				Date ngayDatHang = rs.getDate("ngaydathang");
				Date ngayGiaoHang = rs.getDate("ngaygiaohang");
				KhachHangDAO kh = new KhachHangDAO();
				KhachHang khachhang1 = new KhachHang();
				khachhang1.setMaKhachHang(maKhachHang);
				KhachHang khachhang = kh.selectById(khachhang1);
				DonHang donHang = new DonHang(maDonHang, khachhang, diaChiNguoiMua, diaChiNguoiNhan, trangThai,
						hinhThucThanhToan, trangThaiThanhToan, soTienThanhToan, soTienDaThanhToan, soTienConThieu,
						ngayDatHang, ngayGiaoHang);
				data.add(donHang);
			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	@Override
	public DonHang selectById(DonHang t) {
		DonHang donHang = new DonHang();
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT *FROM donhang WHERE madonhang=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaDonHang());
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String maDonHang = rs.getString("madonhang");
				String maKhachHang = rs.getString("makhachhang");
				String diaChiNguoiMua = rs.getString("diachinguoimua");
				String diaChiNguoiNhan = rs.getString("diachinguoinhanhang");
				String trangThai = rs.getString("trangthai");
				String hinhThucThanhToan = rs.getString("hinhthucthanhtoan");
				String trangThaiThanhToan = rs.getString("trangthaithanhtoan");
				double soTienThanhToan = rs.getDouble("sotienthanhtoan");
				double soTienDaThanhToan = rs.getDouble("sotiendathanhtoan");
				double soTienConThieu = rs.getDouble("sotienconthieu");
				Date ngayDatHang = rs.getDate("ngaydathang");
				Date ngayGiaoHang = rs.getDate("ngaygiaohang");
				KhachHangDAO kh = new KhachHangDAO();
				KhachHang khachhang1 = new KhachHang();
				khachhang1.setMaKhachHang(maKhachHang);
				KhachHang khachhang = kh.selectById(khachhang1);
				donHang = new DonHang(maDonHang, khachhang, diaChiNguoiMua, diaChiNguoiNhan, trangThai,
						hinhThucThanhToan, trangThaiThanhToan, soTienThanhToan, soTienDaThanhToan, soTienConThieu,
						ngayDatHang, ngayGiaoHang);

			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return donHang;
	}

	@Override
	public int insert(DonHang t) {
		int dem = 0;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "INSERT INTO donhang(madonhang,makhachhang,diachinguoimua,diachinguoinhanhang,trangthai,hinhthucthanhtoan,trangthaithanhtoan,sotienthanhtoan,sotiendathanhtoan,sotienconthieu,ngaydathang,ngaygiaohang) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaDonHang());
			st.setString(2, t.getKhachHang().getMaKhachHang());
			st.setString(3, t.getDiaChiNguoiMua());
			st.setString(4, t.getDiaChiNguoiNhanHang());
			st.setString(5, t.getTrangThai());
			st.setString(6, t.getHinhThucThanhToan());
			st.setString(7, t.getTrangThaiThanhToan());
			st.setDouble(8, t.getSoTienThanhToan());
			st.setDouble(9, t.getSoTienDaThanhToan());
			st.setDouble(10, t.getSoTienConThieu());
			st.setDate(11, t.getNgayDatHang());
			st.setDate(12, t.getNgayGiaoHang());
			dem = st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}

	@Override
	public int insertAll(ArrayList<DonHang> arr) {
		int dem = 0;
		for (DonHang DonHang : arr) {
			dem += this.insert(DonHang);
		}
		return dem;
	}

	@Override
	public int delete(DonHang t) {
		int dem = 0;
		try {
			try {
				Connection con = JDBCUtil.getConnection();
				String sql = "DELETE from donhang WHERE madonhang=?";
				PreparedStatement st = con.prepareStatement(sql);
				st.setString(1, t.getMaDonHang());
				ChiTietDonHangDAO ctdh = new ChiTietDonHangDAO();
				ctdh.deleteAll(t);
				dem = st.executeUpdate();
				JDBCUtil.closeConnection(con);
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return dem;
	}

	@Override
	public int deleteAll(ArrayList<DonHang> arr) {
		int dem = 0;
		for (DonHang DonHang : arr) {
			dem += this.delete(DonHang);
		}
		return dem;
	}

	@Override
	public int update(DonHang t) {
		int dem = 0;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "UPDATE donhang SET madonhang = ?,makhachhang=? ,diachinguoimua=?, diachinguoinhanhang=?, trangthai=?,hinhthucthanhtoan=? , trangthaithanhtoan=?, sotienthanhtoan=? ,sotiendathanhtoan=?, sotienconthieu=? ngaydathang=?, ngaygiaohang=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaDonHang());
			st.setString(2, t.getKhachHang().getMaKhachHang());
			st.setString(3, t.getDiaChiNguoiMua());
			st.setString(4, t.getDiaChiNguoiNhanHang());
			st.setString(5, t.getTrangThai());
			st.setString(6, t.getHinhThucThanhToan());
			st.setString(7, t.getTrangThaiThanhToan());
			st.setDouble(8, t.getSoTienThanhToan());
			st.setDouble(9, t.getSoTienDaThanhToan());
			st.setDouble(10, t.getSoTienConThieu());
			st.setDate(11, t.getNgayDatHang());
			st.setDate(12, t.getNgayGiaoHang());
			dem = st.executeUpdate();
			JDBCUtil.closeConnection(con);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}

	public static void main(String[] args) {
		DonHangDAO dhd = new DonHangDAO();
		System.out.println(dhd.selectAll());
		DonHang dh =  new DonHang();
		dh.setMaDonHang("123");
		KhachHang kh = new KhachHang();
		kh.setMaKhachHang("1");
		KhachHangDAO khachhangdao= new KhachHangDAO();
		dh.setKhachHang(khachhangdao.selectById(kh));
		dhd.insert(dh);
	}
}
