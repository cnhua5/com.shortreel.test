package sg.bigo.ads.common;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.vungle.ads.internal.model.AdPayload;
import java.io.File;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes8.dex */
public final class o {
    public static String a = "";

    public static String a(Context context) {
        String str;
        if (sg.bigo.ads.common.n.d.b() && !q.a((CharSequence) a)) {
            return a;
        }
        if (q.a((CharSequence) a)) {
            if (context == null) {
                str = "";
            } else {
                str = context.getFilesDir() + File.separator + "sg_bigo_ad";
            }
            a = str;
        }
        File file = new File(a);
        if (!file.exists()) {
            file.mkdirs();
        }
        return a;
    }

    public static String b(Context context) {
        return i(context) + File.separator + "files";
    }

    public static String c(Context context) {
        return i(context) + File.separator + "vpaid";
    }

    public static String d(Context context) {
        return i(context) + File.separator + "thumb";
    }

    public static String e(Context context) {
        return a(context) + File.separator + "image";
    }

    public static String f(Context context) {
        return a(context) + File.separator + "icon";
    }

    public static String g(Context context) {
        return a(context) + File.separator + "omsdk";
    }

    public static String h(Context context) {
        return a(context) + File.separator + "bannerjs";
    }

    private static String i(Context context) {
        return a(context) + File.separator + "video";
    }

    public static boolean a(Context context, String str) {
        return str != null && str.equals(b(context));
    }

    @Nullable
    public static String b(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return AdPayload.FILE_SCHEME + d(context) + File.separator + str;
    }
}
