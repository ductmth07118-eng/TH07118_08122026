package phan1;
public class KiemTraMang {
public int TinhTong(int[]mang){
    if(mang == null || mang.length ==0){
        throw new IllegalArgumentException("Mang khong duoc rong");
    }
    int tong =0;
    for(int so : mang){
        if(so<1 || so>1000){
            throw new IllegalArgumentException("So phai nam trong khoang tu 1-1000");
        }
        tong += so;
    }
    return tong;
}
}
