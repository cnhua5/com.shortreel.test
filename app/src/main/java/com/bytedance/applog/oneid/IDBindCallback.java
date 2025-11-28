package com.bytedance.applog.oneid;

import androidx.annotation.Keep;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/applog/oneid/IDBindCallback;", "", "onFail", "", "code", "", PglCryptUtils.KEY_MESSAGE, "", "onSuccess", "result", "Lcom/bytedance/applog/oneid/IDBindResult;", "agent_liteGlobalRelease"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes3.dex */
public interface IDBindCallback {
    void onFail(int code, @Nullable String message);

    void onSuccess(@Nullable IDBindResult result);
}
