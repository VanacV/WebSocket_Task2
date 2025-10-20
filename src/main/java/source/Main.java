package source;

import java.net.InetSocketAddress;

public class Main {

    public static void main(String[] args) {
        MyServerSocket serverSocket = new MyServerSocket(new InetSocketAddress("127.0.0.1", 2000));

        try {
            serverSocket.start();
            Runtime.getRuntime().addShutdownHook(new Thread(serverSocket::stopServer));
        }
        catch (Exception e) {
            System.err.println("Ошибка при остановке");
        }
    }
}