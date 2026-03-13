package se.iths.lw.websocketserver;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint("/chat")
public class ChatServer {
    @OnOpen
    public void onOpen(Session session){
        System.out.println("Client connected: " + session.getId());
    }

    @OnMessage
    public String onMessage(String message){
        return "Server received: " + message;
    }

    @OnClose
    public void onClose(Session session) {
        System.out.println("Client disconnected: " + session.getId());
    }

}
