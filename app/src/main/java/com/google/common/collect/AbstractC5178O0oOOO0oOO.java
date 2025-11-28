package com.google.common.collect;

import java.util.Comparator;

/* renamed from: com.google.common.collect.O0oOOŲO0oOOࢲŲ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC5178O0oOOO0oOO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final AbstractC5178O0oOOO0oOO f12426oOooOoOooO = new oOooOoOooO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final AbstractC5178O0oOOO0oOO f12427oOooooOooo = new C5179oOooooOooo(-1);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final AbstractC5178O0oOOO0oOO f12425oOoOoOoO = new C5179oOooooOooo(1);

    /* renamed from: com.google.common.collect.O0oOOŲO0oOOࢲŲ$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends AbstractC5178O0oOOO0oOO {
        public oOooOoOooO() {
            super(null);
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O000oŠO000o͗Š */
        public AbstractC5178O0oOOO0oOO mo10837O000oO000o(long j, long j2) {
            return m10843O0o00O0o00(Long.compare(j, j2));
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O00ooťO00ooӂť */
        public AbstractC5178O0oOOO0oOO mo10838O00ooO00oo(Object obj, Object obj2, Comparator comparator) {
            return m10843O0o00O0o00(comparator.compare(obj, obj2));
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public AbstractC5178O0oOOO0oOO mo10839O0O0oO0O0o(boolean z, boolean z2) {
            return m10843O0o00O0o00(Boolean.compare(z, z2));
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O0OOoŨO0OOoચŨ */
        public AbstractC5178O0oOOO0oOO mo10840O0OOoO0OOo(boolean z, boolean z2) {
            return m10843O0o00O0o00(Boolean.compare(z2, z));
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public int mo10841O0Oo0O0Oo0() {
            return 0;
        }

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public AbstractC5178O0oOOO0oOO m10843O0o00O0o00(int i) {
            return i < 0 ? AbstractC5178O0oOOO0oOO.f12427oOooooOooo : i > 0 ? AbstractC5178O0oOOO0oOO.f12425oOoOoOoO : AbstractC5178O0oOOO0oOO.f12426oOooOoOooO;
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: oOOooşoOOooವş */
        public AbstractC5178O0oOOO0oOO mo10842oOOoooOOoo(int i, int i2) {
            return m10843O0o00O0o00(Integer.compare(i, i2));
        }
    }

    /* renamed from: com.google.common.collect.O0oOOŲO0oOOࢲŲ$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C5179oOooooOooo extends AbstractC5178O0oOOO0oOO {

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final int f12428oOOoooOOoo;

        public C5179oOooooOooo(int i) {
            super(null);
            this.f12428oOOoooOOoo = i;
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O000oŠO000o͗Š */
        public AbstractC5178O0oOOO0oOO mo10837O000oO000o(long j, long j2) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O00ooťO00ooӂť */
        public AbstractC5178O0oOOO0oOO mo10838O00ooO00oo(Object obj, Object obj2, Comparator comparator) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O0O0oŦO0O0oࢼŦ */
        public AbstractC5178O0oOOO0oOO mo10839O0O0oO0O0o(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O0OOoŨO0OOoચŨ */
        public AbstractC5178O0oOOO0oOO mo10840O0OOoO0OOo(boolean z, boolean z2) {
            return this;
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: O0Oo0ũO0Oo0ಒũ */
        public int mo10841O0Oo0O0Oo0() {
            return this.f12428oOOoooOOoo;
        }

        @Override // com.google.common.collect.AbstractC5178O0oOOO0oOO
        /* renamed from: oOOooşoOOooವş */
        public AbstractC5178O0oOOO0oOO mo10842oOOoooOOoo(int i, int i2) {
            return this;
        }
    }

    public /* synthetic */ AbstractC5178O0oOOO0oOO(oOooOoOooO oooooooooo) {
        this();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static AbstractC5178O0oOOO0oOO m10833O0OooO0Ooo() {
        return f12426oOooOoOooO;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public abstract AbstractC5178O0oOOO0oOO mo10837O000oO000o(long j, long j2);

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public abstract AbstractC5178O0oOOO0oOO mo10838O00ooO00oo(Object obj, Object obj2, Comparator comparator);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public abstract AbstractC5178O0oOOO0oOO mo10839O0O0oO0O0o(boolean z, boolean z2);

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public abstract AbstractC5178O0oOOO0oOO mo10840O0OOoO0OOo(boolean z, boolean z2);

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public abstract int mo10841O0Oo0O0Oo0();

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public abstract AbstractC5178O0oOOO0oOO mo10842oOOoooOOoo(int i, int i2);

    public AbstractC5178O0oOOO0oOO() {
    }
}
