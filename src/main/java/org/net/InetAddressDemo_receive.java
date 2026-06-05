package org.net;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class InetAddressDemo_receive {
    public static void main(String[] args) throws IOException {
        //-----------------------------------UDP接收数据----------------------------------
        // 监听 8080 端口
        DatagramSocket ds = new DatagramSocket(8888);
        System.out.println("UDP 接收端已启动，监听端口 8888...");

        // 准备接收数组
        byte[] buf = new byte[1024];
        DatagramPacket dp = new DatagramPacket(buf, buf.length);

        // 阻塞接收
        ds.receive(dp);

        // 获取发送方信息
        InetAddress address = dp.getAddress();
        int port = dp.getPort();
        int len = dp.getLength();

        // 正确解析字符串
        String msg = new String(dp.getData(), 0, len);

        System.out.println("来自 " + address + ":" + port);
        System.out.println("收到消息: " + msg);

        ds.close();
    }
}
