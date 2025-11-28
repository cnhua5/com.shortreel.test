package com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn;

import android.text.TextUtils;
import androidx.camera.video.AudioStats;
import com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb;
import com.bytedance.sdk.openadsdk.core.mvp.gff.fxn;
import com.bytedance.sdk.openadsdk.core.mvp.kg.gff;
import com.thinkup.expressad.om.o.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
public class gff {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:85:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void fxn(org.xmlpull.v1.XmlPullParser r8, com.bytedance.sdk.openadsdk.core.mvp.fxn r9, int r10, double r11) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            r0 = 0
            r1 = r0
        L2:
            int r2 = r8.next()
            r3 = 3
            if (r2 != r3) goto L17
            java.lang.String r2 = r8.getName()
            java.lang.String r4 = "Linear"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L16
            goto L17
        L16:
            return
        L17:
            int r2 = r8.getEventType()
            r4 = 2
            if (r2 != r4) goto L2
            if (r1 == 0) goto L2d
            java.lang.String r2 = r9.sg()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto L2d
            com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb.fxn(r8)
        L2d:
            java.lang.String r2 = r8.getName()
            r2.getClass()
            int r5 = r2.hashCode()
            r6 = 1
            r7 = -1
            switch(r5) {
                case -2049897434: goto L69;
                case -1927368268: goto L5e;
                case -385055469: goto L53;
                case 70476538: goto L4a;
                case 611554000: goto L3f;
                default: goto L3d;
            }
        L3d:
            r3 = r7
            goto L73
        L3f:
            java.lang.String r3 = "TrackingEvents"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L48
            goto L3d
        L48:
            r3 = 4
            goto L73
        L4a:
            java.lang.String r4 = "Icons"
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L73
            goto L3d
        L53:
            java.lang.String r3 = "MediaFiles"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L5c
            goto L3d
        L5c:
            r3 = r4
            goto L73
        L5e:
            java.lang.String r3 = "Duration"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L67
            goto L3d
        L67:
            r3 = r6
            goto L73
        L69:
            java.lang.String r3 = "VideoClicks"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L72
            goto L3d
        L72:
            r3 = r0
        L73:
            switch(r3) {
                case 0: goto La2;
                case 1: goto L99;
                case 2: goto L93;
                case 3: goto L82;
                case 4: goto L7a;
                default: goto L76;
            }
        L76:
            com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb.fxn(r8)
            goto L2
        L7a:
            com.bytedance.sdk.openadsdk.core.mvp.hm r2 = r9.fxn()
            fxn(r8, r2)
            goto L2
        L82:
            com.bytedance.sdk.openadsdk.core.mvp.kg r2 = fxn(r8)
            if (r2 == 0) goto L2
            com.bytedance.sdk.openadsdk.core.mvp.kg r3 = r9.kg()
            if (r3 != 0) goto L2
            r9.fxn(r2)
            goto L2
        L93:
            fxn(r8, r10, r11, r9)
            r1 = r6
            goto L2
        L99:
            double r2 = kg(r8)
            r9.fxn(r2)
            goto L2
        La2:
            fxn(r8, r9)
            goto L2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.gff.fxn(org.xmlpull.v1.XmlPullParser, com.bytedance.sdk.openadsdk.core.mvp.fxn, int, double):void");
    }

    private static List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> gff(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return fxn(xmlPullParser, false);
    }

    public static double kg(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (rb.kg(xmlPullParser, "Duration").split(":").length != 3) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        try {
            return (Integer.parseInt(r2[0].trim()) * m.mmm0) + (Integer.parseInt(r2[1].trim()) * 60) + Float.parseFloat(r2[2].trim());
        } catch (Exception unused) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
    }

    private static String fxn(XmlPullParser xmlPullParser, int i, double d, com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar) throws XmlPullParserException, IOException {
        double d2 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = rb.f20152sg;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int iKg = rb.kg(xmlPullParser.getAttributeValue(str2, "width"));
                int iKg2 = rb.kg(xmlPullParser.getAttributeValue(str2, "height"));
                int iKg3 = rb.kg(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String strKg = rb.kg(xmlPullParser, "MediaFile");
                if (iKg > 0 && iKg2 > 0 && com.bytedance.sdk.openadsdk.core.mvp.gff.hm.fxn.contains(attributeValue) && !TextUtils.isEmpty(strKg)) {
                    double dFxn = com.bytedance.sdk.openadsdk.core.mvp.gff.hm.fxn(i, d, iKg, iKg2, iKg3, attributeValue);
                    if (dFxn > d2) {
                        str = strKg;
                        d2 = dFxn;
                        i2 = iKg;
                        i3 = iKg2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            fxnVar.hm(str);
            fxnVar.fxn(i2);
            fxnVar.kg(i3);
        }
        return str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.bytedance.sdk.openadsdk.core.mvp.kg fxn(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        com.bytedance.sdk.openadsdk.core.mvp.kg kgVar;
        com.bytedance.sdk.openadsdk.core.mvp.kg kgVar2;
        int i;
        int i2;
        int i3;
        fxn.EnumC0197fxn enumC0197fxn;
        com.bytedance.sdk.openadsdk.core.mvp.kg kgVar3 = null;
        while (true) {
            int i4 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("Icons")) {
                return kgVar3;
            }
            xmlPullParser.next();
            int i5 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Icon")) {
                String str = rb.f20152sg;
                int iKg = rb.kg(xmlPullParser.getAttributeValue(str, "width"));
                int iKg2 = rb.kg(xmlPullParser.getAttributeValue(str, "height"));
                if (iKg > 0 && iKg <= 300 && iKg2 > 0 && iKg2 <= 300) {
                    int iFxn = com.bytedance.sdk.openadsdk.core.mvp.kg.fxn.fxn(xmlPullParser.getAttributeValue(str, "offset"));
                    int iFxn2 = com.bytedance.sdk.openadsdk.core.mvp.kg.fxn.fxn(xmlPullParser.getAttributeValue(str, "duration"));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    rb.fxn fxnVar = null;
                    String strKg = null;
                    while (true) {
                        if (xmlPullParser.next() == i4 && xmlPullParser.getName().equals("Icon")) {
                            if (fxnVar != null && (kgVar3 == null || TextUtils.isEmpty(kgVar3.bh()))) {
                                kgVar3 = new com.bytedance.sdk.openadsdk.core.mvp.kg(iKg, iKg2, iFxn, iFxn2, fxnVar.kg, fxnVar.gff, fxnVar.fxn, arrayList, arrayList2, strKg);
                                rb.fxn(xmlPullParser, "Icons", i4);
                            }
                        } else {
                            ArrayList arrayList3 = arrayList;
                            ArrayList arrayList4 = arrayList2;
                            if (xmlPullParser.getEventType() == i5) {
                                String name = xmlPullParser.getName();
                                name.getClass();
                                kgVar2 = kgVar3;
                                i = iFxn2;
                                switch (name) {
                                    case "IconViewTracking":
                                        i2 = 3;
                                        i3 = 2;
                                        arrayList4.add(new gff.fxn(rb.kg(xmlPullParser, "IconViewTracking")).fxn());
                                        break;
                                    case "IFrameResource":
                                        i2 = 3;
                                        i3 = 2;
                                        if (fxnVar == null) {
                                            fxnVar = new rb.fxn(rb.kg(xmlPullParser, "IFrameResource"), fxn.EnumC0197fxn.NONE, fxn.kg.IFRAME_RESOURCE);
                                            break;
                                        } else {
                                            rb.fxn(xmlPullParser);
                                            break;
                                        }
                                    case "StaticResource":
                                        i2 = 3;
                                        i3 = 2;
                                        fxn.EnumC0197fxn enumC0197fxn2 = fxn.EnumC0197fxn.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(rb.f20152sg, "creativeType").toLowerCase();
                                        Set<String> set = com.bytedance.sdk.openadsdk.core.mvp.gff.fxn.fxn;
                                        String strKg2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.mvp.gff.fxn.kg.contains(lowerCase)) ? rb.kg(xmlPullParser, "StaticResource") : null;
                                        if (set.contains(lowerCase)) {
                                            enumC0197fxn = fxn.EnumC0197fxn.IMAGE;
                                        } else {
                                            enumC0197fxn = fxn.EnumC0197fxn.JAVASCRIPT;
                                        }
                                        fxnVar = new rb.fxn(strKg2, enumC0197fxn, fxn.kg.STATIC_RESOURCE);
                                        break;
                                    case "IconClicks":
                                        while (true) {
                                            i2 = 3;
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("IconClicks")) {
                                                i3 = 2;
                                                break;
                                            } else if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                    strKg = rb.kg(xmlPullParser, "IconClickThrough");
                                                } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                    arrayList3.add(new gff.fxn(rb.kg(xmlPullParser, "IconClickTracking")).fxn());
                                                }
                                            }
                                        }
                                        break;
                                    case "HTMLResource":
                                        if (fxnVar == null || fxnVar.gff == fxn.kg.IFRAME_RESOURCE) {
                                            fxnVar = new rb.fxn(rb.kg(xmlPullParser, "HTMLResource"), fxn.EnumC0197fxn.NONE, fxn.kg.HTML_RESOURCE);
                                            kgVar3 = kgVar2;
                                            iFxn2 = i;
                                            i4 = 3;
                                            i5 = 2;
                                            break;
                                        }
                                        i2 = 3;
                                        i3 = 2;
                                        rb.fxn(xmlPullParser);
                                        break;
                                    default:
                                        i2 = 3;
                                        i3 = 2;
                                        rb.fxn(xmlPullParser);
                                        break;
                                }
                                arrayList = arrayList3;
                                arrayList2 = arrayList4;
                            } else {
                                kgVar2 = kgVar3;
                                i = iFxn2;
                                i2 = i4;
                                i3 = i5;
                            }
                            i4 = i2;
                            i5 = i3;
                            kgVar3 = kgVar2;
                            iFxn2 = i;
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                        }
                    }
                } else {
                    kgVar = kgVar3;
                    rb.fxn(xmlPullParser);
                    kgVar3 = kgVar;
                }
            } else {
                kgVar = kgVar3;
                kgVar3 = kgVar;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void fxn(org.xmlpull.v1.XmlPullParser r8, com.bytedance.sdk.openadsdk.core.mvp.hm r9) throws org.xmlpull.v1.XmlPullParserException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.gff.fxn(org.xmlpull.v1.XmlPullParser, com.bytedance.sdk.openadsdk.core.mvp.hm):void");
    }

    private static void fxn(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (name.equals("ClickThrough")) {
                    fxnVar.gff(rb.kg(xmlPullParser, "ClickThrough"));
                } else if (!name.equals("ClickTracking")) {
                    rb.fxn(xmlPullParser);
                } else {
                    fxnVar.fxn().sg(rb.fxn(xmlPullParser, "ClickTracking"));
                }
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> fxn(XmlPullParser xmlPullParser, boolean z) throws XmlPullParserException, IOException {
        return rb.fxn(xmlPullParser, "Tracking", z);
    }
}
