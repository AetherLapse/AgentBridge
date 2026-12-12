package com.aether.claudiabridge;

import android.content.Intent;
import android.net.VpnService;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ClaudiaVpnService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0011\u001a\u00020\u00122\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0002J\u000e\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/aether/claudiabridge/ClaudiaVpnService;", "Landroid/net/VpnService;", "()V", "readerThread", "Ljava/lang/Thread;", "running", "Ljava/util/concurrent/atomic/AtomicBoolean;", "tunFd", "Landroid/os/ParcelFileDescriptor;", "tunOut", "Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onDestroy", "", "onStartCommand", "", "flags", "startId", "startVpn", "stopVpn", "writeToTun", "data", "", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ClaudiaVpnService extends VpnService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile ClaudiaVpnService instance;
    private Thread readerThread;
    private final AtomicBoolean running = new AtomicBoolean(false);
    private ParcelFileDescriptor tunFd;
    private ParcelFileDescriptor.AutoCloseOutputStream tunOut;

    /* JADX INFO: compiled from: ClaudiaVpnService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/aether/claudiabridge/ClaudiaVpnService$Companion;", "", "()V", "instance", "Lcom/aether/claudiabridge/ClaudiaVpnService;", "getInstance", "()Lcom/aether/claudiabridge/ClaudiaVpnService;", "setInstance", "(Lcom/aether/claudiabridge/ClaudiaVpnService;)V", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ClaudiaVpnService getInstance() {
            return ClaudiaVpnService.instance;
        }

        public final void setInstance(ClaudiaVpnService claudiaVpnService) {
            ClaudiaVpnService.instance = claudiaVpnService;
        }
    }

    private final void startVpn() {
        try {
            VpnService.Builder builder = new VpnService.Builder(this);
            builder.setSession("Claudia VPN (US exit)");
            builder.setMtu(1400);
            builder.setBlocking(true);
            builder.addAddress("10.99.0.2", 24);
            for (String str : new String[]{"0.0.0.0/3", "32.0.0.0/7", "34.0.0.0/8", "35.0.0.0/10", "35.64.0.0/12", "35.80.0.0/13", "35.88.0.0/17", "35.88.128.0/18", "35.88.192.0/19", "128.0.0.0/1",
            // Server subnet carve-outs removed before publishing. Set your own tunnel
            // exclusions here at build time, e.g. "203.0.113.10/32".
            "YOUR_SERVER_IP/32"}) {
                List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
                builder.addRoute((String) listSplit$default.get(0), Integer.parseInt((String) listSplit$default.get(1)));
            }
            builder.addDnsServer("8.8.8.8");
            builder.addDnsServer("1.1.1.1");
            ParcelFileDescriptor parcelFileDescriptorEstablish = builder.establish();
            if (parcelFileDescriptorEstablish == null) {
                throw new IllegalStateException("vpn establish failed");
            }
            this.tunFd = parcelFileDescriptorEstablish;
            this.tunOut = new ParcelFileDescriptor.AutoCloseOutputStream(this.tunFd);
            instance = this;
            this.running.set(true);
            Thread thread = new Thread(new Runnable() { // from class: com.aether.claudiabridge.ClaudiaVpnService$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ClaudiaVpnService.startVpn$lambda$0(this.f$0);
                }
            });
            thread.setDaemon(true);
            this.readerThread = thread;
            Thread thread2 = this.readerThread;
            if (thread2 != null) {
                thread2.start();
            }
            CrashLog.INSTANCE.write("vpn", "vpn started");
        } catch (Exception e) {
            CrashLog.INSTANCE.write("vpn", "vpn start failed: " + e);
            stopVpn();
            stopSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startVpn$lambda$0(ClaudiaVpnService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ParcelFileDescriptor.AutoCloseInputStream autoCloseInputStream = new ParcelFileDescriptor.AutoCloseInputStream(this$0.tunFd);
        byte[] bArr = new byte[32768];
        while (this$0.running.get()) {
            try {
                int i = autoCloseInputStream.read(bArr);
                if (i < 0) {
                    break;
                }
                if (i > 0) {
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                    Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    BridgeService companion = BridgeService.INSTANCE.getInstance();
                    if (companion != null) {
                        companion.sendVpnPacket(bArrCopyOf);
                    } else {
                        continue;
                    }
                }
            } catch (Exception e) {
            }
        }
        this$0.running.set(false);
    }

    private final void stopVpn() {
        this.running.set(false);
        try {
            Thread thread = this.readerThread;
            if (thread != null) {
                thread.join(500L);
            }
        } catch (Exception e) {
        }
        try {
            ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = this.tunOut;
            if (autoCloseOutputStream != null) {
                autoCloseOutputStream.close();
            }
        } catch (Exception e2) {
        }
        this.tunOut = null;
        try {
            ParcelFileDescriptor parcelFileDescriptor = this.tunFd;
            if (parcelFileDescriptor != null) {
                parcelFileDescriptor.close();
            }
        } catch (Exception e3) {
        }
        this.tunFd = null;
        instance = null;
        CrashLog.INSTANCE.write("vpn", "vpn stopped");
    }

    @Override // android.net.VpnService, android.app.Service
    public IBinder onBind(Intent intent) {
        return super.onBind(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopVpn();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (!Intrinsics.areEqual(intent != null ? intent.getAction() : null, "STOP")) {
            startVpn();
            return 1;
        }
        stopVpn();
        stopSelf();
        return 2;
    }

    public final synchronized void writeToTun(byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = this.tunOut;
        if (autoCloseOutputStream == null) {
            return;
        }
        try {
            autoCloseOutputStream.write(data);
            autoCloseOutputStream.flush();
        } catch (Exception e) {
        }
    }
}
