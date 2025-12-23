package com.msb.test17;

import java.io.*;
import java.net.Socket;

public class TestClient {//客户端

    public static void main(String[] args) throws IOException {
        System.out.println("客户端启动");
        //套接字：指定服务器的ip和端口号
        Socket s = new Socket("192.168.199.217",8888);
        //对于程序员来说，感受利用输出流在传送数据：
        OutputStream os = s.getOutputStream();
        DataOutputStream dos = new DataOutputStream(os);
        //传送数据：
        dos.writeUTF("你好，服务器，我是客户端");

        //对服务器返回的数据做处理：
        InputStream is = s.getInputStream();
        DataInputStream dis = new DataInputStream(is);
        String str = dis.readUTF();
        System.out.println("服务器对我说：" + str);

        //流、网络资源关闭：
        dos.close();
        os.close();
        s.close();
    }
}
