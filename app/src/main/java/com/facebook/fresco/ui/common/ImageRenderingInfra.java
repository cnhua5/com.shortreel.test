package com.facebook.fresco.ui.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/facebook/fresco/ui/common/ImageRenderingInfra;", "", "<init>", "(Ljava/lang/String;I)V", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "ui-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ImageRenderingInfra {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final /* synthetic */ ImageRenderingInfra[] f8770O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final /* synthetic */ EnumEntries f8771O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final ImageRenderingInfra f8772oOOoooOOoo = new ImageRenderingInfra("VITO_V2", 0);

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final ImageRenderingInfra f8767O000oO000o = new ImageRenderingInfra("VITO_V1", 1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final ImageRenderingInfra f8768O00ooO00oo = new ImageRenderingInfra("DRAWEE", 2);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final ImageRenderingInfra f8769O0O0oO0O0o = new ImageRenderingInfra("OTHER", 3);

    static {
        ImageRenderingInfra[] imageRenderingInfraArrM7403oOooOoOooO = m7403oOooOoOooO();
        f8770O0OOoO0OOo = imageRenderingInfraArrM7403oOooOoOooO;
        f8771O0Oo0O0Oo0 = EnumEntriesKt.enumEntries(imageRenderingInfraArrM7403oOooOoOooO);
    }

    public ImageRenderingInfra(String str, int i) {
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ ImageRenderingInfra[] m7403oOooOoOooO() {
        return new ImageRenderingInfra[]{f8772oOOoooOOoo, f8767O000oO000o, f8768O00ooO00oo, f8769O0O0oO0O0o};
    }

    public static ImageRenderingInfra valueOf(String str) {
        return (ImageRenderingInfra) Enum.valueOf(ImageRenderingInfra.class, str);
    }

    public static ImageRenderingInfra[] values() {
        return (ImageRenderingInfra[]) f8770O0OOoO0OOo.clone();
    }
}
