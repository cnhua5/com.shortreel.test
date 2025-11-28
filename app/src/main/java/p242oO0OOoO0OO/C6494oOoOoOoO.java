package p242oO0OOoO0OO;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.facebook.fresco.ui.common.OnFadeListener;
import java.util.Arrays;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;

/* renamed from: oO0OOǎoO0OOĚǎ.oOoOŞoOoO๓Ş, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C6494oOoOoOoO extends AbstractC6495oOooOoOooO {

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final Drawable[] f17985O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final boolean f17986O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final int f17987O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final int f17988O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f17989O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f17990O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public int[] f17991O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public long f17992O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public int[] f17993OOOoOOOo;

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public int f17994OOo0OOo0;

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public boolean[] f17995OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public int f17996Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public OnFadeListener f17997Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public boolean f17998Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public boolean f17999Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public boolean f18000Oo0oOOo0oO;

    public C6494oOoOoOoO(Drawable[] drawableArr, boolean z, int i) {
        super(drawableArr);
        this.f18000Oo0oOOo0oO = true;
        AbstractC6389O0OooO0Ooo.m17027O0O0oO0O0o(drawableArr.length >= 1, "At least one layer required!");
        this.f17985O0o0OO0o0O = drawableArr;
        this.f17991O0oooO0ooo = new int[drawableArr.length];
        this.f17993OOOoOOOo = new int[drawableArr.length];
        this.f17994OOo0OOo0 = 255;
        this.f17995OOoOOOoO = new boolean[drawableArr.length];
        this.f17996Oo00oOo00o = 0;
        this.f17986O0o0oO0o0o = z;
        this.f17987O0oO0O0oO0 = z ? 255 : 0;
        this.f17988O0oOOO0oOO = i;
        m17906O0oOOO0oOO();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public void m17899O00ooO00oo(int i) {
        this.f17989O0oOoO0oOo = 0;
        this.f17995OOoOOOoO[i] = true;
        invalidateSelf();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public void m17900O0OOoO0OOo(int i) {
        this.f17989O0oOoO0oOo = 0;
        this.f17995OOoOOOoO[i] = false;
        invalidateSelf();
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public void m17901O0OooO0Ooo() {
        this.f17989O0oOoO0oOo = 2;
        for (int i = 0; i < this.f17985O0o0OO0o0O.length; i++) {
            this.f17993OOOoOOOo[i] = this.f17995OOoOOOoO[i] ? 255 : 0;
        }
        invalidateSelf();
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public long m17902O0o00O0o00() {
        return SystemClock.uptimeMillis();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m17903O0o0OO0o0O() {
        if (this.f17998Oo0OoOo0Oo) {
            this.f17998Oo0OoOo0Oo = false;
            OnFadeListener onFadeListener = this.f17997Oo0OOOo0OO;
            if (onFadeListener != null) {
                onFadeListener.m7405oOooOoOooO();
            }
        }
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public final void m17904O0o0oO0o0o() {
        int i;
        if (!this.f17998Oo0OoOo0Oo && (i = this.f17988O0oOOO0oOO) >= 0) {
            boolean[] zArr = this.f17995OOoOOOoO;
            if (i < zArr.length && zArr[i]) {
                this.f17998Oo0OoOo0Oo = true;
                OnFadeListener onFadeListener = this.f17997Oo0OOOo0OO;
                if (onFadeListener != null) {
                    onFadeListener.m7406oOooooOooo();
                }
            }
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m17905O0oO0O0oO0() {
        if (this.f17999Oo0o0Oo0o0 && this.f17989O0oOoO0oOo == 2 && this.f17995OOoOOOoO[this.f17988O0oOOO0oOO]) {
            OnFadeListener onFadeListener = this.f17997Oo0OOOo0OO;
            if (onFadeListener != null) {
                onFadeListener.m7404oOoOoOoO();
            }
            this.f17999Oo0o0Oo0o0 = false;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final void m17906O0oOOO0oOO() {
        this.f17989O0oOoO0oOo = 2;
        Arrays.fill(this.f17991O0oooO0ooo, this.f17987O0oO0O0oO0);
        this.f17991O0oooO0ooo[0] = 255;
        Arrays.fill(this.f17993OOOoOOOo, this.f17987O0oO0O0oO0);
        this.f17993OOOoOOOo[0] = 255;
        Arrays.fill(this.f17995OOoOOOoO, this.f17986O0o0oO0o0o);
        this.f17995OOoOOOoO[0] = true;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public void m17907O0oOoO0oOo(int i) {
        this.f17990O0oo0O0oo0 = i;
        if (this.f17989O0oOoO0oOo == 1) {
            this.f17989O0oOoO0oOo = 0;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m17908O0oo0O0oo0(float f) {
        boolean z = true;
        for (int i = 0; i < this.f17985O0o0OO0o0O.length; i++) {
            boolean z2 = this.f17995OOoOOOoO[i];
            int i2 = z2 ? 1 : -1;
            int[] iArr = this.f17993OOOoOOOo;
            int i3 = (int) (this.f17991O0oooO0ooo[i] + (i2 * 255 * f));
            iArr[i] = i3;
            if (i3 < 0) {
                iArr[i] = 0;
            }
            if (iArr[i] > 255) {
                iArr[i] = 255;
            }
            if (z2 && iArr[i] < 255) {
                z = false;
            }
            if (!z2 && iArr[i] > 0) {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057 A[LOOP:0: B:25:0x0052->B:27:0x0057, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072 A[EDGE_INSN: B:33:0x0072->B:28:0x0072 BREAK  A[LOOP:0: B:25:0x0052->B:27:0x0057], SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void draw(android.graphics.Canvas r9) {
        /*
            r8 = this;
            int r0 = r8.f17989O0oOoO0oOo
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L2c
            if (r0 == r3) goto La
            goto L52
        La:
            int r0 = r8.f17990O0oo0O0oo0
            if (r0 <= 0) goto L10
            r0 = r3
            goto L11
        L10:
            r0 = r2
        L11:
            p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo.m17026O00ooO00oo(r0)
            long r4 = r8.m17902O0o00O0o00()
            long r6 = r8.f17992O0ooO0oo
            long r4 = r4 - r6
            float r0 = (float) r4
            int r4 = r8.f17990O0oo0O0oo0
            float r4 = (float) r4
            float r0 = r0 / r4
            boolean r0 = r8.m17908O0oo0O0oo0(r0)
            if (r0 == 0) goto L27
            goto L28
        L27:
            r1 = r3
        L28:
            r8.f17989O0oOoO0oOo = r1
        L2a:
            r3 = r0
            goto L52
        L2c:
            int[] r0 = r8.f17993OOOoOOOo
            int[] r4 = r8.f17991O0oooO0ooo
            android.graphics.drawable.Drawable[] r5 = r8.f17985O0o0OO0o0O
            int r5 = r5.length
            java.lang.System.arraycopy(r0, r2, r4, r2, r5)
            long r4 = r8.m17902O0o00O0o00()
            r8.f17992O0ooO0oo = r4
            int r0 = r8.f17990O0oo0O0oo0
            if (r0 != 0) goto L43
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L43:
            r0 = 0
        L44:
            boolean r0 = r8.m17908O0oo0O0oo0(r0)
            r8.m17904O0o0oO0o0o()
            if (r0 == 0) goto L4e
            goto L4f
        L4e:
            r1 = r3
        L4f:
            r8.f17989O0oOoO0oOo = r1
            goto L2a
        L52:
            android.graphics.drawable.Drawable[] r0 = r8.f17985O0o0OO0o0O
            int r1 = r0.length
            if (r2 >= r1) goto L72
            r0 = r0[r2]
            int[] r1 = r8.f17993OOOoOOOo
            r1 = r1[r2]
            int r4 = r8.f17994OOo0OOo0
            int r1 = r1 * r4
            double r4 = (double) r1
            r6 = 4643176031446892544(0x406fe00000000000, double:255.0)
            double r4 = r4 / r6
            double r4 = java.lang.Math.ceil(r4)
            int r1 = (int) r4
            r8.m17912oOooooOooo(r9, r0, r1)
            int r2 = r2 + 1
            goto L52
        L72:
            if (r3 == 0) goto L7b
            r8.m17903O0o0OO0o0O()
            r8.m17905O0oO0O0oO0()
            return
        L7b:
            r8.invalidateSelf()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p242oO0OOoO0OO.C6494oOoOoOoO.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f17994OOo0OOo0;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f17996Oo00oOo00o == 0) {
            super.invalidateSelf();
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m17909oOOoooOOoo() {
        this.f17989O0oOoO0oOo = 0;
        Arrays.fill(this.f17995OOoOOOoO, true);
        invalidateSelf();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m17910oOoOoOoO() {
        this.f17996Oo00oOo00o--;
        invalidateSelf();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m17911oOooOoOooO() {
        this.f17996Oo00oOo00o++;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m17912oOooooOooo(Canvas canvas, Drawable drawable, int i) {
        if (drawable == null || i <= 0) {
            return;
        }
        this.f17996Oo00oOo00o++;
        if (this.f18000Oo0oOOo0oO) {
            drawable.mutate();
        }
        drawable.setAlpha(i);
        this.f17996Oo00oOo00o--;
        drawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        if (this.f17994OOo0OOo0 != i) {
            this.f17994OOo0OOo0 = i;
            invalidateSelf();
        }
    }
}
