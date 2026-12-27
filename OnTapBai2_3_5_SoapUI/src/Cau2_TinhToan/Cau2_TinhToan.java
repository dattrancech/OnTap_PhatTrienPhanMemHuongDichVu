package Cau2_TinhToan;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.Style;
import javax.xml.ws.Endpoint;

@WebService(
    name = "CalculatorService",
    targetNamespace = "http://calculator.example.com/",
    serviceName = "CalculatorService"
)
@SOAPBinding(style = Style.RPC)
public class Cau2_TinhToan {
    
    @WebMethod(operationName = "TinhTong")
    public double tinhTong(
            @WebParam(name = "a") double a,
            @WebParam(name = "b") double b) {
        return a + b;
    }
    
    @WebMethod(operationName = "TinhHieu")
    public double tinhHieu(
            @WebParam(name = "a") double a,
            @WebParam(name = "b") double b) {
        return a - b;
    }
    
    @WebMethod(operationName = "TinhTich")
    public double tinhTich(
            @WebParam(name = "a") double a,
            @WebParam(name = "b") double b) {
        return a * b;
    }
    
    @WebMethod(operationName = "TinhThuong")
    public double tinhThuong(
            @WebParam(name = "a") double a,
            @WebParam(name = "b") double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Không thể chia cho 0");
        }
        return a / b;
    }
    
    public static void main(String[] args) {
        String url = "http://localhost:8080/CalculatorService";
        Endpoint.publish(url, new Cau2_TinhToan());
        
        System.out.println("==========================================");
        System.out.println("  CALCULATOR SOAP SERVICE");
        System.out.println("==========================================");
        System.out.println("URL: " + url);
        System.out.println("WSDL: " + url + "?wsdl");
        System.out.println("==========================================");
    }
}
