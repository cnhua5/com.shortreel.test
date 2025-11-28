package p325ooo0ooo0;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p153OooOOOooOO.O0Oo0O0Oo0;
import p185o00Oo00O.O0O0oO0O0o;

/* renamed from: ooo0ɴooo0นɴ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes5.dex */
public class O00ooO00oo {

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final Charset f19154oOooooOooo = Charset.forName("UTF-8");

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final O0O0oO0O0o f19155oOooOoOooO;

    /* renamed from: ooo0ɴooo0นɴ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO extends JSONObject {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ String f19156oOooOoOooO;

        public oOooOoOooO(String str) throws JSONException {
            this.f19156oOooOoOooO = str;
            put("userId", str);
        }
    }

    public O00ooO00oo(O0O0oO0O0o o0O0oO0O0o) {
        this.f19155oOooOoOooO = o0O0oO0O0o;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static Map m19084O000oO000o(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m19091O0oOoO0oOo(jSONObject, next));
        }
        return map;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static List m19085O00ooO00oo(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.getString(i);
            try {
                arrayList.add(O0Oo0O0Oo0.m19135oOooOoOooO(string));
            } catch (Exception e) {
                p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Failed de-serializing rollouts state. " + string, e);
            }
        }
        return arrayList;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m19086O0OOoO0OOo(Map map) {
        return new JSONObject(map).toString();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static String m19087O0o0OO0o0O(List list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            try {
                jSONArray.put(new JSONObject(O0Oo0O0Oo0.f19182oOooOoOooO.mo16895oOooooOooo(list.get(i))));
            } catch (JSONException e) {
                p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Exception parsing rollout assignment!", e);
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static void m19088O0o0oO0o0o(File file) {
        if (file.exists() && file.delete()) {
            p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18595O0O0oO0O0o("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static void m19089O0oO0O0oO0(File file, String str) {
        if (file.exists() && file.delete()) {
            p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18595O0O0oO0O0o(String.format("Deleted corrupt file: %s\nReason: %s", file.getAbsolutePath(), str));
        }
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static String m19090O0oOOO0oOO(String str) {
        return new oOooOoOooO(str).toString();
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static String m19091O0oOoO0oOo(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final String m19092O0O0oO0O0o(String str) {
        return m19091O0oOoO0oOo(new JSONObject(str), "userId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Map m19093O0Oo0O0Oo0(String str, boolean z) throws Throwable {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        File fileM19102oOooOoOooO = z ? m19102oOooOoOooO(str) : m19103oOooooOooo(str);
        if (!fileM19102oOooOoOooO.exists() || fileM19102oOooOoOooO.length() == 0) {
            m19089O0oO0O0oO0(fileM19102oOooOoOooO, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_MAP;
        }
        try {
            try {
                fileInputStream = new FileInputStream(fileM19102oOooOoOooO);
            } catch (Exception e2) {
                fileInputStream = null;
                e = e2;
            } catch (Throwable th2) {
                ?? r1 = 0;
                th = th2;
                O0Oo0O0Oo0.m3733O00ooO00oo(r1, "Failed to close user metadata file.");
                throw th;
            }
            try {
                Map mapM19084O000oO000o = m19084O000oO000o(O0Oo0O0Oo0.m3755OoO0OoO0(fileInputStream));
                O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream, "Failed to close user metadata file.");
                return mapM19084O000oO000o;
            } catch (Exception e3) {
                e = e3;
                p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Error deserializing user metadata.", e);
                m19088O0o0oO0o0o(fileM19102oOooOoOooO);
                O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream, "Failed to close user metadata file.");
                return Collections.EMPTY_MAP;
            }
        } catch (Throwable th3) {
            th = th3;
            O0Oo0O0Oo0.m3733O00ooO00oo(r1, "Failed to close user metadata file.");
            throw th;
        }
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public List m19094O0OooO0Ooo(String str) throws Throwable {
        File fileM19101oOoOoOoO = m19101oOoOoOoO(str);
        if (!fileM19101oOoOoOoO.exists() || fileM19101oOoOoOoO.length() == 0) {
            m19089O0oO0O0oO0(fileM19101oOoOoOoO, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_LIST;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileM19101oOoOoOoO);
                try {
                    List listM19085O00ooO00oo = m19085O00ooO00oo(O0Oo0O0Oo0.m3755OoO0OoO0(fileInputStream2));
                    p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Loaded rollouts state:\n" + listM19085O00ooO00oo + "\nfor session " + str);
                    O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream2, "Failed to close rollouts state file.");
                    return listM19085O00ooO00oo;
                } catch (Exception e) {
                    e = e;
                    fileInputStream = fileInputStream2;
                    p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Error deserializing rollouts state.", e);
                    m19088O0o0oO0o0o(fileM19101oOoOoOoO);
                    O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream, "Failed to close rollouts state file.");
                    return Collections.EMPTY_LIST;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream, "Failed to close rollouts state file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public String m19095O0o00O0o00(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileM19100oOOoooOOoo = m19100oOOoooOOoo(str);
        FileInputStream fileInputStream2 = null;
        if (!fileM19100oOOoooOOoo.exists() || fileM19100oOOoooOOoo.length() == 0) {
            p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("No userId set for session " + str);
            m19088O0o0oO0o0o(fileM19100oOOoooOOoo);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileM19100oOOoooOOoo);
        } catch (Exception e) {
            e = e;
            fileInputStream = null;
        } catch (Throwable th) {
            th = th;
            O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
        try {
            try {
                String strM19092O0O0oO0O0o = m19092O0O0oO0O0o(O0Oo0O0Oo0.m3755OoO0OoO0(fileInputStream));
                p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Loaded userId " + strM19092O0O0oO0O0o + " for session " + str);
                O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream, "Failed to close user metadata file.");
                return strM19092O0O0oO0O0o;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Error deserializing user metadata.", e);
            m19088O0o0oO0o0o(fileM19100oOOoooOOoo);
            O0Oo0O0Oo0.m3733O00ooO00oo(fileInputStream, "Failed to close user metadata file.");
            return null;
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public void m19096O0oo0O0oo0(String str, Map map) throws Throwable {
        m19098O0ooO0oo(str, map, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public void m19097O0oooO0ooo(String str, List list) throws Throwable {
        Throwable th;
        BufferedWriter bufferedWriter;
        Exception e;
        String strM19087O0o0OO0o0O;
        File fileM19101oOoOoOoO = m19101oOoOoOoO(str);
        ?? IsEmpty = list.isEmpty();
        if (IsEmpty != 0) {
            m19089O0oO0O0oO0(fileM19101oOoOoOoO, "Rollout state is empty for session: " + str);
            return;
        }
        try {
            try {
                strM19087O0o0OO0o0O = m19087O0o0OO0o0O(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM19101oOoOoOoO), f19154oOooooOooo));
            } catch (Exception e2) {
                bufferedWriter = null;
                e = e2;
            } catch (Throwable th2) {
                IsEmpty = 0;
                th = th2;
                O0Oo0O0Oo0.m3733O00ooO00oo(IsEmpty, "Failed to close rollouts state file.");
                throw th;
            }
            try {
                bufferedWriter.write(strM19087O0o0OO0o0O);
                bufferedWriter.flush();
                O0Oo0O0Oo0.m3733O00ooO00oo(bufferedWriter, "Failed to close rollouts state file.");
            } catch (Exception e3) {
                e = e3;
                p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Error serializing rollouts state.", e);
                m19088O0o0oO0o0o(fileM19101oOoOoOoO);
                O0Oo0O0Oo0.m3733O00ooO00oo(bufferedWriter, "Failed to close rollouts state file.");
            }
        } catch (Throwable th3) {
            th = th3;
            O0Oo0O0Oo0.m3733O00ooO00oo(IsEmpty, "Failed to close rollouts state file.");
            throw th;
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public void m19098O0ooO0oo(String str, Map map, boolean z) throws Throwable {
        File fileM19102oOooOoOooO = z ? m19102oOooOoOooO(str) : m19103oOooooOooo(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM19086O0OOoO0OOo = m19086O0OOoO0OOo(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM19102oOooOoOooO), f19154oOooooOooo));
                try {
                    bufferedWriter2.write(strM19086O0OOoO0OOo);
                    bufferedWriter2.flush();
                    O0Oo0O0Oo0.m3733O00ooO00oo(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Error serializing key/value metadata.", e);
                    m19088O0o0oO0o0o(fileM19102oOooOoOooO);
                    O0Oo0O0Oo0.m3733O00ooO00oo(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    O0Oo0O0Oo0.m3733O00ooO00oo(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public void m19099OOOoOOOo(String str, String str2) throws Throwable {
        File fileM19100oOOoooOOoo = m19100oOOoooOOoo(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strM19090O0oOOO0oOO = m19090O0oOOO0oOO(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileM19100oOOoooOOoo), f19154oOooooOooo));
                try {
                    bufferedWriter2.write(strM19090O0oOOO0oOO);
                    bufferedWriter2.flush();
                    O0Oo0O0Oo0.m3733O00ooO00oo(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e) {
                    e = e;
                    bufferedWriter = bufferedWriter2;
                    p303oo0ooo0o.O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Error serializing user metadata.", e);
                    O0Oo0O0Oo0.m3733O00ooO00oo(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    O0Oo0O0Oo0.m3733O00ooO00oo(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public File m19100oOOoooOOoo(String str) {
        return this.f19155oOooOoOooO.m16337O0oo0O0oo0(str, "user-data");
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public File m19101oOoOoOoO(String str) {
        return this.f19155oOooOoOooO.m16337O0oo0O0oo0(str, "rollouts-state");
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public File m19102oOooOoOooO(String str) {
        return this.f19155oOooOoOooO.m16337O0oo0O0oo0(str, "internal-keys");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public File m19103oOooooOooo(String str) {
        return this.f19155oOooOoOooO.m16337O0oo0O0oo0(str, "keys");
    }
}
