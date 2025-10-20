package source;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MyServerSocket extends WebSocketServer {

    DateTimeFormatter form = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    private InetAddress addr;
    private int port;


    public MyServerSocket(InetSocketAddress address) {
        super(address);
        addr = address.getAddress();
        port = address.getPort();
    }

    @Override
    public void onOpen(WebSocket webSocket, ClientHandshake clientHandshake) {
        System.out.println("Новое подключение");

        new Thread(() -> {
            try{
                while(webSocket.isOpen()){
                    String date = LocalDateTime.now().format(form);
                    webSocket.send("Текущее время: " + date);
                    Thread.sleep(5000);
                }
            }catch(InterruptedException e){
                e.printStackTrace();
            }
        }).start();
    }

    @Override
    public void onClose(WebSocket webSocket, int i, String s, boolean b) {
        System.out.println("Подключение разорвано");
    }

    @Override
    public void onMessage(WebSocket webSocket, String s) {
        System.out.println("Сообщение: " + s);
    }

    @Override
    public void onError(WebSocket webSocket, Exception e) {
        System.out.println(e.getMessage());
    }

    @Override
    public void onStart() {
        System.out.println("Сервер запустился!");
        System.out.println("Эндпоинт: ws:/"+ addr+ ":"+port);
    }

    public void stopServer(){
        try{
            System.out.println("Остановка сервера!");
            stop(1000);
            System.out.println("Сервер остановлен.");
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
        catch (Exception e){
            System.err.println(e.getMessage());
        }
    }

}