package com.aether.claudiabridge;

import java.time.Duration;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import javax.net.SocketFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONObject;

/* JADX INFO: compiled from: WsClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\u0018\u00002\u00020\u0001B\u007f\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007\u00126\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\t\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000eJ\u0006\u0010\u001a\u001a\u00020\u0005J\u000e\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001fR\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R>\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/aether/claudiabridge/WsClient;", "", "onMessage", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "", "onOpen", "Lkotlin/Function0;", "onClose", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "code", "", "reason", "onFailure", "socketFactory", "Ljavax/net/SocketFactory;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ljavax/net/SocketFactory;)V", "client", "Lokhttp3/OkHttpClient;", "ws", "Lokhttp3/WebSocket;", "connect", "url", "disconnect", "send", "json", "sendBinary", "bytes", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WsClient {
    private OkHttpClient client;
    private final Function2<Integer, String, Unit> onClose;
    private final Function1<String, Unit> onFailure;
    private final Function1<JSONObject, Unit> onMessage;
    private final Function0<Unit> onOpen;
    private final SocketFactory socketFactory;
    private WebSocket ws;

    /* JADX WARN: Multi-variable type inference failed */
    public WsClient(Function1<? super JSONObject, Unit> onMessage, Function0<Unit> onOpen, Function2<? super Integer, ? super String, Unit> onClose, Function1<? super String, Unit> onFailure, SocketFactory socketFactory) {
        Intrinsics.checkNotNullParameter(onMessage, "onMessage");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        this.onMessage = onMessage;
        this.onOpen = onOpen;
        this.onClose = onClose;
        this.onFailure = onFailure;
        this.socketFactory = socketFactory;
    }

    public /* synthetic */ WsClient(Function1 function1, Function0 function0, Function2 function2, Function1 function3, SocketFactory socketFactory, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, function0, function2, function3, (i & 16) != 0 ? null : socketFactory);
    }

    public final void connect(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        disconnect();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        Duration durationOfSeconds = Duration.ofSeconds(20L);
        Intrinsics.checkNotNullExpressionValue(durationOfSeconds, "ofSeconds(...)");
        OkHttpClient.Builder builderPingInterval = builder.pingInterval(durationOfSeconds);
        SocketFactory socketFactory = this.socketFactory;
        if (socketFactory != null) {
            builderPingInterval.socketFactory(socketFactory);
        }
        OkHttpClient okHttpClientBuild = builderPingInterval.build();
        this.client = okHttpClientBuild;
        this.ws = okHttpClientBuild.newWebSocket(new Request.Builder().url(url).build(), new WebSocketListener() { // from class: com.aether.claudiabridge.WsClient.connect.2
            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                WsClient.this.onClose.invoke(Integer.valueOf(code), reason);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosing(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                webSocket.close(1000, null);
                WsClient.this.onClose.invoke(Integer.valueOf(code), reason);
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t, "t");
                Function1 function1 = WsClient.this.onFailure;
                String message = t.getMessage();
                if (message == null) {
                    message = "websocket failure";
                }
                function1.invoke(message);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                try {
                    WsClient.this.onMessage.invoke(new JSONObject(text));
                } catch (Exception e) {
                }
            }

            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                WsClient.this.onOpen.invoke();
            }
        });
    }

    public final void disconnect() {
        Dispatcher dispatcher;
        ExecutorService executorService;
        try {
            WebSocket webSocket = this.ws;
            if (webSocket != null) {
                webSocket.close(1000, null);
            }
            OkHttpClient okHttpClient = this.client;
            if (okHttpClient != null && (dispatcher = okHttpClient.dispatcher()) != null && (executorService = dispatcher.executorService()) != null) {
                executorService.shutdown();
            }
        } catch (Exception e) {
        }
        this.ws = null;
        this.client = null;
    }

    public final void send(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            WebSocket webSocket = this.ws;
            if (webSocket != null) {
                String string = json.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                webSocket.send(string);
            }
        } catch (Exception e) {
        }
    }

    public final void sendBinary(byte[] bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        try {
            WebSocket webSocket = this.ws;
            if (webSocket != null) {
                webSocket.send(ByteString.INSTANCE.of(Arrays.copyOf(bytes, bytes.length)));
            }
        } catch (Exception e) {
        }
    }
}
