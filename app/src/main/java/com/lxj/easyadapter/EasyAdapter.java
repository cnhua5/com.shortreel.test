package com.lxj.easyadapter;

import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u0005H$¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u00052\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003H\u0014¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/lxj/easyadapter/EasyAdapter;", "T", "Lcom/lxj/easyadapter/MultiItemTypeAdapter;", "", "data", "", "mLayoutId", "<init>", "(Ljava/util/List;I)V", "Lcom/lxj/easyadapter/ViewHolder;", "holder", IVideoEventLogger.LOG_CALLBACK_TIME, m.nom, "", "Oo0OOƂOo0OOஐƂ", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;I)V", "", "payloads", "Oo0OoƃOo0Oo෦ƃ", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;ILjava/util/List;)V", "O0Oo0ũO0Oo0ಒũ", "I", "Oo0o0ƄOo0o0కƄ", "()I", "setMLayoutId", "(I)V", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class EasyAdapter<T> extends MultiItemTypeAdapter<T> {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters and from kotlin metadata */
    public int mLayoutId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EasyAdapter(List data, int i) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
        this.mLayoutId = i;
        m11925O000oO000o(new ItemDelegate<T>() { // from class: com.lxj.easyadapter.EasyAdapter.1
            @Override // com.lxj.easyadapter.ItemDelegate
            /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
            public boolean mo11909oOOoooOOoo(Object item, int position) {
                return true;
            }

            @Override // com.lxj.easyadapter.ItemDelegate
            /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
            public int mo11910oOoOoOoO() {
                return EasyAdapter.this.getMLayoutId();
            }

            @Override // com.lxj.easyadapter.ItemDelegate
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public void mo11911oOooOoOooO(ViewHolder holder, Object t, int position) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                EasyAdapter.this.mo11906Oo0OOOo0OO(holder, t, position);
            }

            @Override // com.lxj.easyadapter.ItemDelegate
            /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
            public void mo11912oOooooOooo(ViewHolder holder, Object t, int position, List payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                EasyAdapter.this.m11907Oo0OoOo0Oo(holder, t, position, payloads);
            }
        });
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public abstract void mo11906Oo0OOOo0OO(ViewHolder holder, Object t, int position);

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public void m11907Oo0OoOo0Oo(ViewHolder holder, Object t, int position, List payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        mo11906Oo0OOOo0OO(holder, t, position);
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters and from getter */
    public final int getMLayoutId() {
        return this.mLayoutId;
    }
}
