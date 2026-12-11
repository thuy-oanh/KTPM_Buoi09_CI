package edu.hcmue.edureg;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Bài 9.3 – Xếp loại học lực theo điểm trung bình thang 4")
class HocLucTest {

    @ParameterizedTest(name = "[{index}] gpa = {0} -> {1}")
    @CsvSource({
        // --- Bien duoi mien hop le: 0 ---
        "-1.0,  Không hợp lệ",
        "-0.01, Không hợp lệ",
        "0.0,   Yếu",
        "0.01,  Yếu",
        // --- Bien 2,0 (Yeu | Trung binh) ---
        "1.99,  Yếu",
        "2.0,   Trung bình",
        "2.01,  Trung bình",
        // --- Bien 2,5 (Trung binh | Kha) ---
        "2.49,  Trung bình",
        "2.5,   Khá",
        "2.51,  Khá",
        // --- Bien 3,2 (Kha | Gioi) ---
        "3.19,  Khá",
        "3.2,   Giỏi",
        "3.21,  Giỏi",
        // --- Bien 3,6 (Gioi | Xuat sac) ---
        "3.59,  Giỏi",
        "3.6,   Xuất sắc",
        "3.61,  Xuất sắc",
        // --- Bien tren mien hop le: 4 ---
        "3.99,  Xuất sắc",
        "4.0,   Xuất sắc",
        "4.01,  Không hợp lệ",
        "5.0,   Không hợp lệ"
    })
    void xepLoaiHocLuc_theoBVA(double gpa, String mongDoi) {
        // Arrange: gpa va mongDoi lay tu @CsvSource
        // Act
        String thucTe = HocLuc.xepLoaiHocLuc(gpa);
        // Assert
        assertEquals(mongDoi, thucTe);
    }
}
