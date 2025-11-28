package com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.bh.fxn.tw;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class sg extends gff {
    protected List<String> fxn;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn gff;

    public sg(Context context, com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar) {
        super(context);
        this.fxn = new ArrayList();
        this.gff = fxnVar;
        if (fxnVar == null) {
            this.gff = com.bytedance.sdk.component.bh.fxn.hm.kg.fxn.gff();
        }
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.gff
    public long bh() {
        return com.bytedance.sdk.component.bh.fxn.sg.fxn.kg();
    }

    public byte fxn() {
        return (byte) 1;
    }

    public byte gff() {
        return (byte) 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0023 A[EXC_TOP_SPLITTER, PHI: r0 r1
  0x0023: PHI (r0v2 int) = (r0v0 int), (r0v6 int) binds: [B:31:0x0028, B:27:0x0021] A[DONT_GENERATE, DONT_INLINE]
  0x0023: PHI (r1v2 android.database.Cursor) = (r1v1 android.database.Cursor), (r1v4 android.database.Cursor) binds: [B:31:0x0028, B:27:0x0021] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int hm() {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.rb()     // Catch: java.lang.Throwable -> L27
            java.lang.String r2 = r9.kg()     // Catch: java.lang.Throwable -> L27
            java.lang.String r3 = "count(1)"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L27
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L21
            r1.moveToFirst()     // Catch: java.lang.Throwable -> L28
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L28
        L21:
            if (r1 == 0) goto L2b
        L23:
            r1.close()     // Catch: java.lang.Exception -> L2b
            goto L2b
        L27:
            r1 = 0
        L28:
            if (r1 == 0) goto L2b
            goto L23
        L2b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.sg.hm():int");
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.gff
    public String kg() {
        return tw.sg().hm().hm();
    }

    public static String gff(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.bh.fxn.hm.fxn> fxn(int i, String str) {
        long jFxn = com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn(i, rb());
        if (jFxn <= 0) {
            jFxn = 1;
        } else if (jFxn > 100) {
            jFxn = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.fxn.clear();
        Cursor cursorFxn = com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(rb(), kg(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + jFxn);
        if (cursorFxn != null) {
            while (cursorFxn.moveToNext()) {
                try {
                    try {
                        String string = cursorFxn.getString(cursorFxn.getColumnIndex("id"));
                        String string2 = cursorFxn.getString(cursorFxn.getColumnIndex("value"));
                        if (cursorFxn.getInt(cursorFxn.getColumnIndex("encrypt")) == 1) {
                            string2 = tw.sg().xdg().fxn(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.fxn.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            com.bytedance.sdk.component.bh.fxn.hm.fxn.fxn fxnVar = new com.bytedance.sdk.component.bh.fxn.hm.fxn.fxn(string, new JSONObject(string2));
                            fxnVar.kg(gff());
                            fxnVar.fxn(fxn());
                            arrayList.add(fxnVar);
                        }
                    } catch (Throwable unused) {
                    }
                } finally {
                }
            }
            try {
                cursorFxn.close();
                if (!this.fxn.isEmpty()) {
                    fxn(this.fxn);
                    this.fxn.clear();
                }
            } catch (Exception unused2) {
            }
        }
        return arrayList;
    }

    public List<com.bytedance.sdk.component.bh.fxn.hm.fxn> kg(String str) {
        com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar = this.gff;
        return fxnVar == null ? new ArrayList() : fxn(fxnVar.kg(), str);
    }

    public void kg(List<com.bytedance.sdk.component.bh.fxn.hm.fxn> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.bh.fxn.hm.fxn fxnVar : list) {
            linkedList.add(fxnVar.gff());
            com.bytedance.sdk.component.bh.fxn.gff.fxn.hie(fxnVar);
        }
        kg();
        linkedList.size();
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(rb(), "DELETE FROM " + kg() + " WHERE " + fxn("id", linkedList, 1000, true));
        gff(linkedList);
    }

    private void kg(int i, long j) {
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(rb(), kg(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
    }

    public void fxn(List<String> list) {
        kg();
        list.size();
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(rb(), "DELETE FROM " + kg() + " WHERE " + fxn("id", list, 1000, true));
        com.bytedance.sdk.component.bh.fxn.gff.kg.fxn(com.bytedance.sdk.component.bh.fxn.kg.hm.hm.ln(), list.size());
        gff(list);
    }

    public void fxn(int i, long j) {
        kg(i, j);
    }

    public boolean fxn(int i) {
        return this.gff != null && hm() >= this.gff.fxn();
    }

    private static String fxn(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int iMin = Math.min(i, 1000);
        int size = list.size();
        if (size % iMin == 0) {
            i2 = size / iMin;
        } else {
            i2 = (size / iMin) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMin;
            String strFxn = fxn(TextUtils.join("','", list.subList(i4, Math.min(i4 + iMin, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(strFxn);
            sb.append("')");
        }
        return fxn(sb.toString(), str + str2 + "('')");
    }

    private static String fxn(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
