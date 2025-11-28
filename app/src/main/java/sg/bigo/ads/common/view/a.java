package sg.bigo.ads.common.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import sg.bigo.ads.common.utils.u;

/* loaded from: classes8.dex */
public abstract class a extends ViewGroup {
    private int a;
    private boolean b;
    private AbstractRunnableC0818a c;

    /* renamed from: sg.bigo.ads.common.view.a$1 */
    public class AnonymousClass1 extends AbstractRunnableC0818a {
        public AnonymousClass1() {
        }

        @Override // sg.bigo.ads.common.view.a.AbstractRunnableC0818a
        public final void a() {
            if (a.this.b && a.this.b() && u.c(a.this) && sg.bigo.ads.common.ab.a.a(a.this, new Rect())) {
                a.this.a();
            }
            a.this.postDelayed(this, r0.a);
        }
    }

    /* renamed from: sg.bigo.ads.common.view.a$a */
    public static abstract class AbstractRunnableC0818a implements Runnable {
        boolean b;

        private AbstractRunnableC0818a() {
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public void run() {
            if (this.b) {
                return;
            }
            a();
        }

        public /* synthetic */ AbstractRunnableC0818a(byte b) {
            this();
        }
    }

    public a(Context context) {
        this(context, null);
    }

    private synchronized void a(boolean z) {
        try {
            AbstractRunnableC0818a abstractRunnableC0818a = this.c;
            if (abstractRunnableC0818a != null) {
                abstractRunnableC0818a.b = true;
                this.c = null;
            }
            if (z) {
                AnonymousClass1 anonymousClass1 = new AbstractRunnableC0818a() { // from class: sg.bigo.ads.common.view.a.1
                    public AnonymousClass1() {
                    }

                    @Override // sg.bigo.ads.common.view.a.AbstractRunnableC0818a
                    public final void a() {
                        if (a.this.b && a.this.b() && u.c(a.this) && sg.bigo.ads.common.ab.a.a(a.this, new Rect())) {
                            a.this.a();
                        }
                        a.this.postDelayed(this, r0.a);
                    }
                };
                this.c = anonymousClass1;
                postDelayed(anonymousClass1, this.a);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract void a();

    public abstract boolean b();

    public final void c() {
        if (this.b) {
            return;
        }
        this.b = true;
        a(true);
    }

    public final void d() {
        this.b = false;
        a(false);
    }

    public int getFlipInterval() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a(false);
    }

    public void setFlipInterval(@IntRange(from = 0) int i) {
        this.a = i;
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 3000;
        this.b = false;
    }
}
