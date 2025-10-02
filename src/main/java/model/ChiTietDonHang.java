package model;

import java.util.Objects;

public class ChiTietDonHang {
	private String maChiTietDonHang;
	private DonHang donHang;
	private String maDonHang;
	private double soLuong;
	private double giaBan;
	private double giamGia;
	private double giaBia;
	private double VAT;
	private double tongTien;

	public ChiTietDonHang(String maChiTietDonHang, DonHang donHang, String maDonHang, double soLuong, double giaBan,
			double giamGia, double giaBia, double vAT, double tongTien) {
		this.maChiTietDonHang = maChiTietDonHang;
		this.donHang = donHang;
		this.maDonHang = maDonHang;
		this.soLuong = soLuong;
		this.giaBan = giaBan;
		this.giamGia = giamGia;
		this.giaBia = giaBia;
		VAT = vAT;
		this.tongTien = tongTien;
	}

	public ChiTietDonHang() {
	}

	public String getMaChiTietDonHang() {
		return maChiTietDonHang;
	}

	public void setMaChiTietDonHang(String maChiTietDonHang) {
		this.maChiTietDonHang = maChiTietDonHang;
	}

	public DonHang getDonHang() {
		return donHang;
	}

	public void setDonHang(DonHang donHang) {
		this.donHang = donHang;
	}

	public String getMaDonHang() {
		return maDonHang;
	}

	public void setMaDonHang(String maDonHang) {
		this.maDonHang = maDonHang;
	}

	public double getSoLuong() {
		return soLuong;
	}

	public void setSoLuong(int soLuong) {
		this.soLuong = soLuong;
	}

	public double getGiaBan() {
		return giaBan;
	}

	public void setGiaBan(double giaBan) {
		this.giaBan = giaBan;
	}

	public double getGiamGia() {
		return giamGia;
	}

	public void setGiamGia(double giamGia) {
		this.giamGia = giamGia;
	}

	public double getGiaBia() {
		return giaBia;
	}

	public void setGiaBia(double giaBia) {
		this.giaBia = giaBia;
	}

	public double getVAT() {
		return VAT;
	}

	public void setVAT(double vAT) {
		VAT = vAT;
	}

	public double getTongTien() {
		return tongTien;
	}

	public void setTongTien(double tongTien) {
		this.tongTien = tongTien;
	}

	public ChiTietDonHang(String maDonHang) {
		this.maDonHang = maDonHang;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maChiTietDonHang);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ChiTietDonHang other = (ChiTietDonHang) obj;
		return Objects.equals(maChiTietDonHang, other.maChiTietDonHang);
	}

	@Override
	public String toString() {
		return "ChiTietDonHang [maChiTietDonHang=" + maChiTietDonHang + ", donHang=" + donHang.toString() + ", maDonHang="
				+ maDonHang + ", soLuong=" + soLuong + ", giaBan=" + giaBan + ", giamGia=" + giamGia + ", giaBia="
				+ giaBia + ", VAT=" + VAT + ", tongTien=" + tongTien + "]";
	}

}
