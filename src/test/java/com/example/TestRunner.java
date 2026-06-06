//package com.example;
//
//import static net.grinder.script.Grinder.grinder;
//import org.junit.Before;
//import org.junit.BeforeClass;
//import org.junit.Test;
//import org.junit.runner.RunWith;
//
//import net.grinder.scriptbase.GrinderRunner;
//import net.grinder.scriptbase.STestPlusResponses;
//import net.grinder.script.GTest;
//import org.ngrinder.http.GridHTTPRequest;
//import net.grinder.plugin.http.HTTPPluginControl;
//import org.ngrinder.http.GridHTTPRequest;
//import org.ngrinder.http.HTTPResponse;
//
//@RunWith(GrinderRunner)
//public class TestRunner extends STestPlusResponses {
//
//    public static GTest test;
//    public static GridHTTPRequest request;
//
//    @BeforeClass
//    public static void beforeClass() {
//        test = new GTest(1, "티켓 예매 동시성 테스트");
//        request = new GridHTTPRequest();
//    }
//
//    @Before
//    public void before() {
//        test.record(this, "testRequest");
//    }
//
//    @Test
//    public void testRequest() {
//        // 💡 내 자바 웹 서버 주소 (1번 콘서트 예매 API라고 가정)
//        String url = "http://host.docker.internal:8080/tickets/reserve";
//
//        // 매번 다른 유저가 들어오도록 스레드 번호를 조합해 ID 생성
//        String userId = "user_" + grinder.getThreadNumber();
//        String jsonBody = "{\"concertId\": 1, \"userId\": \"" + userId + "\"}";
//
//        request.setRequestHeader("Content-Type", "application/json");
//
//        // 실제 요청 발사!
//        HTTPResponse response = request.POST(url, jsonBody.getBytes());
//    }
//}