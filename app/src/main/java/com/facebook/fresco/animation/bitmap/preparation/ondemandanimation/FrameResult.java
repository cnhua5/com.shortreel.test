package com.facebook.fresco.animation.bitmap.preparation.ondemandanimation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import p229o0oo0o0oo0.AbstractC6435oOooOoOooO;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u000fB\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult;", "", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "Landroid/graphics/Bitmap;", "bitmapRef", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult$FrameType;", "type", "<init>", "(Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult$FrameType;)V", "oOooOęoOooOၑę", "Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "()Lo0oo0ǅo0oo0࣪ǅ/oOooOęoOooOၑę;", "oOoooĚoOoooюĚ", "Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult$FrameType;", "()Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult$FrameType;", "FrameType", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FrameResult {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public final AbstractC6435oOooOoOooO bitmapRef;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public final FrameType type;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/facebook/fresco/animation/bitmap/preparation/ondemandanimation/FrameResult$FrameType;", "", "<init>", "(Ljava/lang/String;I)V", "oOOooşoOOooವş", "O000oŠO000o͗Š", "O00ooťO00ooӂť", "animated-drawable_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FrameType {

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public static final /* synthetic */ FrameType[] f8686O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public static final /* synthetic */ EnumEntries f8687O0OOoO0OOo;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public static final FrameType f8688oOOoooOOoo = new FrameType("SUCCESS", 0);

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public static final FrameType f8684O000oO000o = new FrameType("NEAREST", 1);

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public static final FrameType f8685O00ooO00oo = new FrameType("MISSING", 2);

        static {
            FrameType[] frameTypeArrM7371oOooOoOooO = m7371oOooOoOooO();
            f8686O0O0oO0O0o = frameTypeArrM7371oOooOoOooO;
            f8687O0OOoO0OOo = EnumEntriesKt.enumEntries(frameTypeArrM7371oOooOoOooO);
        }

        public FrameType(String str, int i) {
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public static final /* synthetic */ FrameType[] m7371oOooOoOooO() {
            return new FrameType[]{f8688oOOoooOOoo, f8684O000oO000o, f8685O00ooO00oo};
        }

        public static FrameType valueOf(String str) {
            return (FrameType) Enum.valueOf(FrameType.class, str);
        }

        public static FrameType[] values() {
            return (FrameType[]) f8686O0O0oO0O0o.clone();
        }
    }

    public FrameResult(AbstractC6435oOooOoOooO abstractC6435oOooOoOooO, FrameType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.bitmapRef = abstractC6435oOooOoOooO;
        this.type = type;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from getter */
    public final AbstractC6435oOooOoOooO getBitmapRef() {
        return this.bitmapRef;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from getter */
    public final FrameType getType() {
        return this.type;
    }
}
