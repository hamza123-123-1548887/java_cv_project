package IHM.SocketServeur;

import java.io.IOException;
import java.io.PrintWriter;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SocketsManager {
    public static List<CustomSocket> list_of_socket = new CopyOnWriteArrayList<>();

    public static void diffuserMessage(String msg) throws IOException {
        // guard: ignore null or messages without a space (e.g. "@all" with no text)
        if (msg == null || !msg.contains(" ")) return;

        int spaceIdx = msg.indexOf(" ");
        String prefix  = msg.substring(0, spaceIdx);
        String content = msg.substring(spaceIdx + 1);

        if (prefix.equals("@all")) {
            for (int i = 0; i < SocketsManager.list_of_socket.size(); i++) {
                PrintWriter pw = new PrintWriter(SocketsManager.list_of_socket.get(i).s.getOutputStream());
                pw.println("msg :" + content);
                pw.flush();
            }
        } else if (prefix.startsWith("@")) {
            String id = prefix.substring(1); // remove the "@"
            for (int i = 0; i < SocketsManager.list_of_socket.size(); i++) {
                if (SocketsManager.list_of_socket.get(i).id.equals(id)) {
                    PrintWriter pw = new PrintWriter(SocketsManager.list_of_socket.get(i).s.getOutputStream());
                    pw.println("msg :" + content);
                    pw.flush();
                }
            }
        }
    }

}
