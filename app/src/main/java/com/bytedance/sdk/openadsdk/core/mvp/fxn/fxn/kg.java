package com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
public class kg {
    public static com.bytedance.sdk.openadsdk.core.mvp.fxn fxn(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.mvp.kg.gff> list, int i, double d) throws XmlPullParserException, IOException {
        String name;
        xmlPullParser.require(2, rb.f20152sg, "InLine");
        com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar = new com.bytedance.sdk.openadsdk.core.mvp.fxn();
        while (true) {
            if (xmlPullParser.next() == 3 && "InLine".equals(xmlPullParser.getName())) {
                fxnVar.fxn().hie(list);
                return fxnVar;
            }
            if (xmlPullParser.getEventType() == 2) {
                name = xmlPullParser.getName();
                name.getClass();
                switch (name) {
                    case "AdVerifications":
                        fxnVar.fxn(hm.fxn(xmlPullParser));
                        context = context;
                        break;
                    case "Creatives":
                        if (TextUtils.isEmpty(fxnVar.sg()) || fxnVar.gff() == null) {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if ("Creative".equals(xmlPullParser.getName())) {
                                        fxn(context, xmlPullParser, fxnVar, i, d);
                                    } else {
                                        rb.fxn(xmlPullParser);
                                    }
                                }
                            }
                        } else {
                            rb.fxn(xmlPullParser);
                        }
                        context = context;
                        xmlPullParser = xmlPullParser;
                        i = i;
                        d = d;
                        break;
                    case "Description":
                        fxnVar.kg(rb.kg(xmlPullParser, name));
                        break;
                    case "Error":
                        list.addAll(rb.fxn(xmlPullParser, name));
                        break;
                    case "Extensions":
                        while (true) {
                            if (xmlPullParser.getEventType() == 3 && "Extensions".equals(xmlPullParser.getName())) {
                                context = context;
                                xmlPullParser = xmlPullParser;
                                i = i;
                                d = d;
                                break;
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    fxnVar.fxn(hm.fxn(xmlPullParser));
                                }
                            }
                        }
                        break;
                    case "AdTitle":
                        fxnVar.fxn(rb.kg(xmlPullParser, name));
                        break;
                    case "Impression":
                        fxnVar.fxn().fxn(rb.fxn(xmlPullParser, name));
                        break;
                    default:
                        rb.fxn(xmlPullParser);
                        context = context;
                        xmlPullParser = xmlPullParser;
                        i = i;
                        d = d;
                        break;
                }
            }
        }
    }

    public static void fxn(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.mvp.fxn fxnVar, int i, double d) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(fxnVar.sg())) {
                    gff.fxn(xmlPullParser, fxnVar, i, d);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && fxnVar.gff() == null) {
                    fxnVar.fxn(fxn.fxn(context, xmlPullParser));
                } else {
                    rb.fxn(xmlPullParser);
                }
            }
        }
    }
}
