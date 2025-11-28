package p082OOo0OOo0;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import com.google.common.base.AbstractC5168oOoOoOoO;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p071OOOOOOOO.O000oO000o;
import p071OOOOOOOO.oOoOoOoO;

/* renamed from: OOo0ɂOOo0८ɂ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOooOoOooO extends O000oO000o {

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Pattern f2230oOoOoOoO = Pattern.compile("(.+?)='(.*?)';", 32);

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final CharsetDecoder f2231oOooOoOooO = com.google.common.base.O000oO000o.f12351oOoOoOoO.newDecoder();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final CharsetDecoder f2232oOooooOooo = com.google.common.base.O000oO000o.f12353oOooooOooo.newDecoder();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String m1731oOoOoOoO(ByteBuffer byteBuffer) {
        try {
            return this.f2231oOooOoOooO.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string = this.f2232oOooooOooo.decode(byteBuffer).toString();
                this.f2232oOooooOooo.reset();
                byteBuffer.rewind();
                return string;
            } catch (CharacterCodingException unused2) {
                this.f2232oOooooOooo.reset();
                byteBuffer.rewind();
                return null;
            } catch (Throwable th) {
                this.f2232oOooooOooo.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            this.f2231oOooOoOooO.reset();
            byteBuffer.rewind();
        }
    }

    @Override // p071OOOOOOOO.O000oO000o
    /* renamed from: oOoooĚoOoooюĚ */
    public Metadata mo1513oOooooOooo(oOoOoOoO oooooooo, ByteBuffer byteBuffer) {
        String strM1731oOoOoOoO = m1731oOoOoOoO(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM1731oOoOoOoO == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f2230oOoOoOoO.matcher(strM1731oOoOoOoO);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strM10735O000oO000o = AbstractC5168oOoOoOoO.m10735O000oO000o(strGroup);
                strM10735O000oO000o.getClass();
                if (strM10735O000oO000o.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strM10735O000oO000o.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new Metadata(new IcyInfo(bArr, str, str2));
    }
}
