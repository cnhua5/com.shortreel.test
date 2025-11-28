package com.thinkup.core.common.o0m.o;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kuaishou.weapon.p0.bg;
import com.thinkup.core.common.o0m.o.m;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class mm extends com.thinkup.core.common.o0m.o.o {
    private static final int mnm = 1;
    private static final int mnn = 2;
    private static final String mno = "mm";
    private static final int n00 = 3000;
    private static final Random n0o = new Random();
    private final boolean n0m;
    private final File n0n;
    private FileChannel nm0;
    private FileLock nmm;
    private int[] nmn;
    private MappedByteBuffer nmo;
    private int nn0;
    private boolean nnm;
    private final Executor nnn;
    private long nno;
    private final File no0;
    private RandomAccessFile nom;
    private FileChannel non;
    private RandomAccessFile noo;
    private volatile m o000;
    private final Handler o00m;
    private final Set<String> o00o;

    /* renamed from: com.thinkup.core.common.o0m.o.mm$1 */
    public class AnonymousClass1 extends Handler {
        public AnonymousClass1(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                mm.this.apply();
            } else {
                Executor executor = mm.this.nnn;
                final mm mmVar = mm.this;
                executor.execute(new Runnable() { // from class: com.thinkup.core.common.o0m.o.oOoooĚoOoooюĚ
                    @Override // java.lang.Runnable
                    public final void run() {
                        mmVar.ono();
                    }
                });
            }
        }
    }

    public class m extends FileObserver {
        public m(String str) {
            super(str, 2);
        }

        @Override // android.os.FileObserver
        public final void onEvent(int i, String str) {
            if (mm.this.o00m.hasMessages(1)) {
                return;
            }
            mm.this.o00m.sendEmptyMessageDelayed(1, 30L);
        }
    }

    public static class o {
        private static final Map<String, mm> o = new ConcurrentHashMap();
        private String m;
        private String n;
        private com.thinkup.core.common.o0m.o.o.m[] o0;
        private boolean om = false;
        private com.thinkup.core.common.o0m.o.o.o oo;

        public o(Context context, String str) {
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.m = context.getFilesDir().getAbsolutePath() + "/tktp/";
            this.n = str;
        }

        private o o(com.thinkup.core.common.o0m.o.o.m[] mVarArr) {
            this.o0 = mVarArr;
            return this;
        }

        public final mm m() {
            mm mmVar;
            String str = this.m + this.n;
            Map<String, mm> map = o;
            mm mmVar2 = map.get(str);
            if (mmVar2 != null) {
                return mmVar2;
            }
            synchronized (o.class) {
                try {
                    mmVar = map.get(str);
                    if (mmVar == null) {
                        mm mmVar3 = new mm(this.m, this.n, this.o0, this.oo, this.om);
                        map.put(str, mmVar3);
                        mmVar = mmVar3;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return mmVar;
        }

        private o o(com.thinkup.core.common.o0m.o.o.o oVar) {
            this.oo = oVar;
            return this;
        }

        public final o o() {
            this.om = false;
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

    public mm(String str, String str2, com.thinkup.core.common.o0m.o.o.m[] mVarArr, com.thinkup.core.common.o0m.o.o.o oVar, boolean z) {
        super(str, str2, mVarArr, oVar);
        this.nmn = new int[16];
        this.nn0 = 0;
        this.nnm = false;
        this.nnn = new mo();
        this.o00o = new HashSet();
        this.o00m = new AnonymousClass1(Looper.getMainLooper());
        this.n0n = new File(str, str2 + ".kva");
        this.no0 = new File(str, str2 + ".kvb");
        this.n0m = z;
        SystemClock.currentThreadTimeMillis();
        mm();
        SystemClock.currentThreadTimeMillis();
    }

    private synchronized void mm() {
        try {
            long jNanoTime = System.nanoTime();
            if (!o0o()) {
                n0();
            }
            if (this.onn == null) {
                this.onn = new om(com.thinkup.core.common.o0m.o.o.o0m);
            }
            if (this.omn == 0) {
                this.omn = 12;
            }
            if (this.m0n) {
                o();
                n("rewrite data");
            }
            if (this.omo != null) {
                n("loading finish, data len:" + this.omn + ", get keys:" + this.ono.size() + ", use time:" + ((System.nanoTime() - jNanoTime) / 1000000) + " ms");
            }
            mn();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void mn() {
        File file;
        if (this.n0m && this.o000 == null && (file = this.no0) != null && file.exists()) {
            this.o000 = new m(this.no0.getPath());
            this.o000.startWatching();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x00d8 A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:103:0x0067, B:107:0x0077, B:112:0x008c, B:145:0x0163, B:115:0x00a1, B:119:0x00ad, B:121:0x00ba, B:122:0x00c7, B:124:0x00cb, B:126:0x00d1, B:129:0x00d8, B:130:0x00e7, B:132:0x00f0, B:135:0x0108, B:137:0x0118, B:139:0x0120, B:141:0x0145, B:143:0x014b, B:144:0x015b, B:134:0x00fb, B:106:0x0073, B:149:0x016b), top: B:161:0x0067, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x015b A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:103:0x0067, B:107:0x0077, B:112:0x008c, B:145:0x0163, B:115:0x00a1, B:119:0x00ad, B:121:0x00ba, B:122:0x00c7, B:124:0x00cb, B:126:0x00d1, B:129:0x00d8, B:130:0x00e7, B:132:0x00f0, B:135:0x0108, B:137:0x0118, B:139:0x0120, B:141:0x0145, B:143:0x014b, B:144:0x015b, B:134:0x00fb, B:106:0x0073, B:149:0x016b), top: B:161:0x0067, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void n0() {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.o0m.o.mm.n0():void");
    }

    private void nm() {
        try {
            if (n0.o(this.no0)) {
                oo(this.nmo.capacity());
                m(0, this.omn);
            }
        } catch (Exception e) {
            o(e);
        }
    }

    private void nn() {
        try {
            if (o00()) {
                this.nmo.position(0);
                this.nmo.put(this.onn.o, 0, this.omn);
            }
        } catch (Exception e) {
            o(e);
        }
    }

    private void no() {
        MappedByteBuffer mappedByteBuffer = this.nmo;
        if (mappedByteBuffer == null || this.omn + 8 >= mappedByteBuffer.capacity()) {
            return;
        }
        this.nno = this.nmo.getLong(this.omn);
    }

    private boolean o00() throws IOException {
        int length = this.onn.o.length;
        try {
            if (this.noo == null) {
                if (!n0.o(this.n0n)) {
                    return false;
                }
                this.noo = new RandomAccessFile(this.n0n, "rw");
            }
            long j = length;
            if (this.noo.length() != j) {
                this.noo.setLength(j);
            }
            FileChannel fileChannel = this.non;
            if (fileChannel == null) {
                this.non = this.noo.getChannel();
            } else if (fileChannel.size() != j) {
                this.non.truncate(j);
            }
            MappedByteBuffer mappedByteBuffer = this.nmo;
            if (mappedByteBuffer != null && mappedByteBuffer.capacity() == length) {
                return true;
            }
            MappedByteBuffer map = this.non.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            this.nmo = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            return true;
        } catch (Exception e) {
            o(e);
            return false;
        }
    }

    private synchronized void o0m() {
        try {
            if (!this.o00o.isEmpty()) {
                Iterator<String> it = this.o00o.iterator();
                while (it.hasNext()) {
                    oo(it.next());
                }
                this.o00o.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void o0n() {
        try {
            try {
                MappedByteBuffer mappedByteBuffer = this.nmo;
                if (mappedByteBuffer != null) {
                    mappedByteBuffer.force();
                }
                FileChannel fileChannel = this.nm0;
                if (fileChannel != null) {
                    fileChannel.force(true);
                }
            } catch (Exception e) {
                o(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean o0o() {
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
                } else if (o(this.onn)) {
                    n("recover from c file");
                    z = true;
                }
                m();
            }
            return z;
        } catch (Exception e) {
            o(e);
            return z;
        }
    }

    private void om0() {
        if (this.nmo == null) {
            return;
        }
        omo();
        no();
        om omVar = this.onn;
        omVar.m = 0;
        int iN = omVar.n();
        int i = (-1073741825) & iN;
        boolean zM = com.thinkup.core.common.o0m.o.o.m(iN);
        long jO0 = this.onn.o0();
        this.on0 = jO0;
        this.omn = i + 12;
        if (jO0 == this.onn.m(12, i) && o(zM)) {
            return;
        }
        omn();
    }

    private void omm() throws IOException {
        File file;
        MappedByteBuffer map = this.nmo;
        if (map == null || (file = this.n0n) == null) {
            return;
        }
        int length = (int) file.length();
        if (length <= 0) {
            m("invalid file length");
            return;
        }
        if (this.nmo.capacity() != length) {
            long j = length;
            this.non.truncate(j);
            map = this.non.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            if (map == null) {
                return;
            }
            this.nmo = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
        }
        long j2 = length;
        if (this.nm0.size() != j2) {
            this.nm0.truncate(j2);
        }
        int iCapacity = map.capacity();
        int i = map.getInt(0);
        int i2 = (-1073741825) & i;
        boolean zM = com.thinkup.core.common.o0m.o.o.m(i);
        if (i2 < 0 || i2 > iCapacity) {
            throw new IllegalStateException("Invalid file, dataSize:" + i2 + ", capacity:" + iCapacity);
        }
        long j3 = map.getLong(4);
        int i3 = i2 + 12;
        long j4 = this.nno;
        if (i3 < map.capacity() - 8) {
            j4 = map.getLong(i3);
        }
        if (i3 == this.omn && j3 == this.on0 && j4 == this.nno) {
            return;
        }
        this.omn = i3;
        this.on0 = j3;
        this.nno = j4;
        HashMap<String, m.AbstractC0544m> map2 = this.mn0.isEmpty() ? null : new HashMap<>(this.ono);
        omo();
        if (j3 != this.onn.m(12, i2) || !o(zM)) {
            omn();
        } else if (map2 != null) {
            o(map2);
        }
    }

    private void omn() {
        n();
        try {
            o00();
            this.nmo.putInt(0, o(0));
            this.nmo.putLong(4, 0L);
            no();
            if (n0.o(this.no0)) {
                oo(com.thinkup.core.common.o0m.o.o.o0m);
                m(0, 12);
                mn();
            }
        } catch (Exception e) {
            o(e);
            this.nnm = true;
        }
        n0.n(new File(this.oom + this.oon));
        oo((String) null);
    }

    private void omo() {
        this.ono.clear();
        oo();
        int iCapacity = this.nmo.capacity();
        om omVar = this.onn;
        if (omVar == null) {
            this.onn = new om(iCapacity);
        } else if (omVar.o.length != iCapacity) {
            omVar.o = new byte[iCapacity];
        }
        this.nmo.rewind();
        this.nmo.get(this.onn.o, 0, this.omn);
    }

    private void on0() throws IOException {
        int i = com.thinkup.core.common.o0m.o.o.o0m;
        int iO = com.thinkup.core.common.o0m.o.o.o(i, this.omn + i);
        byte[] bArr = this.onn.o;
        if (iO >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[iO];
        System.arraycopy(bArr, 0, bArr2, 0, this.omn);
        this.onn.o = bArr2;
        try {
            long j = iO;
            this.non.truncate(j);
            MappedByteBuffer map = this.non.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            this.nmo = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            this.nom.setLength(j);
            this.nm0.truncate(j);
        } catch (Exception e) {
            o(new Exception("map failed", e));
            this.nnm = true;
        }
        n("truncate finish");
    }

    public synchronized void ono() {
        on();
        oon();
    }

    private void oo(int i) throws IOException {
        if (this.nom == null) {
            this.nom = new RandomAccessFile(this.no0, "rw");
        }
        if (this.nm0 == null) {
            this.nm0 = this.nom.getChannel();
        }
        long j = i;
        if (this.nm0.size() != j) {
            this.nom.setLength(j);
            this.nm0.truncate(j);
        }
    }

    private boolean oo0() {
        om omVar = this.onn;
        omVar.m = 0;
        int iN = omVar.n() & (-1073741825);
        long jO0 = this.onn.o0();
        this.on0 = jO0;
        this.omn = iN + 12;
        if (jO0 == this.onn.m(12, iN)) {
            return o(this.onn);
        }
        omn();
        return true;
    }

    private void oom() throws InterruptedException {
        while (this.mm0.o()) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
    }

    private synchronized void oon() {
        FileLock fileLock = this.nmm;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Exception e) {
                o(e);
            }
            this.nmm = null;
            this.o00m.removeMessages(2);
        }
    }

    public synchronized boolean ooo() {
        if (this.nmm == null) {
            return false;
        }
        if (this.onn == null || (this.nn0 == 0 && !this.nnm)) {
            oon();
            return false;
        }
        try {
            int iO = o(this.omn - 12);
            this.onn.o(0, iO);
            this.onn.o(4, this.on0);
            if (this.nnm) {
                boolean zOo0 = oo0();
                if (zOo0) {
                    this.nnm = false;
                }
                this.nn0 = 0;
                if (!this.m0m.isEmpty()) {
                    this.m0m.clear();
                }
                oom();
                oon();
                o0m();
                return zOo0;
            }
            if (!o00()) {
                MappedByteBuffer mappedByteBuffer = this.nmo;
                if (mappedByteBuffer == null) {
                    this.nnm = true;
                } else if (mappedByteBuffer != null) {
                    omo();
                    no();
                    om omVar = this.onn;
                    omVar.m = 0;
                    int iN = omVar.n();
                    int i = (-1073741825) & iN;
                    boolean zM = com.thinkup.core.common.o0m.o.o.m(iN);
                    long jO0 = this.onn.o0();
                    this.on0 = jO0;
                    this.omn = i + 12;
                    if (jO0 != this.onn.m(12, i) || !o(zM)) {
                        omn();
                    }
                }
                return false;
            }
            oo(this.nmo.capacity());
            this.nmo.putInt(0, iO);
            this.nmo.putLong(4, this.on0);
            for (int i2 = 0; i2 < this.nn0; i2 += 2) {
                int[] iArr = this.nmn;
                int i3 = iArr[i2];
                int i4 = iArr[i2 + 1];
                byte[] bArr = this.onn.o;
                this.nmo.position(i3);
                this.nmo.put(bArr, i3, i4);
            }
            if (this.omn + 8 < this.nmo.capacity()) {
                long jNextLong = n0o.nextLong() ^ System.nanoTime();
                this.nno = jNextLong;
                this.nmo.putLong(this.omn, jNextLong);
            }
            m(0, 12);
            for (int i5 = 0; i5 < this.nn0; i5 += 2) {
                int[] iArr2 = this.nmn;
                m(iArr2[i5], iArr2[i5 + 1]);
            }
            if (!this.m0m.isEmpty()) {
                Iterator<String> it = this.m0m.iterator();
                while (it.hasNext()) {
                    o(it.next());
                }
            }
            int length = this.onn.o.length;
            int i6 = this.omn;
            if (length - i6 > com.thinkup.core.common.o0m.o.o.o0n) {
                int i7 = com.thinkup.core.common.o0m.o.o.o0m;
                int iO2 = com.thinkup.core.common.o0m.o.o.o(i7, i6 + i7);
                byte[] bArr2 = this.onn.o;
                if (iO2 < bArr2.length) {
                    byte[] bArr3 = new byte[iO2];
                    System.arraycopy(bArr2, 0, bArr3, 0, this.omn);
                    this.onn.o = bArr3;
                    try {
                        long j = iO2;
                        this.non.truncate(j);
                        MappedByteBuffer map = this.non.map(FileChannel.MapMode.READ_WRITE, 0L, j);
                        this.nmo = map;
                        map.order(ByteOrder.LITTLE_ENDIAN);
                        this.nom.setLength(j);
                        this.nm0.truncate(j);
                    } catch (Exception e) {
                        o(new Exception("map failed", e));
                        this.nnm = true;
                    }
                    n("truncate finish");
                }
            }
            this.nn0 = 0;
            if (!this.m0m.isEmpty()) {
                this.m0m.clear();
            }
            oom();
            oon();
            o0m();
            return true;
        } catch (Throwable th) {
            try {
                if (th instanceof Exception) {
                    o(th);
                }
                this.nnm = true;
                this.nn0 = 0;
                if (!this.m0m.isEmpty()) {
                    this.m0m.clear();
                }
                oom();
                oon();
                o0m();
                return false;
            } finally {
                this.nn0 = 0;
                if (!this.m0m.isEmpty()) {
                    this.m0m.clear();
                }
                oom();
                oon();
                o0m();
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        this.mmo.execute(new Runnable() { // from class: com.thinkup.core.common.o0m.o.oOooOęoOooOၑę
            @Override // java.lang.Runnable
            public final void run() {
                this.f15100oOOoooOOoo.ooo();
            }
        });
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor clear() {
        on();
        omn();
        oon();
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        return ooo();
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void m0() {
        if (this.mmm >= om() || this.mmn.size() >= 80) {
            n(0);
        }
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void mo() {
        this.on0 ^= this.onn.m(this.m00, this.m0o);
        int i = this.m0o;
        if (i != 0) {
            o0(this.m00, i);
            this.m0o = 0;
        }
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o0() {
        super.o0();
        this.nno = 0L;
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void om(String str) {
        if (this.mn0.isEmpty()) {
            return;
        }
        this.o00o.add(str);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void on() {
        if (this.nmm != null) {
            return;
        }
        if (this.nm0 == null) {
            n0();
            mn();
        }
        FileChannel fileChannel = this.nm0;
        if (fileChannel != null) {
            try {
                this.nmm = fileChannel.lock();
                try {
                    omm();
                } finally {
                    this.o00m.sendEmptyMessageDelayed(2, 3000L);
                }
            } catch (Exception e) {
                o(e);
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor remove(String str) {
        try {
            on();
            om(str);
            m.AbstractC0544m abstractC0544m = this.ono.get(str);
            if (abstractC0544m != null) {
                this.ono.remove(str);
                this.mon.m(str);
                this.mom.m(str);
                byte bO = abstractC0544m.o();
                String str2 = null;
                if (bO <= 5) {
                    int iM = om.m(str);
                    int i = abstractC0544m.o;
                    o(bO, i - (iM + 2), i + com.thinkup.core.common.o0m.o.o.nn[bO]);
                } else {
                    m.mm mmVar = (m.mm) abstractC0544m;
                    o(bO, mmVar.o0, mmVar.o + mmVar.oo);
                    if (mmVar.om) {
                        str2 = (String) mmVar.n;
                    }
                }
                if (str2 != null) {
                    this.m0m.add(str2);
                }
                m0();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final String toString() {
        return "MPFastKV: path:" + this.oom + " name:" + this.oon;
    }

    private void m(int i, int i2) throws IOException {
        MappedByteBuffer mappedByteBuffer = this.nmo;
        mappedByteBuffer.position(i);
        mappedByteBuffer.limit(i2 + i);
        if (this.nm0.size() != mappedByteBuffer.capacity()) {
            this.nm0.truncate(mappedByteBuffer.capacity());
        }
        this.nm0.position(i);
        while (mappedByteBuffer.hasRemaining()) {
            this.nm0.write(mappedByteBuffer);
        }
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    private void n(int i, int i2) {
        byte[] bArr = this.onn.o;
        this.nmo.position(i);
        this.nmo.put(bArr, i, i2);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(on onVar) throws Exception {
        o(onVar.onn);
    }

    private boolean o(om omVar) throws Exception {
        int length = omVar.o.length;
        try {
            if (n0.o(this.n0n) && n0.o(this.no0)) {
                if (this.nom == null) {
                    this.nom = new RandomAccessFile(this.no0, "rw");
                }
                if (this.nm0 == null) {
                    this.nm0 = this.nom.getChannel();
                }
                FileLock fileLockLock = this.nmm == null ? this.nm0.lock() : null;
                try {
                    o00();
                    this.nmo.put(omVar.o, 0, this.omn);
                    no();
                    long j = length;
                    if (this.nom.length() != j) {
                        this.nom.setLength(j);
                    }
                    this.nm0.truncate(j);
                    m(0, this.omn);
                    this.nm0.force(false);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    mn();
                    return true;
                } catch (Throwable th) {
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    throw th;
                }
            }
            throw new Exception("open file failed");
        } catch (Exception e) {
            o(e);
            return false;
        }
    }

    private void o0(int i, int i2) {
        int i3 = this.nn0;
        int[] iArr = this.nmn;
        int length = iArr.length;
        if ((i3 << 1) >= length) {
            int[] iArr2 = new int[length << 1];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            this.nmn = iArr2;
        }
        int[] iArr3 = this.nmn;
        iArr3[i3] = i;
        iArr3[i3 + 1] = i2;
        this.nn0 = i3 + 2;
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o0(int i) {
        int length = this.onn.o.length;
        int i2 = this.omn + i + 8;
        if (i2 >= length) {
            byte[] bArr = new byte[com.thinkup.core.common.o0m.o.o.o(length, i2)];
            System.arraycopy(this.onn.o, 0, bArr, 0, this.omn);
            this.onn.o = bArr;
        }
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void on(String str) {
        this.m0m.add(str);
    }

    private void o(HashMap<String, m.AbstractC0544m> map) {
        HashSet hashSet = new HashSet(this.ono.keySet());
        HashSet hashSet2 = new HashSet(map.keySet());
        HashSet<String> hashSet3 = new HashSet(hashSet);
        hashSet3.retainAll(hashSet2);
        hashSet.removeAll(hashSet3);
        hashSet2.removeAll(hashSet3);
        this.o00o.addAll(hashSet);
        this.o00o.addAll(hashSet2);
        for (String str : hashSet3) {
            m.AbstractC0544m abstractC0544m = map.get(str);
            m.AbstractC0544m abstractC0544m2 = this.ono.get(str);
            if (abstractC0544m != null && !abstractC0544m.o(abstractC0544m2)) {
                this.o00o.add(str);
            }
        }
        if (this.o00o.isEmpty()) {
            return;
        }
        o0m();
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(byte b, int i) {
        this.on0 ^= com.thinkup.core.common.o0m.o.o.o(1L, i);
        this.onn.o[i] = b;
        o0(i, 1);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(int i, long j, int i2) {
        this.on0 = com.thinkup.core.common.o0m.o.o.o(j, i2) ^ this.on0;
        this.onn.o(i2, i);
        o0(i2, 4);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(long j, long j2, int i) {
        this.on0 = com.thinkup.core.common.o0m.o.o.o(j2, i) ^ this.on0;
        this.onn.o(i, j);
        o0(i, 8);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(int i, byte[] bArr) {
        super.o(i, bArr);
        o0(i, bArr.length);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(byte b, int i, int i2) {
        super.o(b, i, i2);
        o0(i, 1);
    }

    @Override // com.thinkup.core.common.o0m.o.o
    public final void o(int i, int i2, int i3) {
        for (int i4 = 0; i4 < this.nn0; i4 += 2) {
            int i5 = this.nmn[i4];
            if (i5 < i) {
                i = i5;
            }
        }
        int[] iArr = this.nmn;
        iArr[0] = i;
        iArr[1] = this.omn - i;
        this.nn0 = 2;
    }
}
