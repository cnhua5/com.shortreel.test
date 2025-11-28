package com.bytedance.sdk.openadsdk.core.mvp.fxn.fxn;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.mvp.hie;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes4.dex */
public class hm {
    public static Set<hie> fxn(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        hie hieVarFxn;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(rb.f20152sg, "vendor");
                    String strKg = null;
                    String strKg2 = null;
                    String strKg3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() != 3 || !"Verification".equals(xmlPullParser.getName())) {
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.getClass();
                                switch (name) {
                                    case "Tracking":
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(rb.f20152sg, "event"))) {
                                            break;
                                        } else {
                                            strKg3 = rb.kg(xmlPullParser, "Tracking");
                                            break;
                                        }
                                    case "JavaScriptResource":
                                        if (!"omid".equals(xmlPullParser.getAttributeValue(rb.f20152sg, "apiFramework"))) {
                                            break;
                                        } else {
                                            strKg = rb.kg(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                    case "VerificationParameters":
                                        strKg2 = rb.kg(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        } else if (!TextUtils.isEmpty(strKg) && (hieVarFxn = hie.fxn(strKg, attributeValue, strKg2, strKg3)) != null) {
                            hashSet.add(hieVarFxn);
                        }
                    }
                } else {
                    rb.fxn(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
