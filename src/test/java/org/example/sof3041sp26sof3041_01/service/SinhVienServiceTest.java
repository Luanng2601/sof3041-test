package org.example.sof3041sp26sof3041_01.service;

import org.example.sof3041sp26sof3041_01.entity.SinhVien;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {

    private SinhVienService service;

    @BeforeEach
    void setUp() {
        service = new SinhVienService();
    }

    // ===== THÊM =====
    @Test
    void testThemSinhVienHopLe() {

        SinhVien sv = new SinhVien("SV01", "Luan", 20, 8.0f, 1, "IT");
        service.themSinhVien(sv);

        assertEquals(1, service.getDanhSach().size());
        assertEquals("Luan", service.getDanhSach().get(0).getTen());
    }

    @Test
    void testThemSinhVienNull() {

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                service.themSinhVien(null));

        assertEquals("Sinh viên không được null", exception.getMessage());
    }

    @Test
    void testThemSinhVienSaiTuoi() {

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                new SinhVien("SV01", "A", -1, 8.0f, 1, "IT"));

        assertEquals("Tuổi phải lớn hơn 0", exception.getMessage());
    }

    @Test
    void testThemSinhVienSaiDiem() {

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                new SinhVien("SV01", "A", 20, 11f, 1, "IT"));

        assertEquals("Điểm phải từ 0 đến 10", exception.getMessage());
    }

    // ===== SỬA =====
    @Test
    void testSuaSinhVienHopLe() {

        SinhVien sv = new SinhVien("SV01", "Luan", 20, 8.0f, 1, "IT");
        service.themSinhVien(sv);

        SinhVien svMoi = new SinhVien("SV01", "Nam", 21, 9.0f, 2, "IT");

        service.suaSinhVien(svMoi);

        assertEquals("Nam", service.getDanhSach().get(0).getTen());
        assertEquals(21, service.getDanhSach().get(0).getTuoi());
        assertEquals(9.0f, service.getDanhSach().get(0).getDiemTrungBinh());
    }

    @Test
    void testSuaSinhVienNull() {

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                service.suaSinhVien(null));

        assertEquals("Sinh viên không được null", exception.getMessage());
    }

    @Test
    void testSuaSinhVienKhongTonTai() {

        SinhVien sv = new SinhVien("SV99", "Test", 20, 8.0f, 1, "IT");

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                service.suaSinhVien(sv));

        assertEquals("Sinh viên với mã SV99 không tồn tại", exception.getMessage());
    }

    @Test
    void testSuaSinhVienTenRong() {

        SinhVien sv = new SinhVien("SV01", "Luan", 20, 8.0f, 1, "IT");
        service.themSinhVien(sv);

        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                service.suaSinhVien(new SinhVien("SV01", "", 20, 8.0f, 1, "IT")));

        assertEquals("Tên không được để trống", exception.getMessage());
    }
}