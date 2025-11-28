package com.bytedance.bdtracker;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.applog.oneid.IDBindCallback;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.vcloud.strategy.IAppService;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p186o00o0o00o0.C6210OOo0OOo0;
import p186o00o0o00o0.OO0oOOO0oO;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u001e\u0010\u0015\u001a\u00020\u000f*\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0002J\u0014\u0010\u0019\u001a\u00020\u000f*\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/applog/oneid/OneIDManager;", "", IAppService.SOURCE_ENGINE, "Lcom/bytedance/applog/engine/Engine;", "(Lcom/bytedance/applog/engine/Engine;)V", "appLogInstance", "Lcom/bytedance/applog/AppLogInstance;", "kotlin.jvm.PlatformType", "getEngine", "()Lcom/bytedance/applog/engine/Engine;", "logger", "Lcom/bytedance/applog/log/IAppLogLogger;", "mainHandler", "Landroid/os/Handler;", "bind", "", "identities", "", "", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/bytedance/applog/oneid/IDBindCallback;", "reportFail", "code", "", PglCryptUtils.KEY_MESSAGE, "reportSuccess", "result", "Lcom/bytedance/applog/oneid/IDBindResult;", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public final class j3 {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C2763oOooooOooo f8215oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final IAppLogLogger f8216oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6210OOo0OOo0 f8217oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Handler f8218oOooooOooo = new Handler(Looper.getMainLooper());

    /* renamed from: com.bytedance.bdtracker.j3$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO implements Runnable {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final /* synthetic */ Map f8219O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final /* synthetic */ IDBindCallback f8220O00ooO00oo;

        public oOooOoOooO(Map map, IDBindCallback iDBindCallback) {
            this.f8219O000oO000o = map;
            this.f8220O00ooO00oo = iDBindCallback;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x00d2  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00f3  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 346
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.j3.oOooOoOooO.run():void");
        }
    }

    public j3(C2763oOooooOooo c2763oOooooOooo) {
        this.f8215oOOoooOOoo = c2763oOooooOooo;
        this.f8217oOooOoOooO = c2763oOooooOooo.f8292O0O0oO0O0o;
        C6210OOo0OOo0 c6210OOo0OOo0 = c2763oOooooOooo.f8292O0O0oO0O0o;
        Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo0, "engine.appLog");
        this.f8216oOoOoOoO = c6210OOo0OOo0.f16562OoO0OOoO0O;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m6931oOooOoOooO(Map map, IDBindCallback iDBindCallback) {
        OO0oOOO0oO.f16512oOooOoOooO.submit(new oOooOoOooO(map, iDBindCallback));
    }
}
