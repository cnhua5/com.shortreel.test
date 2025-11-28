package p186o00o0o00o0;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.applog.monitor.MonitorSampling;
import com.bytedance.bdtracker.C2763oOooooOooo;
import com.bytedance.bdtracker.m2;
import com.bytedance.bdtracker.t2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: o00o0Ʃo00o0శƩ.oOooǭoOooୢǭ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6294oOoooOoo implements InterfaceC6260o0oO0o0oO0, Handler.Callback {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final m2 f16810O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final C2763oOooooOooo f16811O00ooO00oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public Handler f16812oOOoooOOoo;

    public C6294oOoooOoo(C2763oOooooOooo c2763oOooooOooo) {
        this.f16811O00ooO00oo = c2763oOooooOooo;
        StringBuilder sbM16348oOooooOooo = O0O0oO0O0o.m16348oOooooOooo("bd_tracker_monitor@");
        C6210OOo0OOo0 c6210OOo0OOo0 = c2763oOooooOooo.f8292O0O0oO0O0o;
        Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo0, "mEngine.appLog");
        sbM16348oOooooOooo.append(c6210OOo0OOo0.f16547O0o0oO0o0o);
        HandlerThread handlerThread = new HandlerThread(sbM16348oOooooOooo.toString());
        handlerThread.start();
        this.f16812oOOoooOOoo = new Handler(handlerThread.getLooper(), this);
        Looper looper = this.f16812oOOoooOOoo.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "mHandler.looper");
        C6210OOo0OOo0 c6210OOo0OOo02 = c2763oOooooOooo.f8292O0O0oO0O0o;
        Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo02, "mEngine.appLog");
        String str = c6210OOo0OOo02.f16547O0o0oO0o0o;
        Intrinsics.checkExpressionValueIsNotNull(str, "mEngine.appLog.appId");
        Context contextM6957O0o00O0o00 = c2763oOooooOooo.m6957O0o00O0o00();
        Intrinsics.checkExpressionValueIsNotNull(contextM6957O0o00O0o00, "mEngine.context");
        this.f16810O000oO000o = new m2(looper, str, contextM6957O0o00O0o00);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            C6210OOo0OOo0 c6210OOo0OOo0 = this.f16811O00ooO00oo.f8292O0O0oO0O0o;
            Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo0, "mEngine.appLog");
            c6210OOo0OOo0.f16562OoO0OOoO0O.debug(8, "Monitor trace save:{}", message.obj);
            C6198O0oooO0ooo c6198O0oooO0oooM6961O0oOOO0oOO = this.f16811O00ooO00oo.m6961O0oOOO0oOO();
            Object obj = message.obj;
            if (!TypeIntrinsics.isMutableList(obj)) {
                obj = null;
            }
            c6198O0oooO0oooM6961O0oOOO0oOO.f16442oOoOoOoO.m16367oOOoooOOoo((List) obj);
        } else if (i == 2) {
            OO00OOO00O oo00ooo00o = this.f16811O00ooO00oo.f8297O0o0OO0o0O;
            if (oo00ooo00o == null || oo00ooo00o.m16433OoO0oOoO0o() != 0) {
                C6210OOo0OOo0 c6210OOo0OOo02 = this.f16811O00ooO00oo.f8292O0O0oO0O0o;
                Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo02, "mEngine.appLog");
                c6210OOo0OOo02.f16562OoO0OOoO0O.debug(8, "Monitor report...", new Object[0]);
                C6198O0oooO0ooo c6198O0oooO0oooM6961O0oOOO0oOO2 = this.f16811O00ooO00oo.m6961O0oOOO0oOO();
                C6210OOo0OOo0 c6210OOo0OOo03 = this.f16811O00ooO00oo.f8292O0O0oO0O0o;
                Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo03, "mEngine.appLog");
                String str = c6210OOo0OOo03.f16547O0o0oO0o0o;
                OO00OOO00O oo00ooo00o2 = this.f16811O00ooO00oo.f8297O0o0OO0o0O;
                Intrinsics.checkExpressionValueIsNotNull(oo00ooo00o2, "mEngine.dm");
                c6198O0oooO0oooM6961O0oOOO0oOO2.m16394O0ooO0oo(str, oo00ooo00o2.m16427Oo00oOo00o());
                C2763oOooooOooo c2763oOooooOooo = this.f16811O00ooO00oo;
                c2763oOooooOooo.m6952O00ooO00oo(c2763oOooooOooo.f8300O0oOOO0oOO);
            } else {
                this.f16812oOOoooOOoo.sendEmptyMessageDelayed(2, 500L);
            }
        }
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16608oOooooOooo(t2 t2Var) {
        C6322oooooooo c6322oooooooo = this.f16811O00ooO00oo.f8293O0OOoO0OOo;
        Intrinsics.checkExpressionValueIsNotNull(c6322oooooooo, "mEngine.config");
        if (c6322oooooooo.m16701O0oOOO0oOO()) {
            if (MonitorSampling.INSTANCE.isSampling$agent_liteGlobalRelease()) {
                C6210OOo0OOo0 c6210OOo0OOo0 = this.f16811O00ooO00oo.f8292O0O0oO0O0o;
                Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo0, "mEngine.appLog");
                c6210OOo0OOo0.f16562OoO0OOoO0O.debug(8, "Monitor EventTrace hint trace:{}", t2Var);
                this.f16810O000oO000o.m6932oOooOoOooO(t2Var).track(t2Var.g(), t2Var.d());
                return;
            }
            if ((t2Var instanceof C6200O0ooO0oo) || (t2Var instanceof C6203OO00oOO00o)) {
                this.f16810O000oO000o.m6932oOooOoOooO(t2Var).track(t2Var.g(), t2Var.d());
            }
            C6210OOo0OOo0 c6210OOo0OOo02 = this.f16811O00ooO00oo.f8292O0O0oO0O0o;
            Intrinsics.checkExpressionValueIsNotNull(c6210OOo0OOo02, "mEngine.appLog");
            c6210OOo0OOo02.f16562OoO0OOoO0O.debug(8, "Monitor EventTrace not hint trace:{}", t2Var);
        }
    }
}
