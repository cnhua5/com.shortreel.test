package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo;
import com.google.android.exoplayer2.mediacodec.C4831oOooooOooo;
import com.google.android.exoplayer2.mediacodec.O000oO000o;
import com.google.android.exoplayer2.mediacodec.oOoOoOoO;
import com.google.android.exoplayer2.metadata.oOooOoOooO;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import p071OOOOOOOO.oOOoooOOoo;
import p084OOoO0OOoO0.C1114O0oOoO0oOo;
import p084OOoO0OOoO0.InterfaceC1113O0oOOO0oOO;
import p184o00Oo00O.InterfaceC6180OOoOOOoO;
import p184o00Oo00O.O0O0oO0O0o;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p239oO00oO00.C6479oOooooOooo;

/* renamed from: com.google.android.exoplayer2.O0oOOŲO0oOOࢲŲ */
/* loaded from: classes4.dex */
public class C4782O0oOOO0oOO implements InterfaceC4919ooOOOooOOO {

    /* renamed from: O000oŠO000o͗Š */
    public boolean f10011O000oO000o;

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public boolean f10013O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ */
    public boolean f10014O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public boolean f10015O0Oo0O0Oo0;

    /* renamed from: oOooOęoOooOၑę */
    public final Context f10018oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final C4831oOooooOooo f10019oOooooOooo = new C4831oOooooOooo();

    /* renamed from: oOoOŞoOoO๓Ş */
    public int f10017oOoOoOoO = 0;

    /* renamed from: oOOooşoOOooವş */
    public long f10016oOOoooOOoo = 5000;

    /* renamed from: O00ooťO00ooӂť */
    public O000oO000o f10012O00ooO00oo = O000oO000o.f10541oOooOoOooO;

    public C4782O0oOOO0oOO(Context context) {
        this.f10018oOooOoOooO = context;
    }

    /* renamed from: O000oŠO000o͗Š */
    public void m8319O000oO000o(Context context, oOOoooOOoo oooooooooo, Looper looper, int i, ArrayList arrayList) {
        arrayList.add(new oOooOoOooO(oooooooooo, looper));
    }

