package com.aether.claudiabridge;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: Telemetry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¨\u0006\n"}, d2 = {"Lcom/aether/claudiabridge/Telemetry;", "", "()V", "health", "Lorg/json/JSONObject;", "ctx", "Landroid/content/Context;", "round1", "", "v", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Telemetry {
    public static final Telemetry INSTANCE = new Telemetry();

    private Telemetry() {
    }

    private final double round1(double v) {
        return MathKt.roundToLong(((double) 10) * v) / 10.0d;
    }

    public final JSONObject health(Context ctx) {
        String str;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        JSONObject jSONObject = new JSONObject();
        try {
            Object systemService = ctx.getSystemService("batterymanager");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
            BatteryManager batteryManager = (BatteryManager) systemService;
            jSONObject.put("battery_level", batteryManager.getIntProperty(4));
            int intProperty = batteryManager.getIntProperty(6);
            jSONObject.put("battery_status", intProperty);
            jSONObject.put("battery_charging", intProperty == 2 || intProperty == 5);
            Intent intentRegisterReceiver = ctx.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            jSONObject.put("battery_temp_c", ((double) (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("temperature", 0) : 0)) / 10.0d);
        } catch (Exception e) {
        }
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            jSONObject.put("storage_total_gb", round1(statFs.getTotalBytes() / 1.0E9d));
            jSONObject.put("storage_free_gb", round1(statFs.getAvailableBytes() / 1.0E9d));
        } catch (Exception e2) {
        }
        try {
            Object systemService2 = ctx.getSystemService("activity");
            Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService2).getMemoryInfo(memoryInfo);
            jSONObject.put("ram_total_gb", round1(memoryInfo.totalMem / 1.0E9d));
            jSONObject.put("ram_free_gb", round1(memoryInfo.availMem / 1.0E9d));
        } catch (Exception e3) {
        }
        try {
            Object systemService3 = ctx.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService3;
            Network activeNetwork = connectivityManager.getActiveNetwork();
            NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
            if (networkCapabilities == null) {
                str = "none";
            } else if (networkCapabilities.hasTransport(1)) {
                str = "wifi";
            } else if (networkCapabilities.hasTransport(0)) {
                str = "cellular";
            } else {
                str = networkCapabilities.hasTransport(3) ? "ethernet" : "other";
            }
            jSONObject.put("network", str);
        } catch (Exception e4) {
        }
        try {
            Object systemService4 = ctx.getSystemService("power");
            Intrinsics.checkNotNull(systemService4, "null cannot be cast to non-null type android.os.PowerManager");
            jSONObject.put("screen_on", ((PowerManager) systemService4).isInteractive());
        } catch (Exception e5) {
        }
        try {
            jSONObject.put("device", Build.MODEL);
            jSONObject.put("sdk", Build.VERSION.SDK_INT);
        } catch (Exception e6) {
        }
        return jSONObject;
    }
}
