package com.kwai.network.a;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.webkit.ProxyConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class tf {
    public final List<String> a;

    @Nullable
    public uf b;

    public tf(tf tfVar) {
        this.a = new ArrayList(tfVar.a);
        this.b = tfVar.b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public tf a(uf ufVar) {
        tf tfVar = new tf(this);
        tfVar.b = ufVar;
        return tfVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int b(String str, int i) {
        if (str.equals("__container")) {
            return 0;
        }
        if (this.a.get(i).equals("**")) {
            return (i != this.a.size() - 1 && this.a.get(i + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean c(String str, int i) {
        if (str.equals("__container")) {
            return true;
        }
        if (i >= this.a.size()) {
            return false;
        }
        return this.a.get(i).equals(str) || this.a.get(i).equals("**") || this.a.get(i).equals(ProxyConfig.MATCH_ALL_SCHEMES);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean d(String str, int i) {
        return str.equals("__container") || i < this.a.size() - 1 || this.a.get(i).equals("**");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("KeyPath{keys=");
        sb.append(this.a);
        sb.append(",resolved=");
        sb.append(this.b != null);
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    public tf(String... strArr) {
        this.a = Arrays.asList(strArr);
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public tf a(String str) {
        tf tfVar = new tf(this);
        tfVar.a.add(str);
        return tfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0058  */
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(java.lang.String r7, int r8) {
        /*
            r6 = this;
            java.util.List<java.lang.String> r0 = r6.a
            int r0 = r0.size()
            r1 = 0
            if (r8 < r0) goto La
            return r1
        La:
            java.util.List<java.lang.String> r0 = r6.a
            int r0 = r0.size()
            r2 = 1
            int r0 = r0 - r2
            if (r8 != r0) goto L16
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            java.util.List<java.lang.String> r3 = r6.a
            java.lang.Object r3 = r3.get(r8)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "**"
            boolean r5 = r3.equals(r4)
            if (r5 != 0) goto L5c
            boolean r7 = r3.equals(r7)
            if (r7 != 0) goto L38
            java.lang.String r7 = "*"
            boolean r7 = r3.equals(r7)
            if (r7 == 0) goto L36
            goto L38
        L36:
            r7 = r1
            goto L39
        L38:
            r7 = r2
        L39:
            if (r0 != 0) goto L58
            java.util.List<java.lang.String> r0 = r6.a
            int r0 = r0.size()
            int r0 = r0 + (-2)
            if (r8 != r0) goto L5b
            java.util.List<java.lang.String> r8 = r6.a
            int r0 = r8.size()
            int r0 = r0 - r2
            java.lang.Object r8 = r8.get(r0)
            java.lang.String r8 = (java.lang.String) r8
            boolean r8 = r8.equals(r4)
            if (r8 == 0) goto L5b
        L58:
            if (r7 == 0) goto L5b
            return r2
        L5b:
            return r1
        L5c:
            if (r0 != 0) goto L98
            java.util.List<java.lang.String> r3 = r6.a
            int r5 = r8 + 1
            java.lang.Object r3 = r3.get(r5)
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = r3.equals(r7)
            if (r3 == 0) goto L98
            java.util.List<java.lang.String> r7 = r6.a
            int r7 = r7.size()
            int r7 = r7 + (-2)
            if (r8 == r7) goto L97
            java.util.List<java.lang.String> r7 = r6.a
            int r7 = r7.size()
            int r7 = r7 + (-3)
            if (r8 != r7) goto L96
            java.util.List<java.lang.String> r7 = r6.a
            int r8 = r7.size()
            int r8 = r8 - r2
            java.lang.Object r7 = r7.get(r8)
            java.lang.String r7 = (java.lang.String) r7
            boolean r7 = r7.equals(r4)
            if (r7 == 0) goto L96
            goto L97
        L96:
            return r1
        L97:
            return r2
        L98:
            if (r0 == 0) goto L9b
            return r2
        L9b:
            int r8 = r8 + r2
            java.util.List<java.lang.String> r0 = r6.a
            int r0 = r0.size()
            int r0 = r0 - r2
            if (r8 >= r0) goto La6
            return r1
        La6:
            java.util.List<java.lang.String> r0 = r6.a
            java.lang.Object r8 = r0.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            boolean r7 = r8.equals(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kwai.network.a.tf.a(java.lang.String, int):boolean");
    }
}
