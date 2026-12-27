
import java.util.*;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.Style;
import javax.xml.ws.Endpoint;

@WebService(targetNamespace = "http://dkhp.example.com/")
@SOAPBinding(style = Style.RPC)
public class DkhpSoap {
    private Map<String, int[]> lopHocPhan = new LinkedHashMap<>();
    private Map<String, Set<String>> danhSachDangKy = new HashMap<>();
    private Map<String, String> thongBaoKetQua = new HashMap<>();

    public DkhpSoap() {
        // {siSoToiDa, daDangKy}
        lopHocPhan.put("LHP01", new int[]{60, 45});
        lopHocPhan.put("LHP02", new int[]{50, 50});
    }

    @WebMethod(operationName = "TraCuuLop")
    public String traCuuLop(@WebParam(name = "maLop") String maLop) {
        if (maLop == null || maLop.isEmpty()) {
            return lopHocPhan.toString();
        }
        int[] info = lopHocPhan.get(maLop);
        if (info == null) {
            return "Không tìm thấy lớp học phần: " + maLop;
        }
        return "Mã lớp: " + maLop + ", Sĩ số: " + info[1] + "/" + info[0];
    }

    @WebMethod(operationName = "DangKyHocPhan")
    public String dangKyHocPhan(
            @WebParam(name = "maSinhVien") String maSinhVien,
            @WebParam(name = "maLop") String maLop) {
        int[] info = lopHocPhan.get(maLop);
        if (info == null) {
            String kq = "THAT_BAI: Không tìm thấy lớp " + maLop;
            thongBaoKetQua.put(maSinhVien, kq);
            return kq;
        }
        if (info[1] >= info[0]) {
            String kq = "THAT_BAI: Lớp " + maLop + " đã hết chỗ";
            thongBaoKetQua.put(maSinhVien, kq);
            return kq;
        }
        danhSachDangKy.computeIfAbsent(maSinhVien, k -> new LinkedHashSet<>()).add(maLop);
        info[1]++;
        String kq = "DA_DANG_KY: Sinh viên " + maSinhVien + " đăng ký thành công " + maLop;
        thongBaoKetQua.put(maSinhVien, kq);
        return kq;
    }

    @WebMethod(operationName = "HuyDangKy")
    public String huyDangKy(
            @WebParam(name = "maSinhVien") String maSinhVien,
            @WebParam(name = "maLop") String maLop) {
        Set<String> ds = danhSachDangKy.get(maSinhVien);
        int[] info = lopHocPhan.get(maLop);
        if (ds == null || !ds.remove(maLop) || info == null) {
            String kq = "THAT_BAI: Sinh viên " + maSinhVien + " chưa đăng ký " + maLop;
            thongBaoKetQua.put(maSinhVien, kq);
            return kq;
        }
        info[1] = Math.max(0, info[1] - 1);
        String kq = "DA_HUY: Sinh viên " + maSinhVien + " đã hủy lớp " + maLop;
        thongBaoKetQua.put(maSinhVien, kq);
        return kq;
    }

    @WebMethod(operationName = "GuiThongBaoKetQua")
    public String guiThongBaoKetQua(@WebParam(name = "maSinhVien") String maSinhVien) {
        String tb = thongBaoKetQua.get(maSinhVien);
        if (tb == null) {
            return "Chưa có thông báo kết quả cho sinh viên: " + maSinhVien;
        }
        return tb;
    }

    public static void main(String[] args) {
        String url = "http://localhost:8082/DkhpService";
        Endpoint.publish(url, new DkhpSoap());
        System.out.println("WSDL: " + url + "?wsdl");
    }
}