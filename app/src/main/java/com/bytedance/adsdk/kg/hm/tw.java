package com.bytedance.adsdk.kg.hm;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.kg.mvp;
import com.thinkup.core.common.n0.o;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* loaded from: classes3.dex */
public class tw {
    private final sg fxn;
    private final bh kg;

    public tw(sg sgVar, bh bhVar) {
        this.fxn = sgVar;
        this.kg = bhVar;
    }

    private mvp<com.bytedance.adsdk.kg.sg> gff(Context context, String str, String str2) throws IOException {
        Closeable closeable = null;
        try {
            try {
                hm hmVarFxn = this.kg.fxn(str);
                if (!hmVarFxn.fxn()) {
                    mvp<com.bytedance.adsdk.kg.sg> mvpVar = new mvp<>(new IllegalArgumentException(hmVarFxn.hm()));
                    try {
                        hmVarFxn.close();
                    } catch (IOException unused) {
                    }
                    return mvpVar;
                }
                mvp<com.bytedance.adsdk.kg.sg> mvpVarFxn = fxn(context, str, hmVarFxn.kg(), hmVarFxn.gff(), str2);
                mvpVarFxn.fxn();
                try {
                    hmVarFxn.close();
                } catch (IOException unused2) {
                }
                return mvpVarFxn;
            } catch (Exception e) {
                mvp<com.bytedance.adsdk.kg.sg> mvpVar2 = new mvp<>(e);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException unused3) {
                    }
                }
                return mvpVar2;
            }
        } finally {
        }
    }

    private com.bytedance.adsdk.kg.sg kg(Context context, String str, String str2) {
        sg sgVar;
        Pair<gff, InputStream> pairFxn;
        if (str2 == null || (sgVar = this.fxn) == null || (pairFxn = sgVar.fxn(str)) == null) {
            return null;
        }
        gff gffVar = (gff) pairFxn.first;
        InputStream inputStream = (InputStream) pairFxn.second;
        mvp<com.bytedance.adsdk.kg.sg> mvpVarFxn = gffVar == gff.ZIP ? com.bytedance.adsdk.kg.tw.fxn(context, new ZipInputStream(inputStream), str2) : com.bytedance.adsdk.kg.tw.kg(inputStream, str2);
        if (mvpVarFxn.fxn() != null) {
            return mvpVarFxn.fxn();
        }
        return null;
    }

    public mvp<com.bytedance.adsdk.kg.sg> fxn(Context context, String str, String str2) {
        com.bytedance.adsdk.kg.sg sgVarKg = kg(context, str, str2);
        return sgVarKg != null ? new mvp<>(sgVarKg) : gff(context, str, str2);
    }

    private mvp<com.bytedance.adsdk.kg.sg> fxn(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        mvp<com.bytedance.adsdk.kg.sg> mvpVarFxn;
        gff gffVar;
        sg sgVar;
        if (str2 == null) {
            str2 = o.o0o;
        }
        if (!str2.contains("application/zip") && !str2.contains("application/x-zip") && !str2.contains("application/x-zip-compressed") && !str.split("\\?")[0].endsWith(".lottie")) {
            gffVar = gff.JSON;
            mvpVarFxn = fxn(str, inputStream, str3);
        } else {
            gff gffVar2 = gff.ZIP;
            mvpVarFxn = fxn(context, str, inputStream, str3);
            gffVar = gffVar2;
        }
        if (str3 != null && mvpVarFxn.fxn() != null && (sgVar = this.fxn) != null) {
            sgVar.fxn(str, gffVar);
        }
        return mvpVarFxn;
    }

    private mvp<com.bytedance.adsdk.kg.sg> fxn(Context context, String str, InputStream inputStream, String str2) throws IOException {
        sg sgVar;
        if (str2 != null && (sgVar = this.fxn) != null) {
            return com.bytedance.adsdk.kg.tw.fxn(context, new ZipInputStream(new FileInputStream(sgVar.fxn(str, inputStream, gff.ZIP))), str);
        }
        return com.bytedance.adsdk.kg.tw.fxn(context, new ZipInputStream(inputStream), (String) null);
    }

    private mvp<com.bytedance.adsdk.kg.sg> fxn(String str, InputStream inputStream, String str2) throws IOException {
        sg sgVar;
        if (str2 != null && (sgVar = this.fxn) != null) {
            return com.bytedance.adsdk.kg.tw.kg(new FileInputStream(sgVar.fxn(str, inputStream, gff.JSON).getAbsolutePath()), str);
        }
        return com.bytedance.adsdk.kg.tw.kg(inputStream, (String) null);
    }
}
