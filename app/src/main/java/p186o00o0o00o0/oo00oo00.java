package p186o00o0o00o0;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.applog.profile.UserProfileCallback;
import com.bytedance.bdtracker.O00ooO00oo;
import com.thinkup.core.common.n0.o;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.oo00Ǯoo00ൾǮ, reason: invalid class name */
/* loaded from: classes3.dex */
public class oo00oo00 implements Runnable {

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final Handler f16828O0OooO0Ooo = new Handler(Looper.getMainLooper());

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final String f16829O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final JSONObject f16830O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final UserProfileCallback f16831O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final Context f16832O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public final C6210OOo0OOo0 f16833O0Oo0O0Oo0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f16834oOOoooOOoo;

    public oo00oo00(C6210OOo0OOo0 c6210OOo0OOo0, String str, String str2, JSONObject jSONObject, UserProfileCallback userProfileCallback, Context context) {
        this.f16833O0Oo0O0Oo0 = c6210OOo0OOo0;
        this.f16834oOOoooOOoo = str;
        this.f16829O000oO000o = str2;
        this.f16830O00ooO00oo = jSONObject;
        this.f16831O0O0oO0O0o = userProfileCallback;
        this.f16832O0OOoO0OOo = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (!O00ooO00oo.m6917oOOoooOOoo(this.f16832O0OOoO0OOo)) {
                f16828O0OooO0Ooo.post(new RunnableC6278oOO0OoOO0O(this, 0));
                return;
            }
            HashMap map = new HashMap();
            map.put("Content-Type", o.o0o);
            map.put("X-APIKEY", this.f16829O000oO000o);
            this.f16833O0Oo0O0Oo0.getNetClient().execute((byte) 1, this.f16834oOOoooOOoo, this.f16830O00ooO00oo, map, (byte) 0, false, 60000);
            f16828O0OooO0Ooo.post(new RunnableC6286oOOooOOo(this));
        } catch (Throwable th) {
            this.f16833O0Oo0O0Oo0.f16562OoO0OOoO0O.error(9, "Report profile failed", th, new Object[0]);
            f16828O0OooO0Ooo.post(new RunnableC6278oOO0OoOO0O(this, 1));
        }
    }
}
