/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec
 *  java.io.IOException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.DatagramPacket
 *  java.net.DatagramSocket
 *  java.net.InetAddress
 *  java.net.InetSocketAddress
 *  java.net.MulticastSocket
 *  java.net.SocketAddress
 *  java.net.SocketException
 */
package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketAddress;
import java.net.SocketException;

public final class UdpDataSource
implements DataSource {
    public static final int DEAFULT_SOCKET_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_MAX_PACKET_SIZE = 2000;
    private InetAddress address;
    private final TransferListener<? super UdpDataSource> listener;
    private MulticastSocket multicastSocket;
    private boolean opened;
    private final DatagramPacket packet;
    private final byte[] packetBuffer;
    private int packetRemaining;
    private DatagramSocket socket;
    private InetSocketAddress socketAddress;
    private final int socketTimeoutMillis;
    private Uri uri;

    public UdpDataSource(TransferListener<? super UdpDataSource> transferListener) {
        this(transferListener, 2000);
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> transferListener, int n2) {
        this(transferListener, n2, 8000);
    }

    public UdpDataSource(TransferListener<? super UdpDataSource> transferListener, int n2, int n3) {
        this.listener = transferListener;
        this.socketTimeoutMillis = n3;
        byte[] arrby = new byte[n2];
        this.packetBuffer = arrby;
        this.packet = new DatagramPacket(arrby, 0, n2);
    }

    @Override
    public final void close() {
        DatagramSocket datagramSocket;
        this.uri = null;
        MulticastSocket multicastSocket = this.multicastSocket;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup(this.address);
            }
            catch (IOException iOException) {}
            this.multicastSocket = null;
        }
        if ((datagramSocket = this.socket) != null) {
            datagramSocket.close();
            this.socket = null;
        }
        this.address = null;
        this.socketAddress = null;
        this.packetRemaining = 0;
        if (this.opened) {
            this.opened = false;
            TransferListener<? super UdpDataSource> transferListener = this.listener;
            if (transferListener != null) {
                transferListener.onTransferEnd(this);
            }
        }
    }

    @Override
    public final Uri getUri() {
        return this.uri;
    }

    @Override
    public final long open(DataSpec dataSpec) throws UdpDataSourceException {
        block6 : {
            Uri uri;
            this.uri = uri = dataSpec.uri;
            String string2 = uri.getHost();
            int n2 = this.uri.getPort();
            try {
                this.address = InetAddress.getByName((String)string2);
                this.socketAddress = new InetSocketAddress(this.address, n2);
                if (this.address.isMulticastAddress()) {
                    MulticastSocket multicastSocket;
                    this.multicastSocket = multicastSocket = new MulticastSocket((SocketAddress)this.socketAddress);
                    multicastSocket.joinGroup(this.address);
                    this.socket = this.multicastSocket;
                    break block6;
                }
                this.socket = new DatagramSocket((SocketAddress)this.socketAddress);
            }
            catch (IOException iOException) {
                throw new UdpDataSourceException(iOException);
            }
        }
        try {
            this.socket.setSoTimeout(this.socketTimeoutMillis);
        }
        catch (SocketException socketException) {
            throw new UdpDataSourceException((IOException)((Object)socketException));
        }
        this.opened = true;
        TransferListener<? super UdpDataSource> transferListener = this.listener;
        if (transferListener != null) {
            transferListener.onTransferStart(this, dataSpec);
        }
        return -1L;
    }

    @Override
    public final int read(byte[] arrby, int n2, int n3) throws UdpDataSourceException {
        if (n3 == 0) {
            return 0;
        }
        if (this.packetRemaining == 0) {
            int n4;
            try {
                this.socket.receive(this.packet);
            }
            catch (IOException iOException) {
                throw new UdpDataSourceException(iOException);
            }
            this.packetRemaining = n4 = this.packet.getLength();
            TransferListener<? super UdpDataSource> transferListener = this.listener;
            if (transferListener != null) {
                transferListener.onBytesTransferred(this, n4);
            }
        }
        int n5 = this.packet.getLength();
        int n6 = this.packetRemaining;
        int n7 = n5 - n6;
        int n8 = Math.min((int)n6, (int)n3);
        System.arraycopy((Object)this.packetBuffer, (int)n7, (Object)arrby, (int)n2, (int)n8);
        this.packetRemaining -= n8;
        return n8;
    }

    public static final class UdpDataSourceException
    extends IOException {
        public UdpDataSourceException(IOException iOException) {
            super((Throwable)iOException);
        }
    }

}

