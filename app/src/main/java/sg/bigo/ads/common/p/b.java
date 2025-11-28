package sg.bigo.ads.common.p;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class b {
    final ImageView a;
    public boolean b;
    public final List<WeakReference<g>> c;

    /* renamed from: sg.bigo.ads.common.p.b$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Executor a;
        final /* synthetic */ String b;
        final /* synthetic */ boolean c;
        final /* synthetic */ WeakReference d;

        public AnonymousClass1(Executor executor, String str, boolean z, WeakReference weakReference) {
            executor = executor;
            str = str;
            z = z;
            weakReference = weakReference;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = b.this;
            Executor executor = executor;
            String str = str;
            boolean z = z;
            AnonymousClass2 anonymousClass2 = new g() { // from class: sg.bigo.ads.common.p.b.2
                final /* synthetic */ WeakReference a;

                public AnonymousClass2(WeakReference weakReference) {
                    weakReference = weakReference;
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(int i, @NonNull String str2, String str3) {
                    Iterator<WeakReference<g>> it = b.this.c.iterator();
                    while (it.hasNext()) {
                        g gVar = it.next().get();
                        if (gVar != null) {
                            gVar.a(i, str2, str3);
                        }
                    }
                }

                @Override // sg.bigo.ads.common.p.g
                public final void a(@NonNull Bitmap bitmap, @NonNull f fVar) {
                    ImageView imageView = (ImageView) weakReference.get();
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                    Iterator<WeakReference<g>> it = b.this.c.iterator();
                    while (it.hasNext()) {
                        g gVar = it.next().get();
                        if (gVar != null) {
                            gVar.a(bitmap, fVar);
                        }
                    }
                }
            };
            Context applicationContext = bVar.a.getContext().getApplicationContext();
            if (bVar.b) {
                e.b(applicationContext, executor, str, z, anonymousClass2);
            } else {
                e.a(applicationContext, executor, str, z, anonymousClass2);
            }
        }
    }

    /* renamed from: sg.bigo.ads.common.p.b$2 */
    public class AnonymousClass2 implements g {
        final /* synthetic */ WeakReference a;

        public AnonymousClass2(WeakReference weakReference) {
            weakReference = weakReference;
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(int i, @NonNull String str2, String str3) {
            Iterator<WeakReference<g>> it = b.this.c.iterator();
            while (it.hasNext()) {
                g gVar = it.next().get();
                if (gVar != null) {
                    gVar.a(i, str2, str3);
                }
            }
        }

        @Override // sg.bigo.ads.common.p.g
        public final void a(@NonNull Bitmap bitmap, @NonNull f fVar) {
            ImageView imageView = (ImageView) weakReference.get();
            if (imageView != null) {
                imageView.setImageBitmap(bitmap);
            }
            Iterator<WeakReference<g>> it = b.this.c.iterator();
            while (it.hasNext()) {
                g gVar = it.next().get();
                if (gVar != null) {
                    gVar.a(bitmap, fVar);
                }
            }
        }
    }

    /* renamed from: sg.bigo.ads.common.p.b$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ WeakReference c;

        /* renamed from: sg.bigo.ads.common.p.b$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ Bitmap a;

            public AnonymousClass1(Bitmap bitmap) {
                bitmap = bitmap;
            }

            @Override // java.lang.Runnable
            public final void run() {
                ImageView imageView = (ImageView) weakReference.get();
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                }
            }
        }

        public AnonymousClass3(String str, Context context, WeakReference weakReference) {
            str = str;
            context = context;
            weakReference = weakReference;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Bitmap bitmapA = b.this.b ? sg.bigo.ads.common.utils.d.a(str) : sg.bigo.ads.common.utils.d.a(str, context);
            if (bitmapA == null) {
                return;
            }
            sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.common.p.b.3.1
                final /* synthetic */ Bitmap a;

                public AnonymousClass1(Bitmap bitmapA2) {
                    bitmap = bitmapA2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView = (ImageView) weakReference.get();
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                }
            });
        }
    }

    public b(ImageView imageView) {
        this.b = false;
        this.c = new ArrayList();
        this.a = imageView;
        imageView.setAdjustViewBounds(true);
    }

    private void a(String str) throws NumberFormatException {
        try {
            int i = Integer.parseInt(str);
            ImageView imageView = this.a;
            imageView.setImageDrawable(sg.bigo.ads.common.utils.a.a(imageView.getContext(), i));
        } catch (NumberFormatException unused) {
        }
    }

    private void b(String str) {
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.common.p.b.3
            final /* synthetic */ String a;
            final /* synthetic */ Context b;
            final /* synthetic */ WeakReference c;

            /* renamed from: sg.bigo.ads.common.p.b$3$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ Bitmap a;

                public AnonymousClass1(Bitmap bitmapA2) {
                    bitmap = bitmapA2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView = (ImageView) weakReference.get();
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap);
                    }
                }
            }

            public AnonymousClass3(String str2, Context context, WeakReference weakReference) {
                str = str2;
                context = context;
                weakReference = weakReference;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapA2 = b.this.b ? sg.bigo.ads.common.utils.d.a(str) : sg.bigo.ads.common.utils.d.a(str, context);
                if (bitmapA2 == null) {
                    return;
                }
                sg.bigo.ads.common.n.d.b(new Runnable() { // from class: sg.bigo.ads.common.p.b.3.1
                    final /* synthetic */ Bitmap a;

                    public AnonymousClass1(Bitmap bitmapA22) {
                        bitmap = bitmapA22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageView imageView = (ImageView) weakReference.get();
                        if (imageView != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                    }
                });
            }
        });
    }

    public b(ImageView imageView, byte b) {
        this.b = false;
        this.c = new ArrayList();
        this.a = imageView;
        imageView.setAdjustViewBounds(true);
        this.b = true;
    }

    private void b(@Nullable Executor executor, String str, boolean z) {
        sg.bigo.ads.common.n.d.a(3, new Runnable() { // from class: sg.bigo.ads.common.p.b.1
            final /* synthetic */ Executor a;
            final /* synthetic */ String b;
            final /* synthetic */ boolean c;
            final /* synthetic */ WeakReference d;

            public AnonymousClass1(Executor executor2, String str2, boolean z2, WeakReference weakReference) {
                executor = executor2;
                str = str2;
                z = z2;
                weakReference = weakReference;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b bVar = b.this;
                Executor executor2 = executor;
                String str2 = str;
                boolean z2 = z;
                AnonymousClass2 anonymousClass2 = new g() { // from class: sg.bigo.ads.common.p.b.2
                    final /* synthetic */ WeakReference a;

                    public AnonymousClass2(WeakReference weakReference) {
                        weakReference = weakReference;
                    }

                    @Override // sg.bigo.ads.common.p.g
                    public final void a(int i, @NonNull String str22, String str3) {
                        Iterator<WeakReference<g>> it = b.this.c.iterator();
                        while (it.hasNext()) {
                            g gVar = it.next().get();
                            if (gVar != null) {
                                gVar.a(i, str22, str3);
                            }
                        }
                    }

                    @Override // sg.bigo.ads.common.p.g
                    public final void a(@NonNull Bitmap bitmap, @NonNull f fVar) {
                        ImageView imageView = (ImageView) weakReference.get();
                        if (imageView != null) {
                            imageView.setImageBitmap(bitmap);
                        }
                        Iterator<WeakReference<g>> it = b.this.c.iterator();
                        while (it.hasNext()) {
                            g gVar = it.next().get();
                            if (gVar != null) {
                                gVar.a(bitmap, fVar);
                            }
                        }
                    }
                };
                Context applicationContext = bVar.a.getContext().getApplicationContext();
                if (bVar.b) {
                    e.b(applicationContext, executor2, str2, z2, anonymousClass2);
                } else {
                    e.a(applicationContext, executor2, str2, z2, anonymousClass2);
                }
            }
        });
    }

    public final void a(@Nullable Executor executor, String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if ("res".equalsIgnoreCase(scheme)) {
            a(uri.getHost());
            return;
        }
        if (ProxyConfig.MATCH_HTTP.equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
            b(executor, str, z);
        } else if ("file".equalsIgnoreCase(scheme)) {
            b(uri.getPath());
        }
    }

    public final void a(g gVar) {
        if (gVar == null) {
            return;
        }
        this.c.add(new WeakReference<>(gVar));
    }
}
