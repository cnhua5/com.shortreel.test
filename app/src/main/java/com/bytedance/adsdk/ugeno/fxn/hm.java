package com.bytedance.adsdk.ugeno.fxn;

import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.adjust.sdk.Constants;
import com.bytedance.adsdk.ugeno.fxn.gff;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class hm {
    public static int fxn(int i) {
        if (i < 0) {
            return -1;
        }
        if (i == 0) {
            return Integer.MIN_VALUE;
        }
        return i - 1;
    }

    public static float[] gff(String str) {
        float[] fArr = {0.0f, 0.0f};
        JSONArray jSONArrayFxn = com.bytedance.adsdk.ugeno.sg.kg.fxn(str, (JSONArray) null);
        if (jSONArrayFxn != null && jSONArrayFxn.length() == 2) {
            fArr[0] = (float) jSONArrayFxn.optDouble(0);
            fArr[1] = (float) jSONArrayFxn.optDouble(1);
        }
        return fArr;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static Interpolator kg(String str) {
        switch (str.hashCode()) {
            case -1965072618:
                if (str.equals("ease_in")) {
                    return new AccelerateInterpolator();
                }
                break;
            case -1102672091:
                str.equals("linear");
                break;
            case -787702915:
                if (str.equals("ease_out")) {
                    return new DecelerateInterpolator();
                }
                break;
            case 1065009829:
                if (str.equals("ease_in_out")) {
                    return new AccelerateDecelerateInterpolator();
                }
                break;
        }
        return new LinearInterpolator();
    }

    public static List<gff> fxn(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return null;
            }
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    arrayList.add(fxn(jSONObjectOptJSONObject, jSONObject));
                }
            }
            return arrayList;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static gff.fxn kg(String str, JSONObject jSONObject) {
        JSONArray jSONArrayFxn;
        if (TextUtils.isEmpty(str) || (jSONArrayFxn = com.bytedance.adsdk.ugeno.sg.kg.fxn(str, (JSONArray) null)) == null || jSONArrayFxn.length() != 2) {
            return null;
        }
        gff.fxn fxnVar = new gff.fxn();
        fxnVar.fxn = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONArrayFxn.optString(0), jSONObject);
        fxnVar.kg = com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONArrayFxn.optString(1), jSONObject);
        return fxnVar;
    }

    public static gff fxn(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        gff gffVar = new gff();
        gffVar.kg(com.bytedance.adsdk.ugeno.sg.gff.fxn(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("delay"), jSONObject2), 0L));
        gffVar.gff(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("name"), jSONObject2));
        gffVar.kg(com.bytedance.adsdk.ugeno.sg.gff.fxn(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("playState"), jSONObject2), 1));
        gffVar.fxn(Math.max(com.bytedance.adsdk.ugeno.sg.gff.fxn(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("duration"), jSONObject2), 0L), 0L));
        gffVar.fxn(com.bytedance.adsdk.ugeno.sg.gff.fxn(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("playCount"), jSONObject2), 1));
        gffVar.fxn(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("playDirection"), jSONObject2));
        gffVar.fxn(kg(jSONObject.optString("transformOrigin"), jSONObject2));
        gffVar.kg(com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObject.optString("timingFunction", "linear"), jSONObject2));
        gffVar.fxn(jSONObject.optJSONObject("effect"));
        gffVar.fxn(fxn(jSONObject.optJSONArray("keyframes"), jSONObject2));
        return gffVar;
    }

    public static Map<String, TreeMap<Float, String>> fxn(JSONArray jSONArray, JSONObject jSONObject) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("offset");
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    TreeMap treeMap = (TreeMap) map.get(next);
                    if (!TextUtils.equals(next, "offset")) {
                        if (map.containsKey(next) && treeMap != null) {
                            treeMap.put(Float.valueOf(fOptDouble), com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectOptJSONObject.optString(next), jSONObject));
                        } else {
                            TreeMap treeMap2 = new TreeMap();
                            treeMap2.put(Float.valueOf(fOptDouble), com.bytedance.adsdk.ugeno.gff.kg.fxn(jSONObjectOptJSONObject.optString(next), jSONObject));
                            map.put(next, treeMap2);
                        }
                    }
                }
            }
        }
        return map;
    }

    public static int fxn(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1408024454) {
            return str.equals("alternate") ? 2 : 1;
        }
        if (iHashCode != -1039745817) {
            return 1;
        }
        str.equals(Constants.NORMAL);
        return 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int fxn(String str, int i) {
        int i2 = i / 2;
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str) {
                case "bottom":
                case "right":
                    return i;
                case "center":
                    break;
                case "top":
                case "left":
                    return 0;
                default:
                    if (str.endsWith("%")) {
                        try {
                            return (int) ((i * Float.parseFloat(str.substring(0, str.length() - 1))) / 100.0f);
                        } catch (NumberFormatException unused) {
                            break;
                        }
                    } else {
                        try {
                            return Integer.parseInt(str);
                        } catch (NumberFormatException unused2) {
                            return i2;
                        }
                    }
            }
        }
        return i2;
    }
}
