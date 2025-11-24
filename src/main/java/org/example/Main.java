package org.example;

import controller.MbtiController;

import static spark.Spark.*;

public class Main {
    public static void main(String[] args) {

        port(8080);                         // http://localhost:8080
        staticFiles.location("/public");    // resources/public 아래 정적 파일

        MbtiController controller = new MbtiController();

        post("/api/mbti", "application/json",
                (req, res) -> controller.handleMbti(req, res));

    }
}
