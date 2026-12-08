package phan1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class KiemTraMangTest {
    KiemTraMang xuLy = new KiemTraMang();

    @Test
    public void testPhanVungHopLe() {
        assertEquals(60, xuLy.TinhTong(new int[]{10, 20, 30}));
    }

    @Test
    public void testBienDuoiHopLe() {
        assertEquals(3, xuLy.TinhTong(new int[]{1, 2}));
    }

    @Test
    public void testBienTrenHopLe() {
        assertEquals(1999, xuLy.TinhTong(new int[]{999, 1000}));
    }

    @Test
    public void testNgoaiBienDuoi() {
        assertThrows(IllegalArgumentException.class, () -> {
            xuLy.TinhTong(new int[]{0, 5, 10});
        });
    }

    @Test
    public void testNgoaiBienTren() {
        assertThrows(IllegalArgumentException.class, () -> {
            xuLy.TinhTong(new int[]{500, 1001});
        });
    }

    @Test
    public void testSoAm() {
        assertThrows(IllegalArgumentException.class, () -> {
            xuLy.TinhTong(new int[]{-10, 20});
        });
    }

    @Test
    public void testMangRong() {
        assertThrows(IllegalArgumentException.class, () -> {
            xuLy.TinhTong(new int[]{});
        });
    }
}
