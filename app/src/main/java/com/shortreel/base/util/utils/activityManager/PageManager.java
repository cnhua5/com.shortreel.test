package com.shortreel.base.util.utils.activityManager;

import android.app.Activity;
import android.app.Application;
import android.os.Process;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 /2\u00020\u0001:\u0001/B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0003J\u001d\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0013\u0010(\u001a\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0 8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0011\u0010.\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/shortreel/base/util/utils/activityManager/PageManager;", "", "<init>", "()V", "Landroid/app/Application;", "application", "O0Oo0ũO0Oo0ಒũ", "(Landroid/app/Application;)Lcom/shortreel/base/util/utils/activityManager/PageManager;", "Landroid/app/Activity;", "activity", "", "oOOooşoOOooವş", "(Landroid/app/Activity;)V", "O0o0OŮO0o0OࢎŮ", "Ljava/lang/Class;", "activityClass", "", "oOoOŞoOoO๓Ş", "(Ljava/lang/Class;)Z", "O0OooūO0Oooېū", "O000oŠO000o͗Š", "isAdd", "", "pageName", "O0o00ŬO0o00̹Ŭ", "(ZLjava/lang/String;)V", "oOooOęoOooOၑę", "Ljava/lang/String;", "TAG", "oOoooĚoOoooюĚ", "Landroid/app/Application;", "mApplication", "", "Ljava/util/List;", "mActivityList", "Ljava/util/LinkedList;", "Ljava/util/LinkedList;", "pageList", "O0O0oŦO0O0oࢼŦ", "()Landroid/app/Activity;", "topActivity", "O00ooťO00ooӂť", "()Ljava/util/List;", "activityList", "O0OOoŨO0OOoચŨ", "()Ljava/lang/String;", "topPage", "Companion", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PageManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: O000oŠO000o͗Š */
    public static volatile PageManager f13891O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: from kotlin metadata */
    public LinkedList pageList;

    /* renamed from: oOoOŞoOoO๓Ş, reason: from kotlin metadata */
    public List mActivityList;

    /* renamed from: oOooOęoOooOၑę, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: oOoooĚoOoooюĚ, reason: from kotlin metadata */
    public Application mApplication;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/shortreel/base/util/utils/activityManager/PageManager$Companion;", "", "<init>", "()V", "Lcom/shortreel/base/util/utils/activityManager/PageManager;", "oOooOęoOooOၑę", "()Lcom/shortreel/base/util/utils/activityManager/PageManager;", "instance", "Lcom/shortreel/base/util/utils/activityManager/PageManager;", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPageManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PageManager.kt\ncom/shortreel/base/util/utils/activityManager/PageManager$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,420:1\n1#2:421\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOooOęoOooOၑę */
        public final PageManager m12267oOooOoOooO() {
            PageManager pageManager;
            PageManager pageManager2 = PageManager.f13891O000oO000o;
            if (pageManager2 != null) {
                return pageManager2;
            }
            synchronized (this) {
                pageManager = PageManager.f13891O000oO000o;
                if (pageManager == null) {
                    pageManager = new PageManager(null);
                    PageManager.f13891O000oO000o = pageManager;
                }
            }
            return pageManager;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PageManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: O000oŠO000o͗Š */
    public final void m12257O000oO000o() {
        try {
            m12262O0OooO0Ooo();
            Process.killProcess(Process.myPid());
            System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: O00ooťO00ooӂť */
    public final List m12258O00ooO00oo() {
        if (this.mActivityList == null) {
            this.mActivityList = new LinkedList();
        }
        List list = this.mActivityList;
        Intrinsics.checkNotNull(list);
        if (list.size() > 0) {
            List<Activity> list2 = this.mActivityList;
            Intrinsics.checkNotNull(list2);
            for (Activity activity : list2) {
            }
        }
        List list3 = this.mActivityList;
        Intrinsics.checkNotNull(list3, "null cannot be cast to non-null type kotlin.collections.MutableList<android.app.Activity>");
        return TypeIntrinsics.asMutableList(list3);
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ */
    public final Activity m12259O0O0oO0O0o() {
        List list = this.mActivityList;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (!list.isEmpty()) {
                List list2 = this.mActivityList;
                Intrinsics.checkNotNull(list2);
                int size = list2.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i = size - 1;
                        List list3 = this.mActivityList;
                        Intrinsics.checkNotNull(list3);
                        Activity activity = (Activity) list3.get(size);
                        if (activity != null && !activity.isFinishing()) {
                            return activity;
                        }
                        if (i < 0) {
                            break;
                        }
                        size = i;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: O0OOoŨO0OOoચŨ */
    public final String m12260O0OOoO0OOo() {
        LinkedList linkedList = this.pageList;
        if (linkedList == null) {
            return "";
        }
        Intrinsics.checkNotNull(linkedList);
        if (linkedList.size() <= 0) {
            return "";
        }
        LinkedList linkedList2 = this.pageList;
        Intrinsics.checkNotNull(linkedList2);
        Object first = linkedList2.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "getFirst(...)");
        return (String) first;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ */
    public final PageManager m12261O0Oo0O0Oo0(Application application) {
        this.mApplication = application;
        return this;
    }

    /* renamed from: O0OooūO0Oooېū */
    public final void m12262O0OooO0Ooo() {
        synchronized (PageManager.class) {
            try {
                Iterator it = m12258O00ooO00oo().iterator();
                while (it.hasNext()) {
                    Activity activity = (Activity) it.next();
                    it.remove();
                    activity.finish();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ */
    public final void m12263O0o00O0o00(boolean isAdd, String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        LinkedList linkedList = this.pageList;
        if (linkedList != null) {
            if (isAdd) {
                Intrinsics.checkNotNull(linkedList);
                linkedList.addFirst(pageName);
            } else {
                Intrinsics.checkNotNull(linkedList);
                linkedList.remove(pageName);
            }
        }
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ */
    public final void m12264O0o0OO0o0O(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (this.mActivityList == null) {
            return;
        }
        synchronized (PageManager.class) {
            try {
                List list = this.mActivityList;
                Intrinsics.checkNotNull(list);
                if (list.contains(activity)) {
                    List list2 = this.mActivityList;
                    Intrinsics.checkNotNull(list2);
                    list2.remove(activity);
                    String name = activity.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    m12263O0o00O0o00(false, name);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public final void m12265oOOoooOOoo(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        synchronized (PageManager.class) {
            try {
                List listM12258O00ooO00oo = m12258O00ooO00oo();
                if (!listM12258O00ooO00oo.contains(activity)) {
                    listM12258O00ooO00oo.add(activity);
                    String name = activity.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    m12263O0o00O0o00(true, name);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş */
    public final boolean m12266oOoOoOoO(Class activityClass) {
        Intrinsics.checkNotNullParameter(activityClass, "activityClass");
        List list = this.mActivityList;
        if (list == null) {
            return false;
        }
        Intrinsics.checkNotNull(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((Activity) it.next()).getClass(), activityClass)) {
                return true;
            }
        }
        return false;
    }

    private PageManager() {
        String simpleName = PageManager.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.TAG = simpleName;
        if (this.mActivityList == null) {
            this.mActivityList = new ArrayList();
            this.pageList = new LinkedList();
        }
    }
}
