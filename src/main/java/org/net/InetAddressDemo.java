package org.net;

import java.net.InetAddress;

public class InetAddressDemo {
    public static void main(String[] args) {

        try {
            InetAddress add = InetAddress.getByName("Sleepyhead");
            byte[] address = add.getAddress();
            for(byte a:address){
                System.out.print(a);
            }
            System.out.println();

            String hostName = add.getHostName();
            System.out.println(hostName);

            String hostAddress = add.getHostAddress();
            System.out.println(hostAddress);

        }catch (Exception e){
            System.out.println(e);
        }

    }
}

