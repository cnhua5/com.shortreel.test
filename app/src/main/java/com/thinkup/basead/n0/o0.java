package com.thinkup.basead.n0;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.n0.n;
import com.thinkup.basead.n0.n.m0m;
import com.thinkup.basead.n0.n.mn;
import com.thinkup.basead.n0.n.mnm;
import com.thinkup.basead.n0.n.n0;
import com.thinkup.basead.n0.om;
import com.thinkup.core.common.on.nnm;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.ooo.no;
import com.thinkup.core.common.ooo.o0o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes7.dex */
public class o0 {
    private static final String o0 = "o0";
    private long mm;
    private o mo;
    n o;
    private o00 om;
    private oom on;
    private Context oo;
    private boolean n0 = true;
    String m = "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta name=\"viewport\"content=\"width=device-width, initial-scale=1.0\"/><title>TopOn</title></head><body>%s</body></html>";
    String n = "<!DOCTYPE html><html lang=\"en\"><head><meta charset=\"UTF-8\"/><meta name=\"viewport\"content=\"width=device-width, initial-scale=1.0\"/><title>TopOn</title></head>%s</html>";
    private o m0 = new o() { // from class: com.thinkup.basead.n0.o0.1
        /* JADX WARN: Removed duplicated region for block: B:7:0x0038  */
        @Override // com.thinkup.basead.n0.o0.o
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void o(com.thinkup.core.common.on.o00 r18) {
            /*
                Method dump skipped, instructions count: 414
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.n0.o0.AnonymousClass1.o(com.thinkup.core.common.on.o00):void");
        }

        @Override // com.thinkup.basead.n0.o0.o
        public final void o(String str, String str2) {
            if (o0.this.n0) {
                oom oomVar = o0.this.on;
                String str3 = o0.this.on.n;
                String strOo0m = o0.this.om.oo0m();
                String strOom = o0.this.om.oom();
                long jCurrentTimeMillis = System.currentTimeMillis() - o0.this.mm;
                StringBuilder sb = new StringBuilder();
                sb.append(o0.this.mn);
                String string = sb.toString();
                String strOnn = o0.this.om.onn();
                String strM0m = o0.this.om.m0m();
                String string2 = "";
                String string3 = o0.this.om.ooom().om() != null ? Arrays.toString(o0.this.om.ooom().om()) : "";
                n nVar = o0.this.o;
                if (nVar != null && nVar.o().size() > 0) {
                    string2 = o0.this.o.o().toString();
                }
                com.thinkup.core.common.oo0.oo.o(oomVar, str3, strOo0m, strOom, str, jCurrentTimeMillis, str2, string, strOnn, strM0m, string3, string2);
            }
            if (o0.this.mo != null) {
                o0.this.mo.o(str, str2);
            }
        }
    };
    private int mn = -1;

    /* renamed from: com.thinkup.basead.n0.o0$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] o;

        static {
            int[] iArr = new int[om.o.values().length];
            o = iArr;
            try {
                iArr[om.o.AD_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                o[om.o.AD_FIRSTQUARTILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                o[om.o.AD_MIDPOINT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                o[om.o.AD_THIRDQUARTILE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                o[om.o.AD_COMPLETE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                o[om.o.AD_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                o[om.o.AD_RESUME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                o[om.o.AD_UNMUTE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                o[om.o.AD_MUTE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                o[om.o.AD_REWIND.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                o[om.o.AD_FULLSCREEN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                o[om.o.AD_CLOSE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public interface o {
        void o(o00 o00Var);

        void o(String str, String str2);
    }

    public o0(Context context, o00 o00Var, oom oomVar) {
        this.oo = context;
        this.om = o00Var;
        this.on = oomVar;
    }

    public final void o(o oVar) {
        String strNmm = this.om.nmm();
        this.mo = oVar;
        this.mm = System.currentTimeMillis();
        this.n0 = true;
        n nVar = new n(this.on, new n.o() { // from class: com.thinkup.basead.n0.o0.2
            @Override // com.thinkup.basead.n0.n.o
            public final void o(int i, String str) {
                String unused = o0.o0;
                if (o0.this.m0 != null) {
                    o0.this.m0.o(String.valueOf(i), str);
                }
            }

            @Override // com.thinkup.basead.n0.n.o
            public final void o(com.thinkup.basead.n0.m.o[] oVarArr, JSONArray jSONArray) {
                o0.o(o0.this, oVarArr, jSONArray);
            }
        });
        this.o = nVar;
        nVar.o(strNmm);
    }

    public final void o(o oVar, String str) {
        JSONArray jSONArray;
        if (TextUtils.isEmpty(str)) {
            oVar.o("-3", "Local vast parse result is empty.");
            return;
        }
        try {
            jSONArray = new JSONArray(str);
        } catch (Throwable unused) {
            oVar.o("-3", "Local vast parse result fail.");
            jSONArray = null;
        }
        if (jSONArray == null) {
            return;
        }
        this.mo = oVar;
        this.n0 = false;
        n nVar = new n(this.on, true, new n.o() { // from class: com.thinkup.basead.n0.o0.3
            @Override // com.thinkup.basead.n0.n.o
            public final void o(int i, String str2) {
                String unused2 = o0.o0;
                if (o0.this.m0 != null) {
                    o0.this.m0.o(String.valueOf(i), str2);
                }
            }

            @Override // com.thinkup.basead.n0.n.o
            public final void o(com.thinkup.basead.n0.m.o[] oVarArr, JSONArray jSONArray2) {
                o0.o(o0.this, oVarArr, jSONArray2);
            }
        });
        this.o = nVar;
        nVar.o(jSONArray);
    }

    private void o(com.thinkup.basead.n0.m.o[] oVarArr, JSONArray jSONArray) {
        if (oVarArr == null) {
            o oVar = this.m0;
            if (oVar != null) {
                oVar.o("-3", "Parsers results are null.");
                return;
            }
            return;
        }
        if (oVarArr.length != 2) {
            o oVar2 = this.m0;
            if (oVar2 != null) {
                oVar2.o("-3", "2 VAST result parsers are required.");
                return;
            }
            return;
        }
        com.thinkup.basead.n0.m.o oVar3 = oVarArr[0];
        if (((com.thinkup.basead.n0.m.m) oVar3) != null) {
            com.thinkup.basead.n0.m.o oVar4 = oVarArr[1];
            if (((com.thinkup.basead.n0.m.m) oVar4) != null) {
                boolean zO = o((com.thinkup.basead.n0.m.m) oVar3, (com.thinkup.basead.n0.m.m) oVar4);
                jSONArray.length();
                o oVar5 = this.m0;
                if (oVar5 != null) {
                    if (!zO) {
                        oVar5.o("-3", "Do fillAdxOfferFormVast is fail.");
                        return;
                    }
                    if (this.n0) {
                        com.thinkup.core.common.o.o.o().o(this.oo, this.on.o, jSONArray.toString());
                    }
                    this.m0.o(this.om);
                    return;
                }
                return;
            }
        }
        o oVar6 = this.m0;
        if (oVar6 != null) {
            oVar6.o("-3", "One of parsers is null.");
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    private boolean o(com.thinkup.basead.n0.m.m mVar, com.thinkup.basead.n0.m.m mVar2) {
        int i;
        int i2;
        String str;
        String str2;
        boolean z;
        String strO;
        try {
            nnm nnmVarOoom = this.om.ooom();
            mVar.m(mVar, 0);
            mVar.o(mVar, 0);
            mVar.n(mVar, 0);
            String strO0 = com.thinkup.basead.n0.m.m.o0(mVar);
            String strOo = com.thinkup.basead.n0.m.m.oo(mVar);
            String strN = com.thinkup.basead.n0.m.m.n(mVar);
            String strOm = mVar.om(mVar);
            String strM = mVar2.m(mVar2);
            mVar2.o(mVar2);
            int iMm = no.mm(this.oo);
            if (String.valueOf(this.on.mm).equals("2") && this.om.oom0() == 3) {
                String strOn0 = this.on.nn.on0();
                switch (strOn0.hashCode()) {
                    case -559799608:
                        if (strOn0.equals(oon.n)) {
                            iMm = o0o.o(this.oo, 300.0f);
                            break;
                        }
                        break;
                    case 1507809730:
                        if (strOn0.equals(oon.o)) {
                            iMm = o0o.o(this.oo, 67.0f);
                            break;
                        }
                        break;
                    case 1507809854:
                        if (strOn0.equals(oon.m)) {
                            iMm = o0o.o(this.oo, 90.0f);
                            break;
                        }
                        break;
                    case 1622564786:
                        if (strOn0.equals(oon.o0)) {
                            iMm = o0o.o(this.oo, 120.0f);
                            break;
                        }
                        break;
                }
            }
            String strO2 = mVar2.o(mVar2, 0, iMm);
            long jM = oo.m(strM);
            int iOo = mVar2.oo();
            int iOm = mVar2.om();
            n0 n0VarO = com.thinkup.basead.n0.m.m.o(mVar2.n().o().get(0).o());
            ArrayList arrayList = new ArrayList();
            try {
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                String strO3 = "";
                if (n0VarO == null || com.thinkup.basead.n0.m.m.o(n0VarO) == null) {
                    i = -1;
                    i2 = -1;
                    str = "";
                    str2 = str;
                } else {
                    com.thinkup.basead.n0.m.m.o(n0VarO);
                    int iIntValue = com.thinkup.basead.n0.m.m.o(n0VarO).intValue();
                    if (iIntValue == 1) {
                        this.mn = 1;
                        strO = n0VarO.oo().o();
                        if (!TextUtils.isEmpty(strO)) {
                            strO = o(strO);
                        }
                    } else if (iIntValue != 2) {
                        if (iIntValue == 3) {
                            this.mn = 3;
                        }
                        strO = "";
                    } else {
                        this.mn = 2;
                        strO3 = n0VarO.n().o();
                        strO = "";
                    }
                    if (n0VarO.om() != null) {
                        n0VarO.om().o();
                    }
                    if (n0VarO.on() != null) {
                        arrayList.add(n0VarO.on().o());
                    }
                    mnm mnmVarO = com.thinkup.basead.n0.m.m.o(n0VarO.m0());
                    if (mnmVarO != null && oo.o((CharSequence) mnmVarO.m())) {
                        arrayList2.add(mnmVarO.m());
                    }
                    try {
                        i2 = Integer.parseInt(n0VarO.o());
                        try {
                            i3 = Integer.parseInt(n0VarO.m());
                        } catch (Throwable unused) {
                        }
                    } catch (Throwable unused2) {
                        i2 = -1;
                    }
                    str2 = strO;
                    i = i3;
                    str = strO3;
                }
                this.om.no(strO0);
                this.om.nm(strOo);
                this.om.oo0(strO2);
                if (jM > 0) {
                    this.om.o(jM);
                }
                if (iOo > 0) {
                    this.om.mn(iOo);
                }
                if (iOm > 0) {
                    this.om.n0(iOm);
                }
                if (!TextUtils.isEmpty(str)) {
                    this.om.o00(str);
                    this.om.o0o(str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.om.om(str2);
                    if (i2 > 0) {
                        this.om.n(i2);
                    }
                    if (i > 0) {
                        this.om.o0(i);
                    }
                }
                if (!TextUtils.isEmpty(strOm)) {
                    this.om.oon(strOm);
                }
                if (mVar.o() != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<m0m> it = mVar.o().iterator();
                    while (it.hasNext()) {
                        m0m next = it.next();
                        if (!TextUtils.isEmpty(next.o())) {
                            arrayList3.add(next.o());
                        }
                    }
                    z = false;
                    try {
                        nnmVarOoom.oo(o(nnmVarOoom.om(), (String[]) arrayList3.toArray(new String[0])));
                    } catch (Throwable unused3) {
                        return z;
                    }
                }
                if (mVar.m() != null) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator<mn> it2 = mVar.m().iterator();
                    while (it2.hasNext()) {
                        mn next2 = it2.next();
                        if (!TextUtils.isEmpty(next2.o())) {
                            arrayList4.add(next2.o());
                        }
                    }
                    z = false;
                    nnmVarOoom.om(o(nnmVarOoom.on(), (String[]) arrayList4.toArray(new String[0])));
                }
                if (!TextUtils.isEmpty(strN)) {
                    nnmVarOoom.o00(o(nnmVarOoom.mnm(), new String[]{strN}));
                }
                for (om.o oVar : om.o.values()) {
                    ArrayList<String> arrayListO = mVar.o(oVar);
                    if (arrayListO.size() > 0) {
                        switch (AnonymousClass4.o[oVar.ordinal()]) {
                            case 1:
                                nnmVarOoom.on(o(nnmVarOoom.m0(), (String[]) arrayListO.toArray(new String[0])));
                                break;
                            case 2:
                                nnmVarOoom.m0(o(nnmVarOoom.mo(), (String[]) arrayListO.toArray(new String[0])));
                                break;
                            case 3:
                                nnmVarOoom.mo(o(nnmVarOoom.mm(), (String[]) arrayListO.toArray(new String[0])));
                                break;
                            case 4:
                                nnmVarOoom.mm(o(nnmVarOoom.mn(), (String[]) arrayListO.toArray(new String[0])));
                                break;
                            case 5:
                                nnmVarOoom.mn(o(nnmVarOoom.n0(), (String[]) arrayListO.toArray(new String[0])));
                                break;
                            case 6:
                                nnmVarOoom.n0(o(nnmVarOoom.no(), (String[]) arrayListO.toArray(new String[0])));
                                break;
                            case 7:
                                nnmVarOoom.nn(o(nnmVarOoom.mn0(), (String[]) arrayListO.toArray(new String[0])));
                                break;
                            case 8:
                                nnmVarOoom.nm(o(nnmVarOoom.o00(), (String[]) arrayListO.toArray(new String[0])));
                                break;
                            case 9:
                                try {
                                    nnmVarOoom.no(o(nnmVarOoom.nn(), (String[]) arrayListO.toArray(new String[0])));
                                    break;
                                } catch (Throwable unused4) {
                                    return false;
                                }
                        }
                    }
                }
                this.om.onn();
                this.om.ooon();
                this.om.omm();
                this.om.om0();
                this.om.m0m();
                this.om.nn0();
                return true;
            } catch (Throwable unused5) {
                return false;
            }
        } catch (Throwable unused6) {
            return false;
        }
    }

    private String o(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String strReplaceAll = o0o.oo(str).replaceAll("<!DOCTYPE html>", "");
            if (strReplaceAll.contains("<html")) {
                return strReplaceAll;
            }
            if (strReplaceAll.startsWith("<body")) {
                return String.format(this.n, strReplaceAll);
            }
            return String.format(this.m, strReplaceAll);
        } catch (Throwable unused) {
            return str;
        }
    }

    private static String[] o(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        if (strArr2 == null || strArr2.length == 0) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    public static /* synthetic */ void o(o0 o0Var, com.thinkup.basead.n0.m.o[] oVarArr, JSONArray jSONArray) {
        if (oVarArr == null) {
            o oVar = o0Var.m0;
            if (oVar != null) {
                oVar.o("-3", "Parsers results are null.");
                return;
            }
            return;
        }
        if (oVarArr.length != 2) {
            o oVar2 = o0Var.m0;
            if (oVar2 != null) {
                oVar2.o("-3", "2 VAST result parsers are required.");
                return;
            }
            return;
        }
        com.thinkup.basead.n0.m.o oVar3 = oVarArr[0];
        if (((com.thinkup.basead.n0.m.m) oVar3) != null) {
            com.thinkup.basead.n0.m.o oVar4 = oVarArr[1];
            if (((com.thinkup.basead.n0.m.m) oVar4) != null) {
                boolean zO = o0Var.o((com.thinkup.basead.n0.m.m) oVar3, (com.thinkup.basead.n0.m.m) oVar4);
                jSONArray.length();
                o oVar5 = o0Var.m0;
                if (oVar5 != null) {
                    if (!zO) {
                        oVar5.o("-3", "Do fillAdxOfferFormVast is fail.");
                        return;
                    }
                    if (o0Var.n0) {
                        com.thinkup.core.common.o.o.o().o(o0Var.oo, o0Var.on.o, jSONArray.toString());
                    }
                    o0Var.m0.o(o0Var.om);
                    return;
                }
                return;
            }
        }
        o oVar6 = o0Var.m0;
        if (oVar6 != null) {
            oVar6.o("-3", "One of parsers is null.");
        }
    }
}
