package com.nhnacademy.server.thread.channel;

import java.net.Socket;
import java.util.Objects;

//로그인 상태(세션)을 저장/관리 하는곳, 현재 스레드가 처리중인 클라이언트 정보를 저장,조회하는 관리클래스

public class Session {

    private static final ThreadLocal<Socket> currentSocketLocal = new ThreadLocal<>();
    private static final ThreadLocal<String> currentIdLocal=new ThreadLocal<>();

    public static void initializeSocket(Socket socket)
    {
        currentSocketLocal.set(socket);
    }

    public static void reset(){
        currentIdLocal.remove();
        currentSocketLocal.remove();
    }

    public static Socket getCurrentSocket(){
        return currentSocketLocal.get();
    }

    public static String getCurrentId(){
        return currentIdLocal.get();
    }

    public static boolean isLogin(){
        return Objects.nonNull(currentIdLocal.get()); //현 id가 있으면 true
    }

}
