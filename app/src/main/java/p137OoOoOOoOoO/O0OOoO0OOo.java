package p137OoOoOOoOoO;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Map;
import p118Oo0oOOo0oO.O000oO000o;
import p180o00OOo00OO.AbstractC6160O0OooO0Ooo;

/* renamed from: OoOoOƓOoOoOಢƓ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes3.dex */
public class O0OOoO0OOo implements O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public String f3904O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public URL f3905O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public volatile byte[] f3906O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public int f3907O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f3908oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final URL f3909oOoOoOoO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0Oo0O0Oo0 f3910oOooooOooo;

    public O0OOoO0OOo(URL url) {
        this(url, O0Oo0O0Oo0.f3912oOooooOooo);
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public Map m3274O000oO000o() {
        return this.f3910oOooooOooo.mo3280oOooOoOooO();
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final String m3275O00ooO00oo() {
        if (TextUtils.isEmpty(this.f3904O000oO000o)) {
            String string = this.f3908oOOoooOOoo;
            if (TextUtils.isEmpty(string)) {
                string = ((URL) AbstractC6160O0OooO0Ooo.m16100O000oO000o(this.f3909oOoOoOoO)).toString();
            }
            this.f3904O000oO000o = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$[]");
        }
        return this.f3904O000oO000o;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final URL m3276O0O0oO0O0o() {
        if (this.f3905O00ooO00oo == null) {
            this.f3905O00ooO00oo = new URL(m3275O00ooO00oo());
        }
        return this.f3905O00ooO00oo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public URL m3277O0OOoO0OOo() {
        return m3276O0O0oO0O0o();
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public boolean equals(Object obj) {
        if (obj instanceof O0OOoO0OOo) {
            O0OOoO0OOo o0OOoO0OOo = (O0OOoO0OOo) obj;
            if (m3279oOoOoOoO().equals(o0OOoO0OOo.m3279oOoOoOoO()) && this.f3910oOooooOooo.equals(o0OOoO0OOo.f3910oOooooOooo)) {
                return true;
            }
        }
        return false;
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    public int hashCode() {
        if (this.f3907O0OOoO0OOo == 0) {
            int iHashCode = m3279oOoOoOoO().hashCode();
            this.f3907O0OOoO0OOo = iHashCode;
            this.f3907O0OOoO0OOo = (iHashCode * 31) + this.f3910oOooooOooo.hashCode();
        }
        return this.f3907O0OOoO0OOo;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final byte[] m3278oOOoooOOoo() {
        if (this.f3906O0O0oO0O0o == null) {
            this.f3906O0O0oO0O0o = m3279oOoOoOoO().getBytes(O000oO000o.f3205oOooOoOooO);
        }
        return this.f3906O0O0oO0O0o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public String m3279oOoOoOoO() {
        String str = this.f3908oOOoooOOoo;
        return str != null ? str : ((URL) AbstractC6160O0OooO0Ooo.m16100O000oO000o(this.f3909oOoOoOoO)).toString();
    }

    @Override // p118Oo0oOOo0oO.O000oO000o
    /* renamed from: oOooOęoOooOၑę */
    public void mo2618oOooOoOooO(MessageDigest messageDigest) {
        messageDigest.update(m3278oOOoooOOoo());
    }

    public String toString() {
        return m3279oOoOoOoO();
    }

    public O0OOoO0OOo(String str) {
        this(str, O0Oo0O0Oo0.f3912oOooooOooo);
    }

    public O0OOoO0OOo(URL url, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f3909oOoOoOoO = (URL) AbstractC6160O0OooO0Ooo.m16100O000oO000o(url);
        this.f3908oOOoooOOoo = null;
        this.f3910oOooooOooo = (O0Oo0O0Oo0) AbstractC6160O0OooO0Ooo.m16100O000oO000o(o0Oo0O0Oo0);
    }

    public O0OOoO0OOo(String str, O0Oo0O0Oo0 o0Oo0O0Oo0) {
        this.f3909oOoOoOoO = null;
        this.f3908oOOoooOOoo = AbstractC6160O0OooO0Ooo.m16103oOoOoOoO(str);
        this.f3910oOooooOooo = (O0Oo0O0Oo0) AbstractC6160O0OooO0Ooo.m16100O000oO000o(o0Oo0O0Oo0);
    }
}
