package sg.bigo.ads.controller.g;

import androidx.annotation.NonNull;

/* loaded from: classes6.dex */
public final class c implements i {
    private final sg.bigo.ads.controller.b.d a;
    private final sg.bigo.ads.common.g b;
    private final sg.bigo.ads.api.b c;
    private final sg.bigo.ads.api.a.l d;
    private final sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.l> e;
    private final int f;

    public c(sg.bigo.ads.controller.b.d dVar, sg.bigo.ads.common.g gVar, sg.bigo.ads.api.b bVar, sg.bigo.ads.api.a.l lVar, sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.l> eVar) {
        this.a = dVar;
        this.b = gVar;
        this.c = bVar;
        this.d = lVar;
        this.e = eVar;
        bVar.a(gVar.Q(), gVar.R(), gVar.S());
        this.f = sg.bigo.ads.common.y.a.a();
    }

    @Override // sg.bigo.ads.controller.g.i
    public final int a() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    @Override // sg.bigo.ads.controller.g.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() throws java.lang.Throwable {
        /*
            r8 = this;
            sg.bigo.ads.api.b r0 = r8.c
            java.lang.String r0 = r0.b
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 == 0) goto L14
            r0 = 10200(0x27d8, float:1.4293E-41)
            java.lang.String r1 = "An adm show be passed when constructing an ad request if using a server bidding slot."
            r2 = 1018(0x3fa, float:1.427E-42)
            r8.a(r2, r0, r1)
            return
        L14:
            int r1 = sg.bigo.ads.common.f.b.c()
            sg.bigo.ads.api.b r2 = r8.c
            r2.c(r1)
            sg.bigo.ads.common.g r1 = r8.b
            if (r1 == 0) goto L2a
            sg.bigo.ads.api.b r2 = r8.c
            java.lang.String r1 = r1.X()
            r2.b(r1)
        L2a:
            r1 = 1
            int[] r2 = new int[r1]
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            r4 = 2
            r5 = 0
            r6 = 0
            if (r3 != 0) goto L5a
            java.lang.String r3 = "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F"
            byte[] r0 = sg.bigo.ads.common.j.a.b(r0, r3)
            if (r0 != 0) goto L42
            r2[r6] = r1
        L40:
            r0 = r5
            goto L4f
        L42:
            java.lang.String r0 = sg.bigo.ads.controller.c.c.a(r0)
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 == 0) goto L4f
            r2[r6] = r4
            goto L40
        L4f:
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L5a
            sg.bigo.ads.controller.h.a r5 = new sg.bigo.ads.controller.h.a
            r5.<init>(r0)
        L5a:
            r0 = 1005(0x3ed, float:1.408E-42)
            if (r5 == 0) goto Lb1
            boolean r3 = r5.a()
            if (r3 == 0) goto Lb1
            java.lang.String r2 = r5.c
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.d
            sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.l> r4 = r8.e
            if (r4 == 0) goto Lb0
            java.lang.String r4 = "logid"
            java.lang.Object r3 = r3.get(r4)
            boolean r4 = r3 instanceof java.lang.Long
            if (r4 == 0) goto L7d
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            goto L7f
        L7d:
            r3 = 0
        L7f:
            sg.bigo.ads.api.b r5 = r8.c
            sg.bigo.ads.api.b$a r5 = r5.g
            sg.bigo.ads.api.a.l r7 = r8.d
            sg.bigo.ads.controller.c.b r2 = sg.bigo.ads.controller.c.b.a(r3, r5, r7, r2)
            if (r2 != 0) goto L91
            java.lang.String r1 = "Empty ad data."
            r8.a(r0, r6, r1)
            return
        L91:
            java.lang.String r3 = r2.b()
            java.lang.String r4 = r2.z
            boolean r3 = android.text.TextUtils.equals(r3, r4)
            if (r3 != 0) goto La3
            java.lang.String r1 = "Unmatched slot of ad data."
            r8.a(r0, r6, r1)
            return
        La3:
            sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.l> r0 = r8.e
            int r3 = r8.f
            sg.bigo.ads.api.b r4 = r8.c
            sg.bigo.ads.api.core.c[] r1 = new sg.bigo.ads.api.core.c[r1]
            r1[r6] = r2
            r0.a(r3, r4, r1)
        Lb0:
            return
        Lb1:
            if (r5 == 0) goto Lbb
            int r1 = r5.a
            java.lang.String r2 = r5.b
            r8.a(r0, r1, r2)
            return
        Lbb:
            r2 = r2[r6]
            if (r2 != r1) goto Lc2
            java.lang.String r1 = "Invalid payload response."
            goto Lc9
        Lc2:
            if (r2 != r4) goto Lc7
            java.lang.String r1 = "Invalid payload data."
            goto Lc9
        Lc7:
            java.lang.String r1 = "Unknown payload error."
        Lc9:
            r2 = 10201(0x27d9, float:1.4295E-41)
            r8.a(r0, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.g.c.b():void");
    }

    @Override // sg.bigo.ads.controller.g.i
    public final sg.bigo.ads.api.b k() {
        return this.c;
    }

    @Override // sg.bigo.ads.controller.g.i
    @NonNull
    public final sg.bigo.ads.api.a.l l() {
        return this.d;
    }

    private void a(int i, int i2, String str) {
        sg.bigo.ads.controller.e<sg.bigo.ads.api.b, sg.bigo.ads.api.core.c, sg.bigo.ads.api.a.l> eVar = this.e;
        if (eVar != null) {
            eVar.a(this.f, i, i2, str, this.d);
        }
    }
}
