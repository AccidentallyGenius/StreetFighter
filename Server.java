package StreetFighter;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
   private final ServerSocket serverSocket;
   public Socket socketObj;

   public Server(ServerSocket serverSocket) {
      this.serverSocket = serverSocket;
      System.out.println("Server Started...");
   }

   public void startServer() {
      while(true) {
         try {
            if (!this.serverSocket.isClosed()) {
               this.socketObj = this.serverSocket.accept();
               System.out.println("NEW CLIENT CONNECTED");
               ClientHandler clientHandler = new ClientHandler(this.socketObj);
               Thread clientRunner = new Thread(clientHandler);
               clientRunner.start();
               continue;
            }
         } catch (Exception var3) {
            this.closeServer();
            System.out.println("Error connecting to client");
         }

         return;
      }
   }

   public void closeServer() {
      try {
         if (this.serverSocket != null) {
            this.serverSocket.close();
         }
      } catch (IOException var2) {
         System.out.println("Error closing server");
      }

   }

   public static void main(String[] args) {
      ServerSocket socket;
      try {
         socket = new ServerSocket(1234, 1);
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }

      Server ChatServer = new Server(socket);
      ChatServer.startServer();
   }
}
