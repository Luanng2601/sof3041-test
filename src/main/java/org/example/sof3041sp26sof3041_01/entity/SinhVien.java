package org.example.sof3041sp26sof3041_01.entity;

public class SinhVien {

    private String maSV;
    private String ten;
    private int tuoi;
    private float diemTrungBinh;
    private int kyHoc;
    private String chuyenNganh;

    // Constructor
    public SinhVien(String maSV, String ten, int tuoi, float diemTrungBinh, int kyHoc, String chuyenNganh) {

        setMaSV(maSV);
        setTen(ten);
        setTuoi(tuoi);
        setDiemTrungBinh(diemTrungBinh);
        setKyHoc(kyHoc);
        setChuyenNganh(chuyenNganh);
    }

    // Getter
    public String getMaSV() {
        return maSV;
    }

    public String getTen() {
        return ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public float getDiemTrungBinh() {
        return diemTrungBinh;
    }

    public int getKyHoc() {
        return kyHoc;
    }

    public String getChuyenNganh() {
        return chuyenNganh;
    }

    // Setter + Validate
    public void setMaSV(String maSV) {
        if (maSV == null || maSV.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sinh viên không được để trống");
        }
        this.maSV = maSV;
    }

    public void setTen(String ten) {
        if (ten == null || ten.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên không được để trống");
        }
        this.ten = ten;
    }

    public void setTuoi(int tuoi) {
        if (tuoi <= 0) {
            throw new IllegalArgumentException("Tuổi phải lớn hơn 0");
        }
        this.tuoi = tuoi;
    }

    public void setDiemTrungBinh(float diemTrungBinh) {
        if (diemTrungBinh < 0 || diemTrungBinh > 10) {
            throw new IllegalArgumentException("Điểm phải từ 0 đến 10");
        }
        this.diemTrungBinh = diemTrungBinh;
    }

    public void setKyHoc(int kyHoc) {
        if (kyHoc <= 0) {
            throw new IllegalArgumentException("Kỳ học phải lớn hơn 0");
        }
        this.kyHoc = kyHoc;
    }

    public void setChuyenNganh(String chuyenNganh) {
        if (chuyenNganh == null || chuyenNganh.trim().isEmpty()) {
            throw new IllegalArgumentException("Chuyên ngành không được để trống");
        }
        this.chuyenNganh = chuyenNganh;
    }
}