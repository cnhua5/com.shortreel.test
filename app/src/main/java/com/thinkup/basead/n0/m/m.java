package com.thinkup.basead.n0.m;

import android.text.TextUtils;
import android.util.Xml;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.thinkup.basead.n0.n.m0m;
import com.thinkup.basead.n0.n.m0n;
import com.thinkup.basead.n0.n.mn;
import com.thinkup.basead.n0.n.mnm;
import com.thinkup.basead.n0.n.moo;
import com.thinkup.basead.n0.n.n0;
import com.thinkup.basead.n0.n.n00;
import com.thinkup.basead.n0.n.o00;
import com.thinkup.basead.n0.n.om0;
import com.thinkup.basead.n0.om;
import com.thinkup.basead.n0.oo;
import com.vungle.ads.internal.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes7.dex */
public class m extends com.thinkup.basead.n0.m.o {
    public static final int m = 3;
    public static final int n = 2;
    public static final int o = 1;
    private static final String[] o0 = {"video/mp4", "video/3gpp", "video/webm", "video/mkv"};
    private static final String oo = m.class.getSimpleName();
    private n00 mn;
    private boolean om;
    private volatile m on;
    private ArrayList<mnm> m0 = new ArrayList<>();
    private ArrayList<m0m> mm = new ArrayList<>();
    private ArrayList<mn> mo = new ArrayList<>();

    public m(String str) throws com.thinkup.basead.n0.m {
        int iIndexOf;
        this.om = false;
        String strSubstring = null;
        if (str != null) {
            try {
                if (!str.isEmpty() && (iIndexOf = str.indexOf("<")) > 0) {
                    strSubstring = str.substring(iIndexOf);
                }
            } catch (Throwable th) {
                throw new com.thinkup.basead.n0.m("-3", th.getLocalizedMessage());
            }
        }
        str = strSubstring != null ? strSubstring : str;
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.nextTag();
        this.mn = new n00(xmlPullParserNewPullParser);
        this.om = true;
    }

