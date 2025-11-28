package com.lxj.xpopup.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes6.dex */
public final class XPermission {

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static List f13607O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static XPermission f13608O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static oOooOoOooO f13609O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static oOooOoOooO f13610O0o00O0o00;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public List f13611O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public List f13612O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public List f13613O0O0oO0O0o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public List f13614oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public Set f13615oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Context f13616oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOooOoOooO f13617oOooooOooo;

    @RequiresApi(api = 23)
    public static class PermissionActivity extends Activity {
        public static final int TYPE_DRAW_OVERLAYS = 3;
        public static final int TYPE_RUNTIME = 1;
        public static final int TYPE_WRITE_SETTINGS = 2;

        public static void start(Context context, int i) {
            Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
            intent.addFlags(268435456);
            intent.putExtra("TYPE", i);
            context.startActivity(intent);
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        public void onActivityResult(int i, int i2, Intent intent) {
            if (i == 2) {
                if (XPermission.f13609O0OooO0Ooo == null) {
                    return;
                }
                if (XPermission.f13608O0Oo0O0Oo0.m12104O0oooO0ooo()) {
                    XPermission.f13609O0OooO0Ooo.onGranted();
                } else {
                    XPermission.f13609O0OooO0Ooo.onDenied();
                }
                oOooOoOooO unused = XPermission.f13609O0OooO0Ooo = null;
            } else if (i == 3) {
                if (XPermission.f13610O0o00O0o00 == null) {
                    return;
                }
                if (XPermission.f13608O0Oo0O0Oo0.m12105O0ooO0oo()) {
                    XPermission.f13610O0o00O0o00.onGranted();
                } else {
                    XPermission.f13610O0o00O0o00.onDenied();
                }
                oOooOoOooO unused2 = XPermission.f13610O0o00O0o00 = null;
            }
            finish();
        }

        @Override // android.app.Activity
        public void onCreate(Bundle bundle) {
            getWindow().addFlags(262672);
            getWindow().getAttributes().alpha = 0.0f;
            int intExtra = getIntent().getIntExtra("TYPE", 1);
            if (intExtra != 1) {
                if (intExtra == 2) {
                    super.onCreate(bundle);
                    XPermission.f13608O0Oo0O0Oo0.m12114OoO0oOoO0o(this, 2);
                    return;
                } else {
                    if (intExtra == 3) {
                        super.onCreate(bundle);
                        XPermission.f13608O0Oo0O0Oo0.m12113Oo0oOOo0oO(this, 3);
                        return;
                    }
                    return;
                }
            }
            if (XPermission.f13608O0Oo0O0Oo0 == null) {
                super.onCreate(bundle);
                Log.e("XPermission", "request permissions failed");
                finish();
                return;
            }
            XPermission.m12095oOOoooOOoo(XPermission.f13608O0Oo0O0Oo0);
            super.onCreate(bundle);
            if (XPermission.f13608O0Oo0O0Oo0.m12110Oo0OOOo0OO(this)) {
                finish();
                return;
            }
            if (XPermission.f13608O0Oo0O0Oo0.f13614oOOoooOOoo != null) {
                int size = XPermission.f13608O0Oo0O0Oo0.f13614oOOoooOOoo.size();
                if (size <= 0) {
                    finish();
                } else {
                    requestPermissions((String[]) XPermission.f13608O0Oo0O0Oo0.f13614oOOoooOOoo.toArray(new String[size]), 1);
                }
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
            XPermission.f13608O0Oo0O0Oo0.m12108OOoOOOoO(this);
            finish();
        }
    }

    /* renamed from: com.lxj.xpopup.util.XPermission$oOooOęoOooOၑę, reason: invalid class name */
    public interface oOooOoOooO {
        void onDenied();

        void onGranted();
    }

    /* renamed from: com.lxj.xpopup.util.XPermission$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC5480oOooooOooo {
    }

    public XPermission(Context context, String... strArr) {
        f13608O0Oo0O0Oo0 = this;
        this.f13616oOooOoOooO = context;
        m12109Oo00oOo00o(strArr);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static XPermission m12094O0o0oO0o0o(Context context, String... strArr) {
        XPermission xPermission = f13608O0Oo0O0Oo0;
        if (xPermission == null) {
            return new XPermission(context, strArr);
        }
        xPermission.f13616oOooOoOooO = context;
        xPermission.m12109Oo00oOo00o(strArr);
        return f13608O0Oo0O0Oo0;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static /* synthetic */ InterfaceC5480oOooooOooo m12095oOOoooOOoo(XPermission xPermission) {
        xPermission.getClass();
        return null;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public XPermission m12099O0o0OO0o0O(oOooOoOooO oooooooooo) {
        this.f13617oOooooOooo = oooooooooo;
        return this;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public List m12100O0oO0O0oO0() {
        return m12101O0oOOO0oOO(this.f13616oOooOoOooO.getPackageName());
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public List m12101O0oOOO0oOO(String str) {
        try {
            String[] strArr = this.f13616oOooOoOooO.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            return strArr == null ? Collections.EMPTY_LIST : Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return Collections.EMPTY_LIST;
        }
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final void m12102O0oOoO0oOo(Activity activity) {
        for (String str : this.f13614oOOoooOOoo) {
            if (m12103O0oo0O0oo0(str)) {
                this.f13611O000oO000o.add(str);
            } else {
                this.f13612O00ooO00oo.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.f13613O0O0oO0O0o.add(str);
                }
            }
        }
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public final boolean m12103O0oo0O0oo0(String str) {
        return ContextCompat.checkSelfPermission(this.f13616oOooOoOooO, str) == 0;
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public boolean m12104O0oooO0ooo() {
        return Settings.System.canWrite(this.f13616oOooOoOooO);
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean m12105O0ooO0oo() {
        return Settings.canDrawOverlays(this.f13616oOooOoOooO);
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public final boolean m12106OOOoOOOo(Intent intent) {
        return this.f13616oOooOoOooO.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public void m12107OOo0OOo0() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f13616oOooOoOooO.getPackageName()));
        if (m12106OOOoOOOo(intent)) {
            this.f13616oOooOoOooO.startActivity(intent.addFlags(268435456));
        }
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public final void m12108OOoOOOoO(Activity activity) {
        m12102O0oOoO0oOo(activity);
        m12112Oo0o0Oo0o0();
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public final void m12109Oo00oOo00o(String... strArr) {
        this.f13615oOoOoOoO = new LinkedHashSet();
        f13607O0OOoO0OOo = m12100O0oO0O0oO0();
        if (strArr == null) {
            return;
        }
        for (String str : strArr) {
            for (String str2 : AbstractC5482oOooooOooo.m12129oOooOoOooO(str)) {
                if (f13607O0OOoO0OOo.contains(str2)) {
                    this.f13615oOoOoOoO.add(str2);
                }
            }
        }
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public final boolean m12110Oo0OOOo0OO(Activity activity) {
        return false;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public void m12111Oo0OoOo0Oo() {
        this.f13611O000oO000o = new ArrayList();
        this.f13614oOOoooOOoo = new ArrayList();
        for (String str : this.f13615oOoOoOoO) {
            if (m12103O0oo0O0oo0(str)) {
                this.f13611O000oO000o.add(str);
            } else {
                this.f13614oOOoooOOoo.add(str);
            }
        }
        if (this.f13614oOOoooOOoo.isEmpty()) {
            m12112Oo0o0Oo0o0();
        } else {
            m12115OoO0OoO0();
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m12112Oo0o0Oo0o0() {
        if (this.f13617oOooooOooo != null) {
            if (this.f13614oOOoooOOoo.size() == 0 || this.f13615oOoOoOoO.size() == this.f13611O000oO000o.size()) {
                this.f13617oOooooOooo.onGranted();
            } else if (!this.f13612O00ooO00oo.isEmpty()) {
                this.f13617oOooooOooo.onDenied();
            }
            this.f13617oOooooOooo = null;
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m12113Oo0oOOo0oO(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + this.f13616oOooOoOooO.getPackageName()));
        if (m12106OOOoOOOo(intent)) {
            activity.startActivityForResult(intent, i);
        } else {
            m12107OOo0OOo0();
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final void m12114OoO0oOoO0o(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f13616oOooOoOooO.getPackageName()));
        if (m12106OOOoOOOo(intent)) {
            activity.startActivityForResult(intent, i);
        } else {
            m12107OOo0OOo0();
        }
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final void m12115OoO0OoO0() {
        this.f13612O00ooO00oo = new ArrayList();
        this.f13613O0O0oO0O0o = new ArrayList();
        PermissionActivity.start(this.f13616oOooOoOooO, 1);
    }
}
