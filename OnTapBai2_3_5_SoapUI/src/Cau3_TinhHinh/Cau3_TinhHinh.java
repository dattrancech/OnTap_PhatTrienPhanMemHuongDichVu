package Cau3_TinhHinh;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.Style;
import javax.xml.ws.Endpoint;

@WebService(targetNamespace = "http://hinhhoc.example.com/")
@SOAPBinding(style = Style.RPC)

public class Cau3_TinhHinh {
    @WebMethod(operationName = "DienTich")
    public double dienTich(
            @WebParam(name = "chieuDai") double chieuDai,
            @WebParam(name = "chieuRong") double chieuRong) {
        return chieuDai * chieuRong;
    }
    
    @WebMethod(operationName = "ChuVi")
    public double chuVi(
            @WebParam(name = "chieuDai") double chieuDai,
            @WebParam(name = "chieuRong") double chieuRong) {
        return 2 * (chieuDai + chieuRong);
    }
    
    @WebMethod(operationName = "DuongCheo")
    public double duongCheo(
            @WebParam(name = "chieuDai") double chieuDai,
            @WebParam(name = "chieuRong") double chieuRong) {
        return Math.sqrt(chieuDai * chieuDai + chieuRong * chieuRong);
    }
    
    @WebMethod(operationName = "LaHinhVuong")
    public boolean laHinhVuong(
            @WebParam(name = "chieuDai") double chieuDai,
            @WebParam(name = "chieuRong") double chieuRong) {
        return chieuDai == chieuRong;
    }
    
    public static void main(String[] args) {
        String url = "http://localhost:8080/HinhHocService";
        Endpoint.publish(url, new Cau3_TinhHinh());
        System.out.println("WSDL: " + url + "?wsdl");
    }
}
