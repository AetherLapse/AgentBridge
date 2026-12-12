package com.aether.claudiabridge;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ControlService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0012\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J&\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040\u000fH\u0002J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0014J\u000e\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0006J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006H\u0002J\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0006J.\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020$J\u0016\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001fJ\b\u0010(\u001a\u00020\u0004H\u0002J\u001c\u0010)\u001a\u00020\u00112\u0014\u0010*\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u00110\u000fJ\u000e\u0010,\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0006J \u0010-\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201H\u0002¨\u00062"}, d2 = {"Lcom/aether/claudiabridge/ControlService;", "Landroid/accessibilityservice/AccessibilityService;", "()V", "clickByLabel", "", "label", "", "dumpUi", "Lorg/json/JSONObject;", "findEditable", "Landroid/view/accessibility/AccessibilityNodeInfo;", "node", "findFirstClickable", "findNode", "pred", "Lkotlin/Function1;", "onAccessibilityEvent", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onDestroy", "onInterrupt", "onServiceConnected", "openUri", "uri", "pasteViaClipboard", "text", "performGlobal", "key", "performSwipe", "x1", "", "y1", "x2", "y2", "ms", "", "performTap", "x", "y", "pressEnter", "takeScreenshotCompat", "onResult", "Landroid/graphics/Bitmap;", "typeText", "walk", "arr", "Lorg/json/JSONArray;", "depth", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ControlService extends AccessibilityService {
    private final AccessibilityNodeInfo findEditable(AccessibilityNodeInfo node) {
        AccessibilityNodeInfo accessibilityNodeInfoFindEditable;
        if (node.isEditable()) {
            return node;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null && (accessibilityNodeInfoFindEditable = findEditable(child)) != null) {
                return accessibilityNodeInfoFindEditable;
            }
        }
        return null;
    }

    private final AccessibilityNodeInfo findFirstClickable(AccessibilityNodeInfo node) {
        AccessibilityNodeInfo accessibilityNodeInfoFindFirstClickable;
        if (node.isClickable()) {
            return node;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null && (accessibilityNodeInfoFindFirstClickable = findFirstClickable(child)) != null) {
                return accessibilityNodeInfoFindFirstClickable;
            }
        }
        return null;
    }

    private final AccessibilityNodeInfo findNode(AccessibilityNodeInfo node, Function1<? super AccessibilityNodeInfo, Boolean> pred) {
        AccessibilityNodeInfo accessibilityNodeInfoFindNode;
        if (pred.invoke(node).booleanValue()) {
            return node;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null && (accessibilityNodeInfoFindNode = findNode(child, pred)) != null) {
                return accessibilityNodeInfoFindNode;
            }
        }
        return null;
    }

    private final boolean pasteViaClipboard(String text) {
        AccessibilityNodeInfo accessibilityNodeInfoFindEditable;
        try {
            Object systemService = getSystemService("clipboard");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("claudia", text));
            AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
            if (rootInActiveWindow == null || (accessibilityNodeInfoFindEditable = rootInActiveWindow.findFocus(1)) == null) {
                AccessibilityNodeInfo rootInActiveWindow2 = getRootInActiveWindow();
                accessibilityNodeInfoFindEditable = rootInActiveWindow2 != null ? findEditable(rootInActiveWindow2) : null;
                if (accessibilityNodeInfoFindEditable == null) {
                    return false;
                }
            }
            accessibilityNodeInfoFindEditable.performAction(1);
            return accessibilityNodeInfoFindEditable.performAction(32768);
        } catch (Exception e) {
            return false;
        }
    }

    private final boolean pressEnter() {
        AccessibilityNodeInfo accessibilityNodeInfoFindFirstClickable;
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null || (accessibilityNodeInfoFindFirstClickable = rootInActiveWindow.findFocus(1)) == null) {
            AccessibilityNodeInfo rootInActiveWindow2 = getRootInActiveWindow();
            accessibilityNodeInfoFindFirstClickable = rootInActiveWindow2 != null ? findFirstClickable(rootInActiveWindow2) : null;
        }
        return accessibilityNodeInfoFindFirstClickable != null && accessibilityNodeInfoFindFirstClickable.performAction(16);
    }

    private final void walk(AccessibilityNodeInfo node, JSONArray arr, int depth) throws JSONException {
        String strTake;
        String strTake2;
        String string;
        String strSubstringAfterLast$default;
        String string2;
        String string3;
        if (depth > 14) {
            return;
        }
        Rect rect = new Rect();
        node.getBoundsInScreen(rect);
        CharSequence text = node.getText();
        String str = "";
        if (text == null || (string3 = text.toString()) == null || (strTake = StringsKt.take(string3, 240)) == null) {
            strTake = "";
        }
        CharSequence contentDescription = node.getContentDescription();
        if (contentDescription == null || (string2 = contentDescription.toString()) == null || (strTake2 = StringsKt.take(string2, 140)) == null) {
            strTake2 = "";
        }
        CharSequence className = node.getClassName();
        if (className != null && (string = className.toString()) != null && (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(string, '.', (String) null, 2, (Object) null)) != null) {
            str = strSubstringAfterLast$default;
        }
        boolean z = true;
        if (!(!StringsKt.isBlank(strTake)) && !(!StringsKt.isBlank(strTake2)) && !node.isClickable() && !node.isEditable() && !StringsKt.contains$default((CharSequence) str, (CharSequence) "EditText", false, 2, (Object) null)) {
            z = false;
        }
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("t", strTake);
            jSONObject.put("d", strTake2);
            jSONObject.put("x", rect.left);
            jSONObject.put("y", rect.top);
            jSONObject.put("w", rect.width());
            jSONObject.put("h", rect.height());
            jSONObject.put("c", node.isClickable());
            jSONObject.put("ed", node.isEditable());
            jSONObject.put("e", str);
            arr.put(jSONObject);
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                walk(child, arr, depth + 1);
            }
        }
    }

    public final boolean clickByLabel(final String label) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        Intrinsics.checkNotNullParameter(label, "label");
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null) {
            return false;
        }
        AccessibilityNodeInfo accessibilityNodeInfoFindNode = findNode(rootInActiveWindow, new Function1<AccessibilityNodeInfo, Boolean>() { // from class: com.aether.claudiabridge.ControlService$clickByLabel$exactDesc$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(AccessibilityNodeInfo it) {
                String string;
                Intrinsics.checkNotNullParameter(it, "it");
                CharSequence contentDescription = it.getContentDescription();
                boolean z = false;
                if (contentDescription != null && (string = contentDescription.toString()) != null && StringsKt.equals(string, label, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        AccessibilityNodeInfo accessibilityNodeInfoFindNode2 = findNode(rootInActiveWindow, new Function1<AccessibilityNodeInfo, Boolean>() { // from class: com.aether.claudiabridge.ControlService$clickByLabel$exactText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(AccessibilityNodeInfo it) {
                String string;
                Intrinsics.checkNotNullParameter(it, "it");
                CharSequence text = it.getText();
                boolean z = false;
                if (text != null && (string = text.toString()) != null && StringsKt.equals(string, label, true)) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        });
        AccessibilityNodeInfo accessibilityNodeInfoFindNode3 = findNode(rootInActiveWindow, new Function1<AccessibilityNodeInfo, Boolean>() { // from class: com.aether.claudiabridge.ControlService$clickByLabel$fuzzy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(AccessibilityNodeInfo it) {
                String string;
                String string2;
                Intrinsics.checkNotNullParameter(it, "it");
                CharSequence text = it.getText();
                String str = "";
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                CharSequence contentDescription = it.getContentDescription();
                if (contentDescription != null && (string2 = contentDescription.toString()) != null) {
                    str = string2;
                }
                boolean z = true;
                if (!StringsKt.contains((CharSequence) string, (CharSequence) label, true) && !StringsKt.contains((CharSequence) str, (CharSequence) label, true)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        if (accessibilityNodeInfoFindNode != null) {
            accessibilityNodeInfo = accessibilityNodeInfoFindNode;
        } else if (accessibilityNodeInfoFindNode2 != null) {
            accessibilityNodeInfo = accessibilityNodeInfoFindNode2;
        } else {
            if (accessibilityNodeInfoFindNode3 == null) {
                return false;
            }
            accessibilityNodeInfo = accessibilityNodeInfoFindNode3;
        }
        if (accessibilityNodeInfo.performAction(16)) {
            return true;
        }
        Rect rect = new Rect();
        accessibilityNodeInfo.getBoundsInScreen(rect);
        if (rect.isEmpty()) {
            return false;
        }
        return performTap(rect.centerX(), rect.centerY());
    }

    public final JSONObject dumpUi() throws JSONException {
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        JSONArray jSONArray = new JSONArray();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (rootInActiveWindow != null) {
            walk(rootInActiveWindow, jSONArray, 0);
        }
        JSONObject jSONObjectPut = new JSONObject().put("type", "uistate").put("w", displayMetrics.widthPixels).put("h", displayMetrics.heightPixels).put("nodes", jSONArray);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        if (BridgeService.INSTANCE.getControlService() == this) {
            BridgeService.INSTANCE.setControlService(null);
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        super.onServiceConnected();
        BridgeService.INSTANCE.setControlService(this);
    }

    public final boolean openUri(String uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(uri));
            intent.addFlags(268435456);
            startActivity(intent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final boolean performGlobal(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1907019326:
                if (key.equals("power_dialog")) {
                    return performGlobalAction(6);
                }
                return false;
            case -424664523:
                if (key.equals("quick_settings")) {
                    return performGlobalAction(5);
                }
                return false;
            case 3015911:
                if (key.equals("back")) {
                    return performGlobalAction(1);
                }
                return false;
            case 3208415:
                if (key.equals("home")) {
                    return performGlobalAction(2);
                }
                return false;
            case 96667352:
                if (key.equals("enter")) {
                    return pressEnter();
                }
                return false;
            case 1082295672:
                if (key.equals("recents")) {
                    return performGlobalAction(3);
                }
                return false;
            case 1272354024:
                if (key.equals("notifications")) {
                    return performGlobalAction(4);
                }
                return false;
            default:
                return false;
        }
    }

    public final boolean performSwipe(float x1, float y1, float x2, float y2, long ms) {
        Path path = new Path();
        path.moveTo(x1, y1);
        path.lineTo(x2, y2);
        return dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, Math.max(50L, ms))).build(), null, null);
    }

    public final boolean performTap(float x, float y) {
        Path path = new Path();
        path.moveTo(x, y);
        return dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(path, 0L, 80L)).build(), null, null);
    }

    public final void takeScreenshotCompat(final Function1<? super Bitmap, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (Build.VERSION.SDK_INT < 30) {
            CrashLog.INSTANCE.write("frames", "a11y screenshot requires API 30+");
            onResult.invoke(null);
            return;
        }
        try {
            takeScreenshot(0, Executors.newSingleThreadExecutor(), new AccessibilityService.TakeScreenshotCallback() { // from class: com.aether.claudiabridge.ControlService.takeScreenshotCompat.1
                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onFailure(int errorCode) {
                    CrashLog.INSTANCE.write("frames", "a11y screenshot failed code=" + errorCode);
                    onResult.invoke(null);
                }

                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onSuccess(AccessibilityService.ScreenshotResult screenshot) {
                    Intrinsics.checkNotNullParameter(screenshot, "screenshot");
                    HardwareBuffer hardwareBuffer = null;
                    Bitmap bitmap = null;
                    try {
                        try {
                            HardwareBuffer hardwareBuffer2 = screenshot.getHardwareBuffer();
                            Bitmap bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBuffer2, screenshot.getColorSpace());
                            Bitmap bitmapCopy = bitmapWrapHardwareBuffer != null ? bitmapWrapHardwareBuffer.copy(Bitmap.Config.ARGB_8888, false) : null;
                            if (bitmapCopy == null) {
                                throw new IllegalStateException("wrapHardwareBuffer returned null");
                            }
                            onResult.invoke(bitmapCopy);
                            if (bitmapWrapHardwareBuffer != null) {
                                try {
                                    bitmapWrapHardwareBuffer.recycle();
                                } catch (Exception e) {
                                }
                            }
                            if (hardwareBuffer2 != null) {
                                try {
                                    hardwareBuffer2.close();
                                } catch (Exception e2) {
                                }
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                try {
                                    bitmap.recycle();
                                } catch (Exception e3) {
                                }
                            }
                            if (0 == 0) {
                                throw th;
                            }
                            try {
                                hardwareBuffer.close();
                                throw th;
                            } catch (Exception e4) {
                                throw th;
                            }
                        }
                    } catch (Exception e5) {
                        CrashLog.INSTANCE.write("frames", "a11y screenshot convert: " + e5);
                        onResult.invoke(null);
                        if (0 != 0) {
                            try {
                                bitmap.recycle();
                            } catch (Exception e6) {
                            }
                        }
                        if (0 != 0) {
                            try {
                                hardwareBuffer.close();
                            } catch (Exception e7) {
                            }
                        }
                    }
                }
            });
        } catch (Exception e) {
            CrashLog.INSTANCE.write("frames", "takeScreenshot threw: " + e);
            onResult.invoke(null);
        }
    }

    public final boolean typeText(String text) {
        AccessibilityNodeInfo accessibilityNodeInfoFindEditable;
        Intrinsics.checkNotNullParameter(text, "text");
        AccessibilityNodeInfo rootInActiveWindow = getRootInActiveWindow();
        if (rootInActiveWindow == null || (accessibilityNodeInfoFindEditable = rootInActiveWindow.findFocus(1)) == null) {
            AccessibilityNodeInfo rootInActiveWindow2 = getRootInActiveWindow();
            accessibilityNodeInfoFindEditable = rootInActiveWindow2 != null ? findEditable(rootInActiveWindow2) : null;
        }
        if (accessibilityNodeInfoFindEditable != null) {
            Bundle bundle = new Bundle();
            bundle.putCharSequence(AccessibilityNodeInfoCompat.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text);
            accessibilityNodeInfoFindEditable.performAction(1);
            if (accessibilityNodeInfoFindEditable.performAction(2097152, bundle)) {
                return true;
            }
        }
        return pasteViaClipboard(text);
    }
}
