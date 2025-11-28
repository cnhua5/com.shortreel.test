package com.shortreel.base.util.utils.span;

import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\tB\t\b\u0016¢\u0006\u0004\b\u0004\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\rJ\r\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0015\u001a\u00020\u00002\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0012\"\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0016\u0010\u0014\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00130\u0012\"\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/shortreel/base/util/utils/span/SpannableStringBuilder;", "Landroid/text/SpannableString;", "", "source", "<init>", "(Ljava/lang/CharSequence;)V", "", "textSize", "textColor", "(Ljava/lang/CharSequence;II)V", "()V", "size", "oOOooşoOOooವş", "(I)Lcom/shortreel/base/util/utils/span/SpannableStringBuilder;", "color", "oOoOŞoOoO๓Ş", "O000oŠO000o͗Š", "()Lcom/shortreel/base/util/utils/span/SpannableStringBuilder;", "", "", "spans", "oOooOęoOooOၑę", "([Ljava/lang/Object;)Lcom/shortreel/base/util/utils/span/SpannableStringBuilder;", "start", "end", "oOoooĚoOoooюĚ", "(II[Ljava/lang/Object;)Lcom/shortreel/base/util/utils/span/SpannableStringBuilder;", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SpannableStringBuilder extends SpannableString {
    public SpannableStringBuilder(CharSequence charSequence) {
        super(charSequence);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final SpannableStringBuilder m12298O000oO000o() {
        m12301oOooOoOooO(new UnderlineSpan());
        return this;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final SpannableStringBuilder m12299oOOoooOOoo(int size) {
        m12301oOooOoOooO(new AbsoluteSizeSpan(size, true));
        return this;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final SpannableStringBuilder m12300oOoOoOoO(int color) {
        m12301oOooOoOooO(new ForegroundColorSpan(color));
        return this;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final SpannableStringBuilder m12301oOooOoOooO(Object... spans) {
        Intrinsics.checkNotNullParameter(spans, "spans");
        return m12302oOooooOooo(0, length(), Arrays.copyOf(spans, spans.length));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final SpannableStringBuilder m12302oOooooOooo(int start, int end, Object... spans) {
        Intrinsics.checkNotNullParameter(spans, "spans");
        if (start <= end && spans.length != 0) {
            for (Object obj : spans) {
                if (obj != null) {
                    super.setSpan(obj, start, end, 33);
                }
            }
        }
        return this;
    }

    public SpannableStringBuilder(CharSequence charSequence, int i, int i2) {
        super(charSequence);
        m12299oOOoooOOoo(i);
        m12300oOoOoOoO(i2);
    }

    public SpannableStringBuilder() {
        super("");
    }
}
