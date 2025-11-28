package com.thinkup.core.common.no.m;

import j$.time.Instant;
import j$.util.DateRetargetClass;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes7.dex */
public final class ooo {
    private final String[] o;

    public ooo(o oVar) {
        List<String> list = oVar.o;
        this.o = (String[]) list.toArray(new String[list.size()]);
    }

    private Set<String> n() {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        int length = this.o.length / 2;
        for (int i = 0; i < length; i++) {
            treeSet.add(o(i));
        }
        return Collections.unmodifiableSet(treeSet);
    }

    private Date o0(String str) {
        String strO = o(str);
        if (strO != null) {
            return com.thinkup.core.common.no.m.o.n.o0.o(strO);
        }
        return null;
    }

    private Map<String, List<String>> oo() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int length = this.o.length / 2;
        for (int i = 0; i < length; i++) {
            String lowerCase = o(i).toLowerCase(Locale.US);
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(m(i));
        }
        return treeMap;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ooo) && Arrays.equals(((ooo) obj).o, this.o);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.o);
    }

    public final String m(int i) {
        return this.o[(i * 2) + 1];
    }

    public final String o(String str) {
        String[] strArr = this.o;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.o.length / 2;
        for (int i = 0; i < length; i++) {
            sb.append(o(i));
            sb.append(": ");
            sb.append(m(i));
            sb.append("\n");
        }
        return sb.toString();
    }

    public static final class o {
        final List<String> o = new ArrayList(20);

        private o o0(String str) {
            int iIndexOf = str.indexOf(":");
            if (iIndexOf != -1) {
                return o(str.substring(0, iIndexOf).trim(), str.substring(iIndexOf + 1));
            }
            throw new IllegalArgumentException("Unexpected header: ".concat(str));
        }

        public final o m(String str, String str2) {
            ooo.n(str);
            return n(str, str2);
        }

        public final o n(String str, String str2) {
            this.o.add(str);
            this.o.add(str2.trim());
            return this;
        }

        public final o o(String str) {
            int iIndexOf = str.indexOf(":", 1);
            return iIndexOf != -1 ? n(str.substring(0, iIndexOf), str.substring(iIndexOf + 1)) : str.startsWith(":") ? n("", str.substring(1)) : n("", str);
        }

        private o m(String str, Date date) {
            o0(str, com.thinkup.core.common.no.m.o.n.o0.o(date));
            return this;
        }

        public final String n(String str) {
            for (int size = this.o.size() - 2; size >= 0; size -= 2) {
                if (str.equalsIgnoreCase(this.o.get(size))) {
                    return this.o.get(size + 1);
                }
            }
            return null;
        }

        private o m(String str, Instant instant) {
            if (instant != null) {
                o0(str, com.thinkup.core.common.no.m.o.n.o0.o(new Date(instant.toEpochMilli())));
                return this;
            }
            throw new NullPointerException("value for name " + str + " == null");
        }

        public final o o0(String str, String str2) {
            ooo.n(str);
            ooo.o(str2, str);
            m(str);
            n(str, str2);
            return this;
        }

        public final o o(String str, String str2) {
            ooo.n(str);
            ooo.o(str2, str);
            return n(str, str2);
        }

        public final o m(String str) {
            int i = 0;
            while (i < this.o.size()) {
                if (str.equalsIgnoreCase(this.o.get(i))) {
                    this.o.remove(i);
                    this.o.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        private o o(ooo oooVar) {
            int iO = oooVar.o();
            for (int i = 0; i < iO; i++) {
                n(oooVar.o(i), oooVar.m(i));
            }
            return this;
        }

        private o o(String str, Date date) {
            o(str, com.thinkup.core.common.no.m.o.n.o0.o(date));
            return this;
        }

        private o o(String str, Instant instant) {
            if (instant != null) {
                return o(str, new Date(instant.toEpochMilli()));
            }
            throw new NullPointerException("value for name " + str + " == null");
        }

        public final ooo o() {
            return new ooo(this);
        }
    }

    public final o m() {
        o oVar = new o();
        Collections.addAll(oVar.o, this.o);
        return oVar;
    }

    private ooo(String[] strArr) {
        this.o = strArr;
    }

    private long o0() {
        String[] strArr = this.o;
        long length = strArr.length * 2;
        for (int i = 0; i < strArr.length; i++) {
            length += this.o[i].length();
        }
        return length;
    }

    public final List<String> m(String str) {
        int length = this.o.length / 2;
        ArrayList arrayList = null;
        for (int i = 0; i < length; i++) {
            if (str.equalsIgnoreCase(o(i))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m(i));
            }
        }
        if (arrayList != null) {
            return Collections.unmodifiableList(arrayList);
        }
        return Collections.EMPTY_LIST;
    }

    public static void n(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt <= ' ' || cCharAt >= 127) {
                        throw new IllegalArgumentException(com.thinkup.core.common.no.m.o.n.o("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty");
        }
        throw new NullPointerException("name == null");
    }

    public final int o() {
        return this.o.length / 2;
    }

    public final String o(int i) {
        return this.o[i * 2];
    }

    private static String o(String[] strArr, String str) {
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    private Instant oo(String str) {
        String strO = o(str);
        Date dateO = strO != null ? com.thinkup.core.common.no.m.o.n.o0.o(strO) : null;
        if (dateO != null) {
            return DateRetargetClass.toInstant(dateO);
        }
        return null;
    }

    public static ooo o(String... strArr) {
        String[] strArr2 = (String[]) strArr.clone();
        for (int i = 0; i < strArr2.length; i++) {
            String str = strArr2[i];
            if (str != null) {
                strArr2[i] = str.trim();
            } else {
                throw new IllegalArgumentException("Headers cannot be null");
            }
        }
        for (int i2 = 0; i2 < strArr2.length; i2 += 2) {
            String str2 = strArr2[i2];
            String str3 = strArr2[i2 + 1];
            n(str2);
            o(str3, str2);
        }
        return new ooo(strArr2);
    }

    private static ooo o(Map<String, String> map) {
        if (map != null) {
            String[] strArr = new String[map.size() * 2];
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    String strTrim = entry.getKey().trim();
                    String strTrim2 = entry.getValue().trim();
                    n(strTrim);
                    o(strTrim2, strTrim);
                    strArr[i] = strTrim;
                    strArr[i + 1] = strTrim2;
                    i += 2;
                } else {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
            }
            return new ooo(strArr);
        }
        throw new NullPointerException("headers == null");
    }

    public static void o(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                    throw new IllegalArgumentException(com.thinkup.core.common.no.m.o.n.o("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str));
                }
            }
            return;
        }
        throw new NullPointerException("value for name " + str2 + " == null");
    }
}
