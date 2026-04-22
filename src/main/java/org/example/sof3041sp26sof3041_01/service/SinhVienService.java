package org.example.sof3041sp26sof3041_01.service;

import org.example.sof3041sp26sof3041_01.entity.SinhVien;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {

    private List<SinhVien> danhSach = new ArrayList<>();

    // ===== THÊM =====
    public void themSinhVien(SinhVien sv) {

        if (sv == null) {
            throw new IllegalArgumentException("Sinh viên không được null");
        }

        danhSach.add(sv);
    }

    // ===== TÌM =====
    public SinhVien timSinhVienTheoMa(String maSV) {

        for (SinhVien sv : danhSach) {
            if (sv.getMaSV().equals(maSV)) {
                return sv;
            }
        }

        return null;
    }

    // ===== SỬA (giống StudentService: dùng object) =====
    public void suaSinhVien(SinhVien sv) {

        if (sv == null) {
            throw new IllegalArgumentException("Sinh viên không được null");
        }

        for (int i = 0; i < danhSach.size(); i++) {

            if (danhSach.get(i).getMaSV().equals(sv.getMaSV())) {
                danhSach.set(i, sv);
                return;
            }
        }

        throw new IllegalArgumentException(
                "Sinh viên với mã " + sv.getMaSV() + " không tồn tại"
        );
    }

    // ===== XÓA (giống StudentService) =====
    public boolean xoaSinhVien(String maSV) {

        for (int i = 0; i < danhSach.size(); i++) {
            if (danhSach.get(i).getMaSV().equals(maSV)) {
                danhSach.remove(i);
                return true;
            }
        }

        return false;
    }

    // ===== LẤY DANH SÁCH =====
    public List<SinhVien> getDanhSach() {
        return danhSach;
    }
}