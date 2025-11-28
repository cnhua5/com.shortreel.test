package com.facebook.fresco.middleware;

import androidx.exifinterface.media.ExifInterface;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J'\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000bj\u0002`\fH&¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0010\u001a\u00020\u00062\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u000bj\u0002`\fH&¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/facebook/fresco/middleware/HasExtraData;", "", ExifInterface.LONGITUDE_EAST, "", "key", "value", "", "O0Oo0ũO0Oo0ಒũ", "(Ljava/lang/String;Ljava/lang/Object;)V", "Oo0OoƃOo0Oo෦ƃ", "(Ljava/lang/String;)Ljava/lang/Object;", "", "Lcom/facebook/fresco/middleware/Extras;", "getExtras", "()Ljava/util/Map;", "extras", "O0oO0űO0oO0ƙű", "(Ljava/util/Map;)V", "Companion", "middleware_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface HasExtraData {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f8744oOooOoOooO;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/facebook/fresco/middleware/HasExtraData$Companion;", "", "<init>", "()V", "middleware_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* renamed from: oOooOęoOooOၑę */
        public static final /* synthetic */ Companion f8744oOooOoOooO = new Companion();

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    void mo7399O0Oo0O0Oo0(String key, Object value);

    /* renamed from: O0oO0űO0oO0ƙű */
    void mo7400O0oO0O0oO0(Map extras);

    /* renamed from: Oo0OoƃOo0Oo෦ƃ */
    Object mo7401Oo0OoOo0Oo(String key);

    Map getExtras();
}
