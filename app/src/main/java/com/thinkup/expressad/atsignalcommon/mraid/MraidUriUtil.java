package com.thinkup.expressad.atsignalcommon.mraid;

import android.net.Uri;
import android.text.TextUtils;
import com.thinkup.core.express.o.o;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class MraidUriUtil {
    private static volatile ConcurrentHashMap<String, String> o = new ConcurrentHashMap<>();
    private static ArrayList<String> m = new ArrayList<>();

    public static void clearUnSupportMraidMethodMap() {
        if (o.size() > 0) {
            o.clear();
        }
    }

    public static m getMraidMethodContext(WindVaneWebView windVaneWebView, String str) throws JSONException, SecurityException {
        Set<String> setUnmodifiableSet;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme) || !scheme.contains("mraid")) {
            return null;
        }
        m mVar = new m();
        mVar.o0 = o.m("n+ztLkxpVTzBLkxgHN==");
        mVar.oo = uri.getHost();
        int i = 0;
        if (m.size() == 0) {
            for (Method method : IMraidSignalCommunication.class.getDeclaredMethods()) {
                m.add(method.getName());
            }
        }
        if (!m.contains(mVar.oo) && windVaneWebView != null) {
            String campaignId = windVaneWebView.getCampaignId();
            String str2 = mVar.oo;
            if (!TextUtils.isEmpty(campaignId)) {
                if (o.containsKey(campaignId)) {
                    String strConcat = o.get(campaignId);
                    if (!TextUtils.isEmpty(str2) && !strConcat.contains(str2)) {
                        if (strConcat.length() > 0) {
                            strConcat = strConcat.concat(",");
                        }
                        o.put(campaignId, strConcat.concat(str2));
                    }
                } else {
                    o.put(campaignId, str2);
                }
            }
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(windVaneWebView, mVar.oo);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(windVaneWebView, mVar.oo, "Specified command is not implemented");
            return null;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            setUnmodifiableSet = Collections.EMPTY_SET;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            do {
                int iIndexOf = encodedQuery.indexOf(38, i);
                if (iIndexOf == -1) {
                    iIndexOf = encodedQuery.length();
                }
                int iIndexOf2 = encodedQuery.indexOf(61, i);
                if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                    iIndexOf2 = iIndexOf;
                }
                linkedHashSet.add(Uri.decode(encodedQuery.substring(i, iIndexOf2)));
                i = iIndexOf + 1;
            } while (i < encodedQuery.length());
            setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str3 : setUnmodifiableSet) {
                jSONObject.put(str3, uri.getQueryParameter(str3));
            }
            mVar.om = jSONObject.toString();
            return mVar;
        } catch (Exception e) {
            e.printStackTrace();
            return mVar;
        }
    }

    public static String getUnSupportMraidMethodString(String str) {
        if (o.containsKey(str)) {
            return o.get(str);
        }
        return null;
    }

    private static Set<String> o(Uri uri) {
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        do {
            int iIndexOf = encodedQuery.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = encodedQuery.length();
            }
            int iIndexOf2 = encodedQuery.indexOf(61, i);
            if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                iIndexOf2 = iIndexOf;
            }
            linkedHashSet.add(Uri.decode(encodedQuery.substring(i, iIndexOf2)));
            i = iIndexOf + 1;
        } while (i < encodedQuery.length());
        return Collections.unmodifiableSet(linkedHashSet);
    }

    public static void clearUnSupportMraidMethodMap(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        o.remove(str);
    }

    private static void o() throws SecurityException {
        for (Method method : IMraidSignalCommunication.class.getDeclaredMethods()) {
            m.add(method.getName());
        }
    }

    private static void o(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (o.containsKey(str)) {
            String strConcat = o.get(str);
            if (TextUtils.isEmpty(str2) || strConcat.contains(str2)) {
                return;
            }
            if (strConcat.length() > 0) {
                strConcat = strConcat.concat(",");
            }
            o.put(str, strConcat.concat(str2));
            return;
        }
        o.put(str, str2);
    }
}
