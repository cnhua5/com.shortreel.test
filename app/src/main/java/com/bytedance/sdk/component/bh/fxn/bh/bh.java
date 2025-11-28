package com.bytedance.sdk.component.bh.fxn.bh;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategy;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class bh implements rb {
    private Context fxn;

    public bh(Context context) {
        this.fxn = context;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.bh.rb
    public List<hm> fxn() {
        LinkedList linkedList = new LinkedList();
        Cursor cursorFxn = com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(this.fxn, "trackurl", null, null, null, null, null, null);
        if (cursorFxn != null) {
            while (cursorFxn.moveToNext()) {
                try {
                    try {
                        String string = cursorFxn.getString(cursorFxn.getColumnIndex("id"));
                        String string2 = cursorFxn.getString(cursorFxn.getColumnIndex("url"));
                        boolean z = cursorFxn.getInt(cursorFxn.getColumnIndex("replaceholder")) > 0;
                        int i = cursorFxn.getInt(cursorFxn.getColumnIndex("retry"));
                        int i2 = cursorFxn.getInt(cursorFxn.getColumnIndex(TTVideoEngineInterface.PLAY_API_KEY_URLTYPE));
                        String string3 = cursorFxn.getString(cursorFxn.getColumnIndex("ad_id"));
                        String string4 = cursorFxn.getString(cursorFxn.getColumnIndex(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE));
                        String string5 = cursorFxn.getString(cursorFxn.getColumnIndex("error_msg"));
                        hm hmVar = new hm(string, string2, z, i2, string3);
                        hmVar.fxn(i);
                        if (!TextUtils.isEmpty(string4)) {
                            hmVar.fxn(string4);
                        }
                        if (!TextUtils.isEmpty(string5)) {
                            hmVar.kg(string5);
                        }
                        linkedList.add(hmVar);
                    } finally {
                        cursorFxn.close();
                    }
                } catch (Throwable unused) {
                }
            }
            return linkedList;
        }
        return linkedList;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.bh.rb
    public void gff(hm hmVar) {
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(this.fxn, "trackurl", "id=?", new String[]{hmVar.fxn()});
    }

    @Override // com.bytedance.sdk.component.bh.fxn.bh.rb
    public void kg(hm hmVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", hmVar.fxn());
        contentValues.put("url", hmVar.kg());
        contentValues.put("replaceholder", Integer.valueOf(hmVar.gff() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(hmVar.hm()));
        contentValues.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, hmVar.sg());
        contentValues.put("error_msg", hmVar.jq());
        contentValues.put(TTVideoEngineInterface.PLAY_API_KEY_URLTYPE, Integer.valueOf(hmVar.rb()));
        contentValues.put("ad_id", hmVar.bh());
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(this.fxn, "trackurl", contentValues, "id=?", new String[]{hmVar.fxn()});
    }

    public static String kg() {
        return "CREATE TABLE IF NOT EXISTS trackurl (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,url TEXT ,replaceholder INTEGER default 0, retry INTEGER default 0)";
    }

    @Override // com.bytedance.sdk.component.bh.fxn.bh.rb
    public hm fxn(String str) {
        Cursor cursorFxn = com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(this.fxn, "trackurl", null, "id=?", new String[]{str}, null, null, null);
        if (cursorFxn != null && cursorFxn.moveToFirst()) {
            try {
                String string = cursorFxn.getString(cursorFxn.getColumnIndex("id"));
                String string2 = cursorFxn.getString(cursorFxn.getColumnIndex("url"));
                boolean z = cursorFxn.getInt(cursorFxn.getColumnIndex("replaceholder")) > 0;
                int i = cursorFxn.getInt(cursorFxn.getColumnIndex("retry"));
                int i2 = cursorFxn.getInt(cursorFxn.getColumnIndex(TTVideoEngineInterface.PLAY_API_KEY_URLTYPE));
                String string3 = cursorFxn.getString(cursorFxn.getColumnIndex("ad_id"));
                String string4 = cursorFxn.getString(cursorFxn.getColumnIndex(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE));
                String string5 = cursorFxn.getString(cursorFxn.getColumnIndex("error_msg"));
                hm hmVar = new hm(string, string2, z, i2, string3);
                hmVar.fxn(i);
                if (!TextUtils.isEmpty(string4)) {
                    hmVar.fxn(string4);
                }
                if (!TextUtils.isEmpty(string5)) {
                    hmVar.kg(string5);
                }
                return hmVar;
            } catch (Throwable th) {
                try {
                    th.getMessage();
                    cursorFxn.close();
                    cursorFxn = null;
                } finally {
                    cursorFxn.close();
                }
            }
        }
        if (cursorFxn != null) {
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.bh.rb
    public void fxn(hm hmVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", hmVar.fxn());
        contentValues.put("url", hmVar.kg());
        contentValues.put("replaceholder", Integer.valueOf(hmVar.gff() ? 1 : 0));
        contentValues.put("retry", Integer.valueOf(hmVar.hm()));
        contentValues.put(TTVideoEngineInterface.PLAY_API_KEY_URLTYPE, Integer.valueOf(hmVar.rb()));
        contentValues.put("ad_id", hmVar.bh());
        contentValues.put(GearStrategy.GEAR_STRATEGY_KEY_ERROR_CODE, hmVar.sg());
        contentValues.put("error_msg", hmVar.jq());
        com.bytedance.sdk.component.bh.fxn.fxn.fxn.gff.fxn(this.fxn, "trackurl", contentValues);
    }
}
