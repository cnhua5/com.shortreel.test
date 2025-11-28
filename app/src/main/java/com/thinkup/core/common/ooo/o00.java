package com.thinkup.core.common.ooo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.camera.video.AudioStats;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.core.api.TUCustomRuleKeys;
import com.thinkup.core.api.TUShowConfig;
import com.thinkup.core.common.n.mo;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.o00o;
import com.thinkup.core.common.on.o0mm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o00 {
    private static final String m = "CommonSDKUtil";
    static Random o = new Random();

    public static class o {
        public static final String o = "com.android.vending";
    }

    public static boolean m(int i) {
        return i == 2 || i == 7 || i == 9 || i == 12;
    }

    public static boolean n(int i) {
        return i == 3 || i == 4 || i == 5 || i == 8 || i == 11 || i == 13;
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(com.thinkup.core.common.n.mo.o0n, "Channel Error: The channel cannot be null or empty.");
        }
        return !TextUtils.isEmpty(str);
    }

    public static boolean o0(int i) {
        return i == 1 || i == 6 || i == 10;
    }

    public static String om(String str) {
        str.getClass();
        switch (str) {
            case "0":
                return mo.nm.o;
            case "1":
                return mo.nm.m;
            case "2":
                return mo.nm.n;
            case "3":
                return "Interstitial";
            case "4":
                return mo.nm.oo;
            default:
                return "";
        }
    }

    public static TUShowConfig oo(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return new TUShowConfig.Builder().scenarioId(str).build();
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.e(com.thinkup.core.common.n.mo.o0n, "SubChannel Error: The subChannel cannot be null or empty.");
        }
        return !TextUtils.isEmpty(str);
    }

    public static boolean n(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.length() > 50) {
            Log.e(com.thinkup.core.common.n.mo.o0n, "Invalid ScenarioId(" + str + "):The length of ScenarioId must be between 1-50.");
            return false;
        }
        if (!Pattern.matches(".*[\\u4E00-\\u9FFF\\s]+.*", str)) {
            return true;
        }
        Log.e(com.thinkup.core.common.n.mo.o0n, "Invalid ScenarioId(" + str + "):ScenarioId cannot contain spaces or chinese characters.");
        return false;
    }

    public static String o0(String str) {
        return (!TextUtils.isEmpty(str) && n(str)) ? str : "";
    }

    public static int oo(int i) {
        if (n(i)) {
            return 1;
        }
        return m(i) ? 2 : 0;
    }

    public static String o(String str, String str2, long j) {
        return str + "_" + str2 + "_" + j;
    }

    private static String o0(Context context) {
        String strOn0 = com.thinkup.core.common.n.o0n.m().on0();
        if (TextUtils.isEmpty(strOn0)) {
            strOn0 = no.o0(context) + no.om();
        }
        return nn.o(strOn0 + UUID.randomUUID().toString());
    }

    public static String m(String str, String str2, long j) {
        return o(str, str2, j) + "_refresh";
    }

    public static JSONObject o(Context context, String str, String str2, int i, int i2) throws JSONException {
        int[] iArrO = com.thinkup.core.o.o.o(context).o(i);
        int i3 = iArrO[0];
        int i4 = iArrO[1];
        o00o o00oVarO = com.thinkup.core.o.o.o(context).o(str2, i);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(IVideoEventLogger.FEATURE_KEY_SR, "tp");
            jSONObject.put("rid", str);
            jSONObject.put("ads", i3);
            jSONObject.put("ahs", i4);
            jSONObject.put("pds", o00oVarO != null ? o00oVarO.n : 0);
            jSONObject.put("phs", o00oVarO != null ? o00oVarO.o0 : 0);
            jSONObject.put("ap", i2);
            jSONObject.put("tpl", str2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static double m(o0mm o0mmVar) {
        return o0mmVar != null ? o0mmVar.m0() : AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    public static String m(com.thinkup.core.common.on.ooo oooVar) {
        if (oooVar instanceof nn0) {
            return ((nn0) oooVar).oo0m();
        }
        return "";
    }

    public static double n(o0mm o0mmVar) {
        if (o0mmVar == null) {
            return AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        double dO0no = o0mmVar.o0no();
        if (dO0no <= AudioStats.AUDIO_AMPLITUDE_NONE) {
            return dO0no;
        }
        try {
            if (!o0mmVar.oo0()) {
                return dO0no;
            }
            double dOnno = o0mmVar.onno();
            return dOnno > AudioStats.AUDIO_AMPLITUDE_NONE ? dO0no * dOnno : dO0no;
        } catch (Throwable unused) {
            return dO0no;
        }
    }

    private static double o0(o0mm o0mmVar) {
        return o0mmVar != null ? o0mmVar.onno() : AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    public static boolean m() {
        try {
            Map<String, Object> mapNo = com.thinkup.core.common.n.o0n.m().no();
            if (mapNo == null || !mapNo.containsKey(TUCustomRuleKeys.AGE)) {
                return false;
            }
            return Integer.parseInt(mapNo.get(TUCustomRuleKeys.AGE).toString()) <= 13;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean n(Context context) {
        return m0o.o().m(context);
    }

    public static boolean n() {
        return m0o.o().m();
    }

    public static boolean m(Context context) {
        return m0o.o().o(context);
    }

    public static boolean m(List<String> list, String str) {
        return list != null && list.size() > 0 && list.contains(str);
    }

    public static String o(Context context) {
        String strOn0 = com.thinkup.core.common.n.o0n.m().on0();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(no.o0(context));
        stringBuffer.append("&");
        stringBuffer.append(no.om());
        stringBuffer.append("&");
        stringBuffer.append(strOn0);
        stringBuffer.append("&");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("&");
        stringBuffer.append(new Random().nextInt(10000));
        return nn.o(stringBuffer.toString());
    }

    public static void o(List<o0mm> list, o0mm o0mmVar) {
        if (list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(o0mmVar);
            return;
        }
        int i = size - 1;
        for (int i2 = 0; i2 < size; i2++) {
            if (n0.o(o0mmVar, list.get(i2)) <= 0) {
                list.add(i2, o0mmVar);
                return;
            } else {
                if (i2 == i) {
                    list.add(o0mmVar);
                    return;
                }
            }
        }
    }

    private static boolean o(List<o0mm> list, o0mm o0mmVar, o0mm o0mmVar2, int i, int i2, boolean z) {
        if (z && o0mmVar.mm() == -1) {
            list.add(i, o0mmVar2);
            return true;
        }
        if (n0.o(o0mmVar2, o0mmVar) <= 0) {
            list.add(i, o0mmVar2);
            return true;
        }
        if (i != i2) {
            return false;
        }
        list.add(o0mmVar2);
        return true;
    }

    public static void o(WebView webView) {
        if (webView == null) {
            return;
        }
        webView.removeJavascriptInterface("searchBoxjavaBridge_");
        webView.removeJavascriptInterface("accessibility");
        webView.removeJavascriptInterface("accessibilityTraversal");
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowFileAccessFromFileURLs(false);
        webView.getSettings().setAllowUniversalAccessFromFileURLs(false);
        webView.getSettings().setSavePassword(false);
    }

    public static double o(o0mm o0mmVar) {
        return o0mmVar != null ? o0mmVar.o0no() : AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    private static void o(String str, List<o0mm> list) {
        if (list != null) {
            try {
                StringBuilder sb = new StringBuilder();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    o0mm o0mmVar = list.get(i);
                    sb.append("\n");
                    sb.append(i);
                    sb.append(" --> adSourceId: ");
                    sb.append(o0mmVar.onn());
                    sb.append(", ");
                    sb.append(o0mmVar.no());
                    sb.append(", real: ");
                    sb.append(o0mmVar.m0n());
                    sb.append(", sort: ");
                    sb.append(o(o0mmVar));
                    String strMoo = o0mmVar.moo();
                    if (!TextUtils.isEmpty(strMoo)) {
                        sb.append(", errorMsg: ");
                        sb.append(strMoo);
                    }
                }
                Log.e(str, sb.toString());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static String o() {
        if (!TextUtils.isEmpty(com.thinkup.core.common.n.mo.m)) {
            return com.thinkup.core.common.n.mo.m;
        }
        return "UA_0.0.0";
    }

    public static String o(com.thinkup.core.common.on.ooo oooVar) {
        String packageName;
        com.thinkup.core.common.on.oon oonVarO0m;
        String str = oooVar.m0n() + oooVar.oom();
        if ((oooVar instanceof nn0) && (oonVarO0m = oooVar.o0m()) != null) {
            if (oonVarO0m.o0mn() != 2) {
                str = m(oooVar) + oooVar.m0n() + oooVar.oom();
            } else {
                str = m(oooVar) + oooVar.m0n();
            }
        }
        if (com.thinkup.core.common.n.o0n.m().on() != null) {
            packageName = com.thinkup.core.common.n.o0n.m().on().getPackageName();
        } else {
            packageName = "";
        }
        return nn.o(str + packageName);
    }

    public static void o(Map<String, Object> map, com.thinkup.core.common.on.n0 n0Var) {
        if (n0Var == null || n0Var.n0n() >= 100000) {
            return;
        }
        map.put(mo.oon.mo, n0Var);
        map.put(mo.oon.mm, n0Var.oomm());
    }

    private static int o(int i, int[] iArr, int i2) {
        if (iArr != null) {
            for (int i3 : iArr) {
                if (i == i3) {
                    return i;
                }
            }
        }
        return i2;
    }

    public static List<o0mm> o(List<o0mm> list, com.thinkup.core.common.mm.om omVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap(3);
        ArrayList arrayList = new ArrayList();
        for (o0mm o0mmVar : list) {
            double dO = o(o0mmVar);
            List arrayList2 = (List) linkedHashMap.get(String.valueOf(dO));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(String.valueOf(dO), arrayList2);
            }
            Integer num = (Integer) map.get(String.valueOf(dO));
            if (num == null) {
                num = 0;
            }
            map.put(String.valueOf(dO), Integer.valueOf(num.intValue() + o0mmVar.nmo()));
            arrayList2.add(o0mmVar);
        }
        int i = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            List list2 = (List) entry.getValue();
            int iIntValue = ((Integer) map.get(entry.getKey())).intValue();
            int i2 = -1;
            while (true) {
                if (list2.size() <= 0) {
                    break;
                }
                if (list2.size() == 1) {
                    o0mm o0mmVar2 = (o0mm) list2.get(0);
                    arrayList.add(o0mmVar2);
                    list2.remove(0);
                    if (omVar != null) {
                        omVar.o(o0mmVar2, i, i2);
                    }
                    i++;
                } else {
                    int iNextInt = o.nextInt(iIntValue) + 1;
                    Iterator it = list2.iterator();
                    int iNmo = 0;
                    while (true) {
                        if (it.hasNext()) {
                            o0mm o0mmVar3 = (o0mm) it.next();
                            if (o0mmVar3.nmo() + iNmo >= iNextInt) {
                                arrayList.add(o0mmVar3);
                                list2.remove(o0mmVar3);
                                iIntValue -= o0mmVar3.nmo();
                                if (i2 == -1) {
                                    i2 = 0;
                                }
                                if (omVar != null) {
                                    omVar.o(o0mmVar3, i, i2);
                                }
                                i2++;
                                i++;
                            } else {
                                iNmo += o0mmVar3.nmo();
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public static String o(int i) {
        switch (i) {
            case 2:
                return "c2s";
            case 3:
                return "s2s";
            case 4:
                return "adx";
            case 5:
                return "adx open";
            case 6:
            case 10:
            default:
                return "";
            case 7:
                return "fb in-house";
            case 8:
                return "directly";
            case 9:
                return "dynamic";
            case 11:
                return "custom in-house";
            case 12:
                return "dynamic c2s";
            case 13:
                return "dynamic s2s";
        }
    }

    public static JSONObject o(StackTraceElement[] stackTraceElementArr) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        if (stackTraceElementArr == null || stackTraceElementArr.length <= 0) {
            return null;
        }
        try {
            jSONObject = new JSONObject();
        } catch (Throwable unused) {
        }
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < stackTraceElementArr.length; i++) {
                String className = stackTraceElementArr[i].getClassName();
                if (!className.startsWith("com.thinkup")) {
                    jSONArray.put(stackTraceElementArr[i].toString());
                    try {
                        jSONArray2.put(Class.forName(className).getSuperclass().getName());
                    } catch (Throwable unused2) {
                        jSONArray2.put("fail");
                    }
                    if (jSONArray.length() >= 5) {
                        break;
                    }
                }
            }
            jSONObject.put("stacks", jSONArray);
            jSONObject.put("classes", jSONArray2);
            return jSONObject;
        } catch (Throwable unused3) {
            jSONObject2 = jSONObject;
            return jSONObject2;
        }
    }

    public static boolean o(List<String> list, String str) {
        return list == null || list.size() <= 0 || list.contains(str);
    }
}
