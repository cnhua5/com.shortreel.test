package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class yp implements gn {

    @NonNull
    public final List<gn> a;

    public yp(@NonNull bo boVar, @NonNull gn gnVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new eq(boVar));
        arrayList.add(new zp(boVar));
        arrayList.add(gnVar);
    }

    @Override // com.kwai.network.a.gn
    @NonNull
    public String a(@NonNull String str) {
        Iterator<gn> it = this.a.iterator();
        String strA = "";
        while (it.hasNext()) {
            strA = it.next().a(str);
            if (!TextUtils.isEmpty(strA)) {
                break;
            }
        }
        return strA;
    }
}
