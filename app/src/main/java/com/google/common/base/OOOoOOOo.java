package com.google.common.base;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.common.base.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes5.dex */
public final class OOOoOOOo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final int f12365oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final oOoOoOoO f12366oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final oOOoooOOoo f12367oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean f12368oOooooOooo;

    /* renamed from: com.google.common.base.OOOoźOOOoօź$oOoOŞoOoO๓Ş, reason: invalid class name */
    public interface oOoOoOoO {
        /* renamed from: oOooOęoOooOၑę */
        Iterator mo10707oOooOoOooO(OOOoOOOo oOOoOOOo, CharSequence charSequence);
    }

    /* renamed from: com.google.common.base.OOOoźOOOoօź$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends AbstractC5164oOooooOooo {

        /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
        public final /* synthetic */ oOOoooOOoo f12369O0o00O0o00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public oOooOoOooO(OOOoOOOo oOOoOOOo, CharSequence charSequence, oOOoooOOoo oooooooooo) {
            super(oOOoOOOo, charSequence);
            this.f12369O0o00O0o00 = oooooooooo;
        }

        @Override // com.google.common.base.OOOoOOOo.AbstractC5164oOooooOooo
        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public int mo10716O000oO000o(int i) {
            return i + 1;
        }

        @Override // com.google.common.base.OOOoOOOo.AbstractC5164oOooooOooo
        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public int mo10717O00ooO00oo(int i) {
            return this.f12369O0o00O0o00.mo10733oOoOoOoO(this.f12370O00ooO00oo, i);
        }
    }

    /* renamed from: com.google.common.base.OOOoźOOOoօź$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static abstract class AbstractC5164oOooooOooo extends AbstractC5170oOooooOooo {

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final CharSequence f12370O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final oOOoooOOoo f12371O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final boolean f12372O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public int f12373O0Oo0O0Oo0 = 0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public int f12374O0OooO0Ooo;

        public AbstractC5164oOooooOooo(OOOoOOOo oOOoOOOo, CharSequence charSequence) {
            this.f12371O0O0oO0O0o = oOOoOOOo.f12367oOooOoOooO;
            this.f12372O0OOoO0OOo = oOOoOOOo.f12368oOooooOooo;
            this.f12374O0OooO0Ooo = oOOoOOOo.f12365oOOoooOOoo;
            this.f12370O00ooO00oo = charSequence;
        }

        /* renamed from: O000oŠO000o͗Š */
        public abstract int mo10716O000oO000o(int i);

        /* renamed from: O00ooťO00ooӂť */
        public abstract int mo10717O00ooO00oo(int i);

        @Override // com.google.common.base.AbstractC5170oOooooOooo
        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public String mo10719oOooOoOooO() {
            int iMo10717O00ooO00oo;
            int i = this.f12373O0Oo0O0Oo0;
            while (true) {
                int i2 = this.f12373O0Oo0O0Oo0;
                if (i2 == -1) {
                    return (String) m10743oOooooOooo();
                }
                iMo10717O00ooO00oo = mo10717O00ooO00oo(i2);
                if (iMo10717O00ooO00oo == -1) {
                    iMo10717O00ooO00oo = this.f12370O00ooO00oo.length();
                    this.f12373O0Oo0O0Oo0 = -1;
                } else {
                    this.f12373O0Oo0O0Oo0 = mo10716O000oO000o(iMo10717O00ooO00oo);
                }
                int i3 = this.f12373O0Oo0O0Oo0;
                if (i3 == i) {
                    int i4 = i3 + 1;
                    this.f12373O0Oo0O0Oo0 = i4;
                    if (i4 > this.f12370O00ooO00oo.length()) {
                        this.f12373O0Oo0O0Oo0 = -1;
                    }
                } else {
                    while (i < iMo10717O00ooO00oo && this.f12371O0O0oO0O0o.mo10732O000oO000o(this.f12370O00ooO00oo.charAt(i))) {
                        i++;
                    }
                    while (iMo10717O00ooO00oo > i && this.f12371O0O0oO0O0o.mo10732O000oO000o(this.f12370O00ooO00oo.charAt(iMo10717O00ooO00oo - 1))) {
                        iMo10717O00ooO00oo--;
                    }
                    if (!this.f12372O0OOoO0OOo || i != iMo10717O00ooO00oo) {
                        break;
                    }
                    i = this.f12373O0Oo0O0Oo0;
                }
            }
            int i5 = this.f12374O0OooO0Ooo;
            if (i5 == 1) {
                iMo10717O00ooO00oo = this.f12370O00ooO00oo.length();
                this.f12373O0Oo0O0Oo0 = -1;
                while (iMo10717O00ooO00oo > i && this.f12371O0O0oO0O0o.mo10732O000oO000o(this.f12370O00ooO00oo.charAt(iMo10717O00ooO00oo - 1))) {
                    iMo10717O00ooO00oo--;
                }
            } else {
                this.f12374O0OooO0Ooo = i5 - 1;
            }
            return this.f12370O00ooO00oo.subSequence(i, iMo10717O00ooO00oo).toString();
        }
    }

    public OOOoOOOo(oOoOoOoO oooooooo) {
        this(oooooooo, false, oOOoooOOoo.m10728O00ooO00oo(), Integer.MAX_VALUE);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static OOOoOOOo m10708O000oO000o(char c) {
        return m10709O00ooO00oo(oOOoooOOoo.m10730oOOoooOOoo(c));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static OOOoOOOo m10709O00ooO00oo(final oOOoooOOoo oooooooooo) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(oooooooooo);
        return new OOOoOOOo(new oOoOoOoO() { // from class: com.google.common.base.O0oooŷO0oooـŷ
            @Override // com.google.common.base.OOOoOOOo.oOoOoOoO
            /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
            public final Iterator mo10707oOooOoOooO(OOOoOOOo oOOoOOOo, CharSequence charSequence) {
                return OOOoOOOo.m10712oOooOoOooO(oooooooooo, oOOoOOOo, charSequence);
            }
        });
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Iterator m10712oOooOoOooO(oOOoooOOoo oooooooooo, OOOoOOOo oOOoOOOo, CharSequence charSequence) {
        return new oOooOoOooO(oOOoOOOo, charSequence, oooooooooo);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public List m10714O0O0oO0O0o(CharSequence charSequence) {
        AbstractC5159O0oOOO0oOO.m10691O0OooO0Ooo(charSequence);
        Iterator itM10715O0OOoO0OOo = m10715O0OOoO0OOo(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itM10715O0OOoO0OOo.hasNext()) {
            arrayList.add((String) itM10715O0OOoO0OOo.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Iterator m10715O0OOoO0OOo(CharSequence charSequence) {
        return this.f12366oOoOoOoO.mo10707oOooOoOooO(this, charSequence);
    }

    public OOOoOOOo(oOoOoOoO oooooooo, boolean z, oOOoooOOoo oooooooooo, int i) {
        this.f12366oOoOoOoO = oooooooo;
        this.f12368oOooooOooo = z;
        this.f12367oOooOoOooO = oooooooooo;
        this.f12365oOOoooOOoo = i;
    }
}
