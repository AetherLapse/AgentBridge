package com.aether.claudiabridge;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CrashLog.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/aether/claudiabridge/CrashLog;", "", "()V", "appCtx", "Landroid/content/Context;", "init", "", "app", "lastLine", "", "tag", "read", "write", "text", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CrashLog {
    public static final CrashLog INSTANCE = new CrashLog();
    private static volatile Context appCtx;

    private CrashLog() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        CrashLog crashLog = INSTANCE;
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
        crashLog.write("crash", stackTraceString);
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }

    public final void init(Context app) {
        Intrinsics.checkNotNullParameter(app, "app");
        appCtx = app.getApplicationContext();
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.aether.claudiabridge.CrashLog$$ExternalSyntheticLambda0
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                CrashLog.init$lambda$0(defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }

    public final String lastLine(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        String str = (String) CollectionsKt.lastOrNull((List) StringsKt.lines(StringsKt.trim((CharSequence) read(tag)).toString()));
        return str == null ? "" : str;
    }

    public final String read(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Context context = appCtx;
        if (context == null) {
            return "";
        }
        try {
            return FilesKt.readText$default(new File(context.getExternalFilesDir(null), "bridge_" + tag + ".log"), null, 1, null);
        } catch (Exception e) {
            return "";
        }
    }

    public final void write(String tag, String text) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(text, "text");
        Context context = appCtx;
        if (context == null) {
            return;
        }
        try {
            FilesKt.appendText$default(new File(context.getExternalFilesDir(null), "bridge_" + tag + ".log"), "===== " + System.currentTimeMillis() + " =====\n" + text + "\n\n", null, 2, null);
        } catch (Exception e) {
        }
    }
}
