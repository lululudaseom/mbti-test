package controller;

import com.google.gson.Gson;
import service.MbtiService;
import spark.Request;
import spark.Response;

public class MbtiController {

    private final MbtiService mbtiService;
    private final Gson gson = new Gson();

    public MbtiController() {
        this.mbtiService = new MbtiService();
    }

    /**
     * Spark용 핸들러
     * POST /api/mbti
     * body: { "answers": [1,2,3,4,...,12개] }
     * 응답: { "type": "ISTP" }
     */
    public Object handleMbti(Request req, Response res) {
        res.type("application/json");

        // 1. JSON 바디 파싱
        MbtiRequest body = gson.fromJson(req.body(), MbtiRequest.class);
        int[] answers = (body != null) ? body.answers : null;

        // 2. 서비스 호출해서 MBTI 계산
        String type = mbtiService.calculateMbti(answers);

        // 3. 응답 JSON 만들기
        MbtiResponse response = new MbtiResponse(type);
        return gson.toJson(response);
    }

    // JSON 파싱용 DTO
    private static class MbtiRequest {
        int[] answers;
    }

    // 응답용 DTO
    private static class MbtiResponse {
        String type;

        MbtiResponse(String type) {
            this.type = type;
        }
    }
}
