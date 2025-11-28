package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.UUID;

/* loaded from: classes3.dex */
public interface ProgressUpdater {
    @NonNull
    Oo00oOo00o updateProgress(@NonNull Context context, @NonNull UUID uuid, @NonNull Data data);
}
