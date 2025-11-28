package p132OoOO0OoOO0;

import android.content.Context;
import java.io.File;
import p132OoOO0OoOO0.oOOoooOOoo;

/* renamed from: OoOO0ƏOoOO0ҞƏ.O00ooťO00ooӂť, reason: invalid class name */
/* loaded from: classes3.dex */
public final class O00ooO00oo extends oOOoooOOoo {

    /* renamed from: OoOO0ƏOoOO0ҞƏ.O00ooťO00ooӂť$oOooOęoOooOၑę, reason: invalid class name */
    public class oOooOoOooO implements oOOoooOOoo.oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ Context f3709oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ String f3710oOooooOooo;

        public oOooOoOooO(Context context, String str) {
            this.f3709oOooOoOooO = context;
            this.f3710oOooooOooo = str;
        }

        @Override // p132OoOO0OoOO0.oOOoooOOoo.oOooOoOooO
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public File mo3088oOooOoOooO() {
            File cacheDir = this.f3709oOooOoOooO.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f3710oOooooOooo != null ? new File(cacheDir, this.f3710oOooooOooo) : cacheDir;
        }
    }

    public O00ooO00oo(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public O00ooO00oo(Context context, String str, long j) {
        super(new oOooOoOooO(context, str), j);
    }
}
