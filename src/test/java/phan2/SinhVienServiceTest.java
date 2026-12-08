package phan2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {

    SinhVienService service;

    @BeforeEach
    public void setUp() {
        service = new SinhVienService();
        service.them(new SinhVien("TH07118", "Trinh Minh Duc", 17, 8.5f, 4, "PTPM"));
    }

    @Test
    public void testSuaDiemHopLe() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, 7.5f, 4, "PTPM");
        service.sua(sv);
        assertEquals(7.5f, service.getAll().get(0).getDiemTrungBinh());
    }

    @Test
    public void testSuaDiemBienDuoi() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, 0.0f, 4, "PTPM");
        service.sua(sv);
        assertEquals(0.0f, service.getAll().get(0).getDiemTrungBinh());
    }

    @Test
    public void testSuaDiemCanBienDuoi() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, 0.1f, 4, "PTPM");
        service.sua(sv);
        assertEquals(0.1f, service.getAll().get(0).getDiemTrungBinh());
    }

    @Test
    public void testSuaDiemBienTren() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, 10.0f, 4, "PTPM");
        service.sua(sv);
        assertEquals(10.0f, service.getAll().get(0).getDiemTrungBinh());
    }

    @Test
    public void testSuaDiemCanBienTren() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, 9.9f, 4, "PTPM");
        service.sua(sv);
        assertEquals(9.9f, service.getAll().get(0).getDiemTrungBinh());
    }

    @Test
    public void testSuaDiemNgoaiBienDuoi() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, -0.1f, 4, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(sv);
        });
    }

    @Test
    public void testSuaDiemNgoaiBienTren() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, 10.1f, 4, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(sv);
        });
    }

    @Test
    public void testSuaTrongMaSV() {
        SinhVien sv = new SinhVien("", "Trinh Minh Duc", 17, 8.0f, 4, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(sv);
        });
    }

    @Test
    public void testSuaTrongTen() {
        SinhVien sv = new SinhVien("TH07118", "", 17, 8.0f, 4, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(sv);
        });
    }

    @Test
    public void testSuaTrongChuyenNganh() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, 8.0f, 4, "");
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(sv);
        });
    }

    @Test
    public void testSuaTuoiKhongHopLe() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 0, 8.0f, 4, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(sv);
        });
    }

    @Test
    public void testSuaKyHocKhongHopLe() {
        SinhVien sv = new SinhVien("TH07118", "Trinh Minh Duc", 17, 8.0f, 0, "PTPM");
        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(sv);
        });
    }
}