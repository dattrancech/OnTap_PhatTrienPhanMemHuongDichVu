import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.xml.ws.Endpoint;

@WebService(targetNamespace="http://service.ontap/")
public class ThueXe {
    @WebMethod
    public double TinhTien(int soNgay, double donGia) {
        if (soNgay <=0 || donGia <=0) {
            throw new IllegalArgumentException("So ngay va don gia phai > 0");
        }
        double tien=soNgay*donGia;
        return soNgay >=7 ? tien*0.9 : tien;
    }
    
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8080/thuexe", new ThueXe());
        System.out.println("WSDL: http://localhost:8080/thuexe?wsdl");
    }
}
