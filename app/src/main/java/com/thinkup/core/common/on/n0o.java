package com.thinkup.core.common.on;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n0o extends ooo<n0n> {
    public static final int m = 2;
    public static final int o = 1;
    public int n;
    private String nnn;
    public long o0;
    private String o000;
    private String o00m;
    private String o00n;
    private String o00o;
    private String o0m0;
    private int o0mm;
    private String o0mn;
    private long o0mo;
    private String o0n0;
    private String o0nm;
    private String o0nn;
    private String o0no;
    private String o0o0;
    private String o0om;
    private String o0on;
    private String o0oo;
    String oo = "";

    private void n(long j) {
        this.o0 = j;
    }

    private String oom0() {
        return this.o0nm;
    }

    private long oomm() {
        return this.o0;
    }

    private long oomn() {
        return this.o0mo;
    }

    private int oomo() {
        return this.n;
    }

    private String ooo0() {
        return this.o0nn;
    }

    private String ooom() {
        return this.o0n0;
    }

    private String ooon() {
        return this.o0no;
    }

    private String oooo() {
        return this.o0mn;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final int m() {
        return 1;
    }

    public final void n0m(String str) {
        this.o0n0 = str;
    }

    public final void n0n(String str) {
        this.o0no = str;
    }

    public final void nm0(String str) {
        this.o00m = str;
    }

    public final void nmm(String str) {
        this.o0o0 = str;
    }

    public final void nmn(String str) {
        this.o0oo = str;
    }

    public final void nmo(String str) {
        this.o00n = str;
    }

    public final void nn0(String str) {
        this.o0om = str;
    }

    public final void nnm(String str) {
        this.o0m0 = str;
    }

    public final String nnn(String str) {
        try {
            JSONObject jSONObject = new JSONObject(this.o0nn);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                str = str.replaceAll("\\{" + next + "\\}", jSONObject.optString(next));
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    public final void nno(String str) {
        this.o0on = str;
    }

    public final void no0(String str) {
        this.o0nm = str;
    }

    public final void nom(String str) {
        this.o000 = str;
    }

    public final void non(String str) {
        this.o00o = str;
    }

    public final void noo(String str) {
        this.nnn = str;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final /* synthetic */ List o(oon oonVar) {
        boolean z;
        n0n n0nVar = (n0n) oonVar;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "0") && !TextUtils.isEmpty(this.oom)) {
            arrayList.add(this.oom);
        }
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "2")) {
            String strOn0 = n0nVar.on0();
            if (!TextUtils.isEmpty(this.oom)) {
                arrayList.add(this.oom);
            }
            String strO0 = o0(n0nVar);
            if (!TextUtils.isEmpty(strO0)) {
                arrayList.add(strO0);
            }
            if (arrayList.size() == 0) {
                stringBuffer.append(strOn0);
                stringBuffer.append(" url,");
            }
        }
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "1")) {
            if (TextUtils.isEmpty(this.o0o)) {
                stringBuffer.append("icon_u,");
                z = false;
            } else {
                arrayList.add(this.o0o);
                z = true;
            }
            if (TextUtils.isEmpty(this.o0n)) {
                stringBuffer.append("full_u,");
                z = false;
            } else {
                arrayList.add(this.o0n);
            }
            if (TextUtils.isEmpty(this.oom)) {
                stringBuffer.append("video_u,");
                z = false;
            } else {
                arrayList.add(this.oom);
            }
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(n0nVar.onm());
        if (TextUtils.equals(sb.toString(), "3")) {
            if (TextUtils.isEmpty(this.o0o)) {
                stringBuffer.append("icon_u,");
                z = false;
            } else {
                arrayList.add(this.o0o);
            }
            if (TextUtils.isEmpty(this.o0n)) {
                stringBuffer.append("full_u,");
                z = false;
            } else {
                arrayList.add(this.o0n);
            }
            if (this.omn == 1) {
                if (TextUtils.isEmpty(this.oom)) {
                    stringBuffer.append("video_u,");
                    z = false;
                } else {
                    arrayList.add(this.oom);
                }
            }
        }
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "4")) {
            if (!TextUtils.isEmpty(this.oom)) {
                arrayList.add(this.oom);
                if (!TextUtils.isEmpty(this.o0n)) {
                    arrayList.add(this.o0n);
                }
            } else if (TextUtils.isEmpty(this.o0n)) {
                stringBuffer.append("full_u,");
                z = false;
            } else {
                arrayList.add(this.o0n);
            }
        }
        if (z) {
            return arrayList;
        }
        this.oo = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    public final String o0nm() {
        return this.o00n;
    }

    public final String o0nn() {
        return this.o0o0;
    }

    public final String o0no() {
        return this.o00m;
    }

    public final String om() {
        return this.o000;
    }

    public final String on() {
        return this.o00o;
    }

    public final String oo() {
        return this.nnn;
    }

    public final String oo00() {
        return this.o0oo;
    }

    public final String oo0m() {
        return this.o0on;
    }

    public final String oo0n() {
        return this.o0m0;
    }

    public final String oo0o() {
        return this.o0om;
    }

    private List<String> n(n0n n0nVar) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "2")) {
            String strO0 = o0(n0nVar);
            if (!TextUtils.isEmpty(strO0) && TextUtils.equals(strO0, this.o0n) && !TextUtils.isEmpty(this.o0o)) {
                arrayList.add(this.o0o);
            }
        }
        return arrayList;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final /* synthetic */ List m(oon oonVar) {
        n0n n0nVar = (n0n) oonVar;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "2")) {
            String strO0 = o0(n0nVar);
            if (!TextUtils.isEmpty(strO0) && TextUtils.equals(strO0, this.o0n) && !TextUtils.isEmpty(this.o0o)) {
                arrayList.add(this.o0o);
            }
        }
        return arrayList;
    }

    public final int o0() {
        return this.o0mm;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    @Override // com.thinkup.core.common.on.ooo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String o0(com.thinkup.core.common.on.n0n r3) {
        /*
            r2 = this;
            int r0 = r3.onm()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "2"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L6a
            java.lang.String r3 = r3.on0()
            int r0 = r3.hashCode()
            switch(r0) {
                case -559799608: goto L49;
                case 1507809730: goto L42;
                case 1507809854: goto L2f;
                case 1622564786: goto L1c;
                default: goto L1b;
            }
        L1b:
            goto L5c
        L1c:
            java.lang.String r0 = "728x90"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L5c
            java.lang.String r3 = r2.o0nm
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L67
            java.lang.String r3 = r2.o0nm
            return r3
        L2f:
            java.lang.String r0 = "320x90"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L5c
            java.lang.String r3 = r2.o0n0
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L67
            java.lang.String r3 = r2.o0n0
            return r3
        L42:
            java.lang.String r0 = "320x50"
            boolean r3 = r3.equals(r0)
            goto L5c
        L49:
            java.lang.String r0 = "300x250"
            boolean r3 = r3.equals(r0)
            if (r3 == 0) goto L5c
            java.lang.String r3 = r2.o0no
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L67
            java.lang.String r3 = r2.o0no
            return r3
        L5c:
            java.lang.String r3 = r2.o0mn
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L67
            java.lang.String r3 = r2.o0mn
            return r3
        L67:
            java.lang.String r3 = r2.o0n
            return r3
        L6a:
            java.lang.String r3 = ""
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.n0o.o0(com.thinkup.core.common.on.n0n):java.lang.String");
    }

    public final void m(String str) {
        this.o0mn = str;
    }

    private void m(int i) {
        this.n = i;
    }

    public final void m(long j) {
        this.o0mo = j;
    }

    private List<String> m(n0n n0nVar) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "0") && !TextUtils.isEmpty(this.oom)) {
            arrayList.add(this.oom);
        }
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "2")) {
            String strOn0 = n0nVar.on0();
            if (!TextUtils.isEmpty(this.oom)) {
                arrayList.add(this.oom);
            }
            String strO0 = o0(n0nVar);
            if (!TextUtils.isEmpty(strO0)) {
                arrayList.add(strO0);
            }
            if (arrayList.size() == 0) {
                stringBuffer.append(strOn0);
                stringBuffer.append(" url,");
            }
        }
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "1")) {
            if (!TextUtils.isEmpty(this.o0o)) {
                arrayList.add(this.o0o);
                z = true;
            } else {
                stringBuffer.append("icon_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.o0n)) {
                arrayList.add(this.o0n);
            } else {
                stringBuffer.append("full_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.oom)) {
                arrayList.add(this.oom);
            } else {
                stringBuffer.append("video_u,");
                z = false;
            }
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(n0nVar.onm());
        if (TextUtils.equals(sb.toString(), "3")) {
            if (!TextUtils.isEmpty(this.o0o)) {
                arrayList.add(this.o0o);
            } else {
                stringBuffer.append("icon_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.o0n)) {
                arrayList.add(this.o0n);
            } else {
                stringBuffer.append("full_u,");
                z = false;
            }
            if (this.omn == 1) {
                if (!TextUtils.isEmpty(this.oom)) {
                    arrayList.add(this.oom);
                } else {
                    stringBuffer.append("video_u,");
                    z = false;
                }
            }
        }
        if (TextUtils.equals(String.valueOf(n0nVar.onm()), "4")) {
            if (TextUtils.isEmpty(this.oom)) {
                if (!TextUtils.isEmpty(this.o0n)) {
                    arrayList.add(this.o0n);
                } else {
                    stringBuffer.append("full_u,");
                    z = false;
                }
            } else {
                arrayList.add(this.oom);
                if (!TextUtils.isEmpty(this.o0n)) {
                    arrayList.add(this.o0n);
                }
            }
        }
        if (z) {
            return arrayList;
        }
        this.oo = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    public final void o(String str) {
        this.o0nn = str;
    }

    public final void o(int i) {
        this.o0mm = i;
    }

    public final boolean o(n0n n0nVar) {
        return n0nVar == null || System.currentTimeMillis() - this.o0mo > n0nVar.moo();
    }

    @Override // com.thinkup.core.common.on.ooo
    public final String o() {
        return this.oo;
    }
}
