package com.kwai.network.library.base.constants;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.f;
import com.kwai.network.a.nd;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kwai/network/library/base/constants/CleanablePaths;", "", "()V", "CACHE_PATH_INIT_CRASH_TAG", "", "SharedPreferencePath", "baseUtil_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes6.dex */
public final class CleanablePaths {

    @JvmField
    @NotNull
    public static final String CACHE_PATH_INIT_CRASH_TAG;

    @NotNull
    public static final CleanablePaths INSTANCE = new CleanablePaths();

    @Keep
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/kwai/network/library/base/constants/CleanablePaths$SharedPreferencePath;", "", "()V", "SP_CONFIG", "", "SP_DEBUG", "SP_NEO_CONFIG", "SP_SWITCH", "baseUtil_release"}, k = 1, mv = {1, 4, 1})
    public static final class SharedPreferencePath {

        @NotNull
        public static final SharedPreferencePath INSTANCE = new SharedPreferencePath();

        @NotNull
        public static final String SP_CONFIG = "alliance_sp_config";

        @NotNull
        public static final String SP_DEBUG = "alliance_sp_debug";

        @NotNull
        public static final String SP_NEO_CONFIG = "alliance_sp_neo_config";

        @NotNull
        public static final String SP_SWITCH = "alliance_sp_switch";
    }

    static {
        String str;
        StringBuilder sb = new StringBuilder();
        Context context = ServiceManager.getContext();
        if (TextUtils.isEmpty(f.h)) {
            String path = null;
            if (f.e()) {
                try {
                    File externalFilesDir = context.getExternalFilesDir(null);
                    if (externalFilesDir != null) {
                        path = externalFilesDir.getPath();
                    }
                } catch (Exception e) {
                    nd.b(e);
                }
            }
            if (TextUtils.isEmpty(path)) {
                path = context.getFilesDir().getPath();
            }
            str = path + File.separator + "kwaiadsdk";
            f.h = str;
        } else {
            str = f.h;
        }
        sb.append(str);
        sb.append("/debug/initCrashTag");
        CACHE_PATH_INIT_CRASH_TAG = sb.toString();
    }
}
