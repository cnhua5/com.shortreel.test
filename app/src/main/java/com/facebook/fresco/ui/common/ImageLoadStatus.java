package com.facebook.fresco.ui.common;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/facebook/fresco/ui/common/ImageLoadStatus;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "", "toString", "()Ljava/lang/String;", "I", "getValue", "()I", "Companion", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "O0O0oŦO0O0oࢼŦ", "O0OOoŨO0OOoચŨ", "O0Oo0ũO0Oo0ಒũ", "O0OooūO0Oooېū", "O0o00ŬO0o00̹Ŭ", "ui-common_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ImageLoadStatus {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final ImageLoadStatus f8757O000oO000o = new ImageLoadStatus("UNKNOWN", 0, -1);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final ImageLoadStatus f8758O00ooO00oo = new ImageLoadStatus("REQUESTED", 1, 0);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final ImageLoadStatus f8759O0O0oO0O0o = new ImageLoadStatus("INTERMEDIATE_AVAILABLE", 2, 2);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final ImageLoadStatus f8760O0OOoO0OOo = new ImageLoadStatus("SUCCESS", 3, 3);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final ImageLoadStatus f8761O0Oo0O0Oo0 = new ImageLoadStatus("ERROR", 4, 5);

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final ImageLoadStatus f8762O0OooO0Ooo = new ImageLoadStatus("EMPTY_EVENT", 5, 7);

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final ImageLoadStatus f8763O0o00O0o00 = new ImageLoadStatus("RELEASED", 6, 8);

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final /* synthetic */ ImageLoadStatus[] f8764O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final /* synthetic */ EnumEntries f8765O0o0oO0o0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final ImageLoadStatus[] f8766oOOoooOOoo;
    private final int value;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageLoadStatus.values().length];
            try {
                iArr[ImageLoadStatus.f8758O00ooO00oo.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageLoadStatus.f8760O0OOoO0OOo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageLoadStatus.f8759O0O0oO0O0o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageLoadStatus.f8761O0Oo0O0Oo0.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageLoadStatus.f8763O0o00O0o00.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        ImageLoadStatus[] imageLoadStatusArrM7402oOooOoOooO = m7402oOooOoOooO();
        f8764O0o0OO0o0O = imageLoadStatusArrM7402oOooOoOooO;
        f8765O0o0oO0o0o = EnumEntriesKt.enumEntries(imageLoadStatusArrM7402oOooOoOooO);
        INSTANCE = new Companion(null);
        f8766oOOoooOOoo = values();
    }

    public ImageLoadStatus(String str, int i, int i2) {
        this.value = i2;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final /* synthetic */ ImageLoadStatus[] m7402oOooOoOooO() {
        return new ImageLoadStatus[]{f8757O000oO000o, f8758O00ooO00oo, f8759O0O0oO0O0o, f8760O0OOoO0OOo, f8761O0Oo0O0Oo0, f8762O0OooO0Ooo, f8763O0o00O0o00};
    }

    public static ImageLoadStatus valueOf(String str) {
        return (ImageLoadStatus) Enum.valueOf(ImageLoadStatus.class, str);
    }

    public static ImageLoadStatus[] values() {
        return (ImageLoadStatus[]) f8764O0o0OO0o0O.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "unknown" : "released" : "error" : "intermediate_available" : "success" : "requested";
    }
}
