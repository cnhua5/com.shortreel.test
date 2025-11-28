package sg.bigo.ads.common.u.c;

import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes8.dex */
public final class b {
    public long a;
    public long b = -1;
    private long c;

    private b() {
    }

    @Nullable
    public static b a(String str) {
        b bVar = null;
        if (q.a((CharSequence) str)) {
            return null;
        }
        int iIndexOf = str.indexOf(" ");
        int iIndexOf2 = str.indexOf("-");
        int iIndexOf3 = str.indexOf("/");
        if (iIndexOf >= 0 && iIndexOf3 >= 0 && iIndexOf < iIndexOf3) {
            bVar = new b();
            if (iIndexOf2 > iIndexOf && iIndexOf2 < iIndexOf3) {
                try {
                    bVar.a = Long.parseLong(str.substring(iIndexOf + 1, iIndexOf2));
                    bVar.c = Long.parseLong(str.substring(iIndexOf2 + 1, iIndexOf3));
                } catch (Exception unused) {
                }
            }
            String strSubstring = str.substring(iIndexOf3 + 1);
            if (!ProxyConfig.MATCH_ALL_SCHEMES.equals(strSubstring)) {
                bVar.b = Long.parseLong(strSubstring);
            }
        }
        return bVar;
    }
}
