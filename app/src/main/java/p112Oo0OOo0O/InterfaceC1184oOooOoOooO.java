package p112Oo0OOo0O;

import android.text.TextUtils;
import com.shortreel.base.util.utils.ProcessTimeUtils;
import java.util.Map;

/* renamed from: Oo0O̧Oo0Oͽ̧.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public interface InterfaceC1184oOooOoOooO {
    default void report(String str, String str2) {
        report(str, str2, null);
    }

    default void report(String str, String str2, Map map) {
        report("", str, str2, map);
    }

    default void report(String str, String str2, String str3, Map map) {
        if (TextUtils.isEmpty(str)) {
            str = getClass().getSimpleName();
        }
        O000oO000o.m2522O0Oo0O0Oo0(str, "", 0L, ProcessTimeUtils.m12250oOooOoOooO(), str2, str3, map);
    }
}
