package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.facebook.soloader.OOOoźOOOoօź, reason: invalid class name */
/* loaded from: classes4.dex */
public class OOOoOOOo implements InterfaceC4677O0oooO0ooo {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final String f9358oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final String f9359oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final Runtime f9360oOooOoOooO = Runtime.getRuntime();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final Method f9361oOooooOooo;

    public OOOoOOOo() throws NoSuchMethodException, SecurityException {
        Method nativeLoadRuntimeMethod = SysUtil.getNativeLoadRuntimeMethod();
        this.f9361oOooooOooo = nativeLoadRuntimeMethod;
        String classLoaderLdLoadLibrary = nativeLoadRuntimeMethod != null ? SysUtil.getClassLoaderLdLoadLibrary() : null;
        this.f9359oOoOoOoO = classLoaderLdLoadLibrary;
        this.f9358oOOoooOOoo = SysUtil.m8000O0o0oO0o0o(classLoaderLdLoadLibrary);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (r2 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        com.facebook.soloader.AbstractC4672O0o0oO0o0o.m7923oOooooOooo("SoFileLoaderImpl", "Error when loading library: " + r2 + ", library hash is " + m7947oOooooOooo(r7) + ", LD_LIBRARY_PATH is " + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    @Override // com.facebook.soloader.InterfaceC4677O0oooO0ooo
    /* renamed from: oOooOęoOooOၑę */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo7945oOooOoOooO(java.lang.String r7, int r8) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.reflect.Method r0 = r6.f9361oOooooOooo
            if (r0 != 0) goto L8
            java.lang.System.load(r7)
            return
        L8:
            r0 = 4
            r8 = r8 & r0
            if (r8 != r0) goto Lf
            java.lang.String r8 = r6.f9359oOoOoOoO
            goto L11
        Lf:
            java.lang.String r8 = r6.f9358oOOoooOOoo
        L11:
            r0 = 0
            java.lang.Runtime r1 = r6.f9360oOooOoOooO     // Catch: java.lang.Throwable -> L84 java.lang.Throwable -> L88
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L84 java.lang.Throwable -> L88
            java.lang.reflect.Method r2 = r6.f9361oOooooOooo     // Catch: java.lang.Throwable -> L7a
            java.lang.Runtime r3 = r6.f9360oOooOoOooO     // Catch: java.lang.Throwable -> L7a
            java.lang.Class<com.facebook.soloader.SoLoader> r4 = com.facebook.soloader.SoLoader.class
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch: java.lang.Throwable -> L7a
            java.lang.Object[] r4 = new java.lang.Object[]{r7, r4, r8}     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r2 = r2.invoke(r3, r4)     // Catch: java.lang.Throwable -> L7a
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L7a
            if (r2 != 0) goto L5b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L59
            if (r2 == 0) goto L58
            java.lang.String r0 = "SoFileLoaderImpl"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Error when loading library: "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r2 = ", library hash is "
            r1.append(r2)
            java.lang.String r7 = r6.m7947oOooooOooo(r7)
            r1.append(r7)
            java.lang.String r7 = ", LD_LIBRARY_PATH is "
            r1.append(r7)
            r1.append(r8)
            java.lang.String r7 = r1.toString()
            com.facebook.soloader.AbstractC4672O0o0oO0o0o.m7923oOooooOooo(r0, r7)
        L58:
            return
        L59:
            r0 = move-exception
            goto L7e
        L5b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59
            r0.<init>()     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = "nativeLoad() returned error for "
            r0.append(r3)     // Catch: java.lang.Throwable -> L59
            r0.append(r7)     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = ": "
            r0.append(r3)     // Catch: java.lang.Throwable -> L59
            r0.append(r2)     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L59
            com.facebook.soloader.Oo0OOƂOo0OOஐƂ r2 = new com.facebook.soloader.Oo0OOƂOo0OOஐƂ     // Catch: java.lang.Throwable -> L7a
            r2.<init>(r7, r0)     // Catch: java.lang.Throwable -> L7a
            throw r2     // Catch: java.lang.Throwable -> L7a
        L7a:
            r2 = move-exception
            r5 = r2
            r2 = r0
            r0 = r5
        L7e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L59
            throw r0     // Catch: java.lang.Throwable -> L80 java.lang.Throwable -> L82
        L80:
            r0 = move-exception
            goto La7
        L82:
            r0 = r2
            goto L88
        L84:
            r1 = move-exception
            r2 = r0
            r0 = r1
            goto La7
        L88:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L84
            r1.<init>()     // Catch: java.lang.Throwable -> L84
            java.lang.String r2 = "nativeLoad() error during invocation for "
            r1.append(r2)     // Catch: java.lang.Throwable -> L84
            r1.append(r7)     // Catch: java.lang.Throwable -> L84
            java.lang.String r2 = ": "
            r1.append(r2)     // Catch: java.lang.Throwable -> L84
            r1.append(r0)     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L84
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L84
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L84
            throw r1     // Catch: java.lang.Throwable -> L84
        La7:
            if (r2 == 0) goto Ld3
            java.lang.String r1 = "SoFileLoaderImpl"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Error when loading library: "
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = ", library hash is "
            r3.append(r2)
            java.lang.String r7 = r6.m7947oOooooOooo(r7)
            r3.append(r7)
            java.lang.String r7 = ", LD_LIBRARY_PATH is "
            r3.append(r7)
            r3.append(r8)
            java.lang.String r7 = r3.toString()
            com.facebook.soloader.AbstractC4672O0o0oO0o0o.m7923oOooooOooo(r1, r7)
        Ld3:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.OOOoOOOo.mo7945oOooOoOooO(java.lang.String, int):void");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final String m7947oOooooOooo(String str) throws NoSuchAlgorithmException, IOException {
        try {
            File file = new File(str);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i <= 0) {
                        String str2 = String.format("%32x", new BigInteger(1, messageDigest.digest()));
                        fileInputStream.close();
                        return str2;
                    }
                    messageDigest.update(bArr, 0, i);
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException | SecurityException | NoSuchAlgorithmException e) {
            return e.toString();
        }
    }
}
