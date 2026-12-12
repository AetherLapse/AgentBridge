package com.aether.claudiabridge;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.graphics.Bitmap;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.SocketFactory;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: BridgeService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\bH\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H\u0002J\u0014\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u001e\u0010\u001d\u001a\u00020\u00182\u0014\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00180\u001fH\u0002J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0011H\u0002J\b\u0010\"\u001a\u00020\u0013H\u0002J\u0014\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\b\u0010'\u001a\u00020\u0018H\u0016J\b\u0010(\u001a\u00020\u0018H\u0016J\"\u0010)\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010*\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u0004H\u0016J \u0010,\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\b2\u0006\u0010.\u001a\u00020\u0004H\u0002J\u0006\u0010/\u001a\u00020\u0018J\u0010\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u0011H\u0002J\u000e\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u000204J\u001a\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00132\b\b\u0002\u00107\u001a\u00020\bH\u0002J\b\u00108\u001a\u00020\u0018H\u0002J\b\u00109\u001a\u00020\u0018H\u0002J\b\u0010:\u001a\u00020\u0018H\u0002J\u0018\u0010;\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u00103\u001a\u000204H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/aether/claudiabridge/BridgeService;", "Landroid/app/Service;", "()V", "height", "", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", BridgeService.EXTRA_TOKEN, "", "tunnels", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/net/Socket;", "width", "ws", "Lcom/aether/claudiabridge/WsClient;", BridgeService.EXTRA_URL, "ack", "Lorg/json/JSONObject;", "ok", "", "what", "buildNotification", "Landroid/app/Notification;", "closeTunnel", "", "id", "connectWs", "socketFactory", "Ljavax/net/SocketFactory;", "getLocation", "onResult", "Lkotlin/Function1;", "handleCommand", "cmd", "noControl", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "openTunnel", "host", "port", "reconnectWithProtectedSocket", "send", NotificationCompat.CATEGORY_MESSAGE, "sendVpnPacket", "data", "", "setConnected", "c", "reason", "startBridge", "startForegroundCompat", "stopBridge", "writeTunnel", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BridgeService extends Service {
    public static final String ACTION_START = "com.aether.claudiabridge.START";
    public static final String ACTION_STATE = "com.aether.claudiabridge.STATE";
    public static final String ACTION_STOP = "com.aether.claudiabridge.STOP";
    public static final String CHANNEL_ID = "bridge_channel";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String EXTRA_CONNECTED = "connected";
    public static final String EXTRA_TOKEN = "token";
    public static final String EXTRA_URL = "wsUrl";
    public static final int NOTIF_ID = 1;
    private static volatile boolean connected;
    private static volatile ControlService controlService;
    private static volatile BridgeService instance;
    private int height;
    private int width;
    private WsClient ws;
    private final AtomicBoolean running = new AtomicBoolean(false);
    private String wsUrl = "";
    private String token = "";
    private final ConcurrentHashMap<Integer, Socket> tunnels = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: BridgeService.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/aether/claudiabridge/BridgeService$Companion;", "", "()V", "ACTION_START", "", "ACTION_STATE", "ACTION_STOP", "CHANNEL_ID", "EXTRA_CONNECTED", "EXTRA_TOKEN", "EXTRA_URL", "NOTIF_ID", "", "<set-?>", "", BridgeService.EXTRA_CONNECTED, "getConnected", "()Z", "controlService", "Lcom/aether/claudiabridge/ControlService;", "getControlService", "()Lcom/aether/claudiabridge/ControlService;", "setControlService", "(Lcom/aether/claudiabridge/ControlService;)V", "instance", "Lcom/aether/claudiabridge/BridgeService;", "getInstance", "()Lcom/aether/claudiabridge/BridgeService;", "setInstance", "(Lcom/aether/claudiabridge/BridgeService;)V", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean getConnected() {
            return BridgeService.connected;
        }

        public final ControlService getControlService() {
            return BridgeService.controlService;
        }

        public final BridgeService getInstance() {
            return BridgeService.instance;
        }

        public final void setControlService(ControlService controlService) {
            BridgeService.controlService = controlService;
        }

        public final void setInstance(BridgeService bridgeService) {
            BridgeService.instance = bridgeService;
        }
    }

    private final JSONObject ack(boolean ok, String what) throws JSONException {
        if (ok) {
            JSONObject jSONObjectPut = new JSONObject().put("type", "ack").put(NotificationCompat.CATEGORY_MESSAGE, what + " ok");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        JSONObject jSONObjectPut2 = new JSONObject().put("type", "error").put(NotificationCompat.CATEGORY_MESSAGE, what + " failed");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    private final Notification buildNotification() {
        Notification notificationBuild = new Notification.Builder(this, CHANNEL_ID).setSmallIcon(android.R.drawable.ic_menu_compass).setContentTitle("Claudia Bridge").setContentText("Connected to Claudia — tap to stop").setContentIntent(PendingIntent.getActivity(this, 1, new Intent(this, (Class<?>) MainActivity.class), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL)).setOngoing(true).addAction(0, "Stop", PendingIntent.getService(this, 0, new Intent(this, (Class<?>) BridgeService.class).setAction(ACTION_STOP), AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL)).build();
        Intrinsics.checkNotNullExpressionValue(notificationBuild, "build(...)");
        return notificationBuild;
    }

    private final void closeTunnel(int id) {
        try {
            Socket socketRemove = this.tunnels.remove(Integer.valueOf(id));
            if (socketRemove != null) {
                socketRemove.close();
            }
        } catch (Exception e) {
        }
    }

    private final void connectWs(SocketFactory socketFactory) {
        StringBuilder sbAppend;
        String str;
        String str2 = this.wsUrl;
        if (StringsKt.isBlank(str2)) {
            str2 = MainActivity.DEFAULT_URL;
        }
        String str3 = str2;
        String str4 = this.token;
        if (StringsKt.isBlank(str4)) {
            str4 = MainActivity.DEFAULT_TOKEN;
        }
        String str5 = str4;
        if (StringsKt.contains$default((CharSequence) str3, (CharSequence) "?", false, 2, (Object) null)) {
            sbAppend = new StringBuilder().append(str3);
            str = "&token=";
        } else {
            sbAppend = new StringBuilder().append(str3);
            str = "?token=";
        }
        final String string = sbAppend.append(str).append(str5).toString();
        this.ws = new WsClient(new Function1<JSONObject, Unit>() { // from class: com.aether.claudiabridge.BridgeService.connectWs.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                invoke2(jSONObject);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(JSONObject it) throws JSONException {
                Intrinsics.checkNotNullParameter(it, "it");
                BridgeService.this.handleCommand(it);
            }
        }, new Function0<Unit>() { // from class: com.aether.claudiabridge.BridgeService.connectWs.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() throws JSONException {
                CrashLog.INSTANCE.write("ws", "connected to " + string);
                this.setConnected(true, "ws open");
                BridgeService bridgeService = this;
                JSONObject jSONObjectPut = new JSONObject().put("type", "hello").put("device", Build.MODEL).put("sdk", Build.VERSION.SDK_INT).put("w", this.width).put("h", this.height);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                bridgeService.send(jSONObjectPut);
            }
        }, new Function2<Integer, String, Unit>() { // from class: com.aether.claudiabridge.BridgeService.connectWs.3
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str6) {
                invoke(num.intValue(), str6);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                CrashLog.INSTANCE.write("ws", "closed: code=" + i + " reason='" + reason + "'");
                BridgeService.this.setConnected(false, "closed code=" + i);
            }
        }, new Function1<String, Unit>() { // from class: com.aether.claudiabridge.BridgeService.connectWs.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str6) {
                invoke2(str6);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CrashLog.INSTANCE.write("ws", "FAILED: " + it);
                BridgeService.this.setConnected(false, "failure: " + it);
            }
        }, socketFactory);
        WsClient wsClient = this.ws;
        if (wsClient != null) {
            wsClient.connect(string);
        }
    }

    static /* synthetic */ void connectWs$default(BridgeService bridgeService, SocketFactory socketFactory, int i, Object obj) {
        if ((i & 1) != 0) {
            socketFactory = null;
        }
        bridgeService.connectWs(socketFactory);
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [com.aether.claudiabridge.BridgeService$getLocation$listener$1] */
    private final void getLocation(final Function1<? super JSONObject, Unit> onResult) {
        try {
            Object systemService = getSystemService("location");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
            final LocationManager locationManager = (LocationManager) systemService;
            if (checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") != 0) {
                onResult.invoke(new JSONObject().put("type", "error").put(NotificationCompat.CATEGORY_MESSAGE, "location permission not granted"));
                return;
            }
            Location lastKnownLocation = null;
            Iterator it = CollectionsKt.listOf((Object[]) new String[]{"fused", "network", "gps"}).iterator();
            while (it.hasNext()) {
                try {
                    lastKnownLocation = locationManager.getLastKnownLocation((String) it.next());
                    if (lastKnownLocation != null) {
                        break;
                    }
                } catch (Exception e) {
                }
            }
            if (lastKnownLocation != null) {
                onResult.invoke(new JSONObject().put("type", "location").put("lat", lastKnownLocation.getLatitude()).put("lon", lastKnownLocation.getLongitude()).put("accuracy_m", (int) lastKnownLocation.getAccuracy()).put("provider", lastKnownLocation.getProvider()).put("time", lastKnownLocation.getTime()));
                return;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final ?? r9 = new LocationListener() { // from class: com.aether.claudiabridge.BridgeService$getLocation$listener$1
                @Override // android.location.LocationListener
                public void onLocationChanged(Location l) {
                    Intrinsics.checkNotNullParameter(l, "l");
                    if (booleanRef.element) {
                        return;
                    }
                    booleanRef.element = true;
                    try {
                        locationManager.removeUpdates(this);
                    } catch (Exception e2) {
                    }
                    onResult.invoke(new JSONObject().put("type", "location").put("lat", l.getLatitude()).put("lon", l.getLongitude()).put("accuracy_m", (int) l.getAccuracy()).put("provider", l.getProvider()).put("time", l.getTime()));
                }

                @Override // android.location.LocationListener
                public void onProviderDisabled(String provider) {
                    Intrinsics.checkNotNullParameter(provider, "provider");
                }

                @Override // android.location.LocationListener
                public void onProviderEnabled(String provider) {
                    Intrinsics.checkNotNullParameter(provider, "provider");
                }

                @Override // android.location.LocationListener
                @Deprecated(message = "Deprecated in Java")
                public void onStatusChanged(String provider, int status, Bundle extras) {
                }
            };
            new Thread(new Runnable() { // from class: com.aether.claudiabridge.BridgeService$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    BridgeService.getLocation$lambda$4(booleanRef, locationManager, r9, onResult);
                }
            }).start();
            try {
                locationManager.requestSingleUpdate("gps", (LocationListener) r9, (Looper) null);
            } catch (Exception e2) {
                if (booleanRef.element) {
                    return;
                }
                booleanRef.element = true;
                onResult.invoke(new JSONObject().put("type", "error").put(NotificationCompat.CATEGORY_MESSAGE, "gps unavailable: " + e2.getMessage()));
            }
        } catch (Exception e3) {
            onResult.invoke(new JSONObject().put("type", "error").put(NotificationCompat.CATEGORY_MESSAGE, "location error: " + e3.getMessage()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLocation$lambda$4(Ref.BooleanRef done, LocationManager lm, BridgeService$getLocation$listener$1 listener, Function1 onResult) throws InterruptedException {
        Intrinsics.checkNotNullParameter(done, "$done");
        Intrinsics.checkNotNullParameter(lm, "$lm");
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(onResult, "$onResult");
        Thread.sleep(12000L);
        if (done.element) {
            return;
        }
        done.element = true;
        try {
            lm.removeUpdates(listener);
        } catch (Exception e) {
        }
        onResult.invoke(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:136:0x0386  */
    public final void handleCommand(JSONObject cmd) throws JSONException {
        String message;
        boolean zNoControl;
        boolean zNoControl2;
        boolean zNoControl3;
        boolean zNoControl4;
        String str = "tap";
        String strOptString = cmd.optString("action");
        final String strOptString2 = cmd.optString("id");
        final Function1<JSONObject, Unit> function1 = new Function1<JSONObject, Unit>() { // from class: com.aether.claudiabridge.BridgeService$handleCommand$respond$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) throws JSONException {
                invoke2(jSONObject);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(JSONObject msg) throws JSONException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                String reply = strOptString2;
                Intrinsics.checkNotNullExpressionValue(reply, "$reply");
                if (reply.length() > 0) {
                    msg.put("reply", strOptString2);
                }
                this.send(msg);
            }
        };
        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
        try {
            if (strOptString != null) {
                try {
                    strOptString2 = "data";
                    try {
                        try {
                            try {
                                switch (strOptString.hashCode()) {
                                    case -1320641656:
                                        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                        str = "error";
                                        try {
                                            if (!strOptString.equals("dumpui")) {
                                                break;
                                            } else {
                                                ControlService controlService2 = controlService;
                                                JSONObject jSONObjectDumpUi = controlService2 != null ? controlService2.dumpUi() : null;
                                                if (jSONObjectDumpUi != null) {
                                                    jSONObjectDumpUi.put("reply", strOptString2);
                                                    send(jSONObjectDumpUi);
                                                } else {
                                                    JSONObject jSONObjectPut = new JSONObject().put("type", str).put(strOptString2, "accessibility service not enabled");
                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                                                    function1.invoke(jSONObjectPut);
                                                }
                                            }
                                        } catch (Exception e) {
                                            e = e;
                                            JSONObject jSONObjectPut2 = new JSONObject().put("type", str);
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = "cmd error";
                                            }
                                            JSONObject jSONObjectPut3 = jSONObjectPut2.put(strOptString2, message);
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                                            function1.invoke(jSONObjectPut3);
                                            return;
                                        }
                                        break;
                                    case -1221262756:
                                        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                        str = "error";
                                        if (strOptString.equals("health")) {
                                            JSONObject jSONObjectPut4 = Telemetry.INSTANCE.health(this).put("type", "health");
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
                                            function1.invoke(jSONObjectPut4);
                                        }
                                        break;
                                    case -416447130:
                                        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                        try {
                                            if (strOptString.equals("screenshot")) {
                                                ControlService controlService3 = controlService;
                                                if (controlService3 == null) {
                                                    JSONObject jSONObjectPut5 = new JSONObject().put("type", "error").put(strOptString2, "accessibility service not enabled");
                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
                                                    function1.invoke(jSONObjectPut5);
                                                } else {
                                                    JSONObject jSONObjectPut6 = new JSONObject().put("type", "ack").put(strOptString2, "capturing via a11y");
                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
                                                    function1.invoke(jSONObjectPut6);
                                                    controlService3.takeScreenshotCompat(new Function1<Bitmap, Unit>() { // from class: com.aether.claudiabridge.BridgeService.handleCommand.1
                                                        {
                                                            super(1);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function1
                                                        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                                            invoke2(bitmap);
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                        public final void invoke2(Bitmap bitmap) {
                                                            if (bitmap != null) {
                                                                try {
                                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                    bitmap.compress(Bitmap.CompressFormat.JPEG, 62, byteArrayOutputStream);
                                                                    CrashLog.INSTANCE.write("frames", "a11y captured " + byteArrayOutputStream.size() + " bytes");
                                                                    BridgeService bridgeService = BridgeService.this;
                                                                    JSONObject jSONObjectPut7 = new JSONObject().put("type", "frame").put("w", bitmap.getWidth()).put("h", bitmap.getHeight()).put("t", System.currentTimeMillis()).put("data", Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2));
                                                                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, "put(...)");
                                                                    bridgeService.send(jSONObjectPut7);
                                                                    bitmap.recycle();
                                                                } catch (Exception e2) {
                                                                    CrashLog.INSTANCE.write("frames", "a11y send failed: " + e2);
                                                                }
                                                            }
                                                        }
                                                    });
                                                }
                                            }
                                            str = "error";
                                        } catch (Exception e2) {
                                            e = e2;
                                            str = "error";
                                            JSONObject jSONObjectPut7 = new JSONObject().put("type", str);
                                            message = e.getMessage();
                                            if (message == null) {
                                                message = "cmd error";
                                            }
                                            JSONObject jSONObjectPut8 = jSONObjectPut7.put(strOptString2, message);
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut8, "put(...)");
                                            function1.invoke(jSONObjectPut8);
                                            return;
                                        }
                                        break;
                                    case 106079:
                                        if (strOptString.equals("key")) {
                                            ControlService controlService4 = controlService;
                                            if (controlService4 != null) {
                                                String strOptString3 = cmd.optString("key");
                                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                                zNoControl = controlService4.performGlobal(strOptString3);
                                            } else {
                                                zNoControl = noControl();
                                            }
                                            function1.invoke(ack(zNoControl, "key:" + cmd.optString("key")));
                                        }
                                        str = "error";
                                        break;
                                    case 114595:
                                        if (!strOptString.equals("tap")) {
                                            str = "error";
                                        } else {
                                            ControlService controlService5 = controlService;
                                            function1.invoke(ack(controlService5 != null ? controlService5.performTap((float) cmd.getDouble("x"), (float) cmd.getDouble("y")) : noControl(), "tap"));
                                        }
                                        break;
                                    case 3417674:
                                        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                        if (!strOptString.equals("open")) {
                                            str = "error";
                                        } else {
                                            ControlService controlService6 = controlService;
                                            if (controlService6 != null) {
                                                String strOptString4 = cmd.optString("uri");
                                                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                                                zNoControl2 = controlService6.openUri(strOptString4);
                                            } else {
                                                zNoControl2 = noControl();
                                            }
                                            function1.invoke(ack(zNoControl2, "open"));
                                        }
                                        break;
                                    case 3441010:
                                        if (!strOptString.equals("ping")) {
                                            str = "error";
                                        } else {
                                            JSONObject jSONObjectPut9 = new JSONObject().put("type", "pong");
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, "put(...)");
                                            function1.invoke(jSONObjectPut9);
                                        }
                                        break;
                                    case 3575610:
                                        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                        if (!strOptString.equals("type")) {
                                            str = "error";
                                        } else {
                                            ControlService controlService7 = controlService;
                                            if (controlService7 != null) {
                                                String strOptString5 = cmd.optString("text");
                                                Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                                                zNoControl3 = controlService7.typeText(strOptString5);
                                            } else {
                                                zNoControl3 = noControl();
                                            }
                                            function1.invoke(ack(zNoControl3, "type"));
                                        }
                                        break;
                                    case 94750088:
                                        if (!strOptString.equals("click")) {
                                            str = "error";
                                        } else {
                                            ControlService controlService8 = controlService;
                                            if (controlService8 != null) {
                                                String strOptString6 = cmd.optString("label");
                                                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                                                zNoControl4 = controlService8.clickByLabel(strOptString6);
                                            } else {
                                                zNoControl4 = noControl();
                                            }
                                            function1.invoke(ack(zNoControl4, "click:" + cmd.optString("label")));
                                        }
                                        break;
                                    case 109854522:
                                        if (strOptString.equals("swipe")) {
                                            ControlService controlService9 = controlService;
                                            function1.invoke(ack(controlService9 != null ? controlService9.performSwipe((float) cmd.getDouble("x1"), (float) cmd.getDouble("y1"), (float) cmd.getDouble("x2"), (float) cmd.getDouble("y2"), cmd.optLong("ms", 300L)) : noControl(), "swipe"));
                                        }
                                        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                        str = "error";
                                        break;
                                    case 300226849:
                                        if (strOptString.equals("tunnel_data")) {
                                            int i = cmd.getInt("id");
                                            byte[] bArrDecode = Base64.decode(cmd.getString("data"), 2);
                                            Intrinsics.checkNotNull(bArrDecode);
                                            writeTunnel(i, bArrDecode);
                                        }
                                        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                        str = "error";
                                        break;
                                    case 300568513:
                                        if (!strOptString.equals("tunnel_open")) {
                                            strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                            str = "error";
                                        } else {
                                            int i2 = cmd.getInt("id");
                                            String string = cmd.getString("host");
                                            int i3 = cmd.getInt("port");
                                            Intrinsics.checkNotNull(string);
                                            openTunnel(i2, string, i3);
                                            JSONObject jSONObjectPut10 = new JSONObject().put("type", "ack").put(NotificationCompat.CATEGORY_MESSAGE, "tunnel " + i2 + " opening");
                                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut10, "put(...)");
                                            function1.invoke(jSONObjectPut10);
                                        }
                                        break;
                                    case 662245390:
                                        if (!strOptString.equals("vpn_pkt")) {
                                            strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                            str = "error";
                                        } else {
                                            byte[] bArrDecode2 = Base64.decode(cmd.getString("data"), 2);
                                            ClaudiaVpnService companion = ClaudiaVpnService.INSTANCE.getInstance();
                                            if (companion != null) {
                                                Intrinsics.checkNotNull(bArrDecode2);
                                                companion.writeToTun(bArrDecode2);
                                            }
                                        }
                                        break;
                                    case 716497761:
                                        if (!strOptString.equals("tunnel_close")) {
                                            strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                            str = "error";
                                        } else {
                                            closeTunnel(cmd.getInt("id"));
                                        }
                                        break;
                                    case 1901043637:
                                        if (!strOptString.equals("location")) {
                                            strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                            str = "error";
                                        } else {
                                            getLocation(new Function1<JSONObject, Unit>() { // from class: com.aether.claudiabridge.BridgeService.handleCommand.2
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                {
                                                    super(1);
                                                }

                                                @Override // kotlin.jvm.functions.Function1
                                                public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                                                    invoke2(jSONObject);
                                                    return Unit.INSTANCE;
                                                }

                                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(JSONObject jSONObject) {
                                                    Function1<JSONObject, Unit> function2 = function1;
                                                    JSONObject jSONObjectPut11 = jSONObject == null ? new JSONObject().put("type", "error").put(NotificationCompat.CATEGORY_MESSAGE, "no location fix") : jSONObject;
                                                    Intrinsics.checkNotNull(jSONObjectPut11);
                                                    function2.invoke(jSONObjectPut11);
                                                }
                                            });
                                        }
                                        break;
                                    default:
                                        strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                                        str = "error";
                                        break;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                str = "error";
                                JSONObject jSONObjectPut11 = new JSONObject().put("type", str);
                                message = e.getMessage();
                                if (message == null) {
                                    message = "cmd error";
                                }
                                JSONObject jSONObjectPut12 = jSONObjectPut11.put(strOptString2, message);
                                Intrinsics.checkNotNullExpressionValue(jSONObjectPut12, "put(...)");
                                function1.invoke(jSONObjectPut12);
                                return;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                            str = "error";
                            JSONObject jSONObjectPut13 = new JSONObject().put("type", str);
                            message = e.getMessage();
                            if (message == null) {
                                message = "cmd error";
                            }
                            JSONObject jSONObjectPut14 = jSONObjectPut13.put(strOptString2, message);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut14, "put(...)");
                            function1.invoke(jSONObjectPut14);
                            return;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                } catch (Exception e6) {
                    e = e6;
                    str = "error";
                    strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
                }
            } else {
                str = "error";
                strOptString2 = NotificationCompat.CATEGORY_MESSAGE;
            }
            JSONObject jSONObjectPut15 = new JSONObject().put("type", str).put(strOptString2, "unknown action: " + strOptString);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut15, "put(...)");
            function1.invoke(jSONObjectPut15);
        } catch (Exception e7) {
            e = e7;
        }
    }

    private final boolean noControl() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("type", "error").put(NotificationCompat.CATEGORY_MESSAGE, "accessibility service not enabled");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        send(jSONObjectPut);
        return false;
    }

    private final void openTunnel(final int id, final String host, final int port) {
        new Thread(new Runnable() { // from class: com.aether.claudiabridge.BridgeService$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                BridgeService.openTunnel$lambda$2(host, port, this, id);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:33:0x010b A[Catch: Exception -> 0x010f, TRY_LEAVE, TryCatch #1 {Exception -> 0x010f, blocks: (B:31:0x00fd, B:33:0x010b), top: B:58:0x00fd }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[SYNTHETIC] */
    public static final void openTunnel$lambda$2(String host, int i, BridgeService this$0, int i2) {
        Socket socketRemove;
        Intrinsics.checkNotNullParameter(host, "$host");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Socket socket = null;
        try {
            try {
                socket = new Socket();
                socket.connect(new InetSocketAddress(host, i), 15000);
                this$0.tunnels.put(Integer.valueOf(i2), socket);
                JSONObject jSONObjectPut = new JSONObject().put("type", "tunnel_status").put("id", i2).put("ok", true);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                this$0.send(jSONObjectPut);
                byte[] bArr = new byte[16384];
                InputStream inputStream = socket.getInputStream();
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 < 0) {
                        break;
                    }
                    JSONObject jSONObjectPut2 = new JSONObject().put("type", "tunnel_data").put("id", i2).put("data", Base64.encodeToString(bArr, 0, i3, 2));
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
                    this$0.send(jSONObjectPut2);
                    try {
                        socketRemove = this$0.tunnels.remove(Integer.valueOf(i2));
                        if (socketRemove != null) {
                            socketRemove.close();
                        }
                    } catch (Exception e) {
                    }
                    if (socket != null) {
                        throw th;
                    }
                    try {
                        socket.close();
                        throw th;
                    } catch (Exception e2) {
                        throw th;
                    }
                }
                JSONObject jSONObjectPut3 = new JSONObject().put("type", "tunnel_close").put("id", i2);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                this$0.send(jSONObjectPut3);
                try {
                    Socket socketRemove2 = this$0.tunnels.remove(Integer.valueOf(i2));
                    if (socketRemove2 != null) {
                        socketRemove2.close();
                    }
                } catch (Exception e3) {
                }
                try {
                    socket.close();
                } catch (Exception e4) {
                }
            } catch (Exception e5) {
                try {
                    JSONObject jSONObjectPut4 = new JSONObject().put("type", "tunnel_status").put("id", i2).put("ok", false);
                    String message = e5.getMessage();
                    if (message == null) {
                        message = "connect failed";
                    }
                    JSONObject jSONObjectPut5 = jSONObjectPut4.put("error", message);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
                    this$0.send(jSONObjectPut5);
                } catch (Exception e6) {
                }
                try {
                    JSONObject jSONObjectPut6 = new JSONObject().put("type", "tunnel_close").put("id", i2);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
                    this$0.send(jSONObjectPut6);
                } catch (Exception e7) {
                }
                try {
                    Socket socketRemove3 = this$0.tunnels.remove(Integer.valueOf(i2));
                    if (socketRemove3 != null) {
                        socketRemove3.close();
                    }
                } catch (Exception e8) {
                }
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (Exception e9) {
                    }
                }
            }
        } catch (Throwable th) {
            socketRemove = this$0.tunnels.remove(Integer.valueOf(i2));
            if (socketRemove != null) {
                socketRemove.close();
            }
            if (socket != null) {
                throw th;
            }
            socket.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void send(JSONObject msg) {
        WsClient wsClient;
        if (!this.running.get() || (wsClient = this.ws) == null) {
            return;
        }
        wsClient.send(msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setConnected(boolean c, String reason) {
        connected = c;
        CrashLog.INSTANCE.write("ws", "state: connected=" + c + (StringsKt.isBlank(reason) ^ true ? " (" + reason + ")" : ""));
        try {
            Intent intentPutExtra = new Intent(ACTION_STATE).putExtra(EXTRA_CONNECTED, c);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "putExtra(...)");
            intentPutExtra.setPackage(getPackageName());
            sendBroadcast(intentPutExtra);
        } catch (Exception e) {
        }
    }

    static /* synthetic */ void setConnected$default(BridgeService bridgeService, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        bridgeService.setConnected(z, str);
    }

    private final void startBridge() {
        try {
            Object systemService = getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) systemService).getDefaultDisplay().getRealMetrics(displayMetrics);
            this.width = displayMetrics.widthPixels;
            this.height = displayMetrics.heightPixels;
        } catch (Exception e) {
        }
        this.running.set(true);
        connectWs$default(this, null, 1, null);
    }

    private final void startForegroundCompat() {
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel(CHANNEL_ID, "Claudia Bridge", 2));
        Notification notificationBuildNotification = buildNotification();
        if (Build.VERSION.SDK_INT >= 34) {
            startForeground(1, notificationBuildNotification, 1073741824);
        } else {
            startForeground(1, notificationBuildNotification);
        }
    }

    private final void stopBridge() {
        this.running.set(false);
        setConnected(false, "manual stop");
        WsClient wsClient = this.ws;
        if (wsClient != null) {
            wsClient.disconnect();
        }
        this.ws = null;
        Iterator<Socket> it = this.tunnels.values().iterator();
        while (it.hasNext()) {
            try {
                it.next().close();
            } catch (Exception e) {
            }
        }
        this.tunnels.clear();
    }

    private final void writeTunnel(final int id, final byte[] data) {
        final Socket socket = this.tunnels.get(Integer.valueOf(id));
        if (socket == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.aether.claudiabridge.BridgeService$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                BridgeService.writeTunnel$lambda$3(socket, data, this, id);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeTunnel$lambda$3(Socket sock, byte[] data, BridgeService this$0, int i) {
        Intrinsics.checkNotNullParameter(sock, "$sock");
        Intrinsics.checkNotNullParameter(data, "$data");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            OutputStream outputStream = sock.getOutputStream();
            outputStream.write(data);
            outputStream.flush();
        } catch (Exception e) {
            this$0.closeTunnel(i);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        instance = this;
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (instance == this) {
            instance = null;
        }
        setConnected(false, "service destroyed");
        stopBridge();
        super.onDestroy();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action == null) {
            return 2;
        }
        switch (action.hashCode()) {
            case -1373927676:
                if (action.equals(ACTION_STOP)) {
                    stopBridge();
                    stopSelf();
                    break;
                }
                break;
            case 357901696:
                if (action.equals(ACTION_START)) {
                    String stringExtra = intent.getStringExtra(EXTRA_URL);
                    if (stringExtra == null) {
                        stringExtra = "";
                    }
                    this.wsUrl = stringExtra;
                    String stringExtra2 = intent.getStringExtra(EXTRA_TOKEN);
                    this.token = stringExtra2 != null ? stringExtra2 : "";
                    startForegroundCompat();
                    startBridge();
                    break;
                }
                break;
        }
        return 2;
    }

    public final void reconnectWithProtectedSocket() {
        if (this.running.get()) {
            try {
                WsClient wsClient = this.ws;
                if (wsClient != null) {
                    wsClient.disconnect();
                }
                SocketFactory socketFactory = SocketFactory.getDefault();
                Intrinsics.checkNotNullExpressionValue(socketFactory, "getDefault(...)");
                connectWs(new VpnProtectingSocketFactory(socketFactory));
            } catch (Exception e) {
                CrashLog.INSTANCE.write("ws", "protected reconnect failed: " + e);
            }
        }
    }

    public final void sendVpnPacket(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            JSONObject jSONObjectPut = new JSONObject().put("type", "vpn_pkt").put("data", Base64.encodeToString(data, 2));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            send(jSONObjectPut);
        } catch (Exception e) {
        }
    }
}
