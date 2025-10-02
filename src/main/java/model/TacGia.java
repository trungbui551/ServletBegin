package model;

import java.sql.Date;
import java.util.Objects;

public class TacGia {
	private String maTacGia;
	private Date ngaySinh;
	private String tenTacGia;
	private String tieuSu;

	public TacGia(String maTacGia, Date string, String tenTacGia, String tieuSu) {

		this.maTacGia = maTacGia;
		this.ngaySinh = string;
		this.tenTacGia = tenTacGia;
		this.tieuSu = tieuSu;
	}

	public TacGia() {

	}

	public String getMaTacGia() {
		return maTacGia;
	}

	public void setMaTacGia(String maTacGia) {
		this.maTacGia = maTacGia;
	}

	public Date getNgaySinh() {
		return ngaySinh;
	}

	public void setNgaySinh(Date ngaySinh) {
		this.ngaySinh = ngaySinh;
	}

	public String getTenTacGia() {
		return tenTacGia;
	}

	public void setTenTacGia(String tenTacGia) {
		this.tenTacGia = tenTacGia;
	}

	public String getTieuSu() {
		return tieuSu;
	}

	public void setTieuSu(String tieuSu) {
		this.tieuSu = tieuSu;
	}

	@Override
	public int hashCode() {
		return Objects.hash(maTacGia);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		TacGia other = (TacGia) obj;
		return Objects.equals(maTacGia, other.maTacGia);
	}

	@Override
	public String toString() {
		return "TacGia [maTacGia=" + maTacGia + ", ngaySinh=" + ngaySinh + ", tenTacGia=" + tenTacGia + ", tieuSu="
				+ tieuSu + "]";
	}
	
}
