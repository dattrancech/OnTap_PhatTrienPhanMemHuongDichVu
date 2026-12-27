import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.util.*;
import java.net.InetSocketAddress;

public class XeRest {
    public static void main(String[] args) throws IOException {
        Map<String, String> ds = new LinkedHashMap<>();
        ds.put("X01", "{\"maXe\":\"X01\",\"donGia\":150000}");
        HttpServer sv = HttpServer.create(new InetSocketAddress(8081),0);
        sv.createContext("/xe", ex -> {
            String path = ex.getRequestURI().getPath();
            int code = 404;
            String out = "{}";
            if (path.equals("/xe")) {
                code = 200;
                out = "[" + String.join(",", ds.values()) + "]";
            } else if (path.startsWith("/xe/")) {
                String xe = ds.get(path.substring("/xe/".length()));
                if (xe != null) { code = 200; out = xe; }
            }
            byte[] res = out.getBytes("UTF-8");
            ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
            ex.sendResponseHeaders(code, res.length);
            try (OutputStream os = ex.getResponseBody()) { os.write(res); }

        });
        sv.start();
    }  
}
