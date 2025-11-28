package androidx.media3.extractor.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleParser;
import com.google.common.collect.Oo00oOo00o;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@UnstableApi
/* loaded from: classes3.dex */
public final class SubripParser implements SubtitleParser {
    private static final String ALIGN_BOTTOM_LEFT = "{\\an1}";
    private static final String ALIGN_BOTTOM_MID = "{\\an2}";
    private static final String ALIGN_BOTTOM_RIGHT = "{\\an3}";
    private static final String ALIGN_MID_LEFT = "{\\an4}";
    private static final String ALIGN_MID_MID = "{\\an5}";
    private static final String ALIGN_MID_RIGHT = "{\\an6}";
    private static final String ALIGN_TOP_LEFT = "{\\an7}";
    private static final String ALIGN_TOP_MID = "{\\an8}";
    private static final String ALIGN_TOP_RIGHT = "{\\an9}";
    public static final int CUE_REPLACEMENT_BEHAVIOR = 1;
    private static final float END_FRACTION = 0.92f;
    private static final float MID_FRACTION = 0.5f;
    private static final float START_FRACTION = 0.08f;
    private static final String SUBRIP_ALIGNMENT_TAG = "\\{\\\\an[1-9]\\}";
    private static final String SUBRIP_TIMECODE = "(?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?";
    private static final String TAG = "SubripParser";
    private static final Pattern SUBRIP_TIMING_LINE = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");
    private static final Pattern SUBRIP_TAG_PATTERN = Pattern.compile("\\{\\\\.*?\\}");
    private final StringBuilder textBuilder = new StringBuilder();
    private final ArrayList<String> tags = new ArrayList<>();
    private final ParsableByteArray parsableByteArray = new ParsableByteArray();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.media3.common.text.Cue buildCue(android.text.Spanned r14, @androidx.annotation.Nullable java.lang.String r15) {
        /*
            r13 = this;
            androidx.media3.common.text.Cue$Builder r0 = new androidx.media3.common.text.Cue$Builder
            r0.<init>()
            androidx.media3.common.text.Cue$Builder r14 = r0.setText(r14)
            if (r15 != 0) goto L10
            androidx.media3.common.text.Cue r14 = r14.build()
            return r14
        L10:
            int r0 = r15.hashCode()
            r1 = 2
            r2 = 1
            java.lang.String r3 = "{\\an1}"
            java.lang.String r4 = "{\\an2}"
            java.lang.String r5 = "{\\an3}"
            java.lang.String r6 = "{\\an4}"
            java.lang.String r7 = "{\\an5}"
            java.lang.String r8 = "{\\an6}"
            java.lang.String r9 = "{\\an7}"
            java.lang.String r10 = "{\\an8}"
            java.lang.String r11 = "{\\an9}"
            r12 = 0
            switch(r0) {
                case -685620710: goto L6b;
                case -685620679: goto L66;
                case -685620648: goto L5c;
                case -685620617: goto L55;
                case -685620586: goto L50;
                case -685620555: goto L49;
                case -685620524: goto L42;
                case -685620493: goto L3d;
                case -685620462: goto L36;
                default: goto L35;
            }
        L35:
            goto L75
        L36:
            boolean r0 = r15.equals(r11)
            if (r0 == 0) goto L75
            goto L62
        L3d:
            boolean r0 = r15.equals(r10)
            goto L75
        L42:
            boolean r0 = r15.equals(r9)
            if (r0 == 0) goto L75
            goto L71
        L49:
            boolean r0 = r15.equals(r8)
            if (r0 == 0) goto L75
            goto L62
        L50:
            boolean r0 = r15.equals(r7)
            goto L75
        L55:
            boolean r0 = r15.equals(r6)
            if (r0 == 0) goto L75
            goto L71
        L5c:
            boolean r0 = r15.equals(r5)
            if (r0 == 0) goto L75
        L62:
            r14.setPositionAnchor(r1)
            goto L78
        L66:
            boolean r0 = r15.equals(r4)
            goto L75
        L6b:
            boolean r0 = r15.equals(r3)
            if (r0 == 0) goto L75
        L71:
            r14.setPositionAnchor(r12)
            goto L78
        L75:
            r14.setPositionAnchor(r2)
        L78:
            int r0 = r15.hashCode()
            switch(r0) {
                case -685620710: goto Lb5;
                case -685620679: goto Lae;
                case -685620648: goto La7;
                case -685620617: goto La2;
                case -685620586: goto L9d;
                case -685620555: goto L98;
                case -685620524: goto L8e;
                case -685620493: goto L87;
                case -685620462: goto L80;
                default: goto L7f;
            }
        L7f:
            goto Lbf
        L80:
            boolean r15 = r15.equals(r11)
            if (r15 == 0) goto Lbf
            goto L94
        L87:
            boolean r15 = r15.equals(r10)
            if (r15 == 0) goto Lbf
            goto L94
        L8e:
            boolean r15 = r15.equals(r9)
            if (r15 == 0) goto Lbf
        L94:
            r14.setLineAnchor(r12)
            goto Lc2
        L98:
            boolean r15 = r15.equals(r8)
            goto Lbf
        L9d:
            boolean r15 = r15.equals(r7)
            goto Lbf
        La2:
            boolean r15 = r15.equals(r6)
            goto Lbf
        La7:
            boolean r15 = r15.equals(r5)
            if (r15 == 0) goto Lbf
            goto Lbb
        Lae:
            boolean r15 = r15.equals(r4)
            if (r15 == 0) goto Lbf
            goto Lbb
        Lb5:
            boolean r15 = r15.equals(r3)
            if (r15 == 0) goto Lbf
        Lbb:
            r14.setLineAnchor(r1)
            goto Lc2
        Lbf:
            r14.setLineAnchor(r2)
        Lc2:
            int r15 = r14.getPositionAnchor()
            float r15 = getFractionalPositionForAnchorType(r15)
            androidx.media3.common.text.Cue$Builder r15 = r14.setPosition(r15)
            int r14 = r14.getLineAnchor()
            float r14 = getFractionalPositionForAnchorType(r14)
            androidx.media3.common.text.Cue$Builder r14 = r15.setLine(r14, r12)
            androidx.media3.common.text.Cue r14 = r14.build()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.extractor.text.subrip.SubripParser.buildCue(android.text.Spanned, java.lang.String):androidx.media3.common.text.Cue");
    }

    private Charset detectUtfCharset(ParsableByteArray parsableByteArray) {
        Charset utfCharsetFromBom = parsableByteArray.readUtfCharsetFromBom();
        return utfCharsetFromBom != null ? utfCharsetFromBom : StandardCharsets.UTF_8;
    }

    @VisibleForTesting(otherwise = 2)
    public static float getFractionalPositionForAnchorType(int i) {
        if (i == 0) {
            return START_FRACTION;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return END_FRACTION;
        }
        throw new IllegalArgumentException();
    }

    private static long parseTimecode(Matcher matcher, int i) {
        String strGroup = matcher.group(i + 1);
        long j = (strGroup != null ? Long.parseLong(strGroup) * 3600000 : 0L) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i + 2))) * 60000) + (Long.parseLong((String) Assertions.checkNotNull(matcher.group(i + 3))) * 1000);
        String strGroup2 = matcher.group(i + 4);
        if (strGroup2 != null) {
            j += Long.parseLong(strGroup2);
        }
        return j * 1000;
    }

    private String processLine(String str, ArrayList<String> arrayList) {
        String strTrim = str.trim();
        StringBuilder sb = new StringBuilder(strTrim);
        Matcher matcher = SUBRIP_TAG_PATTERN.matcher(strTrim);
        int i = 0;
        while (matcher.find()) {
            String strGroup = matcher.group();
            arrayList.add(strGroup);
            int iStart = matcher.start() - i;
            int length = strGroup.length();
            sb.replace(iStart, iStart + length, "");
            i += length;
        }
        return sb.toString();
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public int getCueReplacementBehavior() {
        return 1;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public void parse(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer<CuesWithTiming> consumer) throws NumberFormatException {
        long j;
        String line;
        String str;
        this.parsableByteArray.reset(bArr, i + i2);
        this.parsableByteArray.setPosition(i);
        Charset charsetDetectUtfCharset = detectUtfCharset(this.parsableByteArray);
        long j2 = -9223372036854775807L;
        ArrayList arrayList = (outputOptions.startTimeUs == -9223372036854775807L || !outputOptions.outputAllCues) ? null : new ArrayList();
        while (true) {
            String line2 = this.parsableByteArray.readLine(charsetDetectUtfCharset);
            if (line2 == null) {
                break;
            }
            if (!line2.isEmpty()) {
                try {
                    Integer.parseInt(line2);
                    line = this.parsableByteArray.readLine(charsetDetectUtfCharset);
                } catch (NumberFormatException unused) {
                    j = j2;
                    Log.w(TAG, "Skipping invalid index: " + line2);
                }
                if (line == null) {
                    Log.w(TAG, "Unexpected end");
                    break;
                }
                Matcher matcher = SUBRIP_TIMING_LINE.matcher(line);
                if (matcher.matches()) {
                    long timecode = parseTimecode(matcher, 1);
                    long timecode2 = parseTimecode(matcher, 6);
                    int i3 = 0;
                    this.textBuilder.setLength(0);
                    this.tags.clear();
                    String line3 = this.parsableByteArray.readLine(charsetDetectUtfCharset);
                    while (!TextUtils.isEmpty(line3)) {
                        if (this.textBuilder.length() > 0) {
                            this.textBuilder.append("<br>");
                        }
                        this.textBuilder.append(processLine(line3, this.tags));
                        line3 = this.parsableByteArray.readLine(charsetDetectUtfCharset);
                    }
                    Spanned spannedFromHtml = Html.fromHtml(this.textBuilder.toString());
                    while (true) {
                        if (i3 >= this.tags.size()) {
                            str = null;
                            break;
                        }
                        str = this.tags.get(i3);
                        if (str.matches(SUBRIP_ALIGNMENT_TAG)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    j = j2;
                    long j3 = outputOptions.startTimeUs;
                    if (j3 == j || timecode2 >= j3) {
                        consumer.accept(new CuesWithTiming(Oo00oOo00o.m10883OOOoOOOo(buildCue(spannedFromHtml, str)), timecode, timecode2 - timecode));
                    } else if (arrayList != null) {
                        arrayList.add(new CuesWithTiming(Oo00oOo00o.m10883OOOoOOOo(buildCue(spannedFromHtml, str)), timecode, timecode2 - timecode));
                    }
                } else {
                    j = j2;
                    Log.w(TAG, "Skipping invalid timing: " + line);
                }
                j2 = j;
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                consumer.accept((CuesWithTiming) it.next());
            }
        }
    }
}
