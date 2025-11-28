package com.kwai.network.a;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Objects;
import java.util.zip.GZIPInputStream;
import kotlin.text.Charsets;

/* loaded from: classes6.dex */
public class is {
    public final String a;
    public final String b;
    public String c;

    public is(@NonNull String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public String a() {
        if (this.c == null) {
            String str = this.b;
            if (str != null && str.startsWith("H4s")) {
                try {
                    byte[] bArrDecode = Base64.decode(str, 0);
                    if (bArrDecode.length > 2 && bArrDecode[0] == 31 && bArrDecode[1] == -117) {
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArrDecode));
                        byte[] bArr = new byte[4096];
                        int i = gZIPInputStream.read(bArr);
                        if (i < 0) {
                            gZIPInputStream.close();
                            str = "";
                        } else if (gZIPInputStream.available() == 0) {
                            gZIPInputStream.close();
                            str = new String(bArr, 0, i, Charsets.UTF_8);
                        } else {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
                            do {
                                byteArrayOutputStream.write(bArr, 0, i);
                                i = gZIPInputStream.read(bArr);
                            } while (i != -1);
                            String str2 = new String(byteArrayOutputStream.toByteArray(), Charsets.UTF_8);
                            byteArrayOutputStream.close();
                            gZIPInputStream.close();
                            str = str2;
                        }
                    }
                } catch (Exception unused) {
                }
            }
            this.c = str;
        }
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof is) {
            is isVar = (is) obj;
            if (Objects.equals(this.a, isVar.a) && Objects.equals(this.b, isVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.b;
        return str == null ? str.hashCode() : this.a.hashCode() ^ this.b.hashCode();
    }
}
