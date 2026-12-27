package PhongRest;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.LinkedHashMap;
import java.util.Map;

public class PhongRest {
    public static void main(String[] args) throws IOException {
        Map<String, String> ds = new LinkedHashMap<>();
        ds.put("P101", "{\"ma\":\"P101\",\"ten\":\"Phong Don\",\"gia\":500000}");
        ds.put("P102", "{\"ma\":\"P102\",\"ten\":\"Phong Doi\",\"gia\":800000}");

        HttpServer sv = HttpServer.create(new InetSocketAddress(8081), 0);
        sv.createContext("/phong", ex -> {
            String method = ex.getRequestMethod();
            String path = ex.getRequestURI().getPath();
            int code = 404;
            String out = "{\"error\":\"Khong tim thay phong\"}";

            if ("GET".equalsIgnoreCase(method)) {
                if (path.equals("/phong")) {
                    code = 200;
                    out = "[" + String.join(",", ds.values()) + "]";
                } else if (path.startsWith("/phong/")) {
                    String ma = path.substring("/phong/".length());
                    String phong = ds.get(ma);
                    if (phong != null) {
                        code = 200;
                        out = phong;
                    }
                }
            } else {
                code = 405;
                out = "{\"error\":\"Phuong thuc khong duoc ho tro\"}";
            }

            byte[] res = out.getBytes("UTF-8");
            ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
            ex.sendResponseHeaders(code, res.length);
            try (OutputStream os = ex.getResponseBody()) {
                os.write(res);
            }
        });

        sv.start();
        System.out.println("REST API dang chay tai: http://localhost:8081/phong");
    }
}
