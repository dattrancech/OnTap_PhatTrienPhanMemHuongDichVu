package Cau5_QuanLySach;

import java.util.*;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.Style;
import javax.xml.ws.Endpoint;

@WebService(targetNamespace = "http://book.example.com/")
@SOAPBinding(style = Style.RPC)

public class Cau5_QuanLySach {
        private Map<String, String[]> books = new HashMap<>();
    
    @WebMethod(operationName = "ThemSach")
    public String themSach(
            @WebParam(name = "maSach") String maSach,
            @WebParam(name = "tenSach") String tenSach,
            @WebParam(name = "tacGia") String tacGia,
            @WebParam(name = "giaTien") double giaTien) {
        books.put(maSach, new String[]{tenSach, tacGia, String.valueOf(giaTien)});
        return "Đã thêm sách: " + tenSach;
    }
    
    @WebMethod(operationName = "TimSachTheoMa")
    public String timSachTheoMa(@WebParam(name = "maSach") String maSach) {
        String[] book = books.get(maSach);
        if (book == null) {
            return "Không tìm thấy sách với mã: " + maSach;
        }
        return "Tên: " + book[0] + ", Tác giả: " + book[1] + ", Giá: " + book[2];
    }
    
    @WebMethod(operationName = "DemTongSoSach")
    public int demTongSoSach() {
        return books.size();
    }
    
    @WebMethod(operationName = "TinhTongGiaTri")
    public double tinhTongGiaTri() {
        double total = 0;
        for (String[] book : books.values()) {
            total += Double.parseDouble(book[2]);
        }
        return total;
    }
    
    public static void main(String[] args) {
        String url = "http://localhost:8080/BookService";
        Endpoint.publish(url, new Cau5_QuanLySach());
        System.out.println("WSDL: " + url + "?wsdl");
    }
}