    /* renamed from: O00ooťO00ooӂť */
    public void m8320O00ooO00oo(Context context, Handler handler, int i, ArrayList arrayList) {
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void m8321O0O0oO0O0o(Context context, InterfaceC1113O0oOOO0oOO interfaceC1113O0oOOO0oOO, Looper looper, int i, ArrayList arrayList) {
        arrayList.add(new C1114O0oOoO0oOo(interfaceC1113O0oOOO0oOO, looper));
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public void m8322O0OOoO0OOo(Context context, int i, O000oO000o o000oO000o, boolean z, Handler handler, InterfaceC6180OOoOOOoO interfaceC6180OOoOOOoO, long j, ArrayList arrayList) throws NoSuchMethodException, SecurityException {
        String str;
        Integer num;
        int i2;
        Class cls = Integer.TYPE;
        Class cls2 = Long.TYPE;
        arrayList.add(new O0O0oO0O0o(context, m8323O0Oo0O0Oo0(), o000oO000o, j, z, handler, interfaceC6180OOoOOOoO, 50));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                Constructor<?> constructor = Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(cls2, Handler.class, InterfaceC6180OOoOOOoO.class, cls);
                num = 50;
                try {
                    i2 = size + 1;
                    try {
                        arrayList.add(size, (InterfaceC4918ooO0oooO0o) constructor.newInstance(Long.valueOf(j), handler, interfaceC6180OOoOOOoO, 50));
                        str = "DefaultRenderersFactory";
                        try {
                            AbstractC6447O0oo0O0oo0.m17407O00ooO00oo(str, "Loaded LibvpxVideoRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i2;
                            i2 = size;
                            arrayList.add(i2, (InterfaceC4918ooO0oooO0o) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, InterfaceC6180OOoOOOoO.class, cls).newInstance(Long.valueOf(j), handler, interfaceC6180OOoOOOoO, num));
                            AbstractC6447O0oo0O0oo0.m17407O00ooO00oo(str, "Loaded Libgav1VideoRenderer.");
                        }
                    } catch (ClassNotFoundException unused2) {
                        str = "DefaultRenderersFactory";
                    }
                } catch (ClassNotFoundException unused3) {
                    str = "DefaultRenderersFactory";
                }
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        } catch (ClassNotFoundException unused4) {
            str = "DefaultRenderersFactory";
            num = 50;
        }
        try {
            arrayList.add(i2, (InterfaceC4918ooO0oooO0o) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(cls2, Handler.class, InterfaceC6180OOoOOOoO.class, cls).newInstance(Long.valueOf(j), handler, interfaceC6180OOoOOOoO, num));
            AbstractC6447O0oo0O0oo0.m17407O00ooO00oo(str, "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused5) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating AV1 extension", e2);
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public oOoOoOoO.InterfaceC4829oOooooOooo m8323O0Oo0O0Oo0() {
        return this.f10019oOooooOooo;
    }

    /* renamed from: oOOooşoOOooವş */
    public void m8324oOOoooOOoo(Context context, int i, ArrayList arrayList) {
        arrayList.add(new C6479oOooooOooo());
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public AudioSink m8325oOoOoOoO(Context context, boolean z, boolean z2, boolean z3) {
        return new DefaultAudioSink.O00ooO00oo().m8423O0O0oO0O0o(p048O0oO0o.O000oO000o.m976oOoOoOoO(context)).m8425O0Oo0O0Oo0(z).m8424O0OOoO0OOo(z2).m8426O0OooO0Ooo(z3 ? 1 : 0).m8422O00ooO00oo();
    }

    @Override // com.google.android.exoplayer2.InterfaceC4919ooOOOooOOO
    /* renamed from: oOooOęoOooOၑę */
    public InterfaceC4918ooO0oooO0o[] mo8326oOooOoOooO(Handler handler, InterfaceC6180OOoOOOoO interfaceC6180OOoOOOoO, InterfaceC4812oOooooOooo interfaceC4812oOooooOooo, InterfaceC1113O0oOOO0oOO interfaceC1113O0oOOO0oOO, oOOoooOOoo oooooooooo) throws NoSuchMethodException, SecurityException {
        Handler handler2;
        ArrayList arrayList = new ArrayList();
        m8322O0OOoO0OOo(this.f10018oOooOoOooO, this.f10017oOoOoOoO, this.f10012O00ooO00oo, this.f10011O000oO000o, handler, interfaceC6180OOoOOOoO, this.f10016oOOoooOOoo, arrayList);
        AudioSink audioSinkM8325oOoOoOoO = m8325oOoOoOoO(this.f10018oOooOoOooO, this.f10013O0O0oO0O0o, this.f10014O0OOoO0OOo, this.f10015O0Oo0O0Oo0);
        if (audioSinkM8325oOoOoOoO != null) {
            handler2 = handler;
            m8327oOooooOooo(this.f10018oOooOoOooO, this.f10017oOoOoOoO, this.f10012O00ooO00oo, this.f10011O000oO000o, audioSinkM8325oOoOoOoO, handler2, interfaceC4812oOooooOooo, arrayList);
        } else {
            handler2 = handler;
        }
        m8321O0O0oO0O0o(this.f10018oOooOoOooO, interfaceC1113O0oOOO0oOO, handler2.getLooper(), this.f10017oOoOoOoO, arrayList);
        m8319O000oO000o(this.f10018oOooOoOooO, oooooooooo, handler2.getLooper(), this.f10017oOoOoOoO, arrayList);
        m8324oOOoooOOoo(this.f10018oOooOoOooO, this.f10017oOoOoOoO, arrayList);
        m8320O00ooO00oo(this.f10018oOooOoOooO, handler2, this.f10017oOoOoOoO, arrayList);
        return (InterfaceC4918ooO0oooO0o[]) arrayList.toArray(new InterfaceC4918ooO0oooO0o[0]);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:78|81|(3:114|82|83)|(2:120|84)|112|92|93|121|94|124|102|126) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:78|81|114|82|83|(2:120|84)|112|92|93|121|94|124|102|126) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00bb, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00b1, code lost:
    
        r0 = r1;
     */
    /* renamed from: oOoooĚoOoooюĚ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m8327oOooooOooo(android.content.Context r15, int r16, com.google.android.exoplayer2.mediacodec.O000oO000o r17, boolean r18, com.google.android.exoplayer2.audio.AudioSink r19, android.os.Handler r20, com.google.android.exoplayer2.audio.InterfaceC4812oOooooOooo r21, java.util.ArrayList r22) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.C4782O0oOOO0oOO.m8327oOooooOooo(android.content.Context, int, com.google.android.exoplayer2.mediacodec.O000oŠO000o͗Š, boolean, com.google.android.exoplayer2.audio.AudioSink, android.os.Handler, com.google.android.exoplayer2.audio.oOoooĚoOoooюĚ, java.util.ArrayList):void");
    }
}
