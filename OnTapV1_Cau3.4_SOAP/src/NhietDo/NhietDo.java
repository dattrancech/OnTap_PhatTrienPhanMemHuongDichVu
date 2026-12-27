package NhietDo;

import javax.jws.WebMethod;
import javax.jws.WebService;
import javax.xml.ws.Endpoint;

@WebService(targetNamespace = "http://service.ontap/")
public class NhietDo {
    @WebMethod
    public double CsangF(double c) {
        if (c < -273.15) {
            throw new IllegalArgumentException("Do C khong duoc duoi -273.15 (do khong tuyet doi)");
        }
        return c * 9 / 5 + 32;
    }
    
    @WebMethod
    public double FsangC(double f) {
        if (f < -459.670) {
            throw new IllegalArgumentException("Do F khong duoc duoi -459.67 (do khong tuyet doi)");
        }
        return (f-32)* 5 / 9;
    }
    
    public static void main(String[] args) {
        String url = "http://localhost:8080/nhietdo";
        Endpoint.publish(url, new NhietDo());
        System.out.println("Dich vu SOAP dang chay tai: " + url);
        System.out.println("WSDL: " + url + "?wsdl");
    }
}