import com.sun.net.httpserver.HttpServer;
import java.io.*;
import java.net.InetSocketAddress;
import java.util.*;

public class DkhpRest {
    public static void main(String[] args) throws IOException {
        Map<String, String> lop = new LinkedHashMap<>();
        lop.put("LHP01", "{\"maLop\":\"LHP01\",\"siSo\":\"45/60\"}");
        Map<String, String> tb = new LinkedHashMap<>();
        HttpServer sv = HttpServer.create(new InetSocketAddress(8083), 0);
        sv.createContext("/lop", ex -> {
            String path = ex.getRequestURI().getPath();
            int code = 404; String out = "{}";
            if (path.equals("/lop")) { code = 200; out = "[" + String.join(",", lop.values()) + "]"; }
            else if (lop.containsKey(path.substring(5))) { code = 200; out = lop.get(path.substring(5)); }
            send(ex, code, out);
        });
        sv.createContext("/dang-ky", ex -> {
            String m = ex.getRequestMethod(), p = ex.getRequestURI().getPath();
            if ("POST".equals(m)) {
                tb.put("SV001", "{\"trangThai\":\"DA_DANG_KY\"}");
                send(ex, 200, tb.get("SV001"));
            } else if ("DELETE".equals(m) && p.length() > 9) {
                tb.put("SV001", "{\"trangThai\":\"DA_HUY\"}");
                send(ex, 200, tb.get("SV001"));
            } else send(ex, 405, "{}");
        });
        sv.createContext("/thong-bao", ex -> {
            String id = ex.getRequestURI().getPath().substring(11);
            String out = tb.get(id);
            send(ex, out != null ? 200 : 404, out != null ? out : "{}");
        });
        sv.start();
    }
    static void send(com.sun.net.httpserver.HttpExchange ex, int code, String s) throws IOException {
        byte[] res = s.getBytes("UTF-8");
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(code, res.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(res); }
    }
}