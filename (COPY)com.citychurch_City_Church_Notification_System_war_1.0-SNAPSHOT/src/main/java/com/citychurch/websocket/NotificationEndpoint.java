package com.citychurch.websocket;

import javax.websocket.OnClose;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@ServerEndpoint("/notifications")
public class NotificationEndpoint {

    private static final Set<Session> activeSessions = new CopyOnWriteArraySet<>();

    @OnOpen
    public void onOpen(Session session) {
        activeSessions.add(session);
    }

    @OnClose
    public void onClose(Session session) {
        activeSessions.remove(session);
    }

    // Broadcast message to all connected WebSocket clients
    public static void broadcastMessage(String message) {
        for (Session session : activeSessions) {
            if (session.isOpen()) {
                try {
                    session.getBasicRemote().sendText(message);
                } catch (IOException e) {
                    System.err.println("Failed to send WebSocket message: " + e.getMessage());
                }
            }
        }
    }
}