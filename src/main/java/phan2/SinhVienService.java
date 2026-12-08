package phan2;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    List<SinhVien> dsSinhVien = new ArrayList<>();

    public void them(SinhVien sv) {
        dsSinhVien.add(sv);
    }

    public List<SinhVien> getAll() {
        return dsSinhVien;
    }

    public void sua(SinhVien svMoi) {
        if (svMoi == null) {
            throw new IllegalArgumentException("Sinh vien k dc null");
        }
        if (svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()
                || svMoi.getTen() == null || svMoi.getTen().trim().isEmpty()
                || svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()) {

            throw new IllegalArgumentException("cac truong thong tin k duoc de trong");

        }
        if (svMoi.getTuoi() <= 0 || svMoi.getKyHoc() <= 0) {
            throw new IllegalArgumentException("tuoi va ky hoc phai >0");
        }
        if (svMoi.getDiemTrungBinh() < 0.0f || svMoi.getDiemTrungBinh() > 10.0f) {
            throw new IllegalArgumentException("diem phai tu 0 den 10");
        }
        for (SinhVien sv : dsSinhVien) {
            if (sv.getMaSV().equals(svMoi.getMaSV())) {
                sv.setTen(svMoi.getTen());
                sv.setTuoi(svMoi.getTuoi());
                sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                sv.setKyHoc(svMoi.getKyHoc());
                sv.setChuyenNganh(svMoi.getChuyenNganh());
                return;
            }
        }

        throw new IllegalArgumentException("Khong tim thay ma sinh vien");
    }
}

