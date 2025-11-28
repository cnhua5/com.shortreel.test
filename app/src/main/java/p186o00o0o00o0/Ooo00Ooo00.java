package p186o00o0o00o0;

import com.unity3d.services.UnityAdsConstants;

/* renamed from: o00o0Ʃo00o0శƩ.Ooo00ƕOoo00ชƕ, reason: invalid class name */
/* loaded from: classes3.dex */
public class Ooo00Ooo00 {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final long[][] f16629O0OOoO0OOo = {new long[]{60000, 0, 10}, new long[]{UnityAdsConstants.Timeout.INIT_TIMEOUT_MS, 5, 1}, new long[]{240000, 5, 1}, new long[]{480000, 4, 1}, new long[]{960000, 2, 1}};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int f16630O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public long f16631O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public long f16632O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public int f16633oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f16634oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public String f16635oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public C6322oooooooo f16636oOooooOooo;

    public Ooo00Ooo00(String str, C6322oooooooo c6322oooooooo) {
        this.f16636oOooooOooo = c6322oooooooo;
        this.f16635oOooOoOooO = str;
        this.f16634oOoOoOoO = 0;
        if (System.currentTimeMillis() - c6322oooooooo.f16903O00ooO00oo.getLong(this.f16635oOooOoOooO + "downgrade_time", 0L) < 10800000) {
            this.f16634oOoOoOoO = this.f16636oOooooOooo.f16903O00ooO00oo.getInt(this.f16635oOooOoOooO + "downgrade_index", 0);
            return;
        }
        this.f16636oOooooOooo.f16903O00ooO00oo.remove(this.f16635oOooOoOooO + "downgrade_time").remove(this.f16635oOooOoOooO + "downgrade_index");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m16502oOoOoOoO() {
        if (m16503oOooOoOooO()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = this.f16630O000oO000o;
            long j = i;
            long[][] jArr = f16629O0OOoO0OOo;
            int i2 = this.f16634oOoOoOoO;
            if (j < jArr[i2][1] && jCurrentTimeMillis - this.f16632O0O0oO0O0o <= 1800000) {
                this.f16630O000oO000o = i + 1;
                return;
            }
            if (i2 > 0) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.f16634oOoOoOoO--;
                this.f16633oOOoooOOoo = 1;
                this.f16630O000oO000o = 1;
                this.f16631O00ooO00oo = jCurrentTimeMillis2;
                this.f16632O0O0oO0O0o = jCurrentTimeMillis2;
                this.f16636oOooooOooo.f16903O00ooO00oo.putLong(this.f16635oOooOoOooO + "downgrade_time", jCurrentTimeMillis2).putInt(this.f16635oOooOoOooO + "downgrade_index", this.f16634oOoOoOoO);
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final boolean m16503oOooOoOooO() {
        return this.f16636oOooooOooo.f16918oOoOoOoO.isCongestionControlEnable();
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m16504oOooooOooo() {
        if (m16503oOooOoOooO()) {
            if (this.f16634oOoOoOoO >= f16629O0OOoO0OOo.length - 1) {
                this.f16630O000oO000o = 0;
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f16634oOoOoOoO++;
            this.f16633oOOoooOOoo = 1;
            this.f16630O000oO000o = 0;
            this.f16631O00ooO00oo = jCurrentTimeMillis;
            this.f16632O0O0oO0O0o = jCurrentTimeMillis;
            this.f16636oOooooOooo.f16903O00ooO00oo.putLong(this.f16635oOooOoOooO + "downgrade_time", jCurrentTimeMillis).putInt(this.f16635oOooOoOooO + "downgrade_index", this.f16634oOoOoOoO);
        }
    }
}
