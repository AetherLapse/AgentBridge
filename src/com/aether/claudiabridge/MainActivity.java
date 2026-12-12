package com.aether.claudiabridge;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.VpnService;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f*\u0001\u001b\u0018\u0000 ;2\u00020\u0001:\u0001;B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0004H\u0002J\"\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\b\u0010&\u001a\u0004\u0018\u00010'H\u0015J\u0012\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*H\u0014J\b\u0010+\u001a\u00020 H\u0014J\b\u0010,\u001a\u00020 H\u0014J\b\u0010-\u001a\u00020 H\u0014J\u0010\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u000200H\u0002J\b\u00101\u001a\u00020 H\u0002J\b\u00102\u001a\u00020 H\u0002J\b\u00103\u001a\u00020 H\u0002J\b\u00104\u001a\u00020 H\u0002J\b\u00105\u001a\u00020 H\u0002J\u0010\u00106\u001a\u00020 2\u0006\u00107\u001a\u00020\u0007H\u0002J\b\u00108\u001a\u00020 H\u0002J\u0010\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR#\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/aether/claudiabridge/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "controlBtn", "Landroid/widget/Button;", "crashBtn", "lastConnected", "", "Ljava/lang/Boolean;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "getPrefs", "()Landroid/content/SharedPreferences;", "prefs$delegate", "Lkotlin/Lazy;", "pulseAnim", "Landroid/animation/ObjectAnimator;", "startBtn", "statusText", "Landroid/widget/TextView;", "stopBtn", "tokenInput", "Landroid/widget/EditText;", "uiHandler", "Landroid/os/Handler;", "uiPoller", "com/aether/claudiabridge/MainActivity$uiPoller$1", "Lcom/aether/claudiabridge/MainActivity$uiPoller$1;", "urlInput", "vpnBtn", "attachPressAnimation", "", "btn", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onResume", "setStatus", "s", "", "startBridge", "startPulse", "startVpnService", "stopPulse", "toggleVpn", "updateConnectUi", BridgeService.EXTRA_CONNECTED, "updateStatus", "updateVpnUi", DebugKt.DEBUG_PROPERTY_VALUE_ON, "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MainActivity extends AppCompatActivity {
    public static final String DEFAULT_TOKEN = "CHANGE_ME";
    public static final String DEFAULT_URL = "ws://YOUR_SERVER_HOST:8765/ws";
    private static final int REQ_LOCATION = 1003;
    private static final int REQ_NOTIF = 1002;
    private static final int REQ_VPN = 1004;
    private Button controlBtn;
    private Button crashBtn;
    private Boolean lastConnected;
    private ObjectAnimator pulseAnim;
    private Button startBtn;
    private TextView statusText;
    private Button stopBtn;
    private EditText tokenInput;
    private EditText urlInput;
    private Button vpnBtn;

    /* JADX INFO: renamed from: prefs$delegate, reason: from kotlin metadata */
    private final Lazy prefs = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.aether.claudiabridge.MainActivity$prefs$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.this$0.getSharedPreferences("bridge", 0);
        }
    });
    private final Handler uiHandler = new Handler(Looper.getMainLooper());
    private final MainActivity$uiPoller$1 uiPoller = new Runnable() { // from class: com.aether.claudiabridge.MainActivity$uiPoller$1
        @Override // java.lang.Runnable
        public void run() {
            this.this$0.updateConnectUi(BridgeService.INSTANCE.getConnected());
            this.this$0.uiHandler.postDelayed(this, 400L);
        }
    };

    private final void attachPressAnimation(Button btn) {
        btn.setOnTouchListener(new View.OnTouchListener() { // from class: com.aether.claudiabridge.MainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MainActivity.attachPressAnimation$lambda$6(view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean attachPressAnimation$lambda$6(View view, MotionEvent motionEvent) {
        switch (motionEvent.getActionMasked()) {
            case 0:
                view.animate().scaleX(0.92f).scaleY(0.92f).setDuration(80L).start();
                break;
            case 1:
            case 3:
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(140L).start();
                break;
        }
        return false;
    }

    private final SharedPreferences getPrefs() {
        return (SharedPreferences) this.prefs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startBridge();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setStatus("Stopping bridge…");
        Button button = this$0.stopBtn;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stopBtn");
            button = null;
        }
        button.setEnabled(false);
        this$0.startService(new Intent(this$0, (Class<?>) BridgeService.class).setAction(BridgeService.ACTION_STOP));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.toggleVpn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$4(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = CrashLog.INSTANCE.read("ws") + "\n" + CrashLog.INSTANCE.read("frames") + "\n" + CrashLog.INSTANCE.read("vpn");
        Toast.makeText(this$0, StringsKt.isBlank(str) ? "No log entries" : StringsKt.takeLast(str, 500), 1).show();
    }

    private final void setStatus(String s) {
        TextView textView = this.statusText;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
            textView = null;
        }
        textView.animate().cancel();
        TextView textView3 = this.statusText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
            textView3 = null;
        }
        textView3.setAlpha(0.0f);
        TextView textView4 = this.statusText;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
            textView4 = null;
        }
        textView4.setTranslationY(8.0f);
        TextView textView5 = this.statusText;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
            textView5 = null;
        }
        textView5.setText(s);
        TextView textView6 = this.statusText;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusText");
        } else {
            textView2 = textView6;
        }
        textView2.animate().alpha(1.0f).translationY(0.0f).setDuration(250L).setInterpolator(new AccelerateDecelerateInterpolator()).start();
    }

    private final void startBridge() {
        SharedPreferences.Editor editorEdit = getPrefs().edit();
        EditText editText = this.urlInput;
        Button button = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlInput");
            editText = null;
        }
        SharedPreferences.Editor editorPutString = editorEdit.putString("url", editText.getText().toString());
        EditText editText2 = this.tokenInput;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenInput");
            editText2 = null;
        }
        editorPutString.putString(BridgeService.EXTRA_TOKEN, editText2.getText().toString()).apply();
        Intent action = new Intent(this, (Class<?>) BridgeService.class).setAction(BridgeService.ACTION_START);
        EditText editText3 = this.urlInput;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlInput");
            editText3 = null;
        }
        Intent intentPutExtra = action.putExtra(BridgeService.EXTRA_URL, editText3.getText().toString());
        EditText editText4 = this.tokenInput;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenInput");
            editText4 = null;
        }
        Intent intentPutExtra2 = intentPutExtra.putExtra(BridgeService.EXTRA_TOKEN, editText4.getText().toString());
        Intrinsics.checkNotNullExpressionValue(intentPutExtra2, "putExtra(...)");
        ContextCompat.startForegroundService(this, intentPutExtra2);
        Button button2 = this.startBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startBtn");
        } else {
            button = button2;
        }
        button.setEnabled(false);
        startPulse();
        setStatus("Connecting…");
    }

    private final void startPulse() {
        stopPulse();
        Button button = this.startBtn;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startBtn");
            button = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(button, (Property<Button, Float>) View.ALPHA, 1.0f, 0.5f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.start();
        this.pulseAnim = objectAnimatorOfFloat;
    }

    private final void startVpnService() {
        startService(new Intent(this, (Class<?>) ClaudiaVpnService.class));
        updateVpnUi(true);
        setStatus("VPN on — traffic exits via server (US IP)");
    }

    private final void stopPulse() {
        ObjectAnimator objectAnimator = this.pulseAnim;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        Button button = null;
        this.pulseAnim = null;
        Button button2 = this.startBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startBtn");
        } else {
            button = button2;
        }
        button.setAlpha(1.0f);
    }

    private final void toggleVpn() {
        if (ClaudiaVpnService.INSTANCE.getInstance() != null) {
            startService(new Intent(this, (Class<?>) ClaudiaVpnService.class).setAction("STOP"));
            updateVpnUi(false);
            setStatus("VPN off");
        } else {
            Intent intentPrepare = VpnService.prepare(this);
            if (intentPrepare != null) {
                startActivityForResult(intentPrepare, 1004);
            } else {
                startVpnService();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateConnectUi(boolean connected) {
        if (Intrinsics.areEqual(this.lastConnected, Boolean.valueOf(connected))) {
            return;
        }
        this.lastConnected = Boolean.valueOf(connected);
        stopPulse();
        Button button = this.startBtn;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startBtn");
            button = null;
        }
        button.setEnabled(!connected);
        Button button3 = this.startBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startBtn");
            button3 = null;
        }
        button3.setText(connected ? "CONNECTED ✓" : "Connect & Start Bridge");
        Button button4 = this.stopBtn;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stopBtn");
        } else {
            button2 = button4;
        }
        button2.setEnabled(connected);
        if (connected) {
            setStatus("Bridge connected — Claudia online");
        } else {
            setStatus("Bridge disconnected — tap Connect to reconnect");
        }
    }

    private final void updateStatus() {
        boolean z = false;
        try {
            String string = Settings.Secure.getString(getContentResolver(), "enabled_accessibility_services");
            if (string != null && StringsKt.contains$default((CharSequence) string, (CharSequence) "com.aether.claudiabridge", false, 2, (Object) null)) {
                z = true;
            }
        } catch (Exception e) {
        }
        if (!z || Intrinsics.areEqual((Object) this.lastConnected, (Object) true)) {
            return;
        }
        setStatus("Bridge ready — tap Connect");
    }

    private final void updateVpnUi(boolean on) {
        Button button = this.vpnBtn;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpnBtn");
            button = null;
        }
        button.setText(on ? "VPN Through Server: ON (US IP)" : "VPN Through Server: OFF");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    @Deprecated(message = "Deprecated in Java")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1004) {
            if (resultCode == -1) {
                startVpnService();
            } else {
                setStatus("VPN permission denied");
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        View viewFindViewById = findViewById(R.id.url_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.urlInput = (EditText) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.token_input);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tokenInput = (EditText) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.status_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.statusText = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.start_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.startBtn = (Button) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.stop_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.stopBtn = (Button) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.control_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.controlBtn = (Button) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.vpn_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.vpnBtn = (Button) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.crash_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.crashBtn = (Button) viewFindViewById8;
        EditText editText = this.urlInput;
        Button button = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("urlInput");
            editText = null;
        }
        editText.setText(getPrefs().getString("url", DEFAULT_URL));
        EditText editText2 = this.tokenInput;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tokenInput");
            editText2 = null;
        }
        editText2.setText(getPrefs().getString(BridgeService.EXTRA_TOKEN, DEFAULT_TOKEN));
        Button button2 = this.startBtn;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startBtn");
            button2 = null;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.aether.claudiabridge.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$0(this.f$0, view);
            }
        });
        Button button3 = this.stopBtn;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stopBtn");
            button3 = null;
        }
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.aether.claudiabridge.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$1(this.f$0, view);
            }
        });
        Button button4 = this.controlBtn;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlBtn");
            button4 = null;
        }
        button4.setOnClickListener(new View.OnClickListener() { // from class: com.aether.claudiabridge.MainActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$2(this.f$0, view);
            }
        });
        Button button5 = this.vpnBtn;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpnBtn");
            button5 = null;
        }
        button5.setOnClickListener(new View.OnClickListener() { // from class: com.aether.claudiabridge.MainActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$3(this.f$0, view);
            }
        });
        Button button6 = this.crashBtn;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("crashBtn");
            button6 = null;
        }
        button6.setOnClickListener(new View.OnClickListener() { // from class: com.aether.claudiabridge.MainActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$4(this.f$0, view);
            }
        });
        Button button7 = this.startBtn;
        if (button7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("startBtn");
            button7 = null;
        }
        attachPressAnimation(button7);
        Button button8 = this.stopBtn;
        if (button8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stopBtn");
            button8 = null;
        }
        attachPressAnimation(button8);
        Button button9 = this.controlBtn;
        if (button9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("controlBtn");
            button9 = null;
        }
        attachPressAnimation(button9);
        Button button10 = this.vpnBtn;
        if (button10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vpnBtn");
            button10 = null;
        }
        attachPressAnimation(button10);
        Button button11 = this.crashBtn;
        if (button11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("crashBtn");
        } else {
            button = button11;
        }
        attachPressAnimation(button);
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, 1002);
        }
        if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 1003);
        }
        updateStatus();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopPulse();
        this.uiHandler.removeCallbacks(this.uiPoller);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.uiHandler.removeCallbacks(this.uiPoller);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        updateConnectUi(BridgeService.INSTANCE.getConnected());
        updateVpnUi(ClaudiaVpnService.INSTANCE.getInstance() != null);
        this.uiHandler.post(this.uiPoller);
        updateStatus();
    }
}
