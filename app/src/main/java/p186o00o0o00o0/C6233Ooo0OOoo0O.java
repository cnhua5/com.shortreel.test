package p186o00o0o00o0;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.applog.event.AutoTrackEventType;
import com.bytedance.bdtracker.C2762oOooOoOooO;
import com.bytedance.bdtracker.O000oO000o;
import com.thinkup.expressad.foundation.o0.on;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: o00o0Ʃo00o0శƩ.Ooo0OƗOoo0OઘƗ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C6233Ooo0OOoo0O extends OO0OOO0O {

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public List f16637OOoOOOoO;

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public List f16638Oo00oOo00o;

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public List f16639Oo0OOOo0OO;

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public List f16640Oo0OoOo0Oo;

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public List f16641Oo0o0Oo0o0;

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public List f16642Oo0oOOo0oO;

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public int f16643OoO0OOoO0O;

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public byte[] f16644OoO0oOoO0o;

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public JSONObject f16645OoO0OoO0;

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public String f16646OoOO0OoOO0;

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O000oŠO000o͗Š */
    public OO0OOO0O mo6943O000oO000o(JSONObject jSONObject) {
        m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Not allowed", new Object[0]);
        return null;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0OooūO0Oooېū */
    public List mo6944O0OooO0Ooo() {
        return Arrays.asList("_id", "integer primary key autoincrement", "local_time_ms", TypedValues.Custom.S_INT, "_data", "blob", "_fail", TypedValues.Custom.S_INT, "event_type", TypedValues.Custom.S_INT, "_app_id", "varchar", "e_ids", "varchar");
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public void mo6945O0o00O0o00(ContentValues contentValues) {
        contentValues.put("local_time_ms", Long.valueOf(this.f16476O00ooO00oo));
        contentValues.put("_data", m16509Oo0o0Oo0o0());
        contentValues.put("event_type", Integer.valueOf(this.f16485O0oOOO0oOO));
        contentValues.put("_app_id", this.f16486O0oOoO0oOo);
        contentValues.put("e_ids", this.f16646OoOO0OoOO0);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public void mo6946O0o0OO0o0O(JSONObject jSONObject) {
        m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Not allowed", new Object[0]);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0o0oůO0o0oͻů */
    public String mo6947O0o0oO0o0o() {
        return String.valueOf(this.f16475O000oO000o);
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: O0oo0ŴO0oo0ဉŴ */
    public String mo6915O0oo0O0oo0() {
        return "packV2";
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: OOOoźOOOoօź */
    public JSONObject mo6916OOOoOOOo() throws JSONException {
        int i;
        C6210OOo0OOo0 c6210OOo0OOo0M16359oOooooOooo = O0OOoO0OOo.m16359oOooooOooo(this.f16486O0oOoO0oOo);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("magic_tag", "ss_app_log");
        jSONObject.put(on.mm, this.f16645OoO0OoO0);
        jSONObject.put("time_sync", C6302oo0o0oo0o0.f16841oOOoooOOoo);
        HashSet hashSet = new HashSet();
        List list = this.f16640Oo0OoOo0Oo;
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            for (C6227OoO0oOoO0o c6227OoO0oOoO0o : this.f16640Oo0OoOo0Oo) {
                jSONArray.put(c6227OoO0oOoO0o.m16457O0oooO0ooo());
                hashSet.add(c6227OoO0oOoO0o.f16488O0oooO0ooo);
            }
            jSONObject.put("launch", jSONArray);
        }
        List list2 = this.f16641Oo0o0Oo0o0;
        if (list2 != null && !list2.isEmpty()) {
            JSONArray jSONArray2 = new JSONArray();
            Iterator it = this.f16641Oo0o0Oo0o0.iterator();
            while (it.hasNext()) {
                C6252o0OOo0OO c6252o0OOo0OO = (C6252o0OOo0OO) it.next();
                JSONObject jSONObjectM16457O0oooO0ooo = c6252o0OOo0OO.m16457O0oooO0ooo();
                if (c6210OOo0OOo0M16359oOooooOooo != null && (i = c6210OOo0OOo0M16359oOooooOooo.f16546O0o0OO0o0O) > 0) {
                    jSONObjectM16457O0oooO0ooo.put("launch_from", i);
                    c6210OOo0OOo0M16359oOooooOooo.f16546O0o0OO0o0O = 0;
                }
                if (this.f16639Oo0OOOo0OO != null) {
                    ArrayList arrayList = new ArrayList();
                    for (o0000o0000 o0000o0000Var : this.f16639Oo0OOOo0OO) {
                        if (AbstractC6307ooO0OooO0O.m16655O0ooO0oo(o0000o0000Var.f16478O0OOoO0OOo, c6252o0OOo0OO.f16478O0OOoO0OOo)) {
                            arrayList.add(o0000o0000Var);
                        }
                    }
                    if (arrayList.size() != 0) {
                        int size = arrayList.size();
                        JSONArray jSONArray3 = new JSONArray();
                        long j = 0;
                        int i2 = 0;
                        while (i2 < size) {
                            o0000o0000 o0000o0000Var2 = (o0000o0000) arrayList.get(i2);
                            JSONArray jSONArray4 = new JSONArray();
                            C6210OOo0OOo0 c6210OOo0OOo0 = c6210OOo0OOo0M16359oOooooOooo;
                            Iterator it2 = it;
                            jSONArray4.put(0, o0000o0000Var2.f16655Oo0OOOo0OO);
                            C6252o0OOo0OO c6252o0OOo0OO2 = c6252o0OOo0OO;
                            jSONArray4.put(1, (o0000o0000Var2.f16653OOoOOOoO + 999) / 1000);
                            jSONArray3.put(jSONArray4);
                            long j2 = o0000o0000Var2.f16476O00ooO00oo;
                            if (j2 > j) {
                                jSONObjectM16457O0oooO0ooo.put("$page_title", AbstractC6307ooO0OooO0O.m16675oOoOoOoO(o0000o0000Var2.f16656Oo0OoOo0Oo));
                                jSONObjectM16457O0oooO0ooo.put("$page_key", AbstractC6307ooO0OooO0O.m16675oOoOoOoO(o0000o0000Var2.f16655Oo0OOOo0OO));
                                j = j2;
                            }
                            i2++;
                            c6210OOo0OOo0M16359oOooooOooo = c6210OOo0OOo0;
                            it = it2;
                            c6252o0OOo0OO = c6252o0OOo0OO2;
                        }
                        jSONObjectM16457O0oooO0ooo.put("activites", jSONArray3);
                        jSONArray2.put(jSONObjectM16457O0oooO0ooo);
                        hashSet.add(c6252o0OOo0OO.f16488O0oooO0ooo);
                        c6210OOo0OOo0M16359oOooooOooo = c6210OOo0OOo0M16359oOooooOooo;
                    }
                }
            }
            jSONObject.put("terminate", jSONArray2);
        }
        JSONArray jSONArrayM16505OOoOOOoO = m16505OOoOOOoO(hashSet);
        if (jSONArrayM16505OOoOOOoO.length() > 0) {
            jSONObject.put("event_v3", jSONArrayM16505OOoOOOoO);
        }
        List list3 = this.f16638Oo00oOo00o;
        if (list3 != null && !list3.isEmpty()) {
            HashMap map = new HashMap();
            for (C6209OOOoOOOo c6209OOOoOOOo : this.f16638Oo00oOo00o) {
                JSONArray jSONArray5 = (JSONArray) map.get(c6209OOOoOOOo.f16535OOoOOOoO);
                if (jSONArray5 == null) {
                    jSONArray5 = new JSONArray();
                    map.put(c6209OOOoOOOo.f16535OOoOOOoO, jSONArray5);
                }
                jSONArray5.put(c6209OOOoOOOo.m16457O0oooO0ooo());
                hashSet.add(c6209OOOoOOOo.f16488O0oooO0ooo);
            }
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        this.f16646OoOO0OoOO0 = TextUtils.join(",", hashSet);
        m16456O0oOOO0oOO().debug(4, this.f16490oOOoooOOoo, "Pack success ts:{}", Long.valueOf(this.f16476O00ooO00oo));
        return jSONObject;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final JSONArray m16505OOoOOOoO(Set set) {
        C6210OOo0OOo0 c6210OOo0OOo0M16359oOooooOooo = O0OOoO0OOo.m16359oOooooOooo(this.f16486O0oOoO0oOo);
        JSONArray jSONArray = new JSONArray();
        if (c6210OOo0OOo0M16359oOooooOooo == null || !c6210OOo0OOo0M16359oOooooOooo.isBavEnabled()) {
            List<o0000o0000> list = this.f16639Oo0OOOo0OO;
            if (list != null) {
                for (o0000o0000 o0000o0000Var : list) {
                    if (o0000o0000Var.f16665OoOoOoOo) {
                        jSONArray.put(o0000o0000Var.m16457O0oooO0ooo());
                        if (set != null) {
                            set.add(o0000o0000Var.f16488O0oooO0ooo);
                        }
                    }
                }
            }
        } else if (this.f16639Oo0OOOo0OO != null && (c6210OOo0OOo0M16359oOooooOooo.getInitConfig() == null || AutoTrackEventType.a(c6210OOo0OOo0M16359oOooooOooo.getInitConfig().getAutoTrackEventType(), 2))) {
            for (o0000o0000 o0000o0000Var2 : this.f16639Oo0OOOo0OO) {
                jSONArray.put(o0000o0000Var2.m16457O0oooO0ooo());
                if (set != null) {
                    set.add(o0000o0000Var2.f16488O0oooO0ooo);
                }
            }
        }
        List list2 = this.f16637OOoOOOoO;
        if (list2 != null && !list2.isEmpty()) {
            for (C2762oOooOoOooO c2762oOooOoOooO : this.f16637OOoOOOoO) {
                jSONArray.put(c2762oOooOoOooO.m16457O0oooO0ooo());
                if (set != null) {
                    set.add(c2762oOooOoOooO.f16488O0oooO0ooo);
                }
            }
        }
        List list3 = this.f16642Oo0oOOo0oO;
        if (list3 != null && !list3.isEmpty()) {
            for (O000oO000o o000oO000o : this.f16642Oo0oOOo0oO) {
                jSONArray.put(o000oO000o.m16457O0oooO0ooo());
                if (set != null) {
                    set.add(o000oO000o.f16488O0oooO0ooo);
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public int m16506Oo00oOo00o() {
        List list;
        List list2 = this.f16640Oo0OoOo0Oo;
        int size = list2 != null ? 200 - list2.size() : 200;
        List list3 = this.f16641Oo0o0Oo0o0;
        if (list3 != null) {
            size -= list3.size();
        }
        C6210OOo0OOo0 c6210OOo0OOo0M16359oOooooOooo = O0OOoO0OOo.m16359oOooooOooo(this.f16486O0oOoO0oOo);
        return (c6210OOo0OOo0M16359oOooooOooo == null || !c6210OOo0OOo0M16359oOooooOooo.isBavEnabled() || (list = this.f16639Oo0OOOo0OO) == null) ? size : size - list.size();
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public Set m16507Oo0OOOo0OO() {
        HashSet hashSet = new HashSet();
        if (TextUtils.isEmpty(this.f16646OoOO0OoOO0)) {
            return hashSet;
        }
        hashSet.addAll(Arrays.asList(this.f16646OoOO0OoOO0.split(",")));
        return hashSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:6:0x000b, B:8:0x000f, B:9:0x0013, B:11:0x0019, B:13:0x0027, B:14:0x0029, B:18:0x0032, B:20:0x0036, B:21:0x003a, B:23:0x0040, B:25:0x004e, B:26:0x0051, B:28:0x0055, B:29:0x0059, B:31:0x005f, B:33:0x006d, B:34:0x0070, B:36:0x0074, B:37:0x0078, B:39:0x007e, B:41:0x008c), top: B:46:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:6:0x000b, B:8:0x000f, B:9:0x0013, B:11:0x0019, B:13:0x0027, B:14:0x0029, B:18:0x0032, B:20:0x0036, B:21:0x003a, B:23:0x0040, B:25:0x004e, B:26:0x0051, B:28:0x0055, B:29:0x0059, B:31:0x005f, B:33:0x006d, B:34:0x0070, B:36:0x0074, B:37:0x0078, B:39:0x007e, B:41:0x008c), top: B:46:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0055 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:6:0x000b, B:8:0x000f, B:9:0x0013, B:11:0x0019, B:13:0x0027, B:14:0x0029, B:18:0x0032, B:20:0x0036, B:21:0x003a, B:23:0x0040, B:25:0x004e, B:26:0x0051, B:28:0x0055, B:29:0x0059, B:31:0x005f, B:33:0x006d, B:34:0x0070, B:36:0x0074, B:37:0x0078, B:39:0x007e, B:41:0x008c), top: B:46:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:6:0x000b, B:8:0x000f, B:9:0x0013, B:11:0x0019, B:13:0x0027, B:14:0x0029, B:18:0x0032, B:20:0x0036, B:21:0x003a, B:23:0x0040, B:25:0x004e, B:26:0x0051, B:28:0x0055, B:29:0x0059, B:31:0x005f, B:33:0x006d, B:34:0x0070, B:36:0x0074, B:37:0x0078, B:39:0x007e, B:41:0x008c), top: B:46:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:6:0x000b, B:8:0x000f, B:9:0x0013, B:11:0x0019, B:13:0x0027, B:14:0x0029, B:18:0x0032, B:20:0x0036, B:21:0x003a, B:23:0x0040, B:25:0x004e, B:26:0x0051, B:28:0x0055, B:29:0x0059, B:31:0x005f, B:33:0x006d, B:34:0x0070, B:36:0x0074, B:37:0x0078, B:39:0x007e, B:41:0x008c), top: B:46:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008f A[ORIG_RETURN, RETURN] */
    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m16508Oo0OoOo0Oo() {
        /*
            r7 = this;
            org.json.JSONObject r0 = r7.f16645OoO0OoO0
            if (r0 != 0) goto L6
            goto L8f
        L6:
            java.lang.String r1 = "ssid"
            r0.remove(r1)
            java.util.List r0 = r7.f16640Oo0OoOo0Oo     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L32
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2f
        L13:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L32
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L2f
            o00o0Ʃo00o0శƩ.OoO0oƋOoO0oǯƋ r2 = (p186o00o0o00o0.C6227OoO0oOoO0o) r2     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = r2.f16482O0o0OO0o0O     // Catch: java.lang.Throwable -> L2f
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L13
            org.json.JSONObject r0 = r7.f16645OoO0OoO0     // Catch: java.lang.Throwable -> L2f
        L29:
            java.lang.String r2 = r2.f16482O0o0OO0o0O     // Catch: java.lang.Throwable -> L2f
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L2f
            return
        L2f:
            r0 = move-exception
            r5 = r0
            goto L90
        L32:
            java.util.List r0 = r7.f16639Oo0OOOo0OO     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L51
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2f
        L3a:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L51
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L2f
            o00o0Ʃo00o0శƩ.o0000Ơo0000ୋƠ r2 = (p186o00o0o00o0.o0000o0000) r2     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = r2.f16482O0o0OO0o0O     // Catch: java.lang.Throwable -> L2f
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L3a
            org.json.JSONObject r0 = r7.f16645OoO0OoO0     // Catch: java.lang.Throwable -> L2f
            goto L29
        L51:
            java.util.List r0 = r7.f16638Oo00oOo00o     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L70
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2f
        L59:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L70
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L2f
            o00o0Ʃo00o0శƩ.OOOoɃOOOoअɃ r2 = (p186o00o0o00o0.C6209OOOoOOOo) r2     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = r2.f16482O0o0OO0o0O     // Catch: java.lang.Throwable -> L2f
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L59
            org.json.JSONObject r0 = r7.f16645OoO0OoO0     // Catch: java.lang.Throwable -> L2f
            goto L29
        L70:
            java.util.List r0 = r7.f16637OOoOOOoO     // Catch: java.lang.Throwable -> L2f
            if (r0 == 0) goto L8f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L2f
        L78:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L2f
            if (r2 == 0) goto L8f
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L2f
            com.bytedance.bdtracker.oOooOęoOooOၑę r2 = (com.bytedance.bdtracker.C2762oOooOoOooO) r2     // Catch: java.lang.Throwable -> L2f
            java.lang.String r3 = r2.f16482O0o0OO0o0O     // Catch: java.lang.Throwable -> L2f
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L78
            org.json.JSONObject r0 = r7.f16645OoO0OoO0     // Catch: java.lang.Throwable -> L2f
            goto L29
        L8f:
            return
        L90:
            com.bytedance.applog.log.IAppLogLogger r1 = r7.m16456O0oOOO0oOO()
            java.util.List r3 = r7.f16490oOOoooOOoo
            r0 = 0
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r2 = 4
            java.lang.String r4 = "Reload ssid from event failed"
            r1.error(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6233Ooo0OOoo0O.m16508Oo0OoOo0Oo():void");
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final byte[] m16509Oo0o0Oo0o0() {
        try {
            return m16457O0oooO0ooo().toString().getBytes("UTF-8");
        } catch (Throwable th) {
            m16456O0oOOO0oOO().error(4, this.f16490oOOoooOOoo, "Convert json to bytes failed", th, new Object[0]);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:6:0x000c, B:8:0x0010, B:9:0x0014, B:11:0x001a, B:13:0x0028, B:14:0x002a, B:18:0x0033, B:20:0x0037, B:21:0x003b, B:23:0x0041, B:25:0x004f, B:26:0x0052, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:33:0x006e, B:34:0x0071, B:36:0x0075, B:37:0x0079, B:39:0x007f, B:41:0x008d), top: B:46:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:6:0x000c, B:8:0x0010, B:9:0x0014, B:11:0x001a, B:13:0x0028, B:14:0x002a, B:18:0x0033, B:20:0x0037, B:21:0x003b, B:23:0x0041, B:25:0x004f, B:26:0x0052, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:33:0x006e, B:34:0x0071, B:36:0x0075, B:37:0x0079, B:39:0x007f, B:41:0x008d), top: B:46:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:6:0x000c, B:8:0x0010, B:9:0x0014, B:11:0x001a, B:13:0x0028, B:14:0x002a, B:18:0x0033, B:20:0x0037, B:21:0x003b, B:23:0x0041, B:25:0x004f, B:26:0x0052, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:33:0x006e, B:34:0x0071, B:36:0x0075, B:37:0x0079, B:39:0x007f, B:41:0x008d), top: B:46:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:6:0x000c, B:8:0x0010, B:9:0x0014, B:11:0x001a, B:13:0x0028, B:14:0x002a, B:18:0x0033, B:20:0x0037, B:21:0x003b, B:23:0x0041, B:25:0x004f, B:26:0x0052, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:33:0x006e, B:34:0x0071, B:36:0x0075, B:37:0x0079, B:39:0x007f, B:41:0x008d), top: B:46:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0075 A[Catch: all -> 0x0030, TryCatch #0 {all -> 0x0030, blocks: (B:6:0x000c, B:8:0x0010, B:9:0x0014, B:11:0x001a, B:13:0x0028, B:14:0x002a, B:18:0x0033, B:20:0x0037, B:21:0x003b, B:23:0x0041, B:25:0x004f, B:26:0x0052, B:28:0x0056, B:29:0x005a, B:31:0x0060, B:33:0x006e, B:34:0x0071, B:36:0x0075, B:37:0x0079, B:39:0x007f, B:41:0x008d), top: B:46:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0090 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void n() {
        /*
            r7 = this;
            org.json.JSONObject r0 = r7.f16645OoO0OoO0
            if (r0 != 0) goto L6
            goto L90
        L6:
            java.lang.String r1 = "user_unique_id_type"
            r0.remove(r1)
            java.util.List r0 = r7.f16640Oo0OoOo0Oo     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L33
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L30
        L14:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L33
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L30
            o00o0Ʃo00o0శƩ.OoO0oƋOoO0oǯƋ r2 = (p186o00o0o00o0.C6227OoO0oOoO0o) r2     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = r2.f16481O0o00O0o00     // Catch: java.lang.Throwable -> L30
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L14
            org.json.JSONObject r0 = r7.f16645OoO0OoO0     // Catch: java.lang.Throwable -> L30
        L2a:
            java.lang.String r2 = r2.f16481O0o00O0o00     // Catch: java.lang.Throwable -> L30
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L30
            return
        L30:
            r0 = move-exception
            r5 = r0
            goto L91
        L33:
            java.util.List r0 = r7.f16639Oo0OOOo0OO     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L52
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L30
        L3b:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L52
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L30
            o00o0Ʃo00o0శƩ.o0000Ơo0000ୋƠ r2 = (p186o00o0o00o0.o0000o0000) r2     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = r2.f16481O0o00O0o00     // Catch: java.lang.Throwable -> L30
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L3b
            org.json.JSONObject r0 = r7.f16645OoO0OoO0     // Catch: java.lang.Throwable -> L30
            goto L2a
        L52:
            java.util.List r0 = r7.f16638Oo00oOo00o     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L71
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L30
        L5a:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L71
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L30
            o00o0Ʃo00o0శƩ.OOOoɃOOOoअɃ r2 = (p186o00o0o00o0.C6209OOOoOOOo) r2     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = r2.f16481O0o00O0o00     // Catch: java.lang.Throwable -> L30
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L5a
            org.json.JSONObject r0 = r7.f16645OoO0OoO0     // Catch: java.lang.Throwable -> L30
            goto L2a
        L71:
            java.util.List r0 = r7.f16637OOoOOOoO     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L90
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L30
        L79:
            boolean r2 = r0.hasNext()     // Catch: java.lang.Throwable -> L30
            if (r2 == 0) goto L90
            java.lang.Object r2 = r0.next()     // Catch: java.lang.Throwable -> L30
            com.bytedance.bdtracker.oOooOęoOooOၑę r2 = (com.bytedance.bdtracker.C2762oOooOoOooO) r2     // Catch: java.lang.Throwable -> L30
            java.lang.String r3 = r2.f16481O0o00O0o00     // Catch: java.lang.Throwable -> L30
            boolean r3 = p186o00o0o00o0.AbstractC6307ooO0OooO0O.m16671Ooo00Ooo00(r3)     // Catch: java.lang.Throwable -> L30
            if (r3 == 0) goto L79
            org.json.JSONObject r0 = r7.f16645OoO0OoO0     // Catch: java.lang.Throwable -> L30
            goto L2a
        L90:
            return
        L91:
            com.bytedance.applog.log.IAppLogLogger r1 = r7.m16456O0oOOO0oOO()
            java.util.List r3 = r7.f16490oOOoooOOoo
            r0 = 0
            java.lang.Object[] r6 = new java.lang.Object[r0]
            r2 = 4
            java.lang.String r4 = "Reload uuid type from event failed"
            r1.error(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p186o00o0o00o0.C6233Ooo0OOoo0O.n():void");
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    /* renamed from: oOooOęoOooOၑę */
    public int mo6949oOooOoOooO(Cursor cursor) {
        this.f16475O000oO000o = cursor.getLong(0);
        this.f16476O00ooO00oo = cursor.getLong(1);
        this.f16644OoO0oOoO0o = cursor.getBlob(2);
        this.f16643OoO0OOoO0O = cursor.getInt(3);
        this.f16485O0oOOO0oOO = cursor.getInt(4);
        this.f16486O0oOoO0oOo = cursor.getString(5);
        this.f16646OoOO0OoOO0 = cursor.getString(6);
        this.f16478O0OOoO0OOo = "";
        return 7;
    }

    @Override // p186o00o0o00o0.OO0OOO0O
    public String toString() {
        StringBuilder sb = new StringBuilder("Pack detail:");
        List list = this.f16637OOoOOOoO;
        int size = list != null ? list.size() : 0;
        List list2 = this.f16638Oo00oOo00o;
        if (list2 != null) {
            size += list2.size();
        }
        if (size > 0) {
            sb.append("\teventCount=");
            sb.append(size);
        }
        List list3 = this.f16639Oo0OOOo0OO;
        if (list3 != null && !list3.isEmpty()) {
            sb.append("\tpageCount=");
            sb.append(this.f16639Oo0OOOo0OO.size());
        }
        List list4 = this.f16640Oo0OoOo0Oo;
        if (list4 != null && !list4.isEmpty()) {
            sb.append("\tlaunchCount=");
            sb.append(this.f16640Oo0OoOo0Oo.size());
        }
        List list5 = this.f16641Oo0o0Oo0o0;
        if (list5 != null && !list5.isEmpty()) {
            sb.append("\tterminateCount=");
            sb.append(this.f16641Oo0o0Oo0o0.size());
        }
        List list6 = this.f16642Oo0oOOo0oO;
        if (list6 != null && !list6.isEmpty()) {
            sb.append("\ttraceCount=");
            sb.append(this.f16642Oo0oOOo0oO.size());
        }
        if (this.f16643OoO0OOoO0O > 0) {
            sb.append("\tfailCount=");
            sb.append(this.f16643OoO0OOoO0O);
        }
        return sb.toString();
    }
}
