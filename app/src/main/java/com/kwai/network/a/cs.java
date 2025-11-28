package com.kwai.network.a;

/* loaded from: classes6.dex */
public class cs extends mj {
    public static final nj c = new a();
    public final String b;

    public static class a implements nj {
        @Override // com.kwai.network.a.nj
        public int a() {
            return 31;
        }

        @Override // com.kwai.network.a.nj
        public mj a(String str) {
            if (!str.startsWith("AdFeatureEnv.") || str.length() <= 13) {
                return null;
            }
            String strSubstring = str.substring(13);
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf < 0) {
                return new cs(str, strSubstring);
            }
            String strSubstring2 = strSubstring.substring(0, iIndexOf);
            strSubstring.substring(iIndexOf + 1);
            return new cs(str, strSubstring2);
        }
    }

    public cs(String str, String str2) {
        super(str);
        this.b = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    @Override // com.kwai.network.a.mj, com.kwai.network.a.bj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(com.kwai.network.a.aj r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.String r4 = r3.b
            int r5 = r4.hashCode()
            r0 = -1236966795(0xffffffffb6456275, float:-2.9412597E-6)
            r1 = 1
            r2 = 2
            if (r5 == r0) goto L2c
            r0 = -797396771(0xffffffffd078b0dd, float:-1.6689362E10)
            if (r5 == r0) goto L22
            r0 = 1648400200(0x62409748, float:8.8816896E20)
            if (r5 == r0) goto L18
            goto L36
        L18:
            java.lang.String r5 = "rootViewSize"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L36
            r4 = r2
            goto L37
        L22:
            java.lang.String r5 = "clickInfos"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L36
            r4 = 0
            goto L37
        L2c:
            java.lang.String r5 = "filterClickInfos"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L36
            r4 = r1
            goto L37
        L36:
            r4 = -1
        L37:
            if (r4 == 0) goto L47
            if (r4 == r1) goto L42
            if (r4 == r2) goto L3f
            r4 = 0
            return r4
        L3f:
            int[] r4 = com.kwai.network.feature.reward.model.UserAdDataCenter.f13233oOooooOooo
            return r4
        L42:
            java.util.List r4 = com.kwai.network.feature.reward.model.UserAdDataCenter.m11879O000oO000o()
            return r4
        L47:
            java.util.List r4 = com.kwai.network.feature.reward.model.UserAdDataCenter.m11883oOooOoOooO()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.cs.a(com.kwai.network.a.aj, java.lang.Object):java.lang.Object");
    }
}
