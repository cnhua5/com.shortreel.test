package com.bytedance.sdk.openadsdk.rmu;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.bytedance.sdk.openadsdk.BusMonitorDependWrapper;
import com.ss.ttvideoengine.ITTVideoEngineEventSource;
import com.thinkup.core.common.o0.o;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class fxn {
    private static final long bh = System.currentTimeMillis();
    public static final long fxn = com.bytedance.sdk.openadsdk.rmu.hm.fxn.fxn();
    private static Context rb;
    private com.bytedance.sdk.openadsdk.rmu.gff.fxn gff;
    private Boolean hm;
    private kg kg;

    /* renamed from: sg, reason: collision with root package name */
    private int f20206sg = 0;
    private final ArrayList<hm> tw = new ArrayList<>();
    private Runnable jq = new Runnable() { // from class: com.bytedance.sdk.openadsdk.rmu.fxn.2
        @Override // java.lang.Runnable
        public void run() {
            fxn fxnVar = fxn.this;
            fxnVar.hm = Boolean.valueOf(fxnVar.kg.isMonitorOpen());
            if (fxn.this.hm.booleanValue()) {
                fxn fxnVar2 = fxn.this;
                fxnVar2.fxn(fxnVar2.tw);
                fxn.this.tw.clear();
            }
        }
    };
    private Runnable hie = new Runnable() { // from class: com.bytedance.sdk.openadsdk.rmu.fxn.4
        @Override // java.lang.Runnable
        public void run() {
            String str;
            String str2;
            String str3;
            String str4;
            String str5;
            String str6 = "extra";
            String str7 = "is_init";
            String str8 = "mediation";
            try {
                SQLiteDatabase sQLiteDatabaseKg = com.bytedance.sdk.openadsdk.rmu.fxn.fxn.kg();
                if (sQLiteDatabaseKg != null) {
                    String[] strArr = {"_id", "sdk_version", "scene", "start_count", "success_count", o.C0542o.o00, "rit", ITTVideoEngineEventSource.KEY_TAG, "label", "timestamp", "mediation", "is_init", "extra"};
                    try {
                        String[] strArr2 = {String.valueOf(fxn.this.kg.getOnceLogInterval() < 86400000 ? fxn.bh : fxn.fxn)};
                        int iMax = Math.max(10, fxn.this.kg.getOnceLogCount());
                        if (iMax > 100) {
                            iMax = 10;
                        }
                        Cursor cursorQuery = sQLiteDatabaseKg.query("monitor_table", strArr, "timestamp < ?", strArr2, null, null, null, String.valueOf(iMax));
                        if (cursorQuery != null) {
                            int i = iMax;
                            ArrayList arrayList = new ArrayList();
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                while (cursorQuery.moveToNext()) {
                                    ArrayList arrayList3 = arrayList;
                                    com.bytedance.sdk.openadsdk.rmu.kg.fxn fxnVar = new com.bytedance.sdk.openadsdk.rmu.kg.fxn();
                                    if (cursorQuery.getColumnIndex("_id") >= 0) {
                                        str2 = str6;
                                        str3 = str7;
                                        str4 = str8;
                                        long j = cursorQuery.getLong(cursorQuery.getColumnIndex("_id"));
                                        fxnVar.fxn(j);
                                        arrayList2.add(String.valueOf(j));
                                    } else {
                                        str2 = str6;
                                        str3 = str7;
                                        str4 = str8;
                                    }
                                    if (cursorQuery.getColumnIndex("sdk_version") >= 0) {
                                        fxnVar.fxn(cursorQuery.getString(cursorQuery.getColumnIndex("sdk_version")));
                                    }
                                    if (cursorQuery.getColumnIndex("scene") >= 0) {
                                        fxnVar.kg(cursorQuery.getString(cursorQuery.getColumnIndex("scene")));
                                    }
                                    if (cursorQuery.getColumnIndex("start_count") >= 0) {
                                        fxnVar.fxn(cursorQuery.getInt(cursorQuery.getColumnIndex("start_count")));
                                    }
                                    if (cursorQuery.getColumnIndex("success_count") >= 0) {
                                        fxnVar.kg(cursorQuery.getInt(cursorQuery.getColumnIndex("success_count")));
                                    }
                                    if (cursorQuery.getColumnIndex(o.C0542o.o00) >= 0) {
                                        fxnVar.gff(cursorQuery.getInt(cursorQuery.getColumnIndex(o.C0542o.o00)));
                                    }
                                    if (cursorQuery.getColumnIndex("rit") >= 0) {
                                        fxnVar.gff(cursorQuery.getString(cursorQuery.getColumnIndex("rit")));
                                    }
                                    if (cursorQuery.getColumnIndex(ITTVideoEngineEventSource.KEY_TAG) >= 0) {
                                        fxnVar.hm(cursorQuery.getString(cursorQuery.getColumnIndex(ITTVideoEngineEventSource.KEY_TAG)));
                                    }
                                    if (cursorQuery.getColumnIndex("label") >= 0) {
                                        fxnVar.rb(cursorQuery.getString(cursorQuery.getColumnIndex("label")));
                                    }
                                    if (cursorQuery.getColumnIndex("timestamp") >= 0) {
                                        fxnVar.kg(cursorQuery.getLong(cursorQuery.getColumnIndex("timestamp")));
                                    }
                                    String str9 = str4;
                                    if (cursorQuery.getColumnIndex(str9) >= 0) {
                                        fxnVar.bh(cursorQuery.getString(cursorQuery.getColumnIndex(str9)));
                                    }
                                    str7 = str3;
                                    if (cursorQuery.getColumnIndex(str7) >= 0) {
                                        fxnVar.hm(cursorQuery.getInt(cursorQuery.getColumnIndex(str7)));
                                    }
                                    String str10 = str2;
                                    if (cursorQuery.getColumnIndex(str10) >= 0) {
                                        str5 = str9;
                                        fxnVar.sg(cursorQuery.getString(cursorQuery.getColumnIndex(str10)));
                                    } else {
                                        str5 = str9;
                                    }
                                    arrayList3.add(fxnVar);
                                    arrayList = arrayList3;
                                    str6 = str10;
                                    str8 = str5;
                                }
                                ArrayList arrayList4 = arrayList;
                                cursorQuery.close();
                                str = "BusMonitorCenter";
                                try {
                                    Log.i(str, "exec upload ...");
                                    if (arrayList4.isEmpty()) {
                                        return;
                                    }
                                    try {
                                        fxn.this.kg.onMonitorUpload(arrayList4);
                                        SQLiteDatabase sQLiteDatabaseFxn = com.bytedance.sdk.openadsdk.rmu.fxn.fxn.fxn();
                                        if (sQLiteDatabaseFxn != null && sQLiteDatabaseFxn.isOpen()) {
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("_id IN (");
                                            for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                                                sb.append("?");
                                                if (i2 < arrayList2.size() - 1) {
                                                    sb.append(",");
                                                }
                                            }
                                            sb.append(")");
                                            sQLiteDatabaseFxn.delete("monitor_table", sb.toString(), (String[]) arrayList2.toArray(new String[0]));
                                            if (fxn.this.gff != null) {
                                                fxn.this.gff.fxn(fxn.bh);
                                            }
                                        }
                                        if (arrayList4.size() < i || fxn.this.f20206sg > 1000) {
                                            return;
                                        }
                                        fxn.this.fxn(false);
                                    } catch (Throwable th) {
                                        th = th;
                                        Log.e(str, th.getMessage());
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                str = "BusMonitorCenter";
                                Log.e(str, th.getMessage());
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                str = "BusMonitorCenter";
            }
        }
    };

    private fxn(kg kgVar) {
        try {
            this.kg = new BusMonitorDependWrapper(kgVar);
            this.gff = new com.bytedance.sdk.openadsdk.rmu.gff.fxn(kgVar.getContext());
            rb = kgVar.getContext();
        } catch (Throwable th) {
            Log.e("BusMonitorCenter", th.getMessage());
        }
    }

    public static /* synthetic */ int hm(fxn fxnVar) {
        int i = fxnVar.f20206sg;
        fxnVar.f20206sg = i + 1;
        return i;
    }

    private boolean gff() {
        if (this.hm == null) {
            kg kgVar = this.kg;
            return (kgVar == null || kgVar.getContext() == null || this.kg.getHandler() == null) ? false : true;
        }
        kg kgVar2 = this.kg;
        return (kgVar2 == null || kgVar2.getContext() == null || !this.kg.isMonitorOpen() || this.kg.getHandler() == null) ? false : true;
    }

    public static fxn fxn(kg kgVar) {
        return new fxn(kgVar);
    }

    public static Context fxn() {
        Context context = rb;
        return context != null ? context : BusMonitorDependWrapper.getReflectContext();
    }

    public void fxn(final hm hmVar) {
        if (hmVar == null || !gff()) {
            return;
        }
        this.kg.getHandler().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rmu.fxn.1
            @Override // java.lang.Runnable
            public void run() {
                fxn fxnVar = fxn.this;
                fxnVar.hm = Boolean.valueOf(fxnVar.kg.isMonitorOpen());
                if (fxn.this.hm.booleanValue()) {
                    fxn.this.tw.add(hmVar);
                    if (fxn.this.tw.size() >= 10) {
                        fxn fxnVar2 = fxn.this;
                        fxnVar2.fxn(fxnVar2.tw);
                        fxn.this.tw.clear();
                    }
                }
            }
        });
        this.kg.getHandler().removeCallbacks(this.jq);
        this.kg.getHandler().postDelayed(this.jq, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ca A[Catch: all -> 0x01ae, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01ae, blocks: (B:45:0x01aa, B:59:0x01ca), top: B:68:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void fxn(java.util.List<com.bytedance.sdk.openadsdk.rmu.hm> r27) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.rmu.fxn.fxn(java.util.List):void");
    }

    public void fxn(final boolean z) {
        kg kgVar = this.kg;
        if (kgVar == null || kgVar.getHandler() == null || this.kg.getContext() == null || this.gff == null || !this.kg.isMonitorOpen()) {
            return;
        }
        this.kg.getHandler().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.rmu.fxn.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    fxn.hm(fxn.this);
                    if (z) {
                        long jFxn = fxn.this.gff.fxn();
                        if (jFxn == 0) {
                            fxn.this.gff.fxn(System.currentTimeMillis());
                            return;
                        } else if (com.bytedance.sdk.openadsdk.rmu.hm.fxn.fxn(jFxn) && System.currentTimeMillis() - jFxn < fxn.this.kg.getUploadIntervalTime()) {
                            return;
                        }
                    }
                    if (fxn.this.kg.getHandler() != null) {
                        fxn.this.kg.getHandler().post(fxn.this.hie);
                    }
                } catch (Throwable th) {
                    Log.e("BusMonitorCenter", th.getMessage());
                }
            }
        }, Math.max(this.kg.getOnceLogInterval(), 10000));
    }
}
