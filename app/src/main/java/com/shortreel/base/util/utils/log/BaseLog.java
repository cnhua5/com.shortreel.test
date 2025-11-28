package com.shortreel.base.util.utils.log;

import android.util.Log;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\f\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\tR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/shortreel/base/util/utils/log/BaseLog;", "", "<init>", "()V", "", ITTVideoEngineEventSource.KEY_TAG, "msg", "", "oOooOęoOooOၑę", "(Ljava/lang/String;Ljava/lang/String;)V", "oOoooĚoOoooюĚ", "(Ljava/lang/String;)V", "oOoOŞoOoO๓Ş", "", "oOOooşoOOooವş", "()Z", "isDebug", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class BaseLog {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final BaseLog f13897oOooOoOooO = new BaseLog();

    private BaseLog() {
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final void m12269oOoOoOoO(String tag, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (f13897oOooOoOooO.m12272oOOoooOOoo()) {
            Log.i(tag, msg);
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final void m12270oOooOoOooO(String tag, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (f13897oOooOoOooO.m12272oOOoooOOoo()) {
            Log.d(tag, msg);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final void m12271oOooooOooo(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        m12269oOoOoOoO("ssdd", msg);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final boolean m12272oOOoooOOoo() {
        return false;
    }
}
