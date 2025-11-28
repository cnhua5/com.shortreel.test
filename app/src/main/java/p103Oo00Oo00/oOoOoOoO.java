package p103Oo00Oo00;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.kuaishou.weapon.p0.t;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.thinkup.expressad.foundation.on.o;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/* renamed from: Oo00̥Oo00ழ̥.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class oOoOoOoO {
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static HashMap m2194oOOoooOOoo() {
        HashMap map = new HashMap();
        map.put(o.m0mo, "a");
        map.put("com.ss.android.ugc.aweme", "b");
        map.put("com.taobao.taobao", "c");
        map.put("com.eg.android.AlipayGphone", "d");
        map.put("com.autonavi.minimap", "e");
        map.put("com.sina.weibo", "f");
        map.put("com.baidu.searchbox", "g");
        map.put("com.tencent.mobileqq", CmcdData.STREAMING_FORMAT_HLS);
        map.put("com.sohu.inputmethod.sogou", "i");
        map.put("com.sohu.inputmethod.sogou.xiaomi", "j");
        map.put("com.baidu.BaiduMap", "k");
        map.put("com.sankuai.meituan", "l");
        map.put("com.qiyi.video", "m");
        map.put("com.smile.gifmaker", "n");
        map.put("com.tencent.qqlive", "o");
        map.put("com.xunmeng.pinduoduo", "p");
        map.put("com.jingdong.app.mall", "q");
        map.put("com.tencent.mtt", "r");
        map.put("com.ss.android.article.news", "s");
        map.put("com.tencent.news", IVideoEventLogger.LOG_CALLBACK_TIME);
        map.put("com.baidu.input", t.i);
        map.put("com.android.vending", "v");
        map.put("com.google.android.gms", SRStrategy.MEDIAINFO_KEY_WIDTH);
        return map;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m2195oOoOoOoO(Context context, String str) {
        PackageInfo packageInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            packageInfo = Build.VERSION.SDK_INT >= 30 ? packageManager.getPackageInfo(str, 1) : packageManager.getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        return packageInfo != null;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ void m2196oOooOoOooO(Context context, HashMap map, Map.Entry entry) {
        boolean zM2195oOoOoOoO = m2195oOoOoOoO(context, (String) entry.getKey());
        map.put((String) entry.getValue(), (zM2195oOoOoOoO ? 1 : 0) + "");
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static HashMap m2197oOooooOooo(final Context context) {
        HashMap mapM2194oOOoooOOoo = m2194oOOoooOOoo();
        if (mapM2194oOOoooOOoo == null) {
            return null;
        }
        final HashMap map = new HashMap();
        mapM2194oOOoooOOoo.entrySet().forEach(new Consumer() { // from class: Oo00̥Oo00ழ̥.oOoooĚoOoooюĚ
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                oOoOoOoO.m2196oOooOoOooO(context, map, (Map.Entry) obj);
            }
        });
        return map;
    }
}
