package com.shortreel.base.util.utils;

import android.text.TextUtils;
import com.google.common.base.OOo0OOo0;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R(\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR(\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/shortreel/base/util/utils/GUidManager;", "", "<init>", "()V", "", "value", "oOooOęoOooOၑę", "Ljava/lang/String;", "oOOooşoOOooವş", "()Ljava/lang/String;", "uUid", "oOoooĚoOoooюĚ", "O000oŠO000o͗Š", "uuid2", "Companion", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GUidManager {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static GUidManager f13859oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and from kotlin metadata */
    public String uUid;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and from kotlin metadata */
    public String uuid2;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R.\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00048F@BX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/shortreel/base/util/utils/GUidManager$Companion;", "", "<init>", "()V", "Lcom/shortreel/base/util/utils/GUidManager;", "value", "instance", "Lcom/shortreel/base/util/utils/GUidManager;", "oOooOęoOooOၑę", "()Lcom/shortreel/base/util/utils/GUidManager;", "getInstance$annotations", "app_ReelActGoogleRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final GUidManager m12236oOooOoOooO() {
            if (GUidManager.f13859oOoOoOoO == null) {
                synchronized (GUidManager.class) {
                    try {
                        if (GUidManager.f13859oOoOoOoO == null) {
                            GUidManager.f13859oOoOoOoO = new GUidManager(null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return GUidManager.f13859oOoOoOoO;
        }

        private Companion() {
        }
    }

    public /* synthetic */ GUidManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final GUidManager m12231oOoOoOoO() {
        return INSTANCE.m12236oOooOoOooO();
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters and from getter */
    public final String getUuid2() {
        return this.uuid2;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters and from getter */
    public final String getUUid() {
        return this.uUid;
    }

    private GUidManager() {
        if (TextUtils.isEmpty(this.uUid)) {
            String string = UUID.randomUUID().toString();
            this.uUid = string;
            Intrinsics.checkNotNull(string);
            this.uUid = StringsKt.replace$default(string, "-", "", false, 4, (Object) null);
        }
        if (OOo0OOo0.m10724oOooooOooo(this.uuid2)) {
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            this.uuid2 = StringsKt.replace$default(string2, "-", "", false, 4, (Object) null);
        }
    }
}
