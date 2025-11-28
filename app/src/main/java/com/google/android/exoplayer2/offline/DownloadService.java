package com.google.android.exoplayer2.offline;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.google.android.exoplayer2.offline.C4901oOooooOooo;
import com.google.android.exoplayer2.scheduler.Requirements;
import java.util.HashMap;
import java.util.List;
import p100Oo00Oo00.C1147oOooooOooo;
import p109Oo0OOo0O.oOOoooOOoo;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6453Oo0OoOo0Oo;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;

/* loaded from: classes4.dex */
public abstract class DownloadService extends Service {
    public static final String ACTION_ADD_DOWNLOAD = "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD";
    public static final String ACTION_INIT = "com.google.android.exoplayer.downloadService.action.INIT";
    public static final String ACTION_PAUSE_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS";
    public static final String ACTION_REMOVE_ALL_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS";
    public static final String ACTION_REMOVE_DOWNLOAD = "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD";
    private static final String ACTION_RESTART = "com.google.android.exoplayer.downloadService.action.RESTART";
    public static final String ACTION_RESUME_DOWNLOADS = "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS";
    public static final String ACTION_SET_REQUIREMENTS = "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS";
    public static final String ACTION_SET_STOP_REASON = "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON";
    public static final long DEFAULT_FOREGROUND_NOTIFICATION_UPDATE_INTERVAL = 1000;
    public static final int FOREGROUND_NOTIFICATION_ID_NONE = 0;
    public static final String KEY_CONTENT_ID = "content_id";
    public static final String KEY_DOWNLOAD_REQUEST = "download_request";
    public static final String KEY_FOREGROUND = "foreground";
    public static final String KEY_REQUIREMENTS = "requirements";
    public static final String KEY_STOP_REASON = "stop_reason";
    private static final String TAG = "DownloadService";
    private static final HashMap<Class<? extends DownloadService>, C4899oOooooOooo> downloadManagerHelpers = new HashMap<>();

    @StringRes
    private final int channelDescriptionResourceId;

    @Nullable
    private final String channelId;

    @StringRes
    private final int channelNameResourceId;
    private C4899oOooooOooo downloadManagerHelper;

    @Nullable
    private final oOoOoOoO foregroundNotificationUpdater;
    private boolean isDestroyed;
    private boolean isStopped;
    private int lastStartId;
    private boolean startedInForeground;
    private boolean taskRemoved;

    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$oOoOŞoOoO๓Ş, reason: invalid class name */
    public final class oOoOoOoO {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public boolean f11299O000oO000o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public boolean f11301oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final Handler f11302oOoOoOoO = new Handler(Looper.getMainLooper());

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final int f11303oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final long f11304oOooooOooo;

