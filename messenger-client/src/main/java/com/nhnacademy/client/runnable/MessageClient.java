package com.nhnacademy.client.runnable;

import lombok.extern.slf4j.Slf4j;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;

@Slf4j
public class MessageClient implements Runnable{
    private static final String DEFAULT_ADDRESS="Localhost";
    private static final int DEFAULT_PORT=8889;
    private final String serverAddress;
    private final int serverPort;
    private final Socket clientSocket;

    public MessageClient(){
        this(DEFAULT_ADDRESS,DEFAULT_PORT);
    }

    public MessageClient(String serverAddress,int serverPort){
        if(serverAddress==null ||serverAddress.isBlank()||serverPort<0||serverPort>65535){
            throw new IllegalArgumentException();
        }

        this.serverAddress=serverAddress;
        this.serverPort=serverPort;

        try{
            clientSocket=new Socket(this.serverAddress,this.serverPort);
        } catch (Exception e) {
            log.debug("소켓 생성 에러: {}",e.getMessage(),e);
            throw new RuntimeException(e);
            }
    }


    @Override
    public void run() {
        try(
            PrintWriter clientOut=new PrintWriter(clientSocket.getOutputStream(),false);
            BufferedReader clientIn=new BufferedReader(new InputStreamReader(clientSocket.getInputStream())); //네트워크에서 들어옴
            BufferedReader stdIn=new BufferedReader(new InputStreamReader(System.in)); //키보드에서 들어옴
        ){
            System.out.print("send-message:");

            String userMessage;
            while((userMessage=stdIn.readLine())!=null){
                clientOut.println(userMessage);
                System.out.println(String.format("[client]받은 메시지: %s",clientIn.readLine()));
                System.out.print("send-message:");
            }
        }catch (Exception e){
            log.debug("message: {}",e.getMessage(),e);
            log.debug("client close");
            if(e instanceof InterruptedException){
                log.debug("종료!");
            }
        }finally {
            if(clientSocket!=null){
                try{
                    clientSocket.close();
                }catch (IOException e){
                    throw new RuntimeException(e);
                }
            }
        }
    }
}


