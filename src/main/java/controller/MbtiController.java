package controller;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import model.MbtiRequest;
import model.MbtiResult;
import service.MbtiService;

import java.io.OutputStream;

public class MbtiController implements HttpHandler {

    @Override
    public void handle(HttpExchange ex) {
        try {
            if (ex.getRequestMethod().equals("POST")) {
                var json = new String(ex.getRequestBody().readAllBytes());
                var req = new Gson().fromJson(json, MbtiRequest.class);

                var result = MbtiService.calculate(req);
                var resJson = new Gson().toJson(new MbtiResult(result));

                ex.sendResponseHeaders(200, resJson.getBytes().length);
                try (OutputStream os = ex.getResponseBody()) {
                    os.write(resJson.getBytes());
                }
                return;
            }

            ex.sendResponseHeaders(405, 0);
            ex.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
