package StreetFighter;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

public class ClientHandler implements Runnable {
   private static final ArrayList<ClientHandler> Clients = new ArrayList();
   private Socket handlerSocket;
   private ObjectOutputStream commandWriter;
   private ObjectInputStream commandReader;

   public ClientHandler(Socket socket) {
      try {
         this.handlerSocket = socket;
         this.commandWriter = new ObjectOutputStream(this.handlerSocket.getOutputStream());
         this.commandReader = new ObjectInputStream(this.handlerSocket.getInputStream());
         Clients.add(this);
      } catch (IOException var3) {
         System.out.println("Error handling client");
      }

   }

   public void run() {
      while(this.handlerSocket.isConnected()) {
         try {
            GameState clientMessage = (GameState)this.commandReader.readObject();
            System.out.println(clientMessage);
            this.broadcastMessage(clientMessage);
         } catch (ClassNotFoundException | IOException var2) {
            this.removeClient();
            System.out.println("Error broadcasting message to clients");
         }
      }

   }

   public synchronized void broadcastMessage(GameState gameState) {
      Iterator var2 = Clients.iterator();

      while(var2.hasNext()) {
         ClientHandler client = (ClientHandler)var2.next();

         try {
            synchronized(client.commandWriter) {
               client.commandWriter.reset();
               client.commandWriter.writeObject(gameState);
               client.commandWriter.flush();
            }
         } catch (IOException var7) {
            System.out.println("Error broadcasting message to clients");
         }
      }

   }

   public void removeClient() {
      try {
         Clients.remove(this);
         this.commandReader.close();
         this.commandWriter.close();
         this.handlerSocket.close();
      } catch (IOException var2) {
         System.out.println("Error removing client");
      }

   }
}
