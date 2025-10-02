package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.SanPham;
import model.TacGia;
import model.TheLoai;

public class sanPhamDAO implements DAOinterface<SanPham> {

	@Override
	public ArrayList<SanPham> selectAll() {
		ArrayList<SanPham> sanPham = new ArrayList<SanPham>();
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT *FROM sanpham";
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String maSanPham = rs.getString("masanpham");
				String tenSanPham = rs.getString("tenSanPham");
				String maTacGia = rs.getString("matacgia");
				int namXuatBan = rs.getInt("namxuatban");
				double giaBan = rs.getDouble("giaban");
				double giaNhap = rs.getDouble("gianhap");
				double giaGoc = rs.getDouble("giagoc");
				String maTheLoai = rs.getString("matheloai");
				String ngonNgu = rs.getString("ngonngu");
				String moTa = rs.getString("mota");
				tacGiaDAO tgd = new tacGiaDAO();
				TacGia tg = new TacGia();
				tg.setMaTacGia(maTacGia);
				tg = tgd.selectById(tg);
				TheLoaiDAO tld = new TheLoaiDAO();
				TheLoai theloai = new TheLoai();
				theloai.setMaTheLoai(maTheLoai);
				theloai = tld.selectById(theloai);
				SanPham sp = new SanPham(maTacGia, tenSanPham, tg, namXuatBan, giaBan, giaNhap, giaGoc, namXuatBan,
						theloai, ngonNgu, moTa);
				sanPham.add(sp);
			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sanPham;
	}

	@Override
	public SanPham selectById(SanPham t) {
		SanPham data = new SanPham();
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT *FROM sanpham WHERE masanpham =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaSamPham());
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String maSanPham = rs.getString("masanpham");
				String tenSanPham = rs.getString("tenSanPham");
				String maTacGia = rs.getString("matacgia");
				int namXuatBan = rs.getInt("namxuatban");
				double giaBan = rs.getDouble("giaban");
				double giaNhap = rs.getDouble("gianhap");
				double giaGoc = rs.getDouble("giagoc");
				String maTheLoai = rs.getString("matheloai");
				String ngonNgu = rs.getString("ngonngu");
				String moTa = rs.getString("mota");
				tacGiaDAO tgd = new tacGiaDAO();
				TacGia tg = new TacGia();
				tg.setMaTacGia(maTacGia);
				tg = tgd.selectById(tg);
				TheLoaiDAO tld = new TheLoaiDAO();
				TheLoai theloai = new TheLoai();
				theloai.setMaTheLoai(maTheLoai);
				theloai = tld.selectById(theloai);
				data = new SanPham(maTacGia, tenSanPham, tg, namXuatBan, giaBan, giaNhap, giaGoc, namXuatBan, theloai,
						ngonNgu, moTa);

			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return data;
	}

	@Override
	public int insertAll(ArrayList<SanPham> t) {
		int dem = 0;
		for (SanPham sanPham : t) {
			dem += insert(sanPham);

		}
		return dem;
	}

	@Override
	public int insert(SanPham t) {
		int dem = 0 ; 
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "INSERT INTO sanpham (masanpham,tensanpham,matacgia,namxuatban,giaban,gianhap,giagoc,matheloai,ngonngu,mota) VALUES (?,?,?,?,?,?,?,?,?,?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaSamPham());
			st.setNString(2, t.getTenSanPham());
			st.setString(3, t.getTacGia().getMaTacGia());
			st.setInt(4, t.getNamXuatBan());
			st.setDouble(5, t.getGiaBan());
			st.setDouble(6, t.getGiaNhap());
			st.setDouble(7, t.getGiaGoc());
			st.setString(8, t.getTheLoai().getMaTheLoai());
			st.setString(9, t.getNgonNgu());
			st.setString(10, t.getMoTa());
			dem= st.executeUpdate();
			JDBCUtil.printInfo(con);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return dem;
	}

	@Override
	public int delete(SanPham t) {
		int dem = 0 ; 
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "DELETE from sanpham WHERE masanpham =?";				
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaSamPham());
			dem= st.executeUpdate();
			JDBCUtil.printInfo(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}

	@Override
	public int deleteAll(ArrayList<SanPham> t) {
		int dem = 0;
		for (SanPham sanPham : t) {
			dem += this.insert(sanPham);

		}
		return dem;
	}

	@Override
	public int update(SanPham t) {
		int dem = 0 ; 
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "UPDATE sanpham SET masanpham=?, tensanpham=?, matacgia=? ,namxuatban=?, giaban=?,gianhap=?, giagoc=?, matheloai=?, ngonngu=?, mota=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaSamPham());
			st.setNString(2, t.getTenSanPham());
			st.setString(3, t.getTacGia().getMaTacGia());
			st.setInt(4, t.getNamXuatBan());
			st.setDouble(5, t.getGiaBan());
			st.setDouble(6, t.getGiaNhap());
			st.setDouble(7, t.getGiaGoc());
			st.setString(8, t.getTheLoai().getMaTheLoai());
			st.setString(9, t.getNgonNgu());
			st.setString(10, t.getMoTa());
			dem= st.executeUpdate();
			JDBCUtil.printInfo(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}

	public static void main(String[] args) {
		sanPhamDAO spf = new sanPhamDAO();
		System.out.println(spf.selectAll());

	}
}
