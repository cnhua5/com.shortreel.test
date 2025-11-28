package com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn;

import android.content.Context;
import com.bytedance.sdk.component.bh.fxn.tw;

/* loaded from: classes3.dex */
public class hm extends fxn {
    public hm(Context context, com.bytedance.sdk.component.bh.fxn.hm.kg.fxn fxnVar) {
        super(context, fxnVar);
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.gff
    public long bh() {
        return com.bytedance.sdk.component.bh.fxn.sg.fxn.kg();
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.fxn
    public byte gff() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.fxn
    public byte hm() {
        return (byte) 0;
    }

    @Override // com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.fxn, com.bytedance.sdk.component.bh.fxn.fxn.fxn.fxn.gff
    public String kg() {
        com.bytedance.sdk.component.bh.fxn.fxn.rb rbVarHm = tw.sg().hm();
        if (rbVarHm != null) {
            return rbVarHm.fxn();
        }
        return null;
    }

    public static String gff(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
