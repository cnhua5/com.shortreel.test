package com.thinkup.core.common.res;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.m0;
import com.thinkup.core.common.ooo.nn;
import com.thinkup.core.common.res.image.o;
import java.io.FileInputStream;
import java.lang.ref.SoftReference;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class m {
    private static final String m = "ImageLoader";
    private static volatile m n;
    Context o;
    private Map<String, Integer> o0;
    private final Object om = new Object();
    private final ConcurrentHashMap<String, List<o>> on = new ConcurrentHashMap<>();
    private n<String, SoftReference<Bitmap>> oo = new n<String, SoftReference<Bitmap>>(((int) Runtime.getRuntime().maxMemory()) / 5) { // from class: com.thinkup.core.common.res.m.3
        public AnonymousClass3(int i) {
            super(i);
        }

        @Override // com.thinkup.core.common.res.n
        public final /* synthetic */ int o(String str, SoftReference<Bitmap> softReference) {
            String str2 = str;
            SoftReference<Bitmap> softReference2 = softReference;
            Bitmap bitmap = softReference2 != null ? softReference2.get() : null;
            if (m.this.o0 == null) {
                m.this.o0 = new HashMap(8);
            }
            if (bitmap != null) {
                int rowBytes = bitmap.getRowBytes() * bitmap.getHeight();
                m.this.o0.put(str2, Integer.valueOf(rowBytes));
                return rowBytes;
            }
            Integer num = (Integer) m.this.o0.get(str2);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.thinkup.core.common.res.n
        public final /* synthetic */ void o(boolean z, String str, SoftReference<Bitmap> softReference, SoftReference<Bitmap> softReference2) {
            Bitmap bitmap;
            String str2 = str;
            SoftReference<Bitmap> softReference3 = softReference;
            SoftReference<Bitmap> softReference4 = softReference2;
            super.o(z, (boolean) str2, softReference3, softReference4);
            if (softReference3 != null) {
                try {
                    bitmap = softReference3.get();
                } catch (Exception unused) {
                    return;
                }
            } else {
                bitmap = null;
            }
            if (m.this.o0 != null) {
                m.this.o0.remove(str2);
            }
            if (softReference3 == null || softReference3.equals(softReference4) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }

        /* renamed from: o */
        private int o2(String str, SoftReference<Bitmap> softReference) {
            Bitmap bitmap = softReference != null ? softReference.get() : null;
            if (m.this.o0 == null) {
                m.this.o0 = new HashMap(8);
            }
            if (bitmap == null) {
                Integer num = (Integer) m.this.o0.get(str);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            int rowBytes = bitmap.getRowBytes() * bitmap.getHeight();
            m.this.o0.put(str, Integer.valueOf(rowBytes));
            return rowBytes;
        }

        /* renamed from: o */
        private void o2(boolean z, String str, SoftReference<Bitmap> softReference, SoftReference<Bitmap> softReference2) {
            Bitmap bitmap;
            super.o(z, (boolean) str, softReference, softReference2);
            if (softReference != null) {
                try {
                    bitmap = softReference.get();
                } catch (Exception unused) {
                    return;
                }
            } else {
                bitmap = null;
            }
            if (m.this.o0 != null) {
                m.this.o0.remove(str);
            }
            if (softReference == null || softReference.equals(softReference2) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    };

    /* renamed from: com.thinkup.core.common.res.m$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ o m;
        final /* synthetic */ String n;
        final /* synthetic */ Bitmap o;

        public AnonymousClass1(Bitmap bitmap, o oVar, String str) {
            this.o = bitmap;
            this.m = oVar;
            this.n = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmap = this.o;
            if (bitmap != null) {
                this.m.onSuccess(this.n, bitmap);
            } else {
                this.m.onFail(this.n, "Bitmap load fail");
            }
        }
    }

    /* renamed from: com.thinkup.core.common.res.m$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ o o;

        public AnonymousClass2(o oVar, String str, String str2) {
            this.o = oVar;
            this.m = str;
            this.n = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.o.onFail(this.m, this.n);
        }
    }

    /* renamed from: com.thinkup.core.common.res.m$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ int m;
        final /* synthetic */ int n;
        final /* synthetic */ oo o;
        final /* synthetic */ o o0;

        public AnonymousClass4(oo ooVar, int i, int i2, o oVar) {
            ooVar = ooVar;
            i = i;
            i = i2;
            oVar = oVar;
        }

        @Override // java.lang.Runnable
        public final void run() throws NoSuchAlgorithmException {
            Bitmap bitmapO = m.this.o(ooVar, i, i);
            if (bitmapO == null || bitmapO.isRecycled()) {
                m.o(m.this, ooVar, i, i, oVar);
                return;
            }
            m.this.o(ooVar.m0, bitmapO);
            if (oVar != null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(oVar);
                m.this.on.put(ooVar.m0, linkedList);
            }
            m.o(m.this, ooVar.m0, bitmapO);
        }
    }

    public interface o {
        void onFail(String str, String str2);

        void onSuccess(String str, Bitmap bitmap);
    }

    private m(Context context) {
        this.o = context.getApplicationContext();
    }

    private void m(String str, Bitmap bitmap) {
        LinkedList linkedList;
        synchronized (this.on) {
            try {
                linkedList = (LinkedList) this.on.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    o oVar = (o) it.next();
                    if (oVar != null) {
                        o0n.m().m(new AnonymousClass1(bitmap, oVar, str));
                    }
                }
            }
        }
    }

    private void o(String str, String str2) {
        LinkedList linkedList;
        synchronized (this.on) {
            try {
                linkedList = (LinkedList) this.on.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    o oVar = (o) it.next();
                    if (oVar != null) {
                        o0n.m().m(new AnonymousClass2(oVar, str, str2));
                    }
                }
            }
        }
    }

    /* renamed from: com.thinkup.core.common.res.m$5 */
    public class AnonymousClass5 implements o.InterfaceC0554o {
        final /* synthetic */ int m;
        final /* synthetic */ oo n;
        final /* synthetic */ int o;

        public AnonymousClass5(int i, int i2, oo ooVar) {
            this.o = i;
            this.m = i2;
            this.n = ooVar;
        }

        @Override // com.thinkup.core.common.res.image.o.InterfaceC0554o
        public final void o(oo ooVar) throws NoSuchAlgorithmException {
            String str = ooVar.m0;
            Bitmap bitmapO = m.this.o(ooVar, this.o, this.m);
            if (bitmapO != null) {
                m.this.o(ooVar.m0, bitmapO);
            }
            m.o(m.this, this.n.m0, bitmapO);
        }

        @Override // com.thinkup.core.common.res.image.o.InterfaceC0554o
        public final void o(oo ooVar, String str) {
            m.o(m.this, ooVar.m0, str);
        }
    }

    /* renamed from: com.thinkup.core.common.res.m$3 */
    public class AnonymousClass3 extends n<String, SoftReference<Bitmap>> {
        public AnonymousClass3(int i) {
            super(i);
        }

        @Override // com.thinkup.core.common.res.n
        public final /* synthetic */ int o(String str, SoftReference<Bitmap> softReference) {
            String str2 = str;
            SoftReference<Bitmap> softReference2 = softReference;
            Bitmap bitmap = softReference2 != null ? softReference2.get() : null;
            if (m.this.o0 == null) {
                m.this.o0 = new HashMap(8);
            }
            if (bitmap != null) {
                int rowBytes = bitmap.getRowBytes() * bitmap.getHeight();
                m.this.o0.put(str2, Integer.valueOf(rowBytes));
                return rowBytes;
            }
            Integer num = (Integer) m.this.o0.get(str2);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.thinkup.core.common.res.n
        public final /* synthetic */ void o(boolean z, String str, SoftReference<Bitmap> softReference, SoftReference<Bitmap> softReference2) {
            Bitmap bitmap;
            String str2 = str;
            SoftReference<Bitmap> softReference3 = softReference;
            SoftReference<Bitmap> softReference4 = softReference2;
            super.o(z, (boolean) str2, softReference3, softReference4);
            if (softReference3 != null) {
                try {
                    bitmap = softReference3.get();
                } catch (Exception unused) {
                    return;
                }
            } else {
                bitmap = null;
            }
            if (m.this.o0 != null) {
                m.this.o0.remove(str2);
            }
            if (softReference3 == null || softReference3.equals(softReference4) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }

        /* renamed from: o */
        private int o2(String str, SoftReference<Bitmap> softReference) {
            Bitmap bitmap = softReference != null ? softReference.get() : null;
            if (m.this.o0 == null) {
                m.this.o0 = new HashMap(8);
            }
            if (bitmap == null) {
                Integer num = (Integer) m.this.o0.get(str);
                if (num != null) {
                    return num.intValue();
                }
                return 0;
            }
            int rowBytes = bitmap.getRowBytes() * bitmap.getHeight();
            m.this.o0.put(str, Integer.valueOf(rowBytes));
            return rowBytes;
        }

        /* renamed from: o */
        private void o2(boolean z, String str, SoftReference<Bitmap> softReference, SoftReference<Bitmap> softReference2) {
            Bitmap bitmap;
            super.o(z, (boolean) str, softReference, softReference2);
            if (softReference != null) {
                try {
                    bitmap = softReference.get();
                } catch (Exception unused) {
                    return;
                }
            } else {
                bitmap = null;
            }
            if (m.this.o0 != null) {
                m.this.o0.remove(str);
            }
            if (softReference == null || softReference.equals(softReference2) || bitmap == null || bitmap.isRecycled()) {
                return;
            }
            bitmap.recycle();
        }
    }

    public final Bitmap m(oo ooVar, int i, int i2) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(ooVar.m0)) {
            return null;
        }
        Bitmap bitmapO = o(ooVar.m0);
        if (bitmapO != null && !bitmapO.isRecycled()) {
            return bitmapO;
        }
        Bitmap bitmapO2 = o(ooVar, i, i2);
        if (bitmapO2 == null || bitmapO2.isRecycled()) {
            return null;
        }
        o(ooVar.m0, bitmapO2);
        return bitmapO2;
    }

    public final void o(String str, Bitmap bitmap) {
        if (o(str) != null || bitmap == null) {
            return;
        }
        this.oo.m(str, new SoftReference<>(bitmap));
    }

    private Bitmap o(String str) {
        SoftReference<Bitmap> softReferenceO = this.oo.o((n<String, SoftReference<Bitmap>>) str);
        if (softReferenceO != null) {
            return softReferenceO.get();
        }
        return null;
    }

    public final Bitmap o(oo ooVar, int i, int i2) throws NoSuchAlgorithmException {
        Bitmap bitmapO = null;
        if (ooVar == null || TextUtils.isEmpty(ooVar.m0)) {
            return null;
        }
        String strO = nn.o(ooVar.m0);
        if (i <= 0) {
            try {
                i = this.o.getResources().getDisplayMetrics().widthPixels;
            } catch (Throwable unused) {
            }
        }
        if (i2 <= 0) {
            i2 = this.o.getResources().getDisplayMetrics().heightPixels;
        }
        synchronized (this.om) {
            FileInputStream fileInputStreamO = o0.o(this.o).o(ooVar.on, strO);
            if (fileInputStreamO == null) {
                return null;
            }
            try {
                bitmapO = m0.o(fileInputStreamO.getFD(), i, i2);
            } catch (Throwable unused2) {
            }
            try {
                fileInputStreamO.close();
            } catch (Exception unused3) {
            }
            return bitmapO;
        }
    }

    private void m(oo ooVar, int i, int i2, o oVar) {
        synchronized (this.on) {
            try {
                if (!this.on.containsKey(ooVar.m0)) {
                    if (oVar != null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(oVar);
                        this.on.put(ooVar.m0, linkedList);
                    }
                    com.thinkup.core.common.res.image.o oVar2 = new com.thinkup.core.common.res.image.o(ooVar);
                    oVar2.o(new AnonymousClass5(i, i2, ooVar));
                    oVar2.o0();
                } else {
                    LinkedList linkedList2 = (LinkedList) this.on.get(ooVar.m0);
                    if (linkedList2 != null && oVar != null && !linkedList2.contains(oVar)) {
                        linkedList2.add(oVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static m o(Context context) {
        if (n == null) {
            synchronized (m.class) {
                try {
                    if (n == null) {
                        n = new m(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return n;
    }

    public final void o(oo ooVar, o oVar) {
        o(ooVar, -1, -1, oVar);
    }

    public final void o(oo ooVar, int i, int i2, o oVar) {
        if (ooVar == null || TextUtils.isEmpty(ooVar.m0)) {
            if (oVar != null) {
                oVar.onFail("", "No url info.");
                return;
            }
            return;
        }
        Bitmap bitmapO = o(ooVar.m0);
        if (bitmapO == null || bitmapO.isRecycled() || (bitmapO.getWidth() < i && bitmapO.getHeight() < i2)) {
            com.thinkup.core.common.ooo.m.m.o().m((Runnable) new Runnable() { // from class: com.thinkup.core.common.res.m.4
                final /* synthetic */ int m;
                final /* synthetic */ int n;
                final /* synthetic */ oo o;
                final /* synthetic */ o o0;

                public AnonymousClass4(oo ooVar2, int i3, int i22, o oVar2) {
                    ooVar = ooVar2;
                    i = i3;
                    i = i22;
                    oVar = oVar2;
                }

                @Override // java.lang.Runnable
                public final void run() throws NoSuchAlgorithmException {
                    Bitmap bitmapO2 = m.this.o(ooVar, i, i);
                    if (bitmapO2 == null || bitmapO2.isRecycled()) {
                        m.o(m.this, ooVar, i, i, oVar);
                        return;
                    }
                    m.this.o(ooVar.m0, bitmapO2);
                    if (oVar != null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(oVar);
                        m.this.on.put(ooVar.m0, linkedList);
                    }
                    m.o(m.this, ooVar.m0, bitmapO2);
                }
            }, 2);
        } else if (oVar2 != null) {
            oVar2.onSuccess(ooVar2.m0, bitmapO);
        }
    }

    private void o() {
        try {
            n<String, SoftReference<Bitmap>> nVar = this.oo;
            if (nVar != null) {
                nVar.o();
            }
            ConcurrentHashMap<String, List<o>> concurrentHashMap = this.on;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void o(m mVar, String str, Bitmap bitmap) {
        LinkedList linkedList;
        synchronized (mVar.on) {
            try {
                linkedList = (LinkedList) mVar.on.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    o oVar = (o) it.next();
                    if (oVar != null) {
                        o0n.m().m(mVar.new AnonymousClass1(bitmap, oVar, str));
                    }
                }
            }
        }
    }

    public static /* synthetic */ void o(m mVar, oo ooVar, int i, int i2, o oVar) {
        synchronized (mVar.on) {
            try {
                if (!mVar.on.containsKey(ooVar.m0)) {
                    if (oVar != null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(oVar);
                        mVar.on.put(ooVar.m0, linkedList);
                    }
                    com.thinkup.core.common.res.image.o oVar2 = new com.thinkup.core.common.res.image.o(ooVar);
                    oVar2.o(mVar.new AnonymousClass5(i, i2, ooVar));
                    oVar2.o0();
                } else {
                    LinkedList linkedList2 = (LinkedList) mVar.on.get(ooVar.m0);
                    if (linkedList2 != null && oVar != null && !linkedList2.contains(oVar)) {
                        linkedList2.add(oVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ void o(m mVar, String str, String str2) {
        LinkedList linkedList;
        synchronized (mVar.on) {
            try {
                linkedList = (LinkedList) mVar.on.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    o oVar = (o) it.next();
                    if (oVar != null) {
                        o0n.m().m(mVar.new AnonymousClass2(oVar, str, str2));
                    }
                }
            }
        }
    }
}
