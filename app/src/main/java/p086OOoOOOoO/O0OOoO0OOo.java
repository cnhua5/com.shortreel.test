package p086OOoOOOoO;

import androidx.media3.extractor.OpusUtil;
import com.google.android.exoplayer2.C4857o0o0o0o0;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.common.collect.Oo00oOo00o;
import java.util.Arrays;
import java.util.List;
import p048O0oO0o.AbstractC1023OOoOOOoO;
import p086OOoOOOoO.O0Oo0O0Oo0;
import p140OoOoOoOo.OoOO0OoOO0;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;

/* renamed from: OOoOȺOOoO̺Ⱥ.O0OOoŨO0OOoચŨ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class O0OOoO0OOo extends O0Oo0O0Oo0 {

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static final byte[] f2387O0oOOO0oOO = {79, 112, 117, 115, 72, 101, 97, 100};

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static final byte[] f2388O0oOoO0oOo = {79, 112, 117, 115, 84, 97, 103, 115};

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f2389O0oO0O0oO0;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static boolean m1840O0oO0O0oO0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, byte[] bArr) {
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < bArr.length) {
            return false;
        }
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        byte[] bArr2 = new byte[bArr.length];
        c6454Oo0oOOo0oO.m17493O0o0OO0o0O(bArr2, 0, bArr.length);
        c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
        return Arrays.equals(bArr2, bArr);
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static boolean m1841O0oOOO0oOO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return m1840O0oO0O0oO0(c6454Oo0oOOo0oO, f2387O0oOOO0oOO);
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long mo1842O00ooO00oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        return m1852oOoOoOoO(AbstractC1023OOoOOOoO.m1017O000oO000o(c6454Oo0oOOo0oO.m17486O000oO000o()));
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean mo1843O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, long j, O0Oo0O0Oo0.C1119oOooooOooo c1119oOooooOooo) {
        if (m1840O0oO0O0oO0(c6454Oo0oOOo0oO, f2387O0oOOO0oOO)) {
            byte[] bArrCopyOf = Arrays.copyOf(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17488O0O0oO0O0o());
            int iM1022oOoOoOoO = AbstractC1023OOoOOOoO.m1022oOoOoOoO(bArrCopyOf);
            List listM1023oOooOoOooO = AbstractC1023OOoOOOoO.m1023oOooOoOooO(bArrCopyOf);
            if (c1119oOooooOooo.f2403oOooOoOooO != null) {
                return true;
            }
            c1119oOooooOooo.f2403oOooOoOooO = new C4857o0o0o0o0.C4858oOooooOooo().m9266o0OOoo0OOo("audio/opus").m9245Ooo0OOoo0O(iM1022oOoOoOoO).m9268o0Oo0o0Oo0(OpusUtil.SAMPLE_RATE).m9259o00Oo00O(listM1023oOooOoOooO).m9242OoOoOOoOoO();
            return true;
        }
        byte[] bArr = f2388O0oOoO0oOo;
        if (!m1840O0oO0O0oO0(c6454Oo0oOOo0oO, bArr)) {
            AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(c1119oOooooOooo.f2403oOooOoOooO);
            return false;
        }
        AbstractC6466oOooOoOooO.m17697O0Oo0O0Oo0(c1119oOooooOooo.f2403oOooOoOooO);
        if (this.f2389O0oO0O0oO0) {
            return true;
        }
        this.f2389O0oO0O0oO0 = true;
        c6454Oo0oOOo0oO.m17530o00Oo00O(bArr.length);
        Metadata metadataM3456oOoOoOoO = OoOO0OoOO0.m3456oOoOoOoO(Oo00oOo00o.m10881O0oOoO0oOo(OoOO0OoOO0.m3451O0OooO0Ooo(c6454Oo0oOOo0oO, false, false).f4139oOooooOooo));
        if (metadataM3456oOoOoOoO == null) {
            return true;
        }
        c1119oOooooOooo.f2403oOooOoOooO = c1119oOooooOooo.f2403oOooOoOooO.m9209oOooooOooo().m9261o00ooo00oo(metadataM3456oOoOoOoO.m8877oOoOoOoO(c1119oOooooOooo.f2403oOooOoOooO.f10918O0o0oO0o0o)).m9242OoOoOOoOoO();
        return true;
    }

    @Override // p086OOoOOOoO.O0Oo0O0Oo0
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void mo1844O0o0OO0o0O(boolean z) {
        super.mo1844O0o0OO0o0O(z);
        if (z) {
            this.f2389O0oO0O0oO0 = false;
        }
    }
}
