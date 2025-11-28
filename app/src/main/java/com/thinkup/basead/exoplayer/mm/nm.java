package com.thinkup.basead.exoplayer.mm;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.thinkup.basead.exoplayer.mn.m00;

/* loaded from: classes7.dex */
public final class nm implements m0 {
    private static final String m = "asset";
    private static final String n = "content";
    private static final String o = "DefaultDataSource";
    private static final String o0 = "rtmp";
    private static final String oo = "rawresource";
    private final m0 m0;
    private m0 mm;
    private m0 mn;
    private m0 mo;
    private m0 n0;
    private m0 nm;
    private m0 nn;
    private m0 no;
    private final Context om;
    private final omn<? super m0> on;

    private nm(Context context, omn<? super m0> omnVar, String str, boolean z) {
        this(context, omnVar, str, z, (byte) 0);
    }

    private m0 m0() {
        if (this.nm == null) {
            this.nm = new omo(this.om, this.on);
        }
        return this.nm;
    }

    private m0 n() {
        if (this.mo == null) {
            this.mo = new o0m(this.on);
        }
        return this.mo;
    }

    private m0 o0() {
        if (this.mm == null) {
            this.mm = new n(this.om, this.on);
        }
        return this.mm;
    }

    private m0 om() {
        if (this.n0 == null) {
            try {
                this.n0 = (m0) Class.forName("com.thinkup.expressad.exoplayer.ext.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
            } catch (ClassNotFoundException unused) {
                Log.w(o, "Attempting to play RTMP stream without depending on the RTMP extension");
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating RTMP extension", e);
            }
            if (this.n0 == null) {
                this.n0 = this.m0;
            }
        }
        return this.n0;
    }

    private m0 on() {
        if (this.no == null) {
            this.no = new om();
        }
        return this.no;
    }

    private m0 oo() {
        if (this.mn == null) {
            this.mn = new oo(this.om, this.on);
        }
        return this.mn;
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final void m() {
        m0 m0Var = this.nn;
        if (m0Var != null) {
            try {
                m0Var.m();
            } finally {
                this.nn = null;
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final long o(mn mnVar) {
        com.thinkup.basead.exoplayer.mn.o.m(this.nn == null);
        String scheme = mnVar.n.getScheme();
        if (m00.o(mnVar.n)) {
            if (mnVar.n.getPath().startsWith("/android_asset/")) {
                this.nn = o0();
            } else {
                if (this.mo == null) {
                    this.mo = new o0m(this.on);
                }
                this.nn = this.mo;
            }
        } else if (m.equals(scheme)) {
            this.nn = o0();
        } else if ("content".equals(scheme)) {
            if (this.mn == null) {
                this.mn = new oo(this.om, this.on);
            }
            this.nn = this.mn;
        } else if (o0.equals(scheme)) {
            this.nn = om();
        } else if ("data".equals(scheme)) {
            if (this.no == null) {
                this.no = new om();
            }
            this.nn = this.no;
        } else if ("rawresource".equals(scheme)) {
            if (this.nm == null) {
                this.nm = new omo(this.om, this.on);
            }
            this.nn = this.nm;
        } else {
            this.nn = this.m0;
        }
        return this.nn.o(mnVar);
    }

    private nm(Context context, omn<? super m0> omnVar, String str, boolean z, byte b) {
        this(context, omnVar, new o00(str, null, omnVar, 8000, 8000, z, null));
    }

    public nm(Context context, omn<? super m0> omnVar, m0 m0Var) {
        this.om = context.getApplicationContext();
        this.on = omnVar;
        this.m0 = (m0) com.thinkup.basead.exoplayer.mn.o.o(m0Var);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final int o(byte[] bArr, int i, int i2) {
        return this.nn.o(bArr, i, i2);
    }

    @Override // com.thinkup.basead.exoplayer.mm.m0
    public final Uri o() {
        m0 m0Var = this.nn;
        if (m0Var == null) {
            return null;
        }
        return m0Var.o();
    }
}
