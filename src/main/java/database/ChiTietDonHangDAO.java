
package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.mysql.cj.protocol.Resultset;

import model.ChiTietDonHang;
import model.DonHang;
import model.TheLoai;


public class ChiTietDonHangDAO implements DAOinterface<ChiTietDonHang>{
	
	
	@Override
	public ArrayList<ChiTietDonHang> selectAll() {
		 ArrayList<ChiTietDonHang> data = new ArrayList<>();
		 try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT * FROM chitietdonhang";
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String maChiTietDonHang = rs.getString("machitietdonhang");
				String maDonHang = rs.getString("madonhang");
				double soLuong = rs.getDouble("soluong");
				double giaBia = rs.getDouble("giabia");
				double giamGia = rs.getDouble("giamgia");
				double giaBan = rs.getDouble("giaban");
				double vat = rs.getDouble("vat");
				double tongTien = rs.getDouble("tongtien");
				DonHang dh = new DonHang();
				dh.setMaDonHang(maDonHang);
				DonHangDAO donHangDao= new DonHangDAO();
				dh = donHangDao.selectById(dh);
				ChiTietDonHang ctdh = new ChiTietDonHang(maChiTietDonHang, dh, maDonHang, soLuong, giaBan, giamGia, giaBia, vat, tongTien);
				data.add(ctdh);
			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return data;
	}

	@Override
	public ChiTietDonHang selectById(ChiTietDonHang t) {
		ChiTietDonHang ctdh = new ChiTietDonHang();
		
		 try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT * FROM chitietdonhang";
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String maChiTietDonHang = rs.getString("machitietdonhang");
				String maDonHang = rs.getString("madonhang");
				double soLuong = rs.getDouble("soluong");
				double giaBia = rs.getDouble("giabia");
				double giamGia = rs.getDouble("giamgia");
				double giaBan = rs.getDouble("giaban");
				double vat = rs.getDouble("vat");
				double tongTien = rs.getDouble("tongtien");
				DonHang dh = new DonHang();
				dh.setMaDonHang(maDonHang);
				DonHangDAO donHangDao= new DonHangDAO();
				dh = donHangDao.selectById(dh);
				 ctdh = new ChiTietDonHang(maChiTietDonHang, dh, maDonHang, soLuong, giaBan, giamGia, giaBia, vat, tongTien);
	
			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return ctdh;
	}

	@Override
	public int insert(ChiTietDonHang t) {
		int count = 0 ; 
		try {
			Connection con = JDBCUtil.getConnection();
			String sql ="INSERT INTO chitietdonhang(chitietdonhang, madonhang, soluong, giabia, giamgia, giaban, vat, tongtien) VALUES (?,?,?,?,?,?,?,?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaChiTietDonHang());
			st.setString(2, t.getMaDonHang());
			st.setDouble(3, t.getSoLuong());
			st.setDouble(4, t.getGiaBia());
			st.setDouble(5, t.getGiamGia());
			st.setDouble(6, t.getGiaBan());
			st.setDouble(4, t.getVAT());
			st.setDouble(4, t.getTongTien());
			count = st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return count;
	}

	@Override
	public int insertAll(ArrayList<ChiTietDonHang> arr) {
		int dem = 0;
		for (ChiTietDonHang ChiTietDonHang : arr) {
			dem+=this.insert(ChiTietDonHang);
		}
		return dem;
	}

	@Override
	public int delete(ChiTietDonHang t) {
		int dem = 0 ; 
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "DELETE from chitietdonhang WHERE machitietdonhang = ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString( 1, t.getMaChiTietDonHang());
			dem = st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dem;
	}

	@Override
	public int deleteAll(ArrayList<ChiTietDonHang> arr) {
		int dem = 0;
		for (ChiTietDonHang ChiTietDonHang : arr) {
			dem+=this.delete(ChiTietDonHang);
		}
		return dem;
	}
	
	public int deleteAll(DonHang dh) {
		int dem = 0;
		ArrayList<ChiTietDonHang> data = this.selectAll();
		for (ChiTietDonHang chiTietChiTietDonHang : data) {
			if(chiTietChiTietDonHang.getDonHang().equals(dh)) {
				this.delete(chiTietChiTietDonHang);
			}
		}
		return dem;
	}

	@Override
	public int update(ChiTietDonHang t) {
		int count =0 ;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "UPDATE chitietdonhang SET machitietdonhang =?, madonhang=? , soluong=? , giabia=?, giamgia=? , giaban=? , vat=? , tongtien= ?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaChiTietDonHang());
			st.setString(2, t.getMaDonHang());
			st.setDouble(3, t.getSoLuong());
			st.setDouble(4, t.getGiaBia());
			st.setDouble(5, t.getGiamGia());
			st.setDouble(6, t.getGiaBan());
			st.setDouble(4, t.getVAT());
			st.setDouble(4, t.getTongTien());
			count = st.executeUpdate();
			JDBCUtil.closeConnection(con);
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return count;
	}
	public static void main(String[] args) {
		ChiTietDonHangDAO t = new ChiTietDonHangDAO();
		System.out.println(t.selectAll());
	}
}
