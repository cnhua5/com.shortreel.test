package com.kwai.network.a;

import android.util.Log;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.ft;
import com.kwai.network.a.gs;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class et extends ft implements gs.a {
    public final gs c;
    public String d;
    public Throwable e;
    public final ConcurrentLinkedQueue<String> f;
    public final cj g;

    public class a extends cj {
        public a(String str, int i) {
            super(str, i);
        }

        @Override // com.kwai.network.a.cj, com.kwai.network.a.dj
        public Object a(aj ajVar, Object obj, Object obj2) {
            String strA = aa.a(obj);
            Log.i("CollectorPrint", strA);
            if (et.this.f != null) {
                while (et.this.f.size() > 100) {
                    et.this.f.poll();
                }
                et.this.f.add(strA);
            }
            return strA;
        }
    }

    public et(gs gsVar, int i) {
        super(i);
        this.f = new ConcurrentLinkedQueue<>();
        this.g = new a("print", 1);
        this.c = gsVar;
    }

    @Override // com.kwai.network.a.ft
    public void a(String str, String str2, HashMap<String, String> map, InputStream inputStream, ft.b bVar) throws JSONException, IOException {
        int iIndexOf = str2.indexOf(63);
        if (iIndexOf != -1) {
            str2.substring(iIndexOf);
            str2 = str2.substring(0, iIndexOf);
        }
        if ("post".equalsIgnoreCase(str) && "/load".equals(str2)) {
            try {
                String strReplaceAll = Pattern.compile("^//.*$", 8).matcher(m8.b(inputStream)).replaceAll("");
                gs gsVar = this.c;
                gsVar.a = true;
                Object objA = gsVar.a(Arrays.asList(new is("load", strReplaceAll)));
                bVar.a(200);
                bVar.a();
                bVar.write(String.valueOf(objA).getBytes(StandardCharsets.US_ASCII));
                return;
            } catch (Exception e) {
                bVar.a(400);
                bVar.a();
                PrintWriter printWriter = new PrintWriter(bVar);
                e.printStackTrace(printWriter);
                printWriter.close();
                return;
            }
        }
        if ("post".equalsIgnoreCase(str) && "/load_list".equals(str2)) {
            try {
                JSONArray jSONArray = new JSONArray(m8.b(inputStream));
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    arrayList.add(new is(jSONObject.getString("name"), jSONObject.getString("code")));
                }
                gs gsVar2 = this.c;
                gsVar2.a = true;
                Object objA2 = gsVar2.a(arrayList);
                bVar.a(200);
                bVar.a();
                bVar.write(String.valueOf(objA2).getBytes(StandardCharsets.US_ASCII));
                return;
            } catch (Exception e2) {
                bVar.a(400);
                bVar.a();
                PrintWriter printWriter2 = new PrintWriter(bVar);
                e2.printStackTrace(printWriter2);
                printWriter2.close();
                return;
            }
        }
        if ("post".equalsIgnoreCase(str) && "/eval".equals(str2)) {
            String strB = m8.b(inputStream);
            try {
                Object objA3 = zi.a(new gj(strB, 0, strB.length(), this.c.l), "eval").a(new aj(), "eval");
                bVar.a(200);
                bVar.a();
                bVar.b(String.valueOf(objA3));
                return;
            } catch (Exception e3) {
                bVar.a(400);
                bVar.a();
                PrintWriter printWriter3 = new PrintWriter(bVar);
                e3.printStackTrace(printWriter3);
                printWriter3.close();
                return;
            }
        }
        if ("/error".equals(str2)) {
            bVar.a(200);
            bVar.a();
            if (this.d != null) {
                bVar.b(this.d + "\n");
            }
            if (this.e != null) {
                PrintWriter printWriter4 = new PrintWriter(bVar);
                this.e.printStackTrace(printWriter4);
                printWriter4.close();
                return;
            }
            return;
        }
        if ("/log".equals(str2)) {
            bVar.a(200);
            bVar.a();
            Iterator<String> it = this.f.iterator();
            while (it.hasNext()) {
                bVar.b(it.next());
                bVar.b("\r\n");
            }
            return;
        }
        if ("/clearlog".equals(str2)) {
            bVar.a(200);
            bVar.a();
            Iterator<String> it2 = this.f.iterator();
            while (it2.hasNext()) {
                bVar.b(it2.next());
                bVar.b("\r\n");
            }
            this.f.clear();
            return;
        }
        if ("/code".equals(str2)) {
            bVar.a(200);
            bVar.a();
            for (is isVar : this.c.o) {
                bVar.b("// " + isVar.a + "\n\n");
                bVar.b(isVar.a());
                bVar.b("\n\n");
            }
            return;
        }
        if ("/code_list".equals(str2)) {
            bVar.a(200);
            bVar.a();
            JSONArray jSONArray2 = new JSONArray();
            for (is isVar2 : this.c.o) {
                JSONObject jSONObject2 = new JSONObject();
                f.b(jSONObject2, "name", isVar2.a);
                f.b(jSONObject2, "code", isVar2.a());
                jSONArray2.put(jSONObject2);
            }
            bVar.b(jSONArray2.toString());
            return;
        }
        if (str2.startsWith("/override/")) {
            String strSubstring = str2.substring(10);
            if ("get".equalsIgnoreCase(str)) {
                is isVar3 = gs.k().r.get(strSubstring);
                String strA = isVar3 == null ? null : isVar3.a();
                bVar.a(200);
                bVar.a();
                bVar.b(strA);
                return;
            }
            if ("post".equalsIgnoreCase(str) || "put".equalsIgnoreCase(str)) {
                gs.k().r.put(strSubstring, new is(strSubstring, m8.b(inputStream)));
            } else if (!com.thinkup.expressad.om.o.m.o0nm.equalsIgnoreCase(str)) {
                return;
            } else {
                gs.k().r.remove(strSubstring);
            }
            bVar.a(200);
            return;
        }
        try {
            if ("/".equals(str2)) {
                str2 = "/index.html";
            } else {
                int iIndexOf2 = str2.indexOf(63);
                if (iIndexOf2 != -1) {
                    str2 = str2.substring(0, iIndexOf2);
                }
            }
            File file = new File(ServiceManager.getContext().getExternalCacheDir().getAbsolutePath() + "/debugger" + str2);
            InputStream fileInputStream = file.isFile() ? new FileInputStream(file) : ServiceManager.getContext().getResources().getAssets().open("collector-debugger" + str2);
            bVar.a(200);
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = fileInputStream.read(bArr);
                if (i2 == -1) {
                    return;
                } else {
                    bVar.write(bArr, 0, i2);
                }
            }
        } catch (IOException unused) {
        }
    }
}
