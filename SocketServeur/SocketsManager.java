package IHM.SocketServeur;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class SocketsManager {
    public static ArrayList<CustomSocket> list_of_socket=new ArrayList<CustomSocket>();

    public  static  void diffuserMessage(String msg) throws IOException {
        for (int i =0;i<SocketsManager.list_of_socket.size();i++){
            PrintWriter pw=new PrintWriter(SocketsManager.list_of_socket.get(i).s.getOutputStream());
            pw.println("msg :"+msg+" recu de :"+SocketsManager.list_of_socket.get(i).id);
            pw.flush();
        }
    }

}
