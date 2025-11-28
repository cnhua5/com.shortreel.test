package com.thinkup.core.common.o0;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.o0.m;
import com.thinkup.core.common.o0.m0;
import com.thinkup.core.common.o0.mm;
import com.thinkup.core.common.o0.mn;
import com.thinkup.core.common.o0.mo;
import com.thinkup.core.common.o0.n0;
import com.thinkup.core.common.o0.nm;
import com.thinkup.core.common.o0.nn;
import com.thinkup.core.common.o0.o;
import com.thinkup.core.common.o0.o00;
import com.thinkup.core.common.o0.o0m;
import com.thinkup.core.common.o0.o0o;
import com.thinkup.core.common.o0.om;
import com.thinkup.core.common.o0.on;
import com.thinkup.core.n.m.oo;

/* loaded from: classes7.dex */
public class oo extends o0 {
    private static oo o;

    private oo(Context context) {
        super(context);
    }

    public static oo o(Context context) {
        if (o == null) {
            synchronized (oo.class) {
                try {
                    if (o == null) {
                        o = new oo(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o;
    }

    private void oo(SQLiteDatabase sQLiteDatabase) throws SQLException {
        o0(sQLiteDatabase);
        n(sQLiteDatabase);
    }

    @Override // com.thinkup.core.common.o0.o0
    public final void m(SQLiteDatabase sQLiteDatabase) throws SQLException {
        o0(sQLiteDatabase);
        n(sQLiteDatabase);
    }

    @Override // com.thinkup.core.common.o0.o0
    public final String n() {
        return "thinkup.db";
    }

    @Override // com.thinkup.core.common.o0.o0
    public final int o0() {
        return 20;
    }

    private void n(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL(om.o.om);
            sQLiteDatabase.execSQL(mn.o.mo);
            o(sQLiteDatabase, 3, 20);
            o0n.m().on();
            String str = com.thinkup.core.common.n.mo.o;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static void o0(SQLiteDatabase sQLiteDatabase) throws SQLException {
        try {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'sdkconfig'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'request_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'placement_ad_impression'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_action_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_data_cache'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'dsp_offer_show_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'dsp_offer_install_record'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'inspect_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'video_res_cache_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'notice_url_fail_info'");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'user_value_placement'");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.thinkup.core.common.o0.o0
    public final void o(SQLiteDatabase sQLiteDatabase) {
        n(sQLiteDatabase);
    }

    @Override // com.thinkup.core.common.o0.o0
    public final void o(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        for (int i3 = i; i3 < i2; i3++) {
            switch (i3) {
                case 1:
                case 2:
                    o0(sQLiteDatabase);
                    n(sQLiteDatabase);
                    break;
                case 3:
                    sQLiteDatabase.execSQL(o0o.o.mm);
                    break;
                case 4:
                    sQLiteDatabase.execSQL(nn.o.m0);
                    sQLiteDatabase.execSQL(o00.o.mm);
                    break;
                case 5:
                    sQLiteDatabase.execSQL(mo.o.m0);
                    sQLiteDatabase.execSQL(m0.o.om);
                    break;
                case 6:
                    sQLiteDatabase.execSQL(n0.o.on);
                    break;
                case 7:
                    sQLiteDatabase.execSQL(o0m.o.m0);
                    break;
                case 8:
                    sQLiteDatabase.execSQL(nm.m.mo);
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'request_info'");
                    sQLiteDatabase.execSQL(mn.o.mo);
                    break;
                case 9:
                    sQLiteDatabase.execSQL(oo.o.n0);
                    break;
                case 10:
                    try {
                        sQLiteDatabase.execSQL(oo.o.n0);
                    } catch (Throwable unused) {
                    }
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_data_cache'");
                    sQLiteDatabase.execSQL(o00.o.mm);
                    break;
                case 11:
                    sQLiteDatabase.execSQL(oo.o.no);
                    sQLiteDatabase.execSQL(oo.o.nm);
                    break;
                case 12:
                    try {
                        sQLiteDatabase.execSQL(on.o.mmo);
                        break;
                    } catch (Throwable th) {
                        th.getMessage();
                        break;
                    }
                case 13:
                    try {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS 'offer_data_cache'");
                        sQLiteDatabase.execSQL(o00.o.mm);
                        break;
                    } catch (SQLException e) {
                        e.getMessage();
                        break;
                    }
                case 14:
                    try {
                        sQLiteDatabase.execSQL(n0.o.m0);
                        break;
                    } catch (Throwable th2) {
                        th2.getMessage();
                        break;
                    }
                case 15:
                    if (i == 15) {
                        try {
                            sQLiteDatabase.execSQL(n0.o.mo);
                            break;
                        } catch (Throwable th3) {
                            th3.getMessage();
                            break;
                        }
                    } else {
                        break;
                    }
                case 16:
                    try {
                        sQLiteDatabase.execSQL(mm.o.on);
                        sQLiteDatabase.execSQL(mm.o.m0);
                        sQLiteDatabase.execSQL(mm.o.mo);
                        sQLiteDatabase.execSQL(mm.o.mm);
                        sQLiteDatabase.execSQL(mm.o.mn);
                        sQLiteDatabase.execSQL(mm.o.n0);
                        break;
                    } catch (Throwable th4) {
                        th4.getMessage();
                        break;
                    }
                case 17:
                    try {
                        sQLiteDatabase.execSQL(m.o.m0);
                        break;
                    } catch (Throwable unused2) {
                        break;
                    }
                case 18:
                    try {
                        sQLiteDatabase.execSQL(o.C0542o.o0m);
                        break;
                    } catch (Throwable th5) {
                        th5.getMessage();
                        break;
                    }
                case 19:
                    try {
                        sQLiteDatabase.execSQL(o.C0542o.o0n);
                        sQLiteDatabase.execSQL(o.C0542o.oo0);
                        sQLiteDatabase.execSQL(o.C0542o.ooo);
                        break;
                    } catch (Throwable th6) {
                        th6.getMessage();
                        break;
                    }
            }
        }
    }
}
