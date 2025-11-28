package com.facebook.imagepipeline.postprocessors;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p208o0Oooo0Ooo.C6357oOooooOooo;
import p285oOoooOoo.oOooOoOooO;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/facebook/imagepipeline/postprocessors/RoundPostprocessor;", "LoOooǭoOooୢǭ/oOooOęoOooOၑę;", "", "enableAntiAliasing", "<init>", "(Z)V", "Lo0Oooƻo0OooԹƻ/oOooOęoOooOၑę;", "oOooOęoOooOၑę", "()Lo0Oooƻo0OooԹƻ/oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "Z", "oOoOŞoOoO๓Ş", "Lo0Oooƻo0OooԹƻ/oOooOęoOooOၑę;", "cacheKey", "imagepipeline_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RoundPostprocessor extends oOooOoOooO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and from kotlin metadata */
    public final p208o0Oooo0Ooo.oOooOoOooO cacheKey;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final boolean enableAntiAliasing;

    @JvmOverloads
    public RoundPostprocessor() {
        this(false, 1, null);
    }

    @Override // p285oOoooOoo.oOooOoOooO, p285oOoooOoo.InterfaceC6543oOooooOooo
    /* renamed from: oOooOęoOooOၑę, reason: from getter */
    public p208o0Oooo0Ooo.oOooOoOooO getCacheKey() {
        return this.cacheKey;
    }

    public /* synthetic */ RoundPostprocessor(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    public RoundPostprocessor(boolean z) {
        this.enableAntiAliasing = z;
        this.cacheKey = new C6357oOooooOooo("XferRoundFilter");
    }
}
