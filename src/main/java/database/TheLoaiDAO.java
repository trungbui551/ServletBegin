package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.TheLoai;

public class TheLoaiDAO implements DAOinterface<TheLoai> {

	@Override
	public ArrayList<TheLoai> selectAll() {
		ArrayList<TheLoai> data = new ArrayList<TheLoai>();
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT * FROM theloai";
			PreparedStatement st = con.prepareStatement(sql);
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String matheloai = rs.getString("matheloai");
				String tenTheLoai = rs.getString("tentheloai");
				TheLoai theLoai = new TheLoai(matheloai, tenTheLoai);
				data.add(theLoai);

			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return data;
	}

	@Override
	public TheLoai selectById(TheLoai t) {
		TheLoai theLoai = new TheLoai();
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "SELECT *FROM theloai WHERE matheloai=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaTheLoai());
			ResultSet rs = st.executeQuery();
			while (rs.next()) {
				String matheloai = rs.getString("matheloai");
				String tenTheLoai = rs.getString("tentheloai");
				theLoai = new TheLoai(matheloai, tenTheLoai);

			}
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return theLoai;
	}

	@Override
	public int insertAll(ArrayList<TheLoai> t) {
		int dem = 0;
		for (TheLoai theLoai : t) {
			dem += insert(theLoai);

		}
		return dem;
	}

	@Override
	public int insert(TheLoai t) {
		int dem = 0;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "INSERT INTO theloai(matheloai, tentheloai) VALUES (?,?)";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaTheLoai());
			st.setString(2, t.getTenTheLoai());
			dem = st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}

	@Override
	public int delete(TheLoai t) {
		int dem = 0;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "DELETE from theloai WHERE matheloai=?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaTheLoai());
			dem = st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}

	@Override
	public int deleteAll(ArrayList<TheLoai> t) {
		int dem = 0;
		for (TheLoai theLoai : t) {
			dem += delete(theLoai);

		}
		return dem;
	}

	@Override
	public int update(TheLoai t) {
		int dem = 0;
		try {
			Connection con = JDBCUtil.getConnection();
			String sql = "UPDATE theloai SET matheloai = ?, tentheloai =?";
			PreparedStatement st = con.prepareStatement(sql);
			st.setString(1, t.getMaTheLoai());
			st.setString(2, t.getTenTheLoai());
			dem = st.executeUpdate();
			JDBCUtil.closeConnection(con);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return dem;
	}
public static void main(String[] args) {
	 TheLoaiDAO thed= new TheLoaiDAO() ;
	 System.out.println(thed.selectAll());
}
}
