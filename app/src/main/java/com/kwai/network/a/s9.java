package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwai.network.library.crash.model.message.AnrExceptionMessage;
import com.kwai.network.library.crash.model.message.ExceptionMessage;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class s9 extends u9 {
    /* JADX WARN: Removed duplicated region for block: B:128:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.kwai.network.library.crash.model.message.AnrExceptionMessage r10, java.io.File r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.s9.a(com.kwai.network.library.crash.model.message.AnrExceptionMessage, java.io.File):void");
    }

    @Override // com.kwai.network.a.u9
    public ExceptionMessage a(@NonNull File file, File file2, File file3, String str) throws Throwable {
        String strG;
        v9 v9Var;
        nd.a("AnrReporter", "AnrReporter parseExceptionInfo basePath=" + str);
        try {
            strG = l8.g(file2);
        } catch (IOException e) {
            this.b += e + "\n";
            strG = null;
        }
        AnrExceptionMessage anrExceptionMessage = new AnrExceptionMessage();
        if (strG != null) {
            try {
                anrExceptionMessage.parseJson(new JSONObject(strG));
            } catch (Exception e2) {
                this.b += e2 + "\n";
            }
        }
        l8.b(file2);
        try {
            anrExceptionMessage.G = a(str);
            a(anrExceptionMessage, file);
            b(file3, anrExceptionMessage);
            fa.a(file, anrExceptionMessage.toString(), Charset.defaultCharset(), true);
            fa.a(file3, file);
            file.renameTo(file3);
            v9Var = this.a;
            anrExceptionMessage.toString();
        } catch (Exception e3) {
            nd.d(e3);
            this.b += e3 + "\n";
        }
        if (((t9) v9Var) == null) {
            throw null;
        }
        anrExceptionMessage.E = l8.g(new File(str + ".minfo"));
        if (!TextUtils.isEmpty(this.b)) {
            anrExceptionMessage.o += this.b;
        }
        return anrExceptionMessage;
    }

    public final String a(String str) throws Throwable {
        File file = new File(str + ".anr");
        String strG = "";
        if (file.exists()) {
            try {
                strG = l8.g(file);
            } catch (IOException e) {
                this.b += e + "\n";
            }
            l8.b(file);
        }
        return strG;
    }
}
