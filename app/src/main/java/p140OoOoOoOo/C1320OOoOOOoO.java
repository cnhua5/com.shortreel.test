package p140OoOoOoOo;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.InternalFrame;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;

/* renamed from: OoOoȮOoOoՏȮ.OOoOŽOOoOࣗŽ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1320OOoOOOoO {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Pattern f4087oOoOoOoO = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int f4088oOooOoOooO = -1;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public int f4089oOooooOooo = -1;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public boolean m3430oOOoooOOoo(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.f4088oOooOoOooO = i2;
        this.f4089oOooooOooo = i3;
        return true;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public boolean m3431oOoOoOoO(Metadata metadata) {
        for (int i = 0; i < metadata.m8876O0O0oO0O0o(); i++) {
            Metadata.Entry entryM8875O00ooO00oo = metadata.m8875O00ooO00oo(i);
            if (entryM8875O00ooO00oo instanceof CommentFrame) {
                CommentFrame commentFrame = (CommentFrame) entryM8875O00ooO00oo;
                if ("iTunSMPB".equals(commentFrame.f10621O00ooO00oo) && m3433oOooooOooo(commentFrame.f10622O0O0oO0O0o)) {
                    return true;
                }
            } else if (entryM8875O00ooO00oo instanceof InternalFrame) {
                InternalFrame internalFrame = (InternalFrame) entryM8875O00ooO00oo;
                if ("com.apple.iTunes".equals(internalFrame.f10628O000oO000o) && "iTunSMPB".equals(internalFrame.f10629O00ooO00oo) && m3433oOooooOooo(internalFrame.f10630O0O0oO0O0o)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public boolean m3432oOooOoOooO() {
        return (this.f4088oOooOoOooO == -1 || this.f4089oOooooOooo == -1) ? false : true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final boolean m3433oOooooOooo(String str) throws NumberFormatException {
        Matcher matcher = f4087oOoOoOoO.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(matcher.group(1)), 16);
            int i2 = Integer.parseInt((String) AbstractC6462OooOoOooOo.m17589O0OooO0Ooo(matcher.group(2)), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.f4088oOooOoOooO = i;
            this.f4089oOooooOooo = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
