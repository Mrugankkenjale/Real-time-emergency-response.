package com.example.emergency.realtime;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;
import org.springframework.web.socket.handler.ConcurrentWebSocketSessionDecorator;
import java.io.IOException;
import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
@Component
public class LiveEventHandler extends TextWebSocketHandler {
  private final Map<String,WebSocketSession> sessions=new ConcurrentHashMap<>();
  private final ObjectMapper json;
  public LiveEventHandler(ObjectMapper json){this.json=json;}
  @Override public void afterConnectionEstablished(WebSocketSession session)throws Exception{WebSocketSession safe=new ConcurrentWebSocketSessionDecorator(session,5000,256*1024);sessions.put(session.getId(),safe);safe.sendMessage(new TextMessage(json.writeValueAsString(Map.of("type","CONNECTED","timestamp",Instant.now()))));}
  @Override public void afterConnectionClosed(WebSocketSession session,CloseStatus status){sessions.remove(session.getId());}
  public void broadcast(String type,Object data){String payload;try{payload=json.writeValueAsString(Map.of("type",type,"timestamp",Instant.now(),"data",data));}catch(Exception e){return;}sessions.values().forEach(s->{if(s.isOpen())try{s.sendMessage(new TextMessage(payload));}catch(IOException e){sessions.remove(s.getId());}});}
}
