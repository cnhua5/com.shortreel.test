package com.thinkup.core.common.o0m.o;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.bg;
import com.thinkup.core.common.n.o0n;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public final class on extends com.thinkup.core.common.o0m.o.o {
    public static final int mnm = 1;
    public static final int mnn = 2;
    public static final int mno = 0;
    private static final String n0o = "on";
    boolean n00;
    private FileChannel n0m;
    private FileChannel n0n;
    private MappedByteBuffer no0;
    private int nom;
    private int non;
    private MappedByteBuffer noo;

    public static final class o {
        static final Map<String, on> o = new ConcurrentHashMap();
        private String m;
        private String n;
        private com.thinkup.core.common.o0m.o.o.m[] o0;
        private int om = 0;
        private com.thinkup.core.common.o0m.o.o.o oo;

        private o(Context context, String str) {
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.m = context.getFilesDir().getAbsolutePath() + "/tktp/";
            this.n = str;
        }

        private o m() {
            this.om = 1;
            return this;
        }

        private on n() {
            on onVar;
            String str = this.m + this.n;
            Map<String, on> map = o;
            on onVar2 = map.get(str);
            if (onVar2 != null) {
                return onVar2;
            }
            synchronized (o.class) {
                try {
                    onVar = map.get(str);
                    if (onVar == null) {
                        on onVar3 = new on(this.m, this.n, this.o0, this.oo, this.om);
                        map.put(str, onVar3);
                        onVar = onVar3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return onVar;
        }

        private o o(com.thinkup.core.common.o0m.o.o.m[] mVarArr) {
            this.o0 = mVarArr;
            return this;
        }

        private o o(com.thinkup.core.common.o0m.o.o.o oVar) {
            this.oo = oVar;
            return this;
        }

        private o o() {
            this.om = 2;
            return this;
        }

        private o(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            if (!str.endsWith("/")) {
                str = str + '/';
            }
            this.m = str;
            this.n = str2;
        }
    }

    public on(String str, String str2, com.thinkup.core.common.o0m.o.o.m[] mVarArr, com.thinkup.core.common.o0m.o.o.o oVar, int i) {
        super(str, str2, mVarArr, oVar);
        this.n00 = true;
        this.non = i;
        mn();
    }

    private void m(MappedByteBuffer mappedByteBuffer) {
        try {
            if (mappedByteBuffer.capacity() < 12) {
                throw new IllegalArgumentException("Buffer capacity too small for checksum");
            }
            mappedByteBuffer.putLong(4, this.on0);
            int i = this.nom;
            if (i != 0) {
                if (i < 0 || i >= mappedByteBuffer.capacity()) {
                    throw new IllegalArgumentException("removeStart out of bounds: " + this.nom);
                }
                int i2 = this.nom;
                byte[] bArr = this.onn.o;
                if (i2 >= bArr.length) {
                    throw new IllegalArgumentException("fastBuffer.hb index out of bounds: " + this.nom);
                }
                mappedByteBuffer.put(i2, bArr[i2]);
            }
            int i3 = this.m0o;
            if (i3 != 0) {
                int i4 = this.m00;
                if (i4 < 0 || i3 < 0 || i3 + i4 > this.onn.o.length) {
                    throw new IllegalArgumentException("Invalid update range");
                }
                if (i4 <= mappedByteBuffer.capacity()) {
                    int iCapacity = mappedByteBuffer.capacity();
                    int i5 = this.m00;
                    if (iCapacity - i5 >= this.m0o) {
                        mappedByteBuffer.position(i5);
                        mappedByteBuffer.put(this.onn.o, this.m00, this.m0o);
                        return;
                    }
                }
                throw new IllegalArgumentException("buffer capacity overflow");
            }
        } catch (Throwable th) {
            com.thinkup.core.common.oo0.oo.m("sp_mmap_error", "spName: " + this.oon + " errorMsg: " + th.getMessage(), o0n.m().o0m());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01bd A[Catch: all -> 0x00cd, Exception -> 0x013e, TryCatch #2 {Exception -> 0x013e, blocks: (B:138:0x010b, B:140:0x012b, B:142:0x0131, B:144:0x0137, B:149:0x0141, B:151:0x0158, B:153:0x015f, B:155:0x0178, B:156:0x0185, B:158:0x01a1, B:160:0x01a7, B:161:0x01bd, B:166:0x01cf, B:167:0x01db), top: B:189:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f6 A[Catch: all -> 0x00cd, TryCatch #4 {all -> 0x00cd, blocks: (B:101:0x0003, B:103:0x000d, B:105:0x0011, B:106:0x0045, B:108:0x004b, B:111:0x0055, B:112:0x0077, B:116:0x0089, B:122:0x00ab, B:123:0x00b4, B:126:0x00c5, B:132:0x00d5, B:138:0x010b, B:140:0x012b, B:142:0x0131, B:144:0x0137, B:170:0x01f2, B:172:0x01f6, B:173:0x01ff, B:175:0x0203, B:176:0x0207, B:178:0x020b, B:179:0x0213, B:181:0x0217, B:149:0x0141, B:169:0x01e9, B:151:0x0158, B:153:0x015f, B:155:0x0178, B:156:0x0185, B:158:0x01a1, B:160:0x01a7, B:161:0x01bd, B:166:0x01cf, B:119:0x00a2, B:115:0x0084, B:167:0x01db), top: B:192:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0203 A[Catch: all -> 0x00cd, TryCatch #4 {all -> 0x00cd, blocks: (B:101:0x0003, B:103:0x000d, B:105:0x0011, B:106:0x0045, B:108:0x004b, B:111:0x0055, B:112:0x0077, B:116:0x0089, B:122:0x00ab, B:123:0x00b4, B:126:0x00c5, B:132:0x00d5, B:138:0x010b, B:140:0x012b, B:142:0x0131, B:144:0x0137, B:170:0x01f2, B:172:0x01f6, B:173:0x01ff, B:175:0x0203, B:176:0x0207, B:178:0x020b, B:179:0x0213, B:181:0x0217, B:149:0x0141, B:169:0x01e9, B:151:0x0158, B:153:0x015f, B:155:0x0178, B:156:0x0185, B:158:0x01a1, B:160:0x01a7, B:161:0x01bd, B:166:0x01cf, B:119:0x00a2, B:115:0x0084, B:167:0x01db), top: B:192:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x020b A[Catch: all -> 0x00cd, TryCatch #4 {all -> 0x00cd, blocks: (B:101:0x0003, B:103:0x000d, B:105:0x0011, B:106:0x0045, B:108:0x004b, B:111:0x0055, B:112:0x0077, B:116:0x0089, B:122:0x00ab, B:123:0x00b4, B:126:0x00c5, B:132:0x00d5, B:138:0x010b, B:140:0x012b, B:142:0x0131, B:144:0x0137, B:170:0x01f2, B:172:0x01f6, B:173:0x01ff, B:175:0x0203, B:176:0x0207, B:178:0x020b, B:179:0x0213, B:181:0x0217, B:149:0x0141, B:169:0x01e9, B:151:0x0158, B:153:0x015f, B:155:0x0178, B:156:0x0185, B:158:0x01a1, B:160:0x01a7, B:161:0x01bd, B:166:0x01cf, B:119:0x00a2, B:115:0x0084, B:167:0x01db), top: B:192:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0217 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #4 {all -> 0x00cd, blocks: (B:101:0x0003, B:103:0x000d, B:105:0x0011, B:106:0x0045, B:108:0x004b, B:111:0x0055, B:112:0x0077, B:116:0x0089, B:122:0x00ab, B:123:0x00b4, B:126:0x00c5, B:132:0x00d5, B:138:0x010b, B:140:0x012b, B:142:0x0131, B:144:0x0137, B:170:0x01f2, B:172:0x01f6, B:173:0x01ff, B:175:0x0203, B:176:0x0207, B:178:0x020b, B:179:0x0213, B:181:0x0217, B:149:0x0141, B:169:0x01e9, B:151:0x0158, B:153:0x015f, B:155:0x0178, B:156:0x0185, B:158:0x01a1, B:160:0x01a7, B:161:0x01bd, B:166:0x01cf, B:119:0x00a2, B:115:0x0084, B:167:0x01db), top: B:192:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void mn() {
        /*
            Method dump skipped, instructions count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0m.o.on.mn():void");
    }

    private void n0() throws IOException {
        long j;
        File file = new File(this.oom, this.oon + ".kva");
        File file2 = new File(this.oom, this.oon + ".kvb");
        try {
            if (n0.o(file) && n0.o(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long length = randomAccessFile.length();
                long length2 = randomAccessFile2.length();
                this.n0m = randomAccessFile.getChannel();
                this.n0n = randomAccessFile2.getChannel();
                try {
                    FileChannel fileChannel = this.n0m;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : com.thinkup.core.common.o0m.o.o.o0m);
                    this.no0 = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.n0n.map(mapMode, 0L, length2 > 0 ? length2 : com.thinkup.core.common.o0m.o.o.o0m);
                    this.noo = map2;
                    map2.order(byteOrder);
                    this.onn = new om(this.no0.capacity());
                    if (length == 0 && length2 == 0) {
                        this.omn = 12;
                        return;
                    }
                    int i = this.no0.getInt();
                    int i2 = i & (-1073741825);
                    boolean zM = com.thinkup.core.common.o0m.o.o.m(i);
                    long j2 = this.no0.getLong();
                    int i3 = this.noo.getInt();
                    int i4 = (-1073741825) & i3;
                    boolean zM2 = com.thinkup.core.common.o0m.o.o.m(i3);
                    long j3 = this.noo.getLong();
                    if (i2 < 0 || i2 > length - 12) {
                        j = 12;
                    } else {
                        this.omn = i2 + 12;
                        this.no0.rewind();
                        j = 12;
                        this.no0.get(this.onn.o, 0, this.omn);
                        if (j2 == this.onn.m(12, i2) && o(zM)) {
                            this.on0 = j2;
                            if (length == length2 && no()) {
                                return;
                            }
                            m(new Exception("B file error"));
                            o(this.no0, this.noo, this.omn);
                            return;
                        }
                    }
                    if (i4 >= 0 && i4 <= length2 - j) {
                        this.ono.clear();
                        oo();
                        this.omn = i4 + 12;
                        if (this.onn.o.length != this.noo.capacity()) {
                            this.onn = new om(this.noo.capacity());
                        }
                        this.noo.rewind();
                        this.noo.get(this.onn.o, 0, this.omn);
                        if (j3 == this.onn.m(12, i4) && o(zM2)) {
                            m(new Exception("A file error"));
                            o(this.noo, this.no0, this.omn);
                            this.on0 = j3;
                            return;
                        }
                    }
                    m("both files error");
                    oom();
                    return;
                } catch (IOException e) {
                    o(e);
                    ooo();
                    o(file, file2);
                    return;
                }
            }
            o(new Exception("open file failed"));
            ooo();
        } catch (Exception e2) {
            o(e2);
            n();
            ooo();
        }
    }

    private boolean nm() {
        File file = new File(this.oom, this.oon + ".kvc");
        File file2 = new File(this.oom, this.oon + bg.k);
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (!o(file)) {
                    n();
                    m();
                    return false;
                }
                if (this.non == 0) {
                    if (!o(this.onn)) {
                        this.non = 1;
                        return false;
                    }
                    n("recover from c file");
                    try {
                        m();
                        return true;
                    } catch (Exception e) {
                        e = e;
                        z = true;
                        o(e);
                        return z;
                    }
                }
            } else if (this.non != 0) {
                File file3 = new File(this.oom, this.oon + ".kva");
                File file4 = new File(this.oom, this.oon + ".kvb");
                if (file3.exists() && file4.exists()) {
                    o(file3, file4);
                }
            }
            return false;
        } catch (Exception e2) {
            e = e2;
        }
    }

    private synchronized void nn() {
        if (this.mo0) {
            return;
        }
        if (this.non == 0) {
            this.no0.force();
            this.noo.force();
        }
    }

    private boolean no() {
        om omVar = new om(this.omn);
        this.noo.rewind();
        this.noo.get(omVar.o, 0, this.omn);
        byte[] bArr = this.onn.o;
        byte[] bArr2 = omVar.o;
        for (int i = 0; i < this.omn; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private synchronized void o00() {
        this.n00 = false;
    }

    private boolean o0m() {
        int i = this.non;
        if (i == 1) {
            this.mmo.execute(new Runnable() { // from class: com.thinkup.core.common.o0m.o.O0O0oŦO0O0oࢼŦ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f15094oOOoooOOoo.o0n();
                }
            });
        } else if (i == 2) {
            return o0n();
        }
        return true;
    }

    public synchronized boolean o0n() {
        try {
            File file = new File(this.oom, this.oon + bg.k);
            if (n0.o(file)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    randomAccessFile.setLength(this.omn);
                    randomAccessFile.write(this.onn.o, 0, this.omn);
                    randomAccessFile.getFD().sync();
                    randomAccessFile.close();
                    if (n0.o(file, new File(this.oom, this.oon + ".kvc"))) {
                        oo0();
                        return true;
                    }
                    m(new Exception("rename failed"));
                } catch (Throwable th) {
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Exception e) {
            o(e);
        }
        return false;
    }

    private void o0o() {
        if (this.non == 0 || !this.n00) {
            return;
        }
        o0m();
    }

    private void oo(int i) throws IOException {
        int i2 = com.thinkup.core.common.o0m.o.o.o0m;
        int iO = com.thinkup.core.common.o0m.o.o.o(i2, i + i2);
        byte[] bArr = this.onn.o;
        if (iO >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[iO];
        System.arraycopy(bArr, 0, bArr2, 0, this.omn);
        this.onn.o = bArr2;
        if (this.non == 0) {
            try {
                long j = iO;
                this.n0m.truncate(j);
                FileChannel fileChannel = this.n0m;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.no0 = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.n0n.truncate(j);
                MappedByteBuffer map2 = this.n0n.map(mapMode, 0L, j);
                this.noo = map2;
                map2.order(byteOrder);
            } catch (Exception e) {
                o(new Exception("map failed", e));
                ooo();
            }
        }
        n("truncate finish");
    }

    private void oo0() {
        if (this.m0m.isEmpty()) {
            return;
        }
        Iterator<String> it = this.m0m.iterator();
        while (it.hasNext()) {
            o(it.next());
        }
        this.m0m.clear();
    }

    private void oom() {
        if (this.non == 0) {
            try {
                o(this.no0);
                o(this.noo);
            } catch (Exception unused) {
                ooo();
            }
        }
        n();
        n0.n(new File(this.oom + this.oon));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void oon() {
        /*
            r4 = this;
            monitor-enter(r4)
            boolean r0 = r4.mo0     // Catch: java.lang.Throwable -> L23
            if (r0 == 0) goto L7
            monitor-exit(r4)
            return
        L7:
            r0 = 1
            r4.mo0 = r0     // Catch: java.lang.Throwable -> L23
            int r1 = r4.non     // Catch: java.lang.Throwable -> L23
            if (r1 != 0) goto L29
            java.nio.channels.FileChannel r1 = r4.n0m     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r1.force(r0)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            java.nio.channels.FileChannel r1 = r4.n0m     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r1.close()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            java.nio.channels.FileChannel r1 = r4.n0n     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r1.force(r0)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            java.nio.channels.FileChannel r0 = r4.n0n     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r0.close()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            goto L29
        L23:
            r0 = move-exception
            goto L4a
        L25:
            r0 = move-exception
            r4.o(r0)     // Catch: java.lang.Throwable -> L23
        L29:
            java.lang.Class<com.thinkup.core.common.o0m.o.on$o> r0 = com.thinkup.core.common.o0m.o.on.o.class
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L23
            java.util.Map<java.lang.String, com.thinkup.core.common.o0m.o.on> r1 = com.thinkup.core.common.o0m.o.on.o.o     // Catch: java.lang.Throwable -> L47
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L47
            r2.<init>()     // Catch: java.lang.Throwable -> L47
            java.lang.String r3 = r4.oom     // Catch: java.lang.Throwable -> L47
            r2.append(r3)     // Catch: java.lang.Throwable -> L47
            java.lang.String r3 = r4.oon     // Catch: java.lang.Throwable -> L47
            r2.append(r3)     // Catch: java.lang.Throwable -> L47
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L47
            r1.remove(r2)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L47
            monitor-exit(r4)
            return
        L47:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L23
            throw r1     // Catch: java.lang.Throwable -> L23
        L4a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L23
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0m.o.on.oon():void");
    }

    private void ooo() {
        this.non = 1;
        n0.o(this.n0m);
        n0.o(this.n0n);
        this.n0m = null;
        this.n0n = null;
        this.no0 = null;
        this.noo = null;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized void apply() {
        if (this.mo0) {
            return;
        }
        this.n00 = true;
        o0m();
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor clear() {
        try {
            if (this.mo0) {
                return this;
            }
            oom();
            if (this.non != 0) {
                m();
            }
            oo((String) null);
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized boolean commit() {
        if (this.mo0) {
            return false;
        }
        this.n00 = true;
        return o0m();
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void m0() {
        if (this.mmm < (om() << 1)) {
            if (this.mmn.size() < (this.omn < 16384 ? 80 : 160)) {
                return;
            }
        }
        n(0);
    }

    public final int mm() {
        return this.non;
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void mo() {
        this.on0 ^= this.onn.m(this.m00, this.m0o);
        int iO = o(this.omn - 12);
        if (this.non == 0) {
            this.no0.putInt(0, -1);
            m(this.no0);
            this.no0.putInt(0, iO);
            this.noo.putInt(0, iO);
            m(this.noo);
        } else {
            this.onn.o(0, iO);
            this.onn.o(4, this.on0);
        }
        this.nom = 0;
        this.m0o = 0;
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(on onVar) {
        MappedByteBuffer mappedByteBuffer;
        om omVar = onVar.onn;
        if (this.non == 0) {
            int length = omVar.o.length;
            MappedByteBuffer mappedByteBuffer2 = this.no0;
            if (mappedByteBuffer2 != null && mappedByteBuffer2.capacity() == length && (mappedByteBuffer = this.noo) != null && mappedByteBuffer.capacity() == length) {
                this.no0.position(0);
                this.no0.put(omVar.o, 0, this.omn);
                this.noo.position(0);
                this.noo.put(omVar.o, 0, this.omn);
            } else if (!o(omVar)) {
                this.non = 1;
            }
        }
        if (this.non != 0) {
            o0n();
        }
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o0(int i) throws IOException {
        int length = this.onn.o.length;
        int i2 = this.omn + i;
        if (i2 >= length) {
            int i3 = this.mmm;
            if (i3 > i && i3 > om()) {
                n(i);
                return;
            }
            int iO = com.thinkup.core.common.o0m.o.o.o(length, i2);
            byte[] bArr = new byte[iO];
            System.arraycopy(this.onn.o, 0, bArr, 0, this.omn);
            this.onn.o = bArr;
            if (this.non == 0) {
                try {
                    FileChannel fileChannel = this.n0m;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j = iO;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    this.no0 = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.n0n.map(mapMode, 0L, j);
                    this.noo = map2;
                    map2.order(byteOrder);
                } catch (IOException e) {
                    o(new Exception("map failed", e));
                    this.onn.o(0, o(this.omn - 12));
                    this.onn.o(4, this.on0);
                    ooo();
                }
            }
        }
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void om(String str) {
        o0o();
        oo(str);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void on(String str) {
        if (this.non == 0) {
            o(str);
        } else {
            this.m0m.add(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x005a A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:38:0x0001, B:42:0x0007, B:44:0x0011, B:46:0x0027, B:53:0x0052, B:55:0x005a, B:57:0x007e, B:59:0x0083, B:61:0x0087, B:62:0x008b, B:63:0x0090, B:56:0x0077, B:49:0x003c, B:51:0x004c), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0077 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:38:0x0001, B:42:0x0007, B:44:0x0011, B:46:0x0027, B:53:0x0052, B:55:0x005a, B:57:0x007e, B:59:0x0083, B:61:0x0087, B:62:0x008b, B:63:0x0090, B:56:0x0077, B:49:0x003c, B:51:0x004c), top: B:68:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0083 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:38:0x0001, B:42:0x0007, B:44:0x0011, B:46:0x0027, B:53:0x0052, B:55:0x005a, B:57:0x007e, B:59:0x0083, B:61:0x0087, B:62:0x008b, B:63:0x0090, B:56:0x0077, B:49:0x003c, B:51:0x004c), top: B:68:0x0001 }] */
    @Override // android.content.SharedPreferences.Editor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized android.content.SharedPreferences.Editor remove(java.lang.String r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.mo0     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L7
            monitor-exit(r5)
            return r5
        L7:
            java.util.HashMap<java.lang.String, com.thinkup.core.common.o0m.o.m$m> r0 = r5.ono     // Catch: java.lang.Throwable -> L3a
            java.lang.Object r0 = r0.get(r6)     // Catch: java.lang.Throwable -> L3a
            com.thinkup.core.common.o0m.o.m$m r0 = (com.thinkup.core.common.o0m.o.m.AbstractC0544m) r0     // Catch: java.lang.Throwable -> L3a
            if (r0 == 0) goto L96
            java.util.HashMap<java.lang.String, com.thinkup.core.common.o0m.o.m$m> r1 = r5.ono     // Catch: java.lang.Throwable -> L3a
            r1.remove(r6)     // Catch: java.lang.Throwable -> L3a
            com.thinkup.core.common.o0m.o.no r1 = r5.mon     // Catch: java.lang.Throwable -> L3a
            r1.m(r6)     // Catch: java.lang.Throwable -> L3a
            com.thinkup.core.common.o0m.o.no r1 = r5.mom     // Catch: java.lang.Throwable -> L3a
            r1.m(r6)     // Catch: java.lang.Throwable -> L3a
            byte r1 = r0.o()     // Catch: java.lang.Throwable -> L3a
            r2 = 5
            if (r1 > r2) goto L3c
            int r6 = com.thinkup.core.common.o0m.o.om.m(r6)     // Catch: java.lang.Throwable -> L3a
            int r0 = r0.o     // Catch: java.lang.Throwable -> L3a
            int r6 = r6 + 2
            int r6 = r0 - r6
            int[] r2 = com.thinkup.core.common.o0m.o.o.nn     // Catch: java.lang.Throwable -> L3a
            r2 = r2[r1]     // Catch: java.lang.Throwable -> L3a
            int r0 = r0 + r2
            r5.o(r1, r6, r0)     // Catch: java.lang.Throwable -> L3a
            goto L51
        L3a:
            r6 = move-exception
            goto L98
        L3c:
            com.thinkup.core.common.o0m.o.m$mm r0 = (com.thinkup.core.common.o0m.o.m.mm) r0     // Catch: java.lang.Throwable -> L3a
            int r6 = r0.o0     // Catch: java.lang.Throwable -> L3a
            int r2 = r0.o     // Catch: java.lang.Throwable -> L3a
            int r3 = r0.oo     // Catch: java.lang.Throwable -> L3a
            int r2 = r2 + r3
            r5.o(r1, r6, r2)     // Catch: java.lang.Throwable -> L3a
            boolean r6 = r0.om     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L51
            java.lang.Object r6 = r0.n     // Catch: java.lang.Throwable -> L3a
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L3a
            goto L52
        L51:
            r6 = 0
        L52:
            r0 = r1 | (-128(0xffffffffffffff80, float:NaN))
            byte r0 = (byte) r0     // Catch: java.lang.Throwable -> L3a
            int r1 = r5.non     // Catch: java.lang.Throwable -> L3a
            r2 = 4
            if (r1 != 0) goto L77
            java.nio.MappedByteBuffer r1 = r5.no0     // Catch: java.lang.Throwable -> L3a
            long r3 = r5.on0     // Catch: java.lang.Throwable -> L3a
            r1.putLong(r2, r3)     // Catch: java.lang.Throwable -> L3a
            java.nio.MappedByteBuffer r1 = r5.no0     // Catch: java.lang.Throwable -> L3a
            int r3 = r5.nom     // Catch: java.lang.Throwable -> L3a
            r1.put(r3, r0)     // Catch: java.lang.Throwable -> L3a
            java.nio.MappedByteBuffer r1 = r5.noo     // Catch: java.lang.Throwable -> L3a
            long r3 = r5.on0     // Catch: java.lang.Throwable -> L3a
            r1.putLong(r2, r3)     // Catch: java.lang.Throwable -> L3a
            java.nio.MappedByteBuffer r1 = r5.noo     // Catch: java.lang.Throwable -> L3a
            int r2 = r5.nom     // Catch: java.lang.Throwable -> L3a
            r1.put(r2, r0)     // Catch: java.lang.Throwable -> L3a
            goto L7e
        L77:
            com.thinkup.core.common.o0m.o.om r0 = r5.onn     // Catch: java.lang.Throwable -> L3a
            long r3 = r5.on0     // Catch: java.lang.Throwable -> L3a
            r0.o(r2, r3)     // Catch: java.lang.Throwable -> L3a
        L7e:
            r0 = 0
            r5.nom = r0     // Catch: java.lang.Throwable -> L3a
            if (r6 == 0) goto L90
            int r0 = r5.non     // Catch: java.lang.Throwable -> L3a
            if (r0 != 0) goto L8b
            r5.o(r6)     // Catch: java.lang.Throwable -> L3a
            goto L90
        L8b:
            java.util.List<java.lang.String> r0 = r5.m0m     // Catch: java.lang.Throwable -> L3a
            r0.add(r6)     // Catch: java.lang.Throwable -> L3a
        L90:
            r5.m0()     // Catch: java.lang.Throwable -> L3a
            r5.o0o()     // Catch: java.lang.Throwable -> L3a
        L96:
            monitor-exit(r5)
            return r5
        L98:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3a
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0m.o.on.remove(java.lang.String):android.content.SharedPreferences$Editor");
    }

    public final String toString() {
        return "FastKV: path:" + this.oom + " name:" + this.oon;
    }

    private boolean o(om omVar) throws Exception {
        Exception exc;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        try {
            int length = omVar.o.length;
            File file = new File(this.oom, this.oon + ".kva");
            File file2 = new File(this.oom, this.oon + ".kvb");
            if (n0.o(file) && n0.o(file2)) {
                randomAccessFile2 = new RandomAccessFile(file, "rw");
                long j = length;
                try {
                    randomAccessFile2.setLength(j);
                    FileChannel channel = randomAccessFile2.getChannel();
                    this.n0m = channel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = channel.map(mapMode, 0L, j);
                    this.no0 = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    this.no0.put(omVar.o, 0, this.omn);
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        randomAccessFile.setLength(j);
                        FileChannel channel2 = randomAccessFile.getChannel();
                        this.n0n = channel2;
                        MappedByteBuffer map2 = channel2.map(mapMode, 0L, j);
                        this.noo = map2;
                        map2.order(byteOrder);
                        this.noo.put(omVar.o, 0, this.omn);
                        return true;
                    } catch (Exception e) {
                        exc = e;
                        n0.o(randomAccessFile2);
                        n0.o(randomAccessFile);
                        this.n0m = null;
                        this.n0n = null;
                        this.no0 = null;
                        this.noo = null;
                        o(exc);
                        return false;
                    }
                } catch (Exception e2) {
                    exc = e2;
                    randomAccessFile = null;
                }
            } else {
                throw new Exception("open file failed");
            }
        } catch (Exception e3) {
            exc = e3;
            randomAccessFile = null;
            randomAccessFile2 = null;
        }
    }

    private void o(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i) throws IOException {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.noo ? this.n0n : this.n0m).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.noo) {
                    this.noo = map;
                } else {
                    this.no0 = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e) {
                o(e);
                ooo();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final synchronized void o(Map<String, Object> map, Map<Class, com.thinkup.core.common.o0m.o.o.m> map2) {
        try {
            if (this.mo0) {
                return;
            }
            if (this.non != 0) {
                this.n00 = false;
            }
            super.o(map, map2);
            if (this.non != 0) {
                commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void o(MappedByteBuffer mappedByteBuffer) throws IOException {
        int iCapacity = mappedByteBuffer.capacity();
        int i = com.thinkup.core.common.o0m.o.o.o0m;
        if (iCapacity != i) {
            FileChannel fileChannel = mappedByteBuffer == this.no0 ? this.n0m : this.n0n;
            fileChannel.truncate(i);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, i);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.no0) {
                this.no0 = map;
            } else {
                this.noo = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, o(0));
        mappedByteBuffer.putLong(4, 0L);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(byte b, int i) {
        long jO = this.on0 ^ com.thinkup.core.common.o0m.o.o.o(1L, i);
        this.on0 = jO;
        if (this.non == 0) {
            this.no0.putLong(4, jO);
            this.no0.put(i, b);
            this.noo.putLong(4, this.on0);
            this.noo.put(i, b);
        } else {
            this.onn.o(4, jO);
        }
        this.onn.o[i] = b;
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(int i, long j, int i2) {
        long jO = com.thinkup.core.common.o0m.o.o.o(j, i2) ^ this.on0;
        this.on0 = jO;
        if (this.non == 0) {
            this.no0.putLong(4, jO);
            this.no0.putInt(i2, i);
            this.noo.putLong(4, this.on0);
            this.noo.putInt(i2, i);
        } else {
            this.onn.o(4, jO);
        }
        this.onn.o(i2, i);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(long j, long j2, int i) {
        long jO = com.thinkup.core.common.o0m.o.o.o(j2, i) ^ this.on0;
        this.on0 = jO;
        if (this.non == 0) {
            this.no0.putLong(4, jO);
            this.no0.putLong(i, j);
            this.noo.putLong(4, this.on0);
            this.noo.putLong(i, j);
        } else {
            this.onn.o(4, jO);
        }
        this.onn.o(i, j);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(int i, byte[] bArr) {
        super.o(i, bArr);
        if (this.non == 0) {
            this.no0.putInt(0, -1);
            this.no0.putLong(4, this.on0);
            this.no0.position(i);
            this.no0.put(bArr);
            this.no0.putInt(0, o(this.omn - 12));
            this.noo.putLong(4, this.on0);
            this.noo.position(i);
            this.noo.put(bArr);
            return;
        }
        this.onn.o(4, this.on0);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(byte b, int i, int i2) {
        super.o(b, i, i2);
        this.nom = i;
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(int i, int i2, int i3) throws IOException {
        int iO = o(this.omn - 12);
        if (this.non == 0) {
            this.no0.putInt(0, -1);
            this.no0.putLong(4, this.on0);
            this.no0.position(i);
            this.no0.put(this.onn.o, i, i3);
            this.no0.putInt(0, iO);
            this.noo.putInt(0, iO);
            this.noo.putLong(4, this.on0);
            this.noo.position(i);
            this.noo.put(this.onn.o, i, i3);
        } else {
            this.onn.o(0, iO);
            this.onn.o(4, this.on0);
        }
        int i4 = this.omn + i2;
        if (this.onn.o.length - i4 > com.thinkup.core.common.o0m.o.o.o0n) {
            int i5 = com.thinkup.core.common.o0m.o.o.o0m;
            int iO2 = com.thinkup.core.common.o0m.o.o.o(i5, i4 + i5);
            byte[] bArr = this.onn.o;
            if (iO2 < bArr.length) {
                byte[] bArr2 = new byte[iO2];
                System.arraycopy(bArr, 0, bArr2, 0, this.omn);
                this.onn.o = bArr2;
                if (this.non == 0) {
                    try {
                        long j = iO2;
                        this.n0m.truncate(j);
                        FileChannel fileChannel = this.n0m;
                        FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                        MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                        this.no0 = map;
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        map.order(byteOrder);
                        this.n0n.truncate(j);
                        MappedByteBuffer map2 = this.n0n.map(mapMode, 0L, j);
                        this.noo = map2;
                        map2.order(byteOrder);
                    } catch (Exception e) {
                        o(new Exception("map failed", e));
                        ooo();
                    }
                }
                n("truncate finish");
            }
        }
    }
}
