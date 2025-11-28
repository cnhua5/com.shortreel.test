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
public class fxn extends gff {
    protected List<String> fxn;
    private final Context gff;
    private com.bytedance.sdk.component.bh.fxn.hm.kg.fxn hm;

    public fxn(Context context, com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar) {
        super(context);
        this.fxn = new ArrayList();
        this.gff = context;
        this.hm = fxnVar;
        if (fxnVar == null) {
            this.hm = com.bytedance.sdk.component.bh.fxn.hm.kg.fxn.gff();
        }
    }

    public int fxn() {
        Cursor cursorFxn = null;
        int i = 0;
        try {
            cursorFxn = com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(rb(), kg(), new String[]{"count(1)"}, null, null, null, null, null);
            if (cursorFxn != null) {
                cursorFxn.moveToFirst();
                i = cursorFxn.getInt(0);
            }
        } catch (Exception unused) {
            if (cursorFxn != null) {
            }
        } catch (Throwable th) {
            if (cursorFxn != null) {
                try {
                    cursorFxn.close();
                } catch (Exception unused2) {
                }
            }
            throw th;
        }
        if (cursorFxn != null) {
            try {
                cursorFxn.close();
            } catch (Exception unused3) {
            }
        }
        return i;
    }

    public byte gff() {
        return (byte) 2;
    }

    public byte hm() {
        return (byte) 0;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.gff
    public String kg() {
        com.bytedance.sdk.component.bh.fxn.fxn.rb rbVarHm = tw.sg().hm();
        if (rbVarHm != null) {
            return rbVarHm.kg();
        }
        return null;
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

    public List<com.bytedance.sdk.component.bh.fxn.hm.fxn> fxn(int i, String str) {
        String str2;
        String[] strArr;
        String str3;
        byte b;
        Cursor cursorFxn;
        long jFxn = com.bytedance.sdk.component.bh.fxn.kg.fxn.fxn(i, rb());
        kg();
        if (jFxn <= 0) {
            jFxn = 1;
        } else if (jFxn > 100) {
            jFxn = 100;
        }
        String str4 = str + " DESC limit " + jFxn;
        ArrayList arrayList = new ArrayList();
        this.fxn.clear();
        long jRmu = tw.sg().rmu();
        if (jRmu > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - jRmu)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.bh.fxn.gff.fxn.hm() && hm() == 3) {
            str3 = "id";
            b = 3;
            cursorFxn = com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(rb(), kg(), new String[]{"id", "value", "encrypt", "channel"}, str2, strArr, null, null, str4);
        } else {
            str3 = "id";
            b = 3;
            cursorFxn = com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(rb(), kg(), new String[]{str3, "value", "encrypt"}, str2, strArr, null, null, str4);
        }
        Cursor cursor = cursorFxn;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.bh.fxn.rb rbVarXdg = tw.sg().xdg();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex("value"));
                        int i2 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i3 = (com.bytedance.sdk.component.bh.fxn.gff.fxn.hm() && hm() == b) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        if (i2 == 1) {
                            try {
                                string2 = rbVarXdg.fxn(string2);
                            } catch (Throwable th) {
                                th = th;
                                th.getMessage();
                            }
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.fxn.add(string);
                        } else {
                            if (arrayList.size() > 100) {
                                break;
                            }
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.bh.fxn.hm.fxn.fxn fxnVar = new com.bytedance.sdk.component.bh.fxn.hm.fxn.fxn(string, jSONObject);
                            fxnVar.fxn(hm());
                            fxnVar.kg(gff());
                            if (com.bytedance.sdk.component.bh.fxn.gff.fxn.hm() && hm() == b) {
                                fxnVar.fxn(i3);
                            }
                            com.bytedance.sdk.component.bh.fxn.gff.fxn.fxn(jSONObject, fxnVar);
                            arrayList.add(fxnVar);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            } finally {
                try {
                    cursor.close();
                    if (!this.fxn.isEmpty()) {
                        fxn(this.fxn);
                        this.fxn.clear();
                    }
                } catch (Exception unused) {
                }
            }
        }
        kg();
        arrayList.size();
        return arrayList;
    }

    private void kg(int i, long j) {
        if (j > 0 || i > 0) {
            com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(rb(), kg(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
            kg();
        }
    }

    public static String kg(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.bh.fxn.hm.fxn> fxn(String str) {
        com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar = this.hm;
        if (fxnVar == null) {
            return new ArrayList();
        }
        return fxn(fxnVar.kg(), str);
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
        if (this.hm == null) {
            return false;
        }
        int iFxn = fxn();
        int iFxn2 = this.hm.fxn();
        kg();
        return (com.bytedance.sdk.component.bh.fxn.gff.fxn.gff() && (i == 1 || i == 2)) ? iFxn > 0 : iFxn >= iFxn2;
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
