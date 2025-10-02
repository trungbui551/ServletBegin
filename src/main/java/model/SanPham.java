package model;

import java.util.Objects;

public class SanPham {
	@Override
	public int hashCode() {
		return Objects.hash(maSamPham);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SanPham other = (SanPham) obj;
		return Objects.equals(maSamPham, other.maSamPham);
	}

	private String maSamPham;
	private String tenSanPham;
	private TacGia tacGia;
	private int namXuatBan;
	private double giaBan;
	private double giaNhap;
	private double giaGoc;
	private int soLuong;
	private TheLoai theLoai;
	private String ngonNgu;
	private String moTa;

	public SanPham(String maSamPham, String tenSanPham, TacGia tacGia, int namXuatBan, double giaBan, double giaNhap,
			double giaGoc, int soLuong, TheLoai theLoai, String ngonNgu, String moTa) {

		this.maSamPham = maSamPham;
		this.tenSanPham = tenSanPham;
		this.tacGia = tacGia;
		this.namXuatBan = namXuatBan;
		this.giaBan = giaBan;
		this.giaNhap = giaNhap;
		this.giaGoc = giaGoc;
		this.soLuong = soLuong;
		this.theLoai = theLoai;
		this.ngonNgu = ngonNgu;
		this.moTa = moTa;
	}

	public SanPham() {
	}

	public String getMaSamPham() {
		return maSamPham;
	}

	public void setMaSamPham(String maSamPham) {
		this.maSamPham = maSamPham;
	}

	public String getTenSanPham() {
		return tenSanPham;
	}

	public void setTenSanPham(String tenSanPham) {
		this.tenSanPham = tenSanPham;
	}

	public TacGia getTacGia() {
		return tacGia;
	}

	public void setTacGia(TacGia tacGia) {
		this.tacGia = tacGia;
	}

	public int getNamXuatBan() {
		return namXuatBan;
	}

	public void setNamXuatBan(int namXuatBan) {
		this.namXuatBan = namXuatBan;
	}

	public double getGiaBan() {
		return giaBan;
	}

	public void setGiaBan(double giaBan) {
		this.giaBan = giaBan;
	}

	public double getGiaNhap() {
		return giaNhap;
	}

	public void setGiaNhap(double giaNhap) {
		this.giaNhap = giaNhap;
	}

	public double getGiaGoc() {
		return giaGoc;
	}

	public void setGiaGoc(double giaGoc) {
		this.giaGoc = giaGoc;
	}

	public int getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int soLuong) {
		this.soLuong = soLuong;
	}

	public TheLoai getTheLoai() {
		return theLoai;
	}

	public void setTheLoai(TheLoai theLoai) {
		this.theLoai = theLoai;
	}

	public String getNgonNgu() {
		return ngonNgu;
	}

	public void setNgonNgu(String ngonNgu) {
		this.ngonNgu = ngonNgu;
	}

	public String getMoTa() {
		return moTa;
	}

	public void setMoTa(String moTa) {
		this.moTa = moTa;
	}

	@Override
	public String toString() {
		return "SanPham [maSamPham=" + maSamPham + ", tenSanPham=" + tenSanPham + ", tacGia=" + tacGia.getTenTacGia() + ", namXuatBan="
				+ namXuatBan + ", giaBan=" + giaBan + ", giaNhap=" + giaNhap + ", giaGoc=" + giaGoc + ", soLuong="
				+ soLuong + ", theLoai=" + theLoai.getTenTheLoai() + ", ngonNgu=" + ngonNgu + ", moTa=" + moTa + "]";
	}
	

}
