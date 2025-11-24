package app;

import controller.MbtiController;

import static spark.Spark.*;

public class App {
    public static void main(String[] args) {

        // 포트 설정
        port(8080);

        // 정적 파일 (HTML, JS, 이미지) 위치
        // 예: src/main/resources/public 안에 넣어두면 됨
        staticFiles.location("/public");

        // 컨트롤러 생성
        MbtiController controller = new MbtiController();

        // MBTI API
        post("/api/mbti", "application/json", controller::handleMbti);
    }
}