        public oOoOoOoO(int i, long j) {
            this.f11303oOooOoOooO = i;
            this.f11304oOooooOooo = j;
        }

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m9532O000oO000o() {
            this.f11301oOOoooOOoo = false;
            this.f11302oOoOoOoO.removeCallbacksAndMessages(null);
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final void m9533O00ooO00oo() {
            C4901oOooooOooo c4901oOooooOooo = ((C4899oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(DownloadService.this.downloadManagerHelper)).f11311oOooooOooo;
            Notification foregroundNotification = DownloadService.this.getForegroundNotification(c4901oOooooOooo.m9570O000oO000o(), c4901oOooooOooo.m9573O0OOoO0OOo());
            if (this.f11299O000oO000o) {
                ((NotificationManager) DownloadService.this.getSystemService("notification")).notify(this.f11303oOooOoOooO, foregroundNotification);
            } else {
                DownloadService.this.startForeground(this.f11303oOooOoOooO, foregroundNotification);
                this.f11299O000oO000o = true;
            }
            if (this.f11301oOOoooOOoo) {
                this.f11302oOoOoOoO.removeCallbacksAndMessages(null);
                this.f11302oOoOoOoO.postDelayed(new Runnable() { // from class: Oo00ɆOo00θɆ.O0OooūO0Oooېū
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f2717oOOoooOOoo.m9533O00ooO00oo();
                    }
                }, this.f11304oOooooOooo);
            }
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public void m9534oOOoooOOoo() {
            this.f11301oOOoooOOoo = true;
            m9533O00ooO00oo();
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m9535oOoOoOoO() {
            if (this.f11299O000oO000o) {
                return;
            }
            m9533O00ooO00oo();
        }

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public void m9536oOooooOooo() {
            if (this.f11299O000oO000o) {
                m9533O00ooO00oo();
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.offline.DownloadService$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class C4899oOooooOooo implements C4901oOooooOooo.oOOoooOOoo {

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public final Class f11305O000oO000o;

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public DownloadService f11306O00ooO00oo;

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public Requirements f11307O0O0oO0O0o;

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final oOOoooOOoo f11308oOOoooOOoo;

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public final boolean f11309oOoOoOoO;

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final Context f11310oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final C4901oOooooOooo f11311oOooooOooo;

        /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
        public void m9539O000oO000o(DownloadService downloadService) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f11306O00ooO00oo == downloadService);
            this.f11306O00ooO00oo = null;
        }

        /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
        public final void m9540O00ooO00oo() {
            if (this.f11309oOoOoOoO) {
                try {
                    AbstractC6462OooOoOooOo.m17662oOO0OoOO0O(this.f11310oOooOoOooO, DownloadService.m9524oOooOoOooO(this.f11310oOooOoOooO, this.f11305O000oO000o, DownloadService.ACTION_RESTART));
                    return;
                } catch (IllegalStateException unused) {
                    AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0(DownloadService.TAG, "Failed to restart (foreground launch restriction)");
                    return;
                }
            }
            try {
                this.f11310oOooOoOooO.startService(DownloadService.m9524oOooOoOooO(this.f11310oOooOoOooO, this.f11305O000oO000o, "com.google.android.exoplayer.downloadService.action.INIT"));
            } catch (IllegalStateException unused2) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0(DownloadService.TAG, "Failed to restart (process is idle)");
            }
        }

        /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
        public final boolean m9541O0O0oO0O0o(Requirements requirements) {
            return !AbstractC6462OooOoOooOo.m17674oOoOoOoO(this.f11307O0O0oO0O0o, requirements);
        }

        /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
        public final boolean m9542O0OOoO0OOo() {
            DownloadService downloadService = this.f11306O00ooO00oo;
            return downloadService == null || downloadService.m9530oOoOoOoO();
        }

        /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
        public boolean m9543O0Oo0O0Oo0() {
            boolean zM9578O0o0oO0o0o = this.f11311oOooooOooo.m9578O0o0oO0o0o();
            if (this.f11308oOOoooOOoo == null) {
                return !zM9578O0o0oO0o0o;
            }
            if (!zM9578O0o0oO0o0o) {
                m9544oOOoooOOoo();
                return true;
            }
            Requirements requirementsM9574O0Oo0O0Oo0 = this.f11311oOooooOooo.m9574O0Oo0O0Oo0();
            if (!this.f11308oOOoooOOoo.mo2275oOooOoOooO(requirementsM9574O0Oo0O0Oo0).equals(requirementsM9574O0Oo0O0Oo0)) {
                m9544oOOoooOOoo();
                return false;
            }
            if (!m9541O0O0oO0O0o(requirementsM9574O0Oo0O0Oo0)) {
                return true;
            }
            if (this.f11308oOOoooOOoo.mo2276oOooooOooo(requirementsM9574O0Oo0O0Oo0, this.f11310oOooOoOooO.getPackageName(), DownloadService.ACTION_RESTART)) {
                this.f11307O0O0oO0O0o = requirementsM9574O0Oo0O0Oo0;
                return true;
            }
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0(DownloadService.TAG, "Failed to schedule restart");
            m9544oOOoooOOoo();
            return false;
        }

        /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
        public final void m9544oOOoooOOoo() {
            Requirements requirements = new Requirements(0);
            if (m9541O0O0oO0O0o(requirements)) {
                this.f11308oOOoooOOoo.cancel();
                this.f11307O0O0oO0O0o = requirements;
            }
        }

        /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
        public void m9545oOoOoOoO(final DownloadService downloadService) {
            AbstractC6466oOooOoOooO.m17695O0O0oO0O0o(this.f11306O00ooO00oo == null);
            this.f11306O00ooO00oo = downloadService;
            if (this.f11311oOooooOooo.m9577O0o0OO0o0O()) {
                AbstractC6462OooOoOooOo.m17602Oo00oOo00o().postAtFrontOfQueue(new Runnable() { // from class: Oo00ɆOo00θɆ.O0Oo0ũO0Oo0ಒũ
                    @Override // java.lang.Runnable
                    public final void run() {
                        downloadService.m9528O0O0oO0O0o(this.f2716oOOoooOOoo.f11311oOooooOooo.m9570O000oO000o());
                    }
                });
            }
        }

        @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
        public void onDownloadChanged(C4901oOooooOooo c4901oOooooOooo, C1147oOooooOooo c1147oOooooOooo, Exception exc) {
            DownloadService downloadService = this.f11306O00ooO00oo;
            if (downloadService != null) {
                downloadService.m9526O000oO000o(c1147oOooooOooo);
            }
            if (m9542O0OOoO0OOo() && DownloadService.m9523oOOoooOOoo(c1147oOooooOooo.f2729oOooooOooo)) {
                AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0(DownloadService.TAG, "DownloadService wasn't running. Restarting.");
                m9540O00ooO00oo();
            }
        }

        @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
        public void onDownloadRemoved(C4901oOooooOooo c4901oOooooOooo, C1147oOooooOooo c1147oOooooOooo) {
            DownloadService downloadService = this.f11306O00ooO00oo;
            if (downloadService != null) {
                downloadService.m9527O00ooO00oo();
            }
        }

        @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
        public final void onIdle(C4901oOooooOooo c4901oOooooOooo) {
            DownloadService downloadService = this.f11306O00ooO00oo;
            if (downloadService != null) {
                downloadService.m9529O0OOoO0OOo();
            }
        }

        @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
        public void onInitialized(C4901oOooooOooo c4901oOooooOooo) {
            DownloadService downloadService = this.f11306O00ooO00oo;
            if (downloadService != null) {
                downloadService.m9528O0O0oO0O0o(c4901oOooooOooo.m9570O000oO000o());
            }
        }

        @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
        public void onRequirementsStateChanged(C4901oOooooOooo c4901oOooooOooo, Requirements requirements, int i) {
            m9543O0Oo0O0Oo0();
        }

        @Override // com.google.android.exoplayer2.offline.C4901oOooooOooo.oOOoooOOoo
        public void onWaitingForRequirementsChanged(C4901oOooooOooo c4901oOooooOooo, boolean z) {
            if (z || c4901oOooooOooo.m9572O0O0oO0O0o() || !m9542O0OOoO0OOo()) {
                return;
            }
            List listM9570O000oO000o = c4901oOooooOooo.m9570O000oO000o();
            for (int i = 0; i < listM9570O000oO000o.size(); i++) {
                if (((C1147oOooooOooo) listM9570O000oO000o.get(i)).f2729oOooooOooo == 0) {
                    m9540O00ooO00oo();
                    return;
                }
            }
        }

        public C4899oOooooOooo(Context context, C4901oOooooOooo c4901oOooooOooo, boolean z, oOOoooOOoo oooooooooo, Class cls) {
            this.f11310oOooOoOooO = context;
            this.f11311oOooooOooo = c4901oOooooOooo;
            this.f11309oOoOoOoO = z;
            this.f11308oOOoooOOoo = oooooooooo;
            this.f11305O000oO000o = cls;
            c4901oOooooOooo.m9593oOOoooOOoo(this);
            m9543O0Oo0O0Oo0();
        }
    }

    public DownloadService(int i) {
        this(i, 1000L);
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static void m9522O0Oo0O0Oo0(Context context, Intent intent, boolean z) {
        if (z) {
            AbstractC6462OooOoOooOo.m17662oOO0OoOO0O(context, intent);
        } else {
            context.startService(intent);
        }
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z) {
        return buildAddDownloadIntent(context, cls, downloadRequest, 0, z);
    }

    public static Intent buildPauseDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return m9525oOooooOooo(context, cls, ACTION_PAUSE_DOWNLOADS, z);
    }

    public static Intent buildRemoveAllDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return m9525oOooooOooo(context, cls, ACTION_REMOVE_ALL_DOWNLOADS, z);
    }

    public static Intent buildRemoveDownloadIntent(Context context, Class<? extends DownloadService> cls, String str, boolean z) {
        return m9525oOooooOooo(context, cls, ACTION_REMOVE_DOWNLOAD, z).putExtra("content_id", str);
    }

    public static Intent buildResumeDownloadsIntent(Context context, Class<? extends DownloadService> cls, boolean z) {
        return m9525oOooooOooo(context, cls, ACTION_RESUME_DOWNLOADS, z);
    }

    public static Intent buildSetRequirementsIntent(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z) {
        return m9525oOooooOooo(context, cls, ACTION_SET_REQUIREMENTS, z).putExtra("requirements", requirements);
    }

    public static Intent buildSetStopReasonIntent(Context context, Class<? extends DownloadService> cls, @Nullable String str, int i, boolean z) {
        return m9525oOooooOooo(context, cls, ACTION_SET_STOP_REASON, z).putExtra("content_id", str).putExtra("stop_reason", i);
    }

    public static void clearDownloadManagerHelpers() {
        downloadManagerHelpers.clear();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static boolean m9523oOOoooOOoo(int i) {
        return i == 2 || i == 5 || i == 7;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static Intent m9524oOooOoOooO(Context context, Class cls, String str) {
        return new Intent(context, (Class<?>) cls).setAction(str);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static Intent m9525oOooooOooo(Context context, Class cls, String str, boolean z) {
        return m9524oOooOoOooO(context, cls, str).putExtra("foreground", z);
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, boolean z) {
        m9522O0Oo0O0Oo0(context, buildAddDownloadIntent(context, cls, downloadRequest, z), z);
    }

    public static void sendPauseDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        m9522O0Oo0O0Oo0(context, buildPauseDownloadsIntent(context, cls, z), z);
    }

    public static void sendRemoveAllDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        m9522O0Oo0O0Oo0(context, buildRemoveAllDownloadsIntent(context, cls, z), z);
    }

    public static void sendRemoveDownload(Context context, Class<? extends DownloadService> cls, String str, boolean z) {
        m9522O0Oo0O0Oo0(context, buildRemoveDownloadIntent(context, cls, str, z), z);
    }

    public static void sendResumeDownloads(Context context, Class<? extends DownloadService> cls, boolean z) {
        m9522O0Oo0O0Oo0(context, buildResumeDownloadsIntent(context, cls, z), z);
    }

    public static void sendSetRequirements(Context context, Class<? extends DownloadService> cls, Requirements requirements, boolean z) {
        m9522O0Oo0O0Oo0(context, buildSetRequirementsIntent(context, cls, requirements, z), z);
    }

    public static void sendSetStopReason(Context context, Class<? extends DownloadService> cls, @Nullable String str, int i, boolean z) {
        m9522O0Oo0O0Oo0(context, buildSetStopReasonIntent(context, cls, str, i, z), z);
    }

    public static void start(Context context, Class<? extends DownloadService> cls) {
        context.startService(m9524oOooOoOooO(context, cls, "com.google.android.exoplayer.downloadService.action.INIT"));
    }

    public static void startForeground(Context context, Class<? extends DownloadService> cls) {
        AbstractC6462OooOoOooOo.m17662oOO0OoOO0O(context, m9525oOooooOooo(context, cls, "com.google.android.exoplayer.downloadService.action.INIT", true));
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final void m9526O000oO000o(C1147oOooooOooo c1147oOooooOooo) {
        if (this.foregroundNotificationUpdater != null) {
            if (m9523oOOoooOOoo(c1147oOooooOooo.f2729oOooooOooo)) {
                this.foregroundNotificationUpdater.m9534oOOoooOOoo();
            } else {
                this.foregroundNotificationUpdater.m9536oOooooOooo();
            }
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final void m9527O00ooO00oo() {
        oOoOoOoO oooooooo = this.foregroundNotificationUpdater;
        if (oooooooo != null) {
            oooooooo.m9536oOooooOooo();
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m9528O0O0oO0O0o(List list) {
        if (this.foregroundNotificationUpdater != null) {
            for (int i = 0; i < list.size(); i++) {
                if (m9523oOOoooOOoo(((C1147oOooooOooo) list.get(i)).f2729oOooooOooo)) {
                    this.foregroundNotificationUpdater.m9534oOOoooOOoo();
                    return;
                }
            }
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public final void m9529O0OOoO0OOo() {
        oOoOoOoO oooooooo = this.foregroundNotificationUpdater;
        if (oooooooo != null) {
            oooooooo.m9532O000oO000o();
        }
        if (((C4899oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.downloadManagerHelper)).m9543O0Oo0O0Oo0()) {
            if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 28 || !this.taskRemoved) {
                this.isStopped |= stopSelfResult(this.lastStartId);
            } else {
                stopSelf();
                this.isStopped = true;
            }
        }
    }

    public abstract C4901oOooooOooo getDownloadManager();

    public abstract Notification getForegroundNotification(List list, int i);

    public abstract oOOoooOOoo getScheduler();

    public final void invalidateForegroundNotification() {
        oOoOoOoO oooooooo = this.foregroundNotificationUpdater;
        if (oooooooo == null || this.isDestroyed) {
            return;
        }
        oooooooo.m9536oOooooOooo();
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final boolean m9530oOoOoOoO() {
        return this.isStopped;
    }

    @Override // android.app.Service
    @Nullable
    public final IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Service
    public void onCreate() {
        String str = this.channelId;
        if (str != null) {
            AbstractC6453Oo0OoOo0Oo.m17466oOooOoOooO(this, str, this.channelNameResourceId, this.channelDescriptionResourceId, 2);
        }
        Class<?> cls = getClass();
        HashMap<Class<? extends DownloadService>, C4899oOooooOooo> map = downloadManagerHelpers;
        C4899oOooooOooo c4899oOooooOooo = (C4899oOooooOooo) map.get(cls);
        if (c4899oOooooOooo == null) {
            boolean z = this.foregroundNotificationUpdater != null;
            oOOoooOOoo scheduler = (z && (AbstractC6462OooOoOooOo.f17702oOooOoOooO < 31)) ? getScheduler() : null;
            C4901oOooooOooo downloadManager = getDownloadManager();
            downloadManager.m9587Oo00oOo00o();
            C4899oOooooOooo c4899oOooooOooo2 = new C4899oOooooOooo(getApplicationContext(), downloadManager, z, scheduler, cls);
            map.put(cls, c4899oOooooOooo2);
            c4899oOooooOooo = c4899oOooooOooo2;
        }
        this.downloadManagerHelper = c4899oOooooOooo;
        c4899oOooooOooo.m9545oOoOoOoO(this);
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.isDestroyed = true;
        ((C4899oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.downloadManagerHelper)).m9539O000oO000o(this);
        oOoOoOoO oooooooo = this.foregroundNotificationUpdater;
        if (oooooooo != null) {
            oooooooo.m9532O000oO000o();
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        String action;
        String stringExtra;
        C4901oOooooOooo c4901oOooooOooo;
        oOoOoOoO oooooooo;
        this.lastStartId = i2;
        this.taskRemoved = false;
        if (intent != null) {
            action = intent.getAction();
            stringExtra = intent.getStringExtra("content_id");
            this.startedInForeground |= intent.getBooleanExtra("foreground", false) || ACTION_RESTART.equals(action);
        } else {
            action = null;
            stringExtra = null;
        }
        if (action == null) {
            action = "com.google.android.exoplayer.downloadService.action.INIT";
        }
        c4901oOooooOooo = ((C4899oOooooOooo) AbstractC6466oOooOoOooO.m17693O000oO000o(this.downloadManagerHelper)).f11311oOooooOooo;
        switch (action) {
            case "com.google.android.exoplayer.downloadService.action.ADD_DOWNLOAD":
                DownloadRequest downloadRequest = (DownloadRequest) ((Intent) AbstractC6466oOooOoOooO.m17693O000oO000o(intent)).getParcelableExtra("download_request");
                if (downloadRequest != null) {
                    c4901oOooooOooo.m9594oOoOoOoO(downloadRequest, intent.getIntExtra("stop_reason", 0));
                    break;
                } else {
                    AbstractC6447O0oo0O0oo0.m17413oOoOoOoO(TAG, "Ignored ADD_DOWNLOAD: Missing download_request extra");
                    break;
                }
            case "com.google.android.exoplayer.downloadService.action.RESUME_DOWNLOADS":
                c4901oOooooOooo.m9587Oo00oOo00o();
                break;
            case "com.google.android.exoplayer.downloadService.action.RESTART":
            case "com.google.android.exoplayer.downloadService.action.INIT":
                break;
            case "com.google.android.exoplayer.downloadService.action.REMOVE_ALL_DOWNLOADS":
                c4901oOooooOooo.m9585OOo0OOo0();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_REQUIREMENTS":
                Requirements requirements = (Requirements) ((Intent) AbstractC6466oOooOoOooO.m17693O000oO000o(intent)).getParcelableExtra("requirements");
                if (requirements != null) {
                    c4901oOooooOooo.m9590Oo0o0Oo0o0(requirements);
                    break;
                } else {
                    AbstractC6447O0oo0O0oo0.m17413oOoOoOoO(TAG, "Ignored SET_REQUIREMENTS: Missing requirements extra");
                    break;
                }
            case "com.google.android.exoplayer.downloadService.action.PAUSE_DOWNLOADS":
                c4901oOooooOooo.m9584OOOoOOOo();
                break;
            case "com.google.android.exoplayer.downloadService.action.SET_STOP_REASON":
                if (!((Intent) AbstractC6466oOooOoOooO.m17693O000oO000o(intent)).hasExtra("stop_reason")) {
                    AbstractC6447O0oo0O0oo0.m17413oOoOoOoO(TAG, "Ignored SET_STOP_REASON: Missing stop_reason extra");
                    break;
                } else {
                    c4901oOooooOooo.m9591Oo0oOOo0oO(stringExtra, intent.getIntExtra("stop_reason", 0));
                    break;
                }
            case "com.google.android.exoplayer.downloadService.action.REMOVE_DOWNLOAD":
                if (stringExtra != null) {
                    c4901oOooooOooo.m9586OOoOOOoO(stringExtra);
                    break;
                } else {
                    AbstractC6447O0oo0O0oo0.m17413oOoOoOoO(TAG, "Ignored REMOVE_DOWNLOAD: Missing content_id extra");
                    break;
                }
            default:
                AbstractC6447O0oo0O0oo0.m17413oOoOoOoO(TAG, "Ignored unrecognized action: " + action);
                break;
        }
        if (AbstractC6462OooOoOooOo.f17702oOooOoOooO >= 26 && this.startedInForeground && (oooooooo = this.foregroundNotificationUpdater) != null) {
            oooooooo.m9535oOoOoOoO();
        }
        this.isStopped = false;
        if (c4901oOooooOooo.m9576O0o00O0o00()) {
            m9529O0OOoO0OOo();
        }
        return 1;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        this.taskRemoved = true;
    }

    public DownloadService(int i, long j) {
        this(i, j, null, 0, 0);
    }

    public static Intent buildAddDownloadIntent(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i, boolean z) {
        return m9525oOooooOooo(context, cls, ACTION_ADD_DOWNLOAD, z).putExtra("download_request", downloadRequest).putExtra("stop_reason", i);
    }

    public DownloadService(int i, long j, String str, int i2, int i3) {
        if (i == 0) {
            this.foregroundNotificationUpdater = null;
            this.channelId = null;
            this.channelNameResourceId = 0;
            this.channelDescriptionResourceId = 0;
            return;
        }
        this.foregroundNotificationUpdater = new oOoOoOoO(i, j);
        this.channelId = str;
        this.channelNameResourceId = i2;
        this.channelDescriptionResourceId = i3;
    }

    public static void sendAddDownload(Context context, Class<? extends DownloadService> cls, DownloadRequest downloadRequest, int i, boolean z) {
        m9522O0Oo0O0Oo0(context, buildAddDownloadIntent(context, cls, downloadRequest, i, z), z);
    }
}
