package p186o00o0o00o0;

import android.os.Handler;
import com.bytedance.applog.aggregation.Metrics;
import com.bytedance.bdtracker.O000oO000o;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: o00o0Ʃo00o0శƩ.oOOo0ǣoOOo0̞ǣ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C6284oOOo0oOOo0 extends Lambda implements Function1 {
    public final /* synthetic */ C6294oOoooOoo a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6284oOOo0oOOo0(C6294oOoooOoo c6294oOoooOoo) {
        super(1);
        this.a = c6294oOoooOoo;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (Metrics metrics : (List) obj) {
            O000oO000o o000oO000o = new O000oO000o();
            this.a.f16811O00ooO00oo.f8302O0oo0O0oo0.m6940oOoOoOoO(this.a.f16811O00ooO00oo.f8292O0O0oO0O0o, o000oO000o);
            o000oO000o.f16489O0ooO0oo = metrics.toParams();
            arrayList.add(o000oO000o);
        }
        Handler handler = this.a.f16812oOOoooOOoo;
        handler.sendMessage(handler.obtainMessage(1, arrayList));
        this.a.f16812oOOoooOOoo.sendEmptyMessage(2);
        return Unit.INSTANCE;
    }
}