    private List<String> m0() {
        ArrayList arrayList = new ArrayList();
        if (this.on != null) {
            this.on.m0();
            arrayList.addAll(this.on.m0());
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
    
        if (r1.on.mm() != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized boolean mm() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.om     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L17
            com.thinkup.basead.n0.m.m r0 = r1.on     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L14
            com.thinkup.basead.n0.m.m r0 = r1.on     // Catch: java.lang.Throwable -> L12
            boolean r0 = r0.mm()     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L17
            goto L14
        L12:
            r0 = move-exception
            goto L1a
        L14:
            monitor-exit(r1)
            r0 = 1
            return r0
        L17:
            monitor-exit(r1)
            r0 = 0
            return r0
        L1a:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L12
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.n0.m.m.mm():boolean");
    }

    private m mn() {
        return this.on;
    }

    private List<String> mo() {
        ArrayList arrayList = new ArrayList();
        if (this.on != null) {
            this.on.mo();
            arrayList.addAll(this.on.mo());
        }
        return arrayList;
    }

    private ArrayList<mnm> on() {
        return this.m0;
    }

    public static String oo(m mVar) {
        com.thinkup.basead.n0.n.o oVar = mVar.mn.o().get(0);
        if (oVar == null || oVar.o() == null || oVar.o().m() == null) {
            return null;
        }
        return oVar.o().m().o();
    }

    public final ArrayList<mn> m() {
        return this.mo;
    }

    public final n00 n() {
        return this.mn;
    }

    public final ArrayList<m0m> o() {
        return this.mm;
    }

    public final String o0() {
        if (this.mn.o() == null) {
            return null;
        }
        Iterator<com.thinkup.basead.n0.n.o> it = this.mn.o().iterator();
        while (it.hasNext()) {
            com.thinkup.basead.n0.n.o next = it.next();
            if (next.m() != null && next.m().o() != null) {
                return next.m().o().o();
            }
        }
        return null;
    }

    public final String om(m mVar) {
        m mVar2 = this;
        while (mVar2.on != null) {
            m mVar3 = mVar2.on;
            m mVar4 = mVar2.on;
            mVar2 = mVar3;
            mVar = mVar4;
        }
        com.thinkup.basead.n0.n.o oVar = mVar.mn.o().get(0);
        if (oVar.o().oo() == null) {
            return null;
        }
        Iterator<o00> it = oVar.o().oo().iterator();
        while (it.hasNext()) {
            o00 next = it.next();
            if (next.o() != null && next.o().oo() != null && next.o().oo().o() != null) {
                return next.o().oo().o().o();
            }
        }
        return null;
    }

    public static class o {
        public static final int m = 1;
        public static final int m0 = 7;
        public static final int mm = 9;
        public static final int mn = 10;
        public static final int mo = 8;
        public static final int n = 2;
        public static final int n0 = 11;
        public static final int nm = 13;
        public static final int nn = 14;
        public static final int no = 12;
        public static final int o = 0;
        public static final int o0 = 3;
        public static final int o00 = 15;
        public static final int o0m = 17;
        public static final int o0n = 18;
        public static final int o0o = 16;
        public static final int om = 5;
        public static final int on = 6;
        public static final int oo = 4;
        public static final int oo0 = 19;
        public static final int oom = 21;
        public static final String[] oon = {"creativeView", "start", "firstQuartile", "midpoint", "thirdQuartile", "complete", "mute", "unmute", "pause", "rewind", "resume", Constants.TEMPLATE_TYPE_FULLSCREEN, "exitFullscreen", "expand", "collapse", "acceptInvitation", "acceptInvitationLinear", "closeLinear", "close", "skip", "error", "impression", "click"};
        public static final int ooo = 20;
        private int om0;
        private String omo;

        private o(String str, String str2) {
            this.om0 = o(str);
            this.omo = str2;
        }

        private String m() {
            return this.omo;
        }

        private static int o(String str) {
            int i = 0;
            while (true) {
                String[] strArr = oon;
                if (i >= strArr.length) {
                    return -1;
                }
                if (strArr[i].equals(str)) {
                    return i;
                }
                i++;
            }
        }

        private int o() {
            return this.om0;
        }
    }

    private static String m(String str) {
        int iIndexOf;
        if (str == null || str.isEmpty() || (iIndexOf = str.indexOf("<")) <= 0) {
            return null;
        }
        return str.substring(iIndexOf);
    }

    @VisibleForTesting
    private static boolean n(String str) {
        if (!TextUtils.isEmpty(str)) {
            int i = 0;
            while (true) {
                String[] strArr = o0;
                if (i >= strArr.length) {
                    break;
                }
                if (str.equalsIgnoreCase(strArr[i])) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }

    public final String o(m mVar, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        if (this.on != null) {
            this.on.o(this.on, i, i2);
            return null;
        }
        Iterator<o00> it = mVar.mn.o().get(i).o().oo().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            o00 next = it.next();
            if (next.o() != null && next.o().n() != null) {
                Iterator<moo> it2 = next.o().n().iterator();
                while (it2.hasNext()) {
                    moo next2 = it2.next();
                    if (n(next2.m())) {
                        arrayList.add(next2);
                    }
                }
                if (arrayList.size() != 0) {
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        if (i3 >= arrayList.size()) {
                            i3 = i5;
                            break;
                        }
                        moo mooVar = (moo) arrayList.get(i3);
                        int i6 = oo.m((CharSequence) mooVar.n()) ? 0 : Integer.parseInt(mooVar.n());
                        if (i6 == i2) {
                            break;
                        }
                        int iAbs = Math.abs(i2 - i6);
                        if (i4 == 0 || iAbs < i4) {
                            i5 = i3;
                            i4 = iAbs;
                        }
                        i3++;
                    }
                    return ((moo) arrayList.get(i3)).o();
                }
            }
        }
        return null;
    }

    public final void on(m mVar) {
        this.on = mVar;
    }

    public final int oo() {
        try {
            return Integer.parseInt(this.mn.o().get(0).o().oo().get(0).o().n().get(0).n());
        } catch (Exception unused) {
            return 0;
        }
    }

    private static ArrayList<m0m> m(n00 n00Var, int i) {
        com.thinkup.basead.n0.n.o oVar = n00Var.o().get(i);
        if (oVar.o() != null) {
            return oVar.o().o0();
        }
        if (oVar.m() != null) {
            return oVar.m().m();
        }
        return null;
    }

    public static String n(m mVar) {
        com.thinkup.basead.n0.n.o oVar = mVar.mn.o().get(0);
        if (oVar == null || oVar.o() == null || oVar.o().n() == null) {
            return null;
        }
        return oVar.o().n().o();
    }

    private static com.thinkup.basead.n0.n.oo o0(m mVar, int i) {
        ArrayList<om0> arrayListO;
        com.thinkup.basead.n0.n.o oVar = mVar.mn.o().get(i);
        if (oVar != null && oVar.o() != null) {
            if (oVar.o().on() != null) {
                return oVar.o().on();
            }
            if (oVar.o().om() != null && (arrayListO = oVar.o().om().o()) != null) {
                Iterator<om0> it = arrayListO.iterator();
                while (it.hasNext()) {
                    om0 next = it.next();
                    if (next.o() != null) {
                        return next.o();
                    }
                }
            }
        }
        return null;
    }

    private static ArrayList<mn> n(n00 n00Var, int i) {
        com.thinkup.basead.n0.n.o oVar = n00Var.o().get(i);
        if (oVar.o() != null) {
            if (oVar.o().oo() == null) {
                return null;
            }
            Iterator<o00> it = oVar.o().oo().iterator();
            while (it.hasNext()) {
                o00 next = it.next();
                if (next.o() != null && next.o().oo() != null && next.o().oo().m() != null) {
                    return next.o().oo().m();
                }
            }
            return null;
        }
        if (oVar.m() == null || oVar.m().n() == null || oVar.m().n() == null) {
            return null;
        }
        Iterator<o00> it2 = oVar.m().n().iterator();
        while (it2.hasNext()) {
            o00 next2 = it2.next();
            if (next2.o() != null && next2.o().oo() != null && next2.o().oo().m() != null) {
                return next2.o().oo().m();
            }
        }
        return null;
    }

    public final int om() {
        try {
            return Integer.parseInt(this.mn.o().get(0).o().oo().get(0).o().n().get(0).o0());
        } catch (Exception unused) {
            return 0;
        }
    }

    public final ArrayList<mnm> m(m mVar, int i) {
        if (o(mVar.mn, i) != null) {
            this.m0.addAll(o(mVar.mn, i));
        }
        if (mVar.on != null) {
            m(mVar.on, i);
        }
        return this.m0;
    }

    public static String o0(m mVar) {
        com.thinkup.basead.n0.n.o oVar = mVar.mn.o().get(0);
        if (oVar == null || oVar.o() == null || oVar.o().o() == null) {
            return null;
        }
        return oVar.o().o().o();
    }

    public final String m(m mVar) {
        for (m mVar2 = this; mVar2.on != null; mVar2 = mVar2.on) {
        }
        com.thinkup.basead.n0.n.o oVar = mVar.mn.o().get(0);
        if (oVar == null || oVar.o() == null || oVar.o().oo() == null) {
            return null;
        }
        Iterator<o00> it = oVar.o().oo().iterator();
        while (it.hasNext()) {
            o00 next = it.next();
            if (next.o() != null) {
                return next.o().m().o();
            }
        }
        return null;
    }

    public final ArrayList<m0m> o(m mVar, int i) {
        if (m(mVar.mn, i) != null) {
            this.mm.addAll(m(mVar.mn, i));
        }
        if (mVar.on != null) {
            o(mVar.on, i);
        }
        return this.mm;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList<com.thinkup.basead.n0.n.mn> n(com.thinkup.basead.n0.m.m r4, int r5) {
        /*
            r3 = this;
            com.thinkup.basead.n0.n.n00 r0 = r4.mn
            java.util.ArrayList r0 = r0.o()
            java.lang.Object r0 = r0.get(r5)
            com.thinkup.basead.n0.n.o r0 = (com.thinkup.basead.n0.n.o) r0
            com.thinkup.basead.n0.n.m0n r1 = r0.o()
            if (r1 == 0) goto L5f
            com.thinkup.basead.n0.n.m0n r1 = r0.o()
            java.util.ArrayList r1 = r1.oo()
            if (r1 == 0) goto Lbc
            com.thinkup.basead.n0.n.m0n r0 = r0.o()
            java.util.ArrayList r0 = r0.oo()
            java.util.Iterator r0 = r0.iterator()
        L28:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lbc
            java.lang.Object r1 = r0.next()
            com.thinkup.basead.n0.n.o00 r1 = (com.thinkup.basead.n0.n.o00) r1
            com.thinkup.basead.n0.n.mo0 r2 = r1.o()
            if (r2 == 0) goto L28
            com.thinkup.basead.n0.n.mo0 r2 = r1.o()
            com.thinkup.basead.n0.n.nom r2 = r2.oo()
            if (r2 == 0) goto L28
            com.thinkup.basead.n0.n.mo0 r2 = r1.o()
            com.thinkup.basead.n0.n.nom r2 = r2.oo()
            java.util.ArrayList r2 = r2.m()
            if (r2 == 0) goto L28
            com.thinkup.basead.n0.n.mo0 r0 = r1.o()
            com.thinkup.basead.n0.n.nom r0 = r0.oo()
            java.util.ArrayList r0 = r0.m()
            goto Lbd
        L5f:
            com.thinkup.basead.n0.n.non r1 = r0.m()
            if (r1 == 0) goto Lbc
            com.thinkup.basead.n0.n.non r1 = r0.m()
            java.util.ArrayList r1 = r1.n()
            if (r1 == 0) goto Lbc
            com.thinkup.basead.n0.n.non r1 = r0.m()
            java.util.ArrayList r1 = r1.n()
            if (r1 == 0) goto Lbc
            com.thinkup.basead.n0.n.non r0 = r0.m()
            java.util.ArrayList r0 = r0.n()
            java.util.Iterator r0 = r0.iterator()
        L85:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lbc
            java.lang.Object r1 = r0.next()
            com.thinkup.basead.n0.n.o00 r1 = (com.thinkup.basead.n0.n.o00) r1
            com.thinkup.basead.n0.n.mo0 r2 = r1.o()
            if (r2 == 0) goto L85
            com.thinkup.basead.n0.n.mo0 r2 = r1.o()
            com.thinkup.basead.n0.n.nom r2 = r2.oo()
            if (r2 == 0) goto L85
            com.thinkup.basead.n0.n.mo0 r2 = r1.o()
            com.thinkup.basead.n0.n.nom r2 = r2.oo()
            java.util.ArrayList r2 = r2.m()
            if (r2 == 0) goto L85
            com.thinkup.basead.n0.n.mo0 r0 = r1.o()
            com.thinkup.basead.n0.n.nom r0 = r0.oo()
            java.util.ArrayList r0 = r0.m()
            goto Lbd
        Lbc:
            r0 = 0
        Lbd:
            if (r0 == 0) goto Lc4
            java.util.ArrayList<com.thinkup.basead.n0.n.mn> r1 = r3.mo
            r1.addAll(r0)
        Lc4:
            com.thinkup.basead.n0.m.m r0 = r4.on
            if (r0 == 0) goto Lcd
            com.thinkup.basead.n0.m.m r4 = r4.on
            r3.n(r4, r5)
        Lcd:
            java.util.ArrayList<com.thinkup.basead.n0.n.mn> r4 = r3.mo
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.n0.m.m.n(com.thinkup.basead.n0.m.m, int):java.util.ArrayList");
    }

    private static ArrayList<mnm> o(n00 n00Var, int i) {
        com.thinkup.basead.n0.n.o oVar = n00Var.o().get(i);
        if (oVar.o() != null) {
            if (oVar.o().oo() == null) {
                return null;
            }
            Iterator<o00> it = oVar.o().oo().iterator();
            while (it.hasNext()) {
                o00 next = it.next();
                if (next.o() != null) {
                    return next.o().o0();
                }
            }
            return null;
        }
        if (oVar.m() == null || oVar.m().n() == null || oVar.m().n() == null) {
            return null;
        }
        Iterator<o00> it2 = oVar.m().n().iterator();
        while (it2.hasNext()) {
            o00 next2 = it2.next();
            if (next2.o() != null) {
                return next2.o().o0();
            }
            if (next2.n() != null) {
                return next2.n().o();
            }
        }
        return null;
    }

    public final ArrayList<String> o(om.o oVar) {
        Iterator<mnm> it = this.m0.iterator();
        ArrayList<String> arrayList = new ArrayList<>();
        while (it.hasNext()) {
            mnm next = it.next();
            if (next.o().equals(o.oon[oVar.ordinal()])) {
                arrayList.add(next.m());
            }
        }
        return arrayList;
    }

    public final String o(m mVar) {
        for (m mVar2 = this; mVar2.on != null; mVar2 = mVar2.on) {
        }
        com.thinkup.basead.n0.n.o oVar = mVar.mn.o().get(0);
        if (oVar == null || oVar.o() == null || oVar.o().oo() == null) {
            return null;
        }
        Iterator<o00> it = oVar.o().oo().iterator();
        while (it.hasNext()) {
            o00 next = it.next();
            if (next.o() != null) {
                return next.o().o();
            }
        }
        return null;
    }

    public static n0 o(@NonNull m0n m0nVar) {
        int iO;
        int iO2;
        n0 n0Var = null;
        if (m0nVar.oo() == null) {
            return null;
        }
        Iterator<o00> it = m0nVar.oo().iterator();
        while (it.hasNext()) {
            ArrayList<n0> arrayListM = it.next().m();
            if (arrayListM != null && arrayListM.size() != 0) {
                for (int i = 0; i < arrayListM.size(); i++) {
                    try {
                        n0 n0Var2 = arrayListM.get(i);
                        if (n0Var2 == null && n0Var == null) {
                            throw new IllegalArgumentException("No companions to compare");
                        }
                        if (n0Var2 != null) {
                            if (n0Var != null) {
                                Integer numO = o(n0Var2);
                                Integer numO2 = o(n0Var);
                                if (numO == null && numO2 == null) {
                                    throw new IllegalArgumentException("No companion resources to compare");
                                }
                                if (numO != null && (numO2 == null || numO.intValue() < numO2.intValue() || (numO.intValue() <= numO2.intValue() && (iO = o(n0Var2.o(), n0Var2.m())) >= (iO2 = o(n0Var.o(), n0Var.m())) && iO > iO2))) {
                                }
                            }
                            n0Var = n0Var2;
                        }
                    } catch (IllegalArgumentException e) {
                        e.getMessage();
                    }
                }
            }
        }
        return n0Var;
    }

    private static int o(n0 n0Var, n0 n0Var2) {
        int iO;
        int iO2;
        if (n0Var == null && n0Var2 == null) {
            throw new IllegalArgumentException("No companions to compare");
        }
        if (n0Var == null) {
            return 2;
        }
        if (n0Var2 == null) {
            return 1;
        }
        Integer numO = o(n0Var);
        Integer numO2 = o(n0Var2);
        if (numO == null && numO2 == null) {
            throw new IllegalArgumentException("No companion resources to compare");
        }
        if (numO == null) {
            return 2;
        }
        if (numO2 == null || numO.intValue() < numO2.intValue()) {
            return 1;
        }
        if (numO.intValue() <= numO2.intValue() && (iO = o(n0Var.o(), n0Var.m())) >= (iO2 = o(n0Var2.o(), n0Var2.m()))) {
            return iO > iO2 ? 1 : 0;
        }
        return 2;
    }

    private static int o(String str, String str2) {
        return (oo.m((CharSequence) str) ? 0 : Integer.parseInt(str)) * (oo.m((CharSequence) str2) ? 0 : Integer.parseInt(str2));
    }

    public static Integer o(n0 n0Var) {
        if (n0Var == null) {
            return null;
        }
        if (n0Var.oo() != null) {
            return 1;
        }
        if (n0Var.n() != null) {
            return 2;
        }
        return n0Var.o0() != null ? 3 : null;
    }

    public static mnm o(ArrayList<mnm> arrayList) {
        if (arrayList == null) {
            return null;
        }
        Iterator<mnm> it = arrayList.iterator();
        while (it.hasNext()) {
            mnm next = it.next();
            if (next.o().equals("creativeView")) {
                return next;
            }
        }
        return null;
    }

    private void o(String str) throws XmlPullParserException, IOException {
        int iIndexOf;
        String strSubstring = null;
        if (str != null && !str.isEmpty() && (iIndexOf = str.indexOf("<")) > 0) {
            strSubstring = str.substring(iIndexOf);
        }
        if (strSubstring != null) {
            str = strSubstring;
        }
        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
        xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", false);
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.nextTag();
        this.mn = new n00(xmlPullParserNewPullParser);
    }
}
