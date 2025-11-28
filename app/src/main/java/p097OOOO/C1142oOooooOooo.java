package p097OOOO;

import android.content.Context;
import android.util.AttributeSet;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.zhpan.bannerview.transform.OverlapPageTransformer;
import com.zhpan.bannerview.transform.ScaleInTransformer;

/* renamed from: OOͷOOོͷ.oOoooĚoOoooюĚ */
/* loaded from: classes8.dex */
public class C1142oOooooOooo {

    /* renamed from: O000oŠO000o͗Š */
    public ViewPager2.PageTransformer f2698O000oO000o;

    /* renamed from: oOOooşoOOooವş */
    public MarginPageTransformer f2699oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş */
    public final CompositePageTransformer f2700oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę */
    public oOoOoOoO f2701oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ */
    public final oOooOoOooO f2702oOooooOooo;

    public C1142oOooooOooo() {
        oOoOoOoO oooooooo = new oOoOoOoO();
        this.f2701oOooOoOooO = oooooooo;
        this.f2702oOooooOooo = new oOooOoOooO(oooooooo);
        this.f2700oOoOoOoO = new CompositePageTransformer();
    }

    /* renamed from: O000oŠO000o͗Š */
    public void m2126O000oO000o() {
        ViewPager2.PageTransformer pageTransformer = this.f2698O000oO000o;
        if (pageTransformer != null) {
            this.f2700oOoOoOoO.removeTransformer(pageTransformer);
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public void m2127O00ooO00oo() {
        MarginPageTransformer marginPageTransformer = this.f2699oOOoooOOoo;
        if (marginPageTransformer != null) {
            this.f2700oOoOoOoO.removeTransformer(marginPageTransformer);
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public void m2128O0O0oO0O0o(boolean z, float f) {
        m2126O000oO000o();
        if (z) {
            this.f2698O000oO000o = new OverlapPageTransformer(this.f2701oOooOoOooO.m2086O0OOoO0OOo(), f, 0.0f, 1.0f, 0.0f);
        } else {
            this.f2698O000oO000o = new ScaleInTransformer(f, this.f2701oOooOoOooO.m2098OOOoOOOo());
        }
        this.f2700oOoOoOoO.addTransformer(this.f2698O000oO000o);
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public void m2129O0OOoO0OOo(int i) {
        this.f2701oOooOoOooO.m2113Ooo00Ooo00(i);
    }

    /* renamed from: oOOooşoOOooವş */
    public void m2130oOOoooOOoo(Context context, AttributeSet attributeSet) {
        this.f2702oOooooOooo.m2124oOooOoOooO(context, attributeSet);
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public CompositePageTransformer m2131oOoOoOoO() {
        return this.f2700oOoOoOoO;
    }

    /* renamed from: oOooOęoOooOၑę */
    public void m2132oOooOoOooO() {
        m2127O00ooO00oo();
        MarginPageTransformer marginPageTransformer = new MarginPageTransformer(this.f2701oOooOoOooO.m2087O0Oo0O0Oo0());
        this.f2699oOOoooOOoo = marginPageTransformer;
        this.f2700oOoOoOoO.addTransformer(marginPageTransformer);
    }

    /* renamed from: oOoooĚoOoooюĚ */
    public oOoOoOoO m2133oOooooOooo() {
        if (this.f2701oOooOoOooO == null) {
            this.f2701oOooOoOooO = new oOoOoOoO();
        }
        return this.f2701oOooOoOooO;
    }
}
