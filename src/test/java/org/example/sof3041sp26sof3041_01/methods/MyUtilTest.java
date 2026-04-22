package org.example.sof3041sp26sof3041_01.methods;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MyUtilTest {
    MyUtil myUtil = new MyUtil();

    @Test
    @DisplayName("Tính tổng với dữ liệu bình thường")
    void testTinhTongVoiDuLieuBinhThuong() {
        Assertions.assertEquals(6, myUtil.sum(new int[]{1,2,3}));
    }

    @Test
    @DisplayName("Tính tổng với mảng rỗng")
    void testTinhTongVoiMangRong() {
        Assertions.assertEquals(0, myUtil.sum(new int[]{}));
    }

    @Test
    @DisplayName("Tính tổng với số âm")
    void testTinhTongVoiSoAm() {
        Assertions.assertEquals(-6, myUtil.sum(new int[]{-1,-2,-3}));
    }

    @Test
    @DisplayName("Tính tổng với dữ liệu null")
    void testTinhTongVoiNull() {
        Assertions.assertThrows(NullPointerException.class, () -> {
            myUtil.sum(null);
        });
    }
}