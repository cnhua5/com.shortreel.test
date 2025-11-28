package com.bumptech.glide.load.resource.gif;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bumptech.glide.ComponentCallbacks2C2741O0OooO0Ooo;
import com.bumptech.glide.ComponentCallbacks2C2758oOooooOooo;
import com.bumptech.glide.O0Oo0O0Oo0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO;
import p118Oo0oOOo0oO.InterfaceC1194O0o0OO0o0O;
import p118Oo0oOOo0oO.O000oO000o;
import p126OoO0OOoO0O.oOOoooOOoo;
import p127OoO0oOoO0o.AbstractC1236O0OooO0Ooo;
import p173o000Oo000O.O00ooO00oo;
import p179o00O0o00O0.InterfaceC6158oOooooOooo;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;
import p180o00OOo00OO.O0o00O0o00;
import p182o00Oo00O.C6167oOooooOooo;

/* renamed from: com.bumptech.glide.load.resource.gif.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public class oOooOoOooO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final oOOoooOOoo f8113O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public boolean f8114O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public boolean f8115O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f8116O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public O0Oo0O0Oo0 f8117O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public C0121oOooOoOooO f8118O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public boolean f8119O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public C0121oOooOoOooO f8120O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public Bitmap f8121O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public InterfaceC1194O0o0OO0o0O f8122O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public C0121oOooOoOooO f8123O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f8124O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f8125O0oo0O0oo0;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f8126O0ooO0oo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final ComponentCallbacks2C2741O0OooO0Ooo f8127oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final List f8128oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final InterfaceC1189oOooOoOooO f8129oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Handler f8130oOooooOooo;

    /* renamed from: com.bumptech.glide.load.resource.gif.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements Handler.Callback {
        public oOoOoOoO() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                oOooOoOooO.this.m6867O0o0oO0o0o((C0121oOooOoOooO) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            oOooOoOooO.this.f8127oOOoooOOoo.m6728O0o0OO0o0O((C0121oOooOoOooO) message.obj);
            return false;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.gif.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static class C0121oOooOoOooO extends p174o000oo000o.oOoOoOoO {

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final Handler f8132O0O0oO0O0o;

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final int f8133O0OOoO0OOo;

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public final long f8134O0Oo0O0Oo0;

        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
        public Bitmap f8135O0OooO0Ooo;

        public C0121oOooOoOooO(Handler handler, int i, long j) {
            this.f8132O0O0oO0O0o = handler;
            this.f8133O0OOoO0OOo = i;
            this.f8134O0Oo0O0Oo0 = j;
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public Bitmap m6878O0Oo0O0Oo0() {
            return this.f8135O0OooO0Ooo;
        }

        @Override // p174o000oo000o.O0OOoO0OOo
        /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void mo6880oOOoooOOoo(Bitmap bitmap, InterfaceC6158oOooooOooo interfaceC6158oOooooOooo) {
            this.f8135O0OooO0Ooo = bitmap;
            this.f8132O0O0oO0O0o.sendMessageAtTime(this.f8132O0O0oO0O0o.obtainMessage(1, this), this.f8134O0Oo0O0Oo0);
        }

        @Override // p174o000oo000o.O0OOoO0OOo
        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void mo6881oOooooOooo(Drawable drawable) {
            this.f8135O0OooO0Ooo = null;
        }
    }

    /* renamed from: com.bumptech.glide.load.resource.gif.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name */
    public interface oOooooOooo {
        /* renamed from: oOooOęoOooOၑę */
        void mo6857oOooOoOooO();
    }

    public oOooOoOooO(ComponentCallbacks2C2758oOooooOooo componentCallbacks2C2758oOooooOooo, InterfaceC1189oOooOoOooO interfaceC1189oOooOoOooO, int i, int i2, InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O, Bitmap bitmap) {
        this(componentCallbacks2C2758oOooooOooo.m6904O00ooO00oo(), ComponentCallbacks2C2758oOooooOooo.m6897OOOoOOOo(componentCallbacks2C2758oOooooOooo.m6906O0OOoO0OOo()), interfaceC1189oOooOoOooO, null, m6860O0Oo0O0Oo0(ComponentCallbacks2C2758oOooooOooo.m6897OOOoOOOo(componentCallbacks2C2758oOooooOooo.m6906O0OOoO0OOo()), i, i2), interfaceC1194O0o0OO0o0O, bitmap);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static O000oO000o m6859O0O0oO0O0o() {
        return new C6167oOooooOooo(Double.valueOf(Math.random()));
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static O0Oo0O0Oo0 m6860O0Oo0O0Oo0(ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0Ooo, int i, int i2) {
        return componentCallbacks2C2741O0OooO0Ooo.m6726O0OooO0Ooo().mo6724oOooOoOooO(((O00ooO00oo) ((O00ooO00oo) O00ooO00oo.m15873o0Ooo0Oo(AbstractC1236O0OooO0Ooo.f3545oOooooOooo).m15966o0OOoo0OOo(true)).m15970oo000oo000(true)).m15955o000o000(i, i2));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Bitmap m6861O000oO000o() {
        return this.f8121O0o0oO0o0o;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m6862O00ooO00oo() {
        return this.f8129oOooOoOooO.mo2565oOoOoOoO();
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int m6863O0OOoO0OOo() {
        return this.f8126O0ooO0oo;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int m6864O0OooO0Ooo() {
        return this.f8129oOooOoOooO.mo2552O0O0oO0O0o() + this.f8124O0oOoO0oOo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int m6865O0o00O0o00() {
        return this.f8125O0oo0O0oo0;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m6866O0o0OO0o0O() {
        if (!this.f8114O00ooO00oo || this.f8115O0O0oO0O0o) {
            return;
        }
        if (this.f8116O0OOoO0OOo) {
            AbstractC6160O0OooO0Ooo.m16105oOooooOooo(this.f8123O0oOOO0oOO == null, "Pending target must be null when starting from the first frame");
            this.f8129oOooOoOooO.mo2550O000oO000o();
            this.f8116O0OOoO0OOo = false;
        }
        C0121oOooOoOooO c0121oOooOoOooO = this.f8123O0oOOO0oOO;
        if (c0121oOooOoOooO != null) {
            this.f8123O0oOOO0oOO = null;
            m6867O0o0oO0o0o(c0121oOooOoOooO);
            return;
        }
        this.f8115O0O0oO0O0o = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + this.f8129oOooOoOooO.mo2555O0OooO0Ooo();
        this.f8129oOooOoOooO.mo2554O0Oo0O0Oo0();
        this.f8120O0o0OO0o0O = new C0121oOooOoOooO(this.f8130oOooooOooo, this.f8129oOooOoOooO.mo2551O00ooO00oo(), jUptimeMillis);
        this.f8117O0Oo0O0Oo0.mo6724oOooOoOooO(O00ooO00oo.m15872o0OoOo0OoO(m6859O0O0oO0O0o())).m6721oO0O0oO0O0(this.f8129oOooOoOooO).m6715o0oOo0oO(this.f8120O0o0OO0o0O);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public void m6867O0o0oO0o0o(C0121oOooOoOooO c0121oOooOoOooO) {
        this.f8115O0O0oO0O0o = false;
        if (this.f8119O0o00O0o00) {
            this.f8130oOooooOooo.obtainMessage(2, c0121oOooOoOooO).sendToTarget();
            return;
        }
        if (!this.f8114O00ooO00oo) {
            if (this.f8116O0OOoO0OOo) {
                this.f8130oOooooOooo.obtainMessage(2, c0121oOooOoOooO).sendToTarget();
                return;
            } else {
                this.f8123O0oOOO0oOO = c0121oOooOoOooO;
                return;
            }
        }
        if (c0121oOooOoOooO.m6878O0Oo0O0Oo0() != null) {
            m6868O0oO0O0oO0();
            C0121oOooOoOooO c0121oOooOoOooO2 = this.f8118O0OooO0Ooo;
            this.f8118O0OooO0Ooo = c0121oOooOoOooO;
            for (int size = this.f8128oOoOoOoO.size() - 1; size >= 0; size--) {
                ((oOooooOooo) this.f8128oOoOoOoO.get(size)).mo6857oOooOoOooO();
            }
            if (c0121oOooOoOooO2 != null) {
                this.f8130oOooooOooo.obtainMessage(2, c0121oOooOoOooO2).sendToTarget();
            }
        }
        m6866O0o0OO0o0O();
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final void m6868O0oO0O0oO0() {
        Bitmap bitmap = this.f8121O0o0oO0o0o;
        if (bitmap != null) {
            this.f8113O000oO000o.mo2833oOoOoOoO(bitmap);
            this.f8121O0o0oO0o0o = null;
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public void m6869O0oOOO0oOO(InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O, Bitmap bitmap) {
        this.f8122O0oO0O0oO0 = (InterfaceC1194O0o0OO0o0O) AbstractC6160O0OooO0Ooo.m16100O000oO000o(interfaceC1194O0o0OO0o0O);
        this.f8121O0o0oO0o0o = (Bitmap) AbstractC6160O0OooO0Ooo.m16100O000oO000o(bitmap);
        this.f8117O0Oo0O0Oo0 = this.f8117O0Oo0O0Oo0.mo6724oOooOoOooO(new O00ooO00oo().m15962o0O0Oo0O0O(interfaceC1194O0o0OO0o0O));
        this.f8124O0oOoO0oOo = O0o00O0o00.m16109O0OOoO0OOo(bitmap);
        this.f8125O0oo0O0oo0 = bitmap.getWidth();
        this.f8126O0ooO0oo = bitmap.getHeight();
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m6870O0oOoO0oOo() {
        if (this.f8114O00ooO00oo) {
            return;
        }
        this.f8114O00ooO00oo = true;
        this.f8119O0o00O0o00 = false;
        m6866O0o0OO0o0O();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final void m6871O0oo0O0oo0() {
        this.f8114O00ooO00oo = false;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m6872O0oooO0ooo(oOooooOooo oooooooooo) {
        this.f8128oOoOoOoO.remove(oooooooooo);
        if (this.f8128oOoOoOoO.isEmpty()) {
            m6871O0oo0O0oo0();
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m6873O0ooO0oo(oOooooOooo oooooooooo) {
        if (this.f8119O0o00O0o00) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.f8128oOoOoOoO.contains(oooooooooo)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.f8128oOoOoOoO.isEmpty();
        this.f8128oOoOoOoO.add(oooooooooo);
        if (zIsEmpty) {
            m6870O0oOoO0oOo();
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int m6874oOOoooOOoo() {
        C0121oOooOoOooO c0121oOooOoOooO = this.f8118O0OooO0Ooo;
        if (c0121oOooOoOooO != null) {
            return c0121oOooOoOooO.f8133O0OOoO0OOo;
        }
        return -1;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Bitmap m6875oOoOoOoO() {
        C0121oOooOoOooO c0121oOooOoOooO = this.f8118O0OooO0Ooo;
        return c0121oOooOoOooO != null ? c0121oOooOoOooO.m6878O0Oo0O0Oo0() : this.f8121O0o0oO0o0o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m6876oOooOoOooO() {
        this.f8128oOoOoOoO.clear();
        m6868O0oO0O0oO0();
        m6871O0oo0O0oo0();
        C0121oOooOoOooO c0121oOooOoOooO = this.f8118O0OooO0Ooo;
        if (c0121oOooOoOooO != null) {
            this.f8127oOOoooOOoo.m6728O0o0OO0o0O(c0121oOooOoOooO);
            this.f8118O0OooO0Ooo = null;
        }
        C0121oOooOoOooO c0121oOooOoOooO2 = this.f8120O0o0OO0o0O;
        if (c0121oOooOoOooO2 != null) {
            this.f8127oOOoooOOoo.m6728O0o0OO0o0O(c0121oOooOoOooO2);
            this.f8120O0o0OO0o0O = null;
        }
        C0121oOooOoOooO c0121oOooOoOooO3 = this.f8123O0oOOO0oOO;
        if (c0121oOooOoOooO3 != null) {
            this.f8127oOOoooOOoo.m6728O0o0OO0o0O(c0121oOooOoOooO3);
            this.f8123O0oOOO0oOO = null;
        }
        this.f8129oOooOoOooO.clear();
        this.f8119O0o00O0o00 = true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public ByteBuffer m6877oOooooOooo() {
        return this.f8129oOooOoOooO.getData().asReadOnlyBuffer();
    }

    public oOooOoOooO(oOOoooOOoo oooooooooo, ComponentCallbacks2C2741O0OooO0Ooo componentCallbacks2C2741O0OooO0Ooo, InterfaceC1189oOooOoOooO interfaceC1189oOooOoOooO, Handler handler, O0Oo0O0Oo0 o0Oo0O0Oo0, InterfaceC1194O0o0OO0o0O interfaceC1194O0o0OO0o0O, Bitmap bitmap) {
        this.f8128oOoOoOoO = new ArrayList();
        this.f8127oOOoooOOoo = componentCallbacks2C2741O0OooO0Ooo;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new oOoOoOoO()) : handler;
        this.f8113O000oO000o = oooooooooo;
        this.f8130oOooooOooo = handler;
        this.f8117O0Oo0O0Oo0 = o0Oo0O0Oo0;
        this.f8129oOooOoOooO = interfaceC1189oOooOoOooO;
        m6869O0oOOO0oOO(interfaceC1194O0o0OO0o0O, bitmap);
    }
}
