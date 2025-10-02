package database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;



import com.mysql.cj.xdevapi.Result;

import model.TacGia;

public class tacGiaDAO implements DAOinterface<TacGia> {
	

	@Override
	public ArrayList<TacGia> selectAll() {
		ArrayList<TacGia> data = new ArrayList<TacGia>();
		// tạo kết nối
		try {
			Connection con = JDBCUtil.getConnection();
			// tạo đối tượng statement

			String sql = "SELECT * FROM tacgia";
			PreparedStatement st = con.prepareStatement(sql);

			// thực thi câu lệnh sql
			ResultSet rs = st.executeQuery();

			while (rs.next()) {
				String maTacGia = rs.getString("matacgia");
				String hoVaTen = rs.getString("hovaten");
				Date ngaySinh = rs.getDate("ngaysinh");
				String tieuSu = rs.getString("tieusu");
				TacGia tg = new TacGia(maTacGia, ngaySinh, maTacGia, tieuSu);
				data.add(tg);
			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return data;
	}

	@Override
	public TacGia selectById(TacGia t) {
		TacGia tg = null;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT * FROM tacgia WHERE matacgia =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaTacGia());
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String maTacGia = rs.getString("matacgia");
				String hoVaTen = rs.getString("tentacgia");
				Date ngaySinh = rs.getDate("ngaysinh");
				String tieuSu = rs.getString("tieusu");
				tg = new TacGia(maTacGia, ngaySinh, maTacGia, tieuSu);
			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return tg;
	}

	@Override
	public int insertAll(ArrayList<TacGia> t) {
		int dem = 0;
		for (TacGia tacGia : t) {
			dem += this.insert(tacGia);

		}
		return dem;
	}

	@Override
	public int insert(TacGia t) {
		int ketQua = 0;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "INSERT INTO tacgia (matacgia, tentacgia, ngaysinh, tieusu) " + " VALUES (?,?,?,?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaTacGia());
			st.setString(2, t.getTenTacGia());
			st.setDate(3, t.getNgaySinh());
			st.setString(4, t.getTieuSu());
			ketQua = st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ketQua;
	}

	@Override
	public int delete(TacGia t) {
		int ketqua = 0;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "DELETE from tacgia WHERE matacgia=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaTacGia());
			ketqua = st.executeUpdate();
			System.out.println("đã có " + ketqua + " dòng bị xóa");
			JDBCUtil.closeConnection(con);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return ketqua;
	}

	@Override
	public int deleteAll(ArrayList<TacGia> t) {
		int dem = 0;
		for (TacGia tacGia : t) {
			dem += this.delete(tacGia);

		}

		return dem;
	}

	@Override
	public int update(TacGia t) {
		int count= 0 ;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "UPDATE tacgia SET matacgia=?, tentacgia=?, ngaysinh=?, tieusu=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaTacGia());
			st.setString(2, t.getTenTacGia());
			st.setDate(3, t.getNgaySinh());
			st.setString(4, t.getTieuSu());
			count = st.executeUpdate();
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		return count ;
	}
	public static void main(String[] args) {
		tacGiaDAO tgd = new tacGiaDAO();
		/*
		 * TacGia tacgia = new TacGia("hd",null,"",""); TacGia tg =
		 * tgd.selectById(tacgia); System.out.println(tg.toString());
		 */
		Date date = new Date(1999-1900, 11, 12);
		TacGia tacgia1 = new TacGia("HD3",date," Anh","GV Lý");
		tgd.insert(tacgia1);
	}

}
