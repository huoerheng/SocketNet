package org.net;

import java.io.IOException;
import java.net.*;

public class InetAddressDemo_send {
    public static void main(String[] args) throws IOException {
        //UDP 是点对点通信，发送和接收必须分开运行，不能写在一个类里同时跑！
        //-----------------------------------UDP发送数据----------------------------------
        //打包数据
        String str = "hello world";
        byte[] bytes = str.getBytes();
        InetAddress add = InetAddress.getByName("127.0.0.1");
        String hostName = add.getHostName();
        int port = 8888;
        DatagramPacket dp = new DatagramPacket(bytes, bytes.length,add,port);

        //发送数据
        DatagramSocket ds = new DatagramSocket();
        ds.send(dp);
        ds.close();
        System.out.println("发送完毕");



    }
}
