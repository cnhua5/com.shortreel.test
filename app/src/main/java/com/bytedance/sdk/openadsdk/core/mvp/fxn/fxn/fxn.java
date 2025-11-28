package com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn.rb;
import com.bytedance.sdk.openadsdk.core.mvp.gff.fxn;
import java.io.IOException;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
public class fxn {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.bytedance.sdk.openadsdk.core.mvp.gff fxn(Context context, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        float f;
        com.bytedance.sdk.openadsdk.core.mvp.gff gffVar;
        rb.fxn fxnVar;
        int i;
        char c;
        if (context == null) {
            rb.fxn(xmlPullParser);
            return null;
        }
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        float f2 = displayMetrics.density;
        int i4 = (int) (i2 / f2);
        int i5 = (int) (i3 / f2);
        float f3 = Float.MIN_VALUE;
        com.bytedance.sdk.openadsdk.core.mvp.gff gffVar2 = null;
        while (true) {
            int i6 = 3;
            if (xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals("CompanionAds")) {
                return gffVar2;
            }
            xmlPullParser.next();
            int i7 = 2;
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Companion")) {
                String str = rb.f20152sg;
                int iKg = rb.kg(xmlPullParser.getAttributeValue(str, "width"));
                int iKg2 = rb.kg(xmlPullParser.getAttributeValue(str, "height"));
                if (iKg < 300 || iKg2 < 250) {
                    f = f3;
                    gffVar = gffVar2;
                    rb.fxn(xmlPullParser);
                    f3 = f;
                    gffVar2 = gffVar;
                } else {
                    rb.fxn fxnVar2 = new rb.fxn();
                    while (true) {
                        if (xmlPullParser.getEventType() != i6 || !xmlPullParser.getName().equals("Companion")) {
                            int i8 = iKg2;
                            int i9 = iKg;
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == i7) {
                                String name = xmlPullParser.getName();
                                name.getClass();
                                float f4 = f3;
                                com.bytedance.sdk.openadsdk.core.mvp.gff gffVar3 = gffVar2;
                                char c2 = 65535;
                                switch (name.hashCode()) {
                                    case -375340334:
                                        if (name.equals("IFrameResource")) {
                                            c = 0;
                                            c2 = c;
                                            break;
                                        }
                                        break;
                                    case -348198615:
                                        if (name.equals("CompanionClickThrough")) {
                                            c = 1;
                                            c2 = c;
                                            break;
                                        }
                                        break;
                                    case 611554000:
                                        if (name.equals("TrackingEvents")) {
                                            c2 = 2;
                                            break;
                                        }
                                        break;
                                    case 676623548:
                                        if (name.equals("StaticResource")) {
                                            c2 = 3;
                                            break;
                                        }
                                        break;
                                    case 1877773523:
                                        if (name.equals("CompanionClickTracking")) {
                                            c = 4;
                                            c2 = c;
                                            break;
                                        }
                                        break;
                                    case 1928285401:
                                        if (name.equals("HTMLResource")) {
                                            c = 5;
                                            c2 = c;
                                            break;
                                        }
                                        break;
                                }
                                switch (c2) {
                                    case 0:
                                        rb.fxn fxnVar3 = fxnVar2;
                                        i = 2;
                                        Point pointFxn = com.bytedance.sdk.openadsdk.core.mvp.gff.fxn.fxn(context, i9, i8, fxn.kg.HTML_RESOURCE);
                                        int i10 = pointFxn.x;
                                        int i11 = pointFxn.y;
                                        fxn.kg kgVar = fxn.kg.IFRAME_RESOURCE;
                                        fxn.EnumC0197fxn enumC0197fxn = fxn.EnumC0197fxn.NONE;
                                        float fFxn = com.bytedance.sdk.openadsdk.core.mvp.gff.fxn(i4, i5, i10, i11, kgVar, enumC0197fxn);
                                        String strKg = rb.kg(xmlPullParser, "IFrameResource");
                                        if (!TextUtils.isEmpty(strKg) && fFxn > fxnVar3.f20153sg && fFxn > f4) {
                                            fxnVar3.f20153sg = fFxn;
                                            fxnVar3.fxn(strKg, enumC0197fxn, kgVar);
                                            fxnVar2 = fxnVar3;
                                            i7 = i;
                                            iKg = i9;
                                            iKg2 = i8;
                                            f3 = f4;
                                            gffVar2 = gffVar3;
                                            i6 = 3;
                                            break;
                                        } else {
                                            rb.fxn(xmlPullParser, "IFrameResource", 3);
                                            fxnVar2 = fxnVar3;
                                            i6 = 3;
                                            i7 = 2;
                                            iKg = i9;
                                            iKg2 = i8;
                                            f3 = f4;
                                            gffVar2 = gffVar3;
                                            break;
                                        }
                                    case 1:
                                        i = 2;
                                        fxnVar2.hm = rb.kg(xmlPullParser, "CompanionClickThrough");
                                        i7 = i;
                                        iKg = i9;
                                        iKg2 = i8;
                                        f3 = f4;
                                        gffVar2 = gffVar3;
                                        i6 = 3;
                                        break;
                                    case 2:
                                        fxnVar = fxnVar2;
                                        while (true) {
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                                                iKg = i9;
                                                fxnVar2 = fxnVar;
                                                iKg2 = i8;
                                                f3 = f4;
                                                gffVar2 = gffVar3;
                                                i6 = 3;
                                                i7 = 2;
                                                break;
                                            } else if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("Tracking")) {
                                                fxnVar.kg(rb.kg(xmlPullParser, "Tracking"));
                                            }
                                        }
                                        break;
                                    case 3:
                                        fxnVar = fxnVar2;
                                        fxn.EnumC0197fxn enumC0197fxn2 = fxn.EnumC0197fxn.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(rb.f20152sg, "creativeType").toLowerCase();
                                        Set<String> set = com.bytedance.sdk.openadsdk.core.mvp.gff.fxn.fxn;
                                        fxn.EnumC0197fxn enumC0197fxn3 = set.contains(lowerCase) ? fxn.EnumC0197fxn.IMAGE : fxn.EnumC0197fxn.JAVASCRIPT;
                                        fxn.kg kgVar2 = fxn.kg.STATIC_RESOURCE;
                                        Point pointFxn2 = com.bytedance.sdk.openadsdk.core.mvp.gff.fxn.fxn(context, i9, i8, kgVar2);
                                        float fFxn2 = com.bytedance.sdk.openadsdk.core.mvp.gff.fxn(i4, i5, pointFxn2.x, pointFxn2.y, kgVar2, enumC0197fxn3);
                                        String strKg2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.mvp.gff.fxn.kg.contains(lowerCase)) ? rb.kg(xmlPullParser, "StaticResource") : null;
                                        if (fFxn2 >= fxnVar.f20153sg && fFxn2 > f4 && !TextUtils.isEmpty(strKg2)) {
                                            fxnVar.f20153sg = fFxn2;
                                            fxnVar.fxn(strKg2, enumC0197fxn3, kgVar2);
                                            iKg = i9;
                                            fxnVar2 = fxnVar;
                                            iKg2 = i8;
                                            f3 = f4;
                                            gffVar2 = gffVar3;
                                            i6 = 3;
                                            i7 = 2;
                                            break;
                                        } else {
                                            rb.fxn(xmlPullParser, "StaticResource", 3);
                                            iKg = i9;
                                            fxnVar2 = fxnVar;
                                            iKg2 = i8;
                                            f3 = f4;
                                            i7 = 2;
                                            i6 = 3;
                                            gffVar2 = gffVar3;
                                            break;
                                        }
                                        break;
                                    case 4:
                                        fxnVar2.fxn(rb.kg(xmlPullParser, "CompanionClickTracking"));
                                        iKg = i9;
                                        iKg2 = i8;
                                        f3 = f4;
                                        gffVar2 = gffVar3;
                                        i6 = 3;
                                        i7 = 2;
                                        break;
                                    case 5:
                                        fxn.kg kgVar3 = fxn.kg.HTML_RESOURCE;
                                        Point pointFxn3 = com.bytedance.sdk.openadsdk.core.mvp.gff.fxn.fxn(context, i9, i8, kgVar3);
                                        int i12 = pointFxn3.x;
                                        int i13 = pointFxn3.y;
                                        fxn.EnumC0197fxn enumC0197fxn4 = fxn.EnumC0197fxn.NONE;
                                        fxnVar = fxnVar2;
                                        float fFxn3 = com.bytedance.sdk.openadsdk.core.mvp.gff.fxn(i4, i5, i12, i13, kgVar3, enumC0197fxn4);
                                        String strKg3 = rb.kg(xmlPullParser, "HTMLResource");
                                        if (!TextUtils.isEmpty(strKg3) && fFxn3 > fxnVar.f20153sg && fFxn3 > f4) {
                                            fxnVar.f20153sg = fFxn3;
                                            fxnVar.fxn(strKg3, enumC0197fxn4, kgVar3);
                                            iKg = i9;
                                            fxnVar2 = fxnVar;
                                            iKg2 = i8;
                                            f3 = f4;
                                            gffVar2 = gffVar3;
                                            i6 = 3;
                                            i7 = 2;
                                            break;
                                        } else {
                                            rb.fxn(xmlPullParser, "HTMLResource", 3);
                                            iKg = i9;
                                            fxnVar2 = fxnVar;
                                            iKg2 = i8;
                                            f3 = f4;
                                            gffVar2 = gffVar3;
                                            i7 = 2;
                                            i6 = 3;
                                            break;
                                        }
                                        break;
                                    default:
                                        rb.fxn(xmlPullParser);
                                        fxnVar = fxnVar2;
                                        iKg = i9;
                                        fxnVar2 = fxnVar;
                                        iKg2 = i8;
                                        f3 = f4;
                                        gffVar2 = gffVar3;
                                        i6 = 3;
                                        i7 = 2;
                                        break;
                                }
                            } else {
                                iKg = i9;
                                iKg2 = i8;
                            }
                        } else if (!TextUtils.isEmpty(fxnVar2.fxn) && fxnVar2.f20153sg >= f3) {
                            com.bytedance.sdk.openadsdk.core.mvp.gff gffVar4 = new com.bytedance.sdk.openadsdk.core.mvp.gff(iKg, iKg2, fxnVar2.kg, fxnVar2.gff, fxnVar2.fxn, fxnVar2.rb, fxnVar2.bh, fxnVar2.hm);
                            f3 = fxnVar2.f20153sg;
                            gffVar2 = gffVar4;
                        }
                    }
                }
            } else {
                f = f3;
                gffVar = gffVar2;
                f3 = f;
                gffVar2 = gffVar;
            }
        }
    }
}
