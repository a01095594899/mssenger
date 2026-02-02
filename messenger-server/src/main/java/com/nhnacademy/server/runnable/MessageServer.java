package com.nhnacademy.server.runnable;

import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;


//디폴트 포트번호, 포트,서버소켓
@Slf4j
public class MessageServer implements Runnable {
    private static final int DEFAULT_PORT=8889;
    private final int port;
    private final ServerSocket serverSocket; //서버쪽에서 TCP연결을 받기위한 소켓(연결 수락, 서버 입구)

    public MessageServer(){
        this(DEFAULT_PORT);
    }

    public MessageServer(int port){
        if(port<0||port>65535)throw new IllegalArgumentException();
        this.port=port;

        try{
            this.serverSocket=new ServerSocket(port); //포트를 os에 등록후 저장
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }


    @Override
    public void run() {
        while(!Thread.currentThread().isInterrupted()){
            try(
                Socket client=serverSocket.accept();
                BufferedReader clientIn=new BufferedReader(new InputStreamReader(client.getInputStream())); //바이트->문자 수동연결
                PrintWriter clientOut=new PrintWriter(client.getOutputStream(),false); //문자->바이트 자동연결
                ){

                InetAddress inetAddress=client.getInetAddress();
                String address=inetAddress.getHostAddress();
                int port=client.getPort();

                String recvMessage=null;

                while((recvMessage=clientIn.readLine())!=null){

                        log.debug("[server]수신 메시지:{}",recvMessage);
                        clientOut.println(recvMessage);
                        clientOut.flush();

                    }

                }catch (IOException e) {
                if(serverSocket.isClosed()){
                    Thread.currentThread().interrupt();
                }else{
                    log.error("server error",e);
                }

            }
        }
    }


}
