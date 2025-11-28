package net.lucode.hackware.magicindicator.buildins.commonnavigator.titles;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.widget.TextView;
import p105Oo00Oo00.InterfaceC1157oOooooOooo;
import p178o000o000.AbstractC6157oOooooOooo;

/* loaded from: classes8.dex */
public class SimplePagerTitleView extends TextView implements InterfaceC1157oOooooOooo {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f16020O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f16021oOOoooOOoo;

    public SimplePagerTitleView(Context context) {
        super(context, null);
        m15863O000oO000o(context);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    private void m15863O000oO000o(Context context) {
        setGravity(17);
        int iM16083oOooOoOooO = AbstractC6157oOooooOooo.m16083oOooOoOooO(context, 10.0d);
        setPadding(iM16083oOooOoOooO, 0, iM16083oOooOoOooO, 0);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentBottom() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) + ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentLeft() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return (getLeft() + (getWidth() / 2)) - (rect.width() / 2);
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentRight() {
        String string;
        Rect rect = new Rect();
        if (getText().toString().contains("\n")) {
            string = "";
            for (String str : getText().toString().split("\\n")) {
                if (str.length() > string.length()) {
                    string = str;
                }
            }
        } else {
            string = getText().toString();
        }
        getPaint().getTextBounds(string, 0, string.length(), rect);
        return getLeft() + (getWidth() / 2) + (rect.width() / 2);
    }

    @Override // p105Oo00Oo00.InterfaceC1157oOooooOooo
    public int getContentTop() {
        Paint.FontMetrics fontMetrics = getPaint().getFontMetrics();
        return (int) ((getHeight() / 2) - ((fontMetrics.bottom - fontMetrics.top) / 2.0f));
    }

    public int getNormalColor() {
        return this.f16020O000oO000o;
    }

    public int getSelectedColor() {
        return this.f16021oOOoooOOoo;
    }

    /* renamed from: oOOooşoOOooವş */
    public void mo2209oOOoooOOoo(int i, int i2, float f, boolean z) {
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public void mo2210oOoOoOoO(int i, int i2) {
        setTextColor(this.f16021oOOoooOOoo);
    }

    /* renamed from: oOooOęoOooOၑę */
    public void mo2211oOooOoOooO(int i, int i2, float f, boolean z) {
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public void mo2212oOooooOooo(int i, int i2) {
        setTextColor(this.f16020O000oO000o);
    }

    public void setNormalColor(int i) {
        this.f16020O000oO000o = i;
    }

    public void setSelectedColor(int i) {
        this.f16021oOOoooOOoo = i;
    }
}
