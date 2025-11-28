package com.facebook.drawee.drawable;

import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import com.thinkup.expressad.foundation.m0.mn;
import kotlin.Metadata;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0016\u0010\u000e\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0016\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/facebook/drawee/drawable/DrawableProperties;", "", "<init>", "()V", "", "alpha", "", "oOoooĚoOoooюĚ", "(I)V", "Landroid/graphics/ColorFilter;", "colorFilter", "oOoOŞoOoO๓Ş", "(Landroid/graphics/ColorFilter;)V", "", "dither", "oOOooşoOOooವş", "(Z)V", "filterBitmap", "O000oŠO000o͗Š", "Landroid/graphics/drawable/Drawable;", mn.n, "oOooOęoOooOၑę", "(Landroid/graphics/drawable/Drawable;)V", "I", "Z", "isSetColorFilter", "Landroid/graphics/ColorFilter;", "Companion", "drawee_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class DrawableProperties {

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public ColorFilter colorFilter;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public boolean isSetColorFilter;

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public int alpha = -1;

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public int dither = -1;

    /* renamed from: O000oŠO000o͗Š, reason: from kotlin metadata */
    public int filterBitmap = -1;

    /* renamed from: O000oŠO000o͗Š */
    public final void m7219O000oO000o(boolean filterBitmap) {
        this.filterBitmap = filterBitmap ? 1 : 0;
    }

    /* renamed from: oOOooşoOOooವş */
    public final void m7220oOOoooOOoo(boolean dither) {
        this.dither = dither ? 1 : 0;
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final void m7221oOoOoOoO(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
        this.isSetColorFilter = colorFilter != null;
    }

    /* renamed from: oOooOęoOooOၑę */
    public final void m7222oOooOoOooO(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        int i = this.alpha;
        if (i != -1) {
            drawable.setAlpha(i);
        }
        if (this.isSetColorFilter) {
            drawable.setColorFilter(this.colorFilter);
        }
        int i2 = this.dither;
        if (i2 != -1) {
            drawable.setDither(i2 != 0);
        }
        int i3 = this.filterBitmap;
        if (i3 != -1) {
            drawable.setFilterBitmap(i3 != 0);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public final void m7223oOooooOooo(int alpha) {
        this.alpha = alpha;
    }
}
