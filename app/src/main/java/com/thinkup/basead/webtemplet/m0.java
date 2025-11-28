package com.thinkup.basead.webtemplet;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class m0 {
    public static final String o = "atwt:";
    private static final String[] m = {o};
    private static final Pattern n = Pattern.compile("atwt://(.+?)#(.+?)/(.+?)(\\?(.*?))?");
    private static Map<String, String> o0 = new HashMap();

    static {
        for (com.thinkup.core.express.o0.n nVar : com.thinkup.core.express.o0.n.values()) {
            o0.put(nVar.o(), nVar.m());
        }
    }

    public static Pattern m(String str) {
        if (o.equals(str)) {
            return n;
        }
        return null;
    }

    private static String m0(String str) {
        String path;
        int iLastIndexOf;
        return (TextUtils.isEmpty(str) || (path = Uri.parse(str).getPath()) == null || (iLastIndexOf = path.lastIndexOf(com.thinkup.core.common.n.mo.on0)) == -1) ? "" : path.substring(iLastIndexOf + 1);
    }

    public static boolean n(String str) {
        return o0(str).startsWith("image");
    }

    public static boolean o(String str) {
        for (String str2 : m) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static String o0(String str) {
        String str2 = o0.get(m0(str));
        return str2 == null ? "" : str2;
    }

    public static String om(String str) {
        return TextUtils.isEmpty(str) ? str : com.thinkup.core.common.ooo.mn.m(str);
    }

    private static String on(String str) {
        char[] cArr = {'\'', AbstractJsonLexerKt.STRING_ESC};
        StringBuffer stringBuffer = new StringBuffer(1000);
        stringBuffer.setLength(0);
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 255) {
                int i2 = 0;
                while (true) {
                    if (i2 >= 2) {
                        stringBuffer.append(cCharAt);
                        break;
                    }
                    if (cArr[i2] == cCharAt) {
                        stringBuffer.append("\\".concat(String.valueOf(cCharAt)));
                        break;
                    }
                    i2++;
                }
            } else {
                stringBuffer.append("\\u");
                String upperCase = Integer.toHexString(cCharAt >>> '\b').toUpperCase();
                if (upperCase.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase);
                String upperCase2 = Integer.toHexString(cCharAt & 255).toUpperCase();
                if (upperCase2.length() == 1) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(upperCase2);
            }
        }
        return new String(stringBuffer);
    }

    public static String oo(String str) {
        return TextUtils.isEmpty(str) ? str : com.thinkup.core.common.ooo.mn.o(str);
    }
}
