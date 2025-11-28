package p002O00O0O00O0;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import p257oOO0oOO0.oOOoooOOoo;

/* renamed from: O00O0ʰO00O0ๆʰ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public class oOooOoOooO implements oOOoooOOoo {
    @Override // p257oOO0oOO0.oOOoooOOoo
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public View mo43O00ooO00oo(Context context) {
        TextView textView = new TextView(context);
        textView.setId(R.id.message);
        textView.setGravity(m47O0OooO0Ooo(context));
        textView.setTextColor(m46O0Oo0O0Oo0(context));
        textView.setTextSize(0, m48O0o00O0o00(context));
        int iM45O0OOoO0OOo = m45O0OOoO0OOo(context);
        int iM50O0o0oO0o0o = m50O0o0oO0o0o(context);
        textView.setPaddingRelative(iM45O0OOoO0OOo, iM50O0o0oO0o0o, iM45O0OOoO0OOo, iM50O0o0oO0o0o);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setBackground(m44O0O0oO0O0o(context));
        textView.setZ(m49O0o0OO0o0O(context));
        return textView;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public Drawable m44O0O0oO0O0o(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1291845632);
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 10.0f, context.getResources().getDisplayMetrics()));
        return gradientDrawable;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int m45O0OOoO0OOo(Context context) {
        return (int) TypedValue.applyDimension(1, 24.0f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public int m46O0Oo0O0Oo0(Context context) {
        return -285212673;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int m47O0OooO0Ooo(Context context) {
        return 17;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public float m48O0o00O0o00(Context context) {
        return TypedValue.applyDimension(2, 14.0f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public float m49O0o0OO0o0O(Context context) {
        return TypedValue.applyDimension(1, 3.0f, context.getResources().getDisplayMetrics());
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int m50O0o0oO0o0o(Context context) {
        return (int) TypedValue.applyDimension(1, 16.0f, context.getResources().getDisplayMetrics());
    }
}
