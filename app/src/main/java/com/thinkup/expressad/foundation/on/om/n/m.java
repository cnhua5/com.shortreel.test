package com.thinkup.expressad.foundation.on.om.n;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class m implements Serializable {
    private InputStream m;
    private File n;
    private byte[] o;
    private long o0;
    private String om;
    private String on;
    private String oo;

    private m(String str, byte[] bArr, long j, String str2, String str3) {
        this.on = "application/octet-stream";
        this.oo = str;
        this.om = str2;
        this.o = bArr;
        this.o0 = j;
        if (str3 != null) {
            this.on = str3;
        }
    }

    public final File m() {
        return this.n;
    }

    public final InputStream n() {
        return this.m;
    }

    public final long o() {
        return this.o0;
    }

    public final byte[] o0() {
        return this.o;
    }

    public final String om() {
        return this.om;
    }

    public final String on() {
        return this.on;
    }

    public final String oo() {
        return this.oo;
    }

    private void m(String str) {
        this.om = str;
    }

    private void n(String str) {
        this.on = str;
    }

    private void o(String str) {
        this.oo = str;
    }

    public m(String str, File file, String str2, String str3) {
        this.on = "application/octet-stream";
        this.oo = str;
        this.om = str2;
        try {
            this.m = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        this.o0 = file.length();
        if (str3 != null) {
            this.on = str3;
        }
        this.n = file;
    }

    private m(InputStream inputStream, int i, String str, String str2, String str3) {
        this.oo = str;
        this.om = str2;
        this.m = inputStream;
        this.o0 = i;
        this.on = str3;
    }
}
