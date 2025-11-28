package com.bytedance.sdk.openadsdk.hm;

/* loaded from: classes4.dex */
public class hm {
    public static String fxn() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS adevent (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0 , channel INTEGER default 0)").toString();
    }

    public static String kg() {
        return "ALTER TABLE adevent ADD COLUMN encrypt INTEGER default 0";
    }
}
