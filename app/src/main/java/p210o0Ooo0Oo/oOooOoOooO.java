package p210o0Ooo0Oo;

import android.view.View;
import com.chad.library.adapter4.BaseQuickAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: o0Ooƹo0Ooൕƹ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOooOoOooO implements BaseQuickAdapter.OnItemClickListener, BaseQuickAdapter.OnItemChildClickListener {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final long f17140oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public long f17141oOooooOooo;

    public oOooOoOooO(long j) {
        this.f17140oOooOoOooO = j;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public abstract void mo7121oOoOoOoO(BaseQuickAdapter baseQuickAdapter, View view, int i);

    @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemChildClickListener
    /* renamed from: oOooOęoOooOၑę */
    public void mo7042oOooOoOooO(BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.f17141oOooooOooo;
        if (j >= this.f17140oOooOoOooO || j < 0) {
            this.f17141oOooooOooo = jCurrentTimeMillis;
            mo7121oOoOoOoO(adapter, view, i);
        }
    }

    @Override // com.chad.library.adapter4.BaseQuickAdapter.OnItemClickListener
    /* renamed from: oOoooĚoOoooюĚ */
    public void mo1093oOooooOooo(BaseQuickAdapter adapter, View view, int i) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(view, "view");
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.f17141oOooooOooo;
        if (j >= this.f17140oOooOoOooO || j < 0) {
            this.f17141oOooooOooo = jCurrentTimeMillis;
            mo7121oOoOoOoO(adapter, view, i);
        }
    }
}
