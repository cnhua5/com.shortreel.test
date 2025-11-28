package com.kwai.network.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Movie;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.ref.SoftReference;

/* loaded from: classes6.dex */
public class sn extends AppCompatImageView {
    public volatile boolean a;
    public final Integer b;
    public final Integer c;
    public volatile float d;
    public volatile float e;
    public volatile int f;
    public volatile int g;
    public volatile long h;
    public Thread i;
    public volatile int j;
    public volatile int k;
    public volatile byte[] l;
    public volatile long m;
    public volatile Movie n;
    public boolean o;
    public boolean p;

    public class a extends Thread {
        public a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            super.run();
            while (sn.this.a && sn.this.getVisibility() == 0 && sn.this.n != null) {
                sn snVar = sn.this;
                if (snVar.a) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.RGB_565;
                    options.inPurgeable = true;
                    options.inInputShareable = true;
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeByteArray(snVar.l, 0, snVar.l.length, options);
                    snVar.j = options.outWidth;
                    snVar.k = options.outHeight;
                }
                sn.this.e();
                sn.this.postInvalidate();
                try {
                    Thread.sleep(sn.this.h);
                } catch (Exception unused) {
                }
            }
            sn.this.n = null;
            sn.this.m = -1L;
        }
    }

    public sn(Context context) {
        super(context);
        this.a = false;
        this.b = 0;
        this.c = 0;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = 0;
        this.g = 0;
        this.h = 33L;
        this.i = null;
        this.j = 0;
        this.k = 0;
        this.l = null;
        this.m = -1L;
        this.o = false;
        this.p = false;
    }

    public /* synthetic */ void f() throws IOException {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.l);
        final Bitmap bitmap = (Bitmap) new SoftReference(BitmapFactory.decodeStream(byteArrayInputStream, null, new BitmapFactory.Options())).get();
        try {
            byteArrayInputStream.close();
        } catch (IOException unused) {
        }
        if (bitmap != null) {
            post(new Runnable() { // from class: com.kwai.network.a.o00OOƧo00OOਹƧ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13202oOOoooOOoo.a(bitmap);
                }
            });
        }
    }

    public void a() {
        Thread thread = this.i;
        if (thread != null) {
            thread.interrupt();
            this.i = null;
        }
        try {
            synchronized (this.c) {
                try {
                    if (this.n != null) {
                        this.n = null;
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
    }

    public void b() {
        int height;
        if (this.f > 0 && this.g > 0 && this.j != 0 && this.k != 0) {
            this.d = this.f / this.j;
            height = this.g;
        } else {
            if (this.j == 0 || this.k == 0 || getWidth() <= 0) {
                return;
            }
            this.d = getWidth() / this.j;
            height = getHeight();
        }
        this.e = height / this.k;
    }

    public final void c() {
        if (this.l != null) {
            try {
                a(new Runnable() { // from class: com.kwai.network.a.o00O0ƥo00O0υƥ
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        this.f13200oOOoooOOoo.f();
                    }
                });
            } catch (Exception e) {
                String str = "submit Exception " + e.getMessage();
                f0 f0Var = (f0) ServiceManager.get(f0.class);
                if (f0Var != null) {
                    f0Var.a("KSImageView", str);
                }
            }
        }
    }

    public void d() {
        b();
        this.n = Movie.decodeByteArray(this.l, 0, this.l.length);
        if (this.i != null || this.l == null) {
            return;
        }
        synchronized (this.b) {
            try {
                if (this.i == null) {
                    a aVar = new a();
                    this.i = aVar;
                    aVar.setDaemon(true);
                    this.i.start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        try {
            synchronized (this.c) {
                try {
                    if (this.n != null) {
                        long jDuration = this.n.duration();
                        if (jDuration < this.h) {
                            this.n.setTime(0);
                        } else {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            if (this.m < 0) {
                                this.m = jCurrentTimeMillis;
                            }
                            this.n.setTime((int) ((jCurrentTimeMillis - this.m) % jDuration));
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.o = true;
        if (this.a) {
            if (this.n == null) {
                d();
            }
        } else {
            if (this.p) {
                return;
            }
            c();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.o = false;
        a();
        this.f = 0;
        this.g = 0;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.a) {
            a(canvas);
        } else {
            super.onDraw(canvas);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    public void setImageData(byte[] bArr) {
        a(bArr, 0, 0);
    }

    public /* synthetic */ void a(Bitmap bitmap) {
        setImageBitmap(bitmap);
    }

    public /* synthetic */ void b(Runnable runnable) {
        try {
            runnable.run();
        } catch (Exception e) {
            String str = "set bitmap exception " + e.getMessage();
            f0 f0Var = (f0) ServiceManager.get(f0.class);
            if (f0Var != null) {
                f0Var.a("KSImageView", str);
            }
        }
    }

    public final void a(Canvas canvas) {
        try {
            synchronized (this.c) {
                try {
                    if (this.n != null) {
                        b();
                        canvas.save();
                        canvas.scale(this.d, this.e);
                        e();
                        this.n.draw(canvas, 0.0f, 0.0f);
                        canvas.restore();
                    }
                } finally {
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void a(final Runnable runnable) {
        h0 h0Var = (h0) ServiceManager.get(h0.class);
        if (h0Var != null) {
            h0Var.e().submit(new Runnable() { // from class: com.kwai.network.a.o00OƦo00O॔Ʀ
                @Override // java.lang.Runnable
                public final void run() {
                    this.f13206oOOoooOOoo.b(runnable);
                }
            });
        }
    }

    public void a(byte[] bArr, int i, int i2) {
        this.l = bArr;
        this.g = i2;
        this.f = i;
        a();
        boolean z = false;
        if (bArr.length > 3 && bArr[0] == 71 && bArr[1] == 73 && bArr[2] == 70) {
            z = true;
        }
        this.a = z;
        if (this.a) {
            if (this.n == null && this.o) {
                d();
                return;
            }
            return;
        }
        if (this.o) {
            this.p = true;
            c();
        }
    }
}
