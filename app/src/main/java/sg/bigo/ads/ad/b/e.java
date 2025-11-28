package sg.bigo.ads.ad.b;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.net.URI;
import sg.bigo.ads.api.Ad;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.common.o;

/* loaded from: classes8.dex */
public abstract class e<T extends Ad, U extends sg.bigo.ads.api.core.c> extends sg.bigo.ads.ad.d<T, U> {
    boolean M;
    public Integer N;
    private boolean x;
    private Integer y;

    /* renamed from: sg.bigo.ads.ad.b.e$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ sg.bigo.ads.core.a.a a;

        public AnonymousClass1(sg.bigo.ads.core.a.a aVar) {
            aVar = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                String strB = o.b(e.this.b.e, aVar.aN());
                if (TextUtils.isEmpty(strB)) {
                    return;
                }
                File file = new File(URI.create(strB));
                if (!file.exists() || file.length() <= 0) {
                    return;
                }
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(file.getAbsolutePath());
                e.this.y = sg.bigo.ads.common.w.b.a(bitmapDecodeFile);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: sg.bigo.ads.ad.b.e$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ Bitmap b;

        public AnonymousClass2(int i, Bitmap bitmap) {
            i = i;
            bitmap = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (i == 1) {
                    e.this.N = sg.bigo.ads.common.w.b.a(bitmap);
                } else {
                    e.this.y = sg.bigo.ads.common.w.b.a(bitmap);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public e(@NonNull sg.bigo.ads.api.core.g gVar) {
        super(gVar);
        this.x = false;
        this.M = false;
    }

    @Nullable
    public final Integer F() {
        if (G()) {
            return null;
        }
        return this.y;
    }

    public final boolean G() {
        return !this.x;
    }

    public final void a(Bitmap bitmap, int i) {
        if (G() || this.M || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.M = true;
        sg.bigo.ads.common.n.d.a(1, new Runnable() { // from class: sg.bigo.ads.ad.b.e.2
            final /* synthetic */ int a;
            final /* synthetic */ Bitmap b;

            public AnonymousClass2(int i2, Bitmap bitmap2) {
                i = i2;
                bitmap = bitmap2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (i == 1) {
                        e.this.N = sg.bigo.ads.common.w.b.a(bitmap);
                    } else {
                        e.this.y = sg.bigo.ads.common.w.b.a(bitmap);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    public void b(boolean z) {
        this.x = z;
    }
}
