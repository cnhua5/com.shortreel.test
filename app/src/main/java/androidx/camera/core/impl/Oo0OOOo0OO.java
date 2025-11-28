package androidx.camera.core.impl;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;

/* renamed from: androidx.camera.core.impl.Oo0OOƂOo0OOஐƂ, reason: invalid class name */
/* loaded from: classes.dex */
public abstract /* synthetic */ class Oo0OOOo0OO {
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ String m4539oOooOoOooO(CharSequence charSequence, Iterable iterable) {
        if (charSequence == null) {
            throw new NullPointerException(TtmlNode.RUBY_DELIMITER);
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            while (true) {
                sb.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb.append(charSequence);
            }
        }
        return sb.toString();
    }
}
