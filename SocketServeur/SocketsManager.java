package IHM.SocketServeur;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class SocketsManager {
    public static List<CustomSocket> list_of_socket = new CopyOnWriteArrayList<>();

    public static void diffuserMessage(String msg) throws IOException {
        if (msg.substring(0, msg.indexOf(" ")).equals("@all")) {
            for (int i = 0; i < SocketsManager.list_of_socket.size(); i++) {
                PrintWriter pw = new PrintWriter(SocketsManager.list_of_socket.get(i).s.getOutputStream());
                pw.println("msg :" + msg.substring(msg.indexOf(" ") + 1));
                pw.flush();
            }
        } else {
            String id = msg.substring(msg.indexOf("@") + 1, msg.indexOf(" "));
            String newmsg = msg.substring(msg.indexOf(" ") + 1);
            for (int i = 0; i < SocketsManager.list_of_socket.size(); i++) {
                if (SocketsManager.list_of_socket.get(i).id.equals(id)) {
                    PrintWriter pw = new PrintWriter(SocketsManager.list_of_socket.get(i).s.getOutputStream());
                    pw.println("msg :" + newmsg);
                    pw.flush();
                }
            }

        }
    }

}
