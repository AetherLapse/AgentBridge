package com.aether.claudiabridge;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.SocketFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VpnProtectingSocketFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tH\u0016J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/aether/claudiabridge/VpnProtectingSocketFactory;", "Ljavax/net/SocketFactory;", "base", "(Ljavax/net/SocketFactory;)V", "createSocket", "Ljava/net/Socket;", "host", "Ljava/net/InetAddress;", "port", "", "localHost", "localPort", "", "protect", "", "s", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class VpnProtectingSocketFactory extends SocketFactory {
    private final SocketFactory base;

    public VpnProtectingSocketFactory(SocketFactory base) {
        Intrinsics.checkNotNullParameter(base, "base");
        this.base = base;
    }

    private final void protect(Socket s) {
        ClaudiaVpnService companion = ClaudiaVpnService.INSTANCE.getInstance();
        if (companion == null) {
            return;
        }
        try {
            companion.protect(s);
        } catch (Exception e) {
        }
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        Socket socketCreateSocket = this.base.createSocket();
        Intrinsics.checkNotNull(socketCreateSocket);
        protect(socketCreateSocket);
        Intrinsics.checkNotNullExpressionValue(socketCreateSocket, "also(...)");
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String host, int port) throws IOException {
        Intrinsics.checkNotNullParameter(host, "host");
        Socket socketCreateSocket = this.base.createSocket(host, port);
        Intrinsics.checkNotNull(socketCreateSocket);
        protect(socketCreateSocket);
        Intrinsics.checkNotNullExpressionValue(socketCreateSocket, "also(...)");
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String host, int port, InetAddress localHost, int localPort) throws IOException {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(localHost, "localHost");
        Socket socketCreateSocket = this.base.createSocket(host, port, localHost, localPort);
        Intrinsics.checkNotNull(socketCreateSocket);
        protect(socketCreateSocket);
        Intrinsics.checkNotNullExpressionValue(socketCreateSocket, "also(...)");
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress host, int port) throws IOException {
        Intrinsics.checkNotNullParameter(host, "host");
        Socket socketCreateSocket = this.base.createSocket(host, port);
        Intrinsics.checkNotNull(socketCreateSocket);
        protect(socketCreateSocket);
        Intrinsics.checkNotNullExpressionValue(socketCreateSocket, "also(...)");
        return socketCreateSocket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress host, int port, InetAddress localHost, int localPort) throws IOException {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(localHost, "localHost");
        Socket socketCreateSocket = this.base.createSocket(host, port, localHost, localPort);
        Intrinsics.checkNotNull(socketCreateSocket);
        protect(socketCreateSocket);
        Intrinsics.checkNotNullExpressionValue(socketCreateSocket, "also(...)");
        return socketCreateSocket;
    }
}
