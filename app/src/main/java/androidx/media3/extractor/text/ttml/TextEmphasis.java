package androidx.media3.extractor.text.ttml;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.base.AbstractC5168oOoOoOoO;
import com.google.common.collect.AbstractC5192Oo0oOOo0oO;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
final class TextEmphasis {
    public static final int MARK_SHAPE_AUTO = -1;
    public static final int POSITION_OUTSIDE = -2;
    public final int markFill;
    public final int markShape;
    public final int position;
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final AbstractC5192Oo0oOOo0oO SINGLE_STYLE_VALUES = AbstractC5192Oo0oOOo0oO.m10952O0ooO0oo("auto", "none");
    private static final AbstractC5192Oo0oOOo0oO MARK_SHAPE_VALUES = AbstractC5192Oo0oOOo0oO.m10951O0oooO0ooo(TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
    private static final AbstractC5192Oo0oOOo0oO MARK_FILL_VALUES = AbstractC5192Oo0oOOo0oO.m10952O0ooO0oo(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, "open");
    private static final AbstractC5192Oo0oOOo0oO POSITION_VALUES = AbstractC5192Oo0oOOo0oO.m10951O0oooO0ooo(TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    private TextEmphasis(int i, int i2, int i3) {
        this.markShape = i;
        this.markFill = i2;
        this.position = i3;
    }

    @Nullable
    public static TextEmphasis parse(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(str.trim());
        if (strM10735O000oO000o.isEmpty()) {
            return null;
        }
        return parseWords(AbstractC5192Oo0oOOo0oO.m10948O0o0oO0o0o(TextUtils.split(strM10735O000oO000o, WHITESPACE_PATTERN)));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static androidx.media3.extractor.text.ttml.TextEmphasis parseWords(com.google.common.collect.AbstractC5192Oo0oOOo0oO r7) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.ttml.TextEmphasis.parseWords(com.google.common.collect.Oo0oOƆOo0oOࡂƆ):androidx.media3.extractor.text.ttml.TextEmphasis");
    }
}
