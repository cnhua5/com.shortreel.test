package p186o00o0o00o0;

import com.bytedance.applog.log.IAppLogLogger;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.o00OOƧo00OOਹƧ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC6242o00OOo00OO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final List f16680oOooOoOooO = Collections.singletonList("Validator");

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Pattern f16681oOooooOooo = Pattern.compile("^[a-z0-9A-Z_ .-]{1,255}$");

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final List f16679oOoOoOoO = Arrays.asList("$inactive", "$inline", "$target_uuid_list", "$source_uuid", "$is_spider", "$source_id", "$is_first_time");

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m16517oOoOoOoO(IAppLogLogger iAppLogLogger, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (AbstractC6307ooO0OooO0O.m16670OoOoOoOo(next)) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Profile key must not be empty!", new Object[0]);
            }
            if (!f16681oOooooOooo.matcher(next).matches()) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Profile param [" + next + "] name is invalid!", new Object[0]);
            }
            Object objOpt = jSONObject.opt(next);
            if ((objOpt instanceof String) && ((String) objOpt).length() > 1024) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Profile param [" + next + "] value is limited to a maximum of 1024 characters!", new Object[0]);
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static void m16518oOooOoOooO(IAppLogLogger iAppLogLogger, String str, JSONObject jSONObject) {
        if (AbstractC6307ooO0OooO0O.m16670OoOoOoOo(str)) {
            iAppLogLogger.warn(f16680oOooOoOooO, "Event name must not be empty!", new Object[0]);
        } else {
            if (!f16681oOooooOooo.matcher(str).matches()) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Event [" + str + "] name is invalid!", new Object[0]);
            }
            if (str.startsWith("__")) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Event [" + str + "] name should not start with __!", new Object[0]);
            }
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        String strM16675oOoOoOoO = AbstractC6307ooO0OooO0O.m16675oOoOoOoO(str);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (AbstractC6307ooO0OooO0O.m16670OoOoOoOo(next)) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Event [" + strM16675oOoOoOoO + "] param key must not be empty!", new Object[0]);
            }
            if (!f16679oOoOoOoO.contains(next)) {
                if (!f16681oOooooOooo.matcher(next).matches()) {
                    iAppLogLogger.warn(f16680oOooOoOooO, "Event [" + strM16675oOoOoOoO + "] param key [" + next + "] is invalid!", new Object[0]);
                }
                if (next.startsWith("__")) {
                    iAppLogLogger.warn(f16680oOooOoOooO, "Event [" + strM16675oOoOoOoO + "] param key [" + next + "] should not start with __!", new Object[0]);
                }
            }
            Object objOpt = jSONObject.opt(next);
            if ((objOpt instanceof String) && ((String) objOpt).length() > 1024) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Event [" + strM16675oOoOoOoO + "] param key [" + next + "] value is limited to a maximum of 1024 characters!", new Object[0]);
            }
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m16519oOooooOooo(IAppLogLogger iAppLogLogger, Map map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            if (AbstractC6307ooO0OooO0O.m16670OoOoOoOo(str)) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Header name must not be empty!", new Object[0]);
            }
            if (!f16679oOoOoOoO.contains(str)) {
                if (!f16681oOooooOooo.matcher(str).matches()) {
                    iAppLogLogger.warn(f16680oOooOoOooO, "Header [" + str + "] name is invalid!", new Object[0]);
                }
                if (str.startsWith("__")) {
                    iAppLogLogger.warn(f16680oOooOoOooO, "Header [" + str + "] name should not start with __!", new Object[0]);
                }
            }
            Object obj = map.get(str);
            if ((obj instanceof String) && ((String) obj).length() > 1024) {
                iAppLogLogger.warn(f16680oOooOoOooO, "Header [" + str + "] value is limited to a maximum of 1024 characters!", new Object[0]);
            }
        }
    }
}
