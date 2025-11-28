package com.lxj.easyadapter;

import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.expressad.foundation.on.on.o.m;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0003H&¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/lxj/easyadapter/ItemDelegate;", "T", "", "", "oOoOŞoOoO๓Ş", "()I", "item", m.nom, "", "oOOooşoOOooವş", "(Ljava/lang/Object;I)Z", "Lcom/lxj/easyadapter/ViewHolder;", "holder", IVideoEventLogger.LOG_CALLBACK_TIME, "", "oOooOęoOooOၑę", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;I)V", "", "payloads", "oOoooĚoOoooюĚ", "(Lcom/lxj/easyadapter/ViewHolder;Ljava/lang/Object;ILjava/util/List;)V", "easy-adapter_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface ItemDelegate<T> {

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* renamed from: oOOooşoOOooವş */
    boolean mo11909oOOoooOOoo(Object item, int position);

    /* renamed from: oOoOŞoOoO๓Ş */
    int mo11910oOoOoOoO();

    /* renamed from: oOooOęoOooOၑę */
    void mo11911oOooOoOooO(ViewHolder holder, Object t, int position);

    /* renamed from: oOoooĚoOoooюĚ */
    void mo11912oOooooOooo(ViewHolder holder, Object t, int position, List payloads);
}
