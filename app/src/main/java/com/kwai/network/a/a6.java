package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.webkit.ProxyConfig;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.b0;
import com.kwai.network.a.dc;
import com.kwai.network.a.hn;
import com.kwai.network.a.lt;
import com.kwai.network.sdk.impl.R$drawable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class a6 implements hn {
    public final Map<String, Integer> a;

    public class a implements b0.c {
        public final /* synthetic */ WeakReference a;

        public a(a6 a6Var, WeakReference weakReference) {
            this.a = weakReference;
        }
    }

    public a6() {
        HashMap map = new HashMap();
        this.a = map;
        map.put("ad_i18n_ads_reward_no_sound", Integer.valueOf(R$drawable.kwai_network_ads_no_sound));
        map.put("ad_i18n_ads_reward_with_sound", Integer.valueOf(R$drawable.kwai_network_ads_with_sound));
        map.put("ad_i18n_riaid_icon_link_black", Integer.valueOf(R$drawable.kwai_network_riaid_icon_link_black));
    }

    @Nullable
    public final b0.a a() {
        b0 b0Var = (b0) ServiceManager.get(b0.class);
        if (b0Var != null) {
            return b0Var.get();
        }
        return null;
    }

    @Override // com.kwai.network.a.hn
    public void a(@NonNull String str, @Nullable Drawable drawable, @Nullable Drawable drawable2, @Nullable hn.a aVar) {
        String scheme = Uri.parse(str).getScheme();
        if (scheme == null) {
            if (aVar != null) {
                aVar.a(new Exception("uri的scheme为空"), drawable2);
                return;
            } else {
                nd.c("LoadImageService", "listener 为空");
                return;
            }
        }
        if (!scheme.equalsIgnoreCase(ProxyConfig.MATCH_HTTP) && !scheme.equalsIgnoreCase("https")) {
            nd.d("LoadImageService", "加载的非网络图片 url: " + str);
        } else if (TextUtils.isEmpty(str)) {
            if (aVar != null) {
                aVar.a(new Exception("图片为空"), drawable2);
            } else {
                nd.c("LoadImageService", "listener 为空");
            }
        }
        WeakReference weakReference = new WeakReference(aVar);
        b0.a aVarA = a();
        if (aVarA == null) {
            if (aVar != null) {
                aVar.a(new Exception("图片加载服务为空"), drawable2);
            }
            nd.c("LoadImageService", "图片加载服务为空");
            return;
        }
        a aVar2 = new a(this, weakReference);
        lt.a aVar3 = (lt.a) aVarA;
        if (str == null) {
            return;
        }
        String strA = aVar3.a((Object) str);
        if (aVar3.e == null) {
            aVar3.e = Bitmap.Config.ARGB_8888;
        }
        dc.a aVarA2 = new dc.a().a(aVar3.e);
        aVarA2.i = false;
        aVarA2.h = true;
        aVarA2.a = aVar3.c;
        int i = aVar3.d;
        aVarA2.b = i;
        aVarA2.c = i;
        ec.a().a(strA, new pc(aVar3.a, aVar3.b), new dc(aVarA2), new it(aVar3, aVar2));
    }

    @Override // com.kwai.network.a.hn
    public void a(@NonNull String str, @NonNull ImageView imageView) {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (scheme == null) {
            return;
        }
        if (!scheme.equalsIgnoreCase(ProxyConfig.MATCH_HTTP) && !scheme.equalsIgnoreCase("https")) {
            if (scheme.equalsIgnoreCase("file") && TextUtils.equals(uri.getHost(), com.thinkup.expressad.foundation.m0.mn.n)) {
                Integer num = this.a.get(uri.getQueryParameter("id"));
                if (num != null) {
                    imageView.setImageResource(num.intValue());
                    return;
                }
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("加载本地图片 url：");
            sb.append(str);
            nd.d("LoadImageService", sb.toString());
        }
        if (TextUtils.isEmpty(str)) {
            nd.c("LoadImageService", "解析url失败 url：" + str);
            return;
        }
        b0.a aVarA = a();
        if (aVarA != null) {
            y5 y5Var = new y5(this, null);
            lt.a aVar = (lt.a) aVarA;
            if (imageView == null || str == null) {
                return;
            }
            String strA = aVar.a((Object) str);
            if (aVar.e == null) {
                aVar.e = Bitmap.Config.ARGB_8888;
            }
            dc.a aVarA2 = new dc.a().a(aVar.e);
            aVarA2.i = false;
            aVarA2.h = true;
            aVarA2.a = aVar.c;
            int i = aVar.d;
            aVarA2.b = i;
            aVarA2.c = i;
            dc dcVar = new dc(aVarA2);
            ec ecVarA = ec.a();
            ht htVar = new ht(aVar, y5Var);
            ecVarA.getClass();
            ecVarA.a(strA, new dd(imageView), dcVar, htVar, null);
        }
    }

    @Override // com.kwai.network.a.hn
    public void a(@NonNull String str, @NonNull sn snVar, int i, int i2) {
        StringBuilder sb;
        String str2;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (scheme == null) {
            return;
        }
        if (!scheme.equalsIgnoreCase(ProxyConfig.MATCH_HTTP) && !scheme.equalsIgnoreCase("https")) {
            if (!scheme.equalsIgnoreCase("file")) {
                sb = new StringBuilder();
                str2 = "加载其他类型图片 url：";
            } else {
                if (TextUtils.equals(uri.getHost(), com.thinkup.expressad.foundation.m0.mn.n)) {
                    Integer num = this.a.get(uri.getQueryParameter("id"));
                    if (num != null) {
                        snVar.setImageResource(num.intValue());
                        return;
                    }
                    return;
                }
                sb = new StringBuilder();
                str2 = "加载本地图片 url：";
            }
            sb.append(str2);
            sb.append(str);
            nd.d("LoadImageService", sb.toString());
        }
        if (TextUtils.isEmpty(str)) {
            nd.c("LoadImageService", "解析url失败 url：" + str);
            return;
        }
        b0.a aVarA = a();
        if (aVarA != null) {
            lt.a aVar = (lt.a) aVarA;
            aVar.a = i;
            aVar.b = i2;
            z5 z5Var = new z5(this, snVar, i, i2, null);
            nd.a("ImageServiceImpl", "Start");
            if (snVar == null || str == null) {
                return;
            }
            String strA = aVar.a((Object) str);
            if (aVar.e == null) {
                aVar.e = Bitmap.Config.ARGB_8888;
            }
            dc.a aVarA2 = new dc.a().a(aVar.e);
            aVarA2.i = true;
            aVarA2.h = true;
            aVarA2.a = aVar.c;
            int i3 = aVar.d;
            aVarA2.b = i3;
            aVarA2.c = i3;
            dc dcVar = new dc(aVarA2);
            ec ecVarA = ec.a();
            jt jtVar = new jt(aVar, z5Var, snVar);
            ecVarA.getClass();
            ecVarA.a(strA, new dd(snVar), dcVar, jtVar, null);
        }
    }
}
