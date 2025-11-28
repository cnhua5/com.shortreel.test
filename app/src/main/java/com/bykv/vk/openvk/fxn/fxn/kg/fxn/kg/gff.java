package com.bykv.vk.openvk.fxn.fxn.kg.fxn.kg;

import android.content.Context;
import com.bykv.vk.openvk.fxn.fxn.fxn.rb.fxn;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class gff {
    public static final ConcurrentHashMap<String, kg> fxn = new ConcurrentHashMap<>();

    public static synchronized void fxn(Context context, com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar, fxn.InterfaceC0125fxn interfaceC0125fxn) {
        if (gffVar == null) {
            return;
        }
        try {
            ConcurrentHashMap<String, kg> concurrentHashMap = fxn;
            kg kgVar = concurrentHashMap.get(gffVar.rmu());
            if (kgVar == null) {
                kgVar = new kg(context, gffVar);
                concurrentHashMap.put(gffVar.rmu(), kgVar);
                gffVar.bh();
                gffVar.rmu();
            }
            kgVar.fxn(interfaceC0125fxn);
            gffVar.bh();
            gffVar.rmu();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void fxn(com.bykv.vk.openvk.fxn.fxn.fxn.gff.gff gffVar) {
        try {
            kg kgVarRemove = fxn.remove(gffVar.rmu());
            if (kgVarRemove != null) {
                kgVarRemove.fxn(true);
            }
            gffVar.bh();
            gffVar.rmu();
        } catch (Throwable th) {
            throw th;
        }
    }
}
