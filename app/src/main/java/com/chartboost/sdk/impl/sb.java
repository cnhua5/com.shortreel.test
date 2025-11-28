package com.chartboost.sdk.impl;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.chartboost.sdk.impl.qb;
import com.chartboost.sdk.impl.sb;
import com.chartboost.sdk.impl.tb;
import com.chartboost.sdk.internal.Model.CBError;
import com.kuaishou.weapon.p0.bg;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0006B=\u0012\u0006\u0010?\u001a\u00020=\u0012\u0006\u0010B\u001a\u00020@\u0012\b\u0010E\u001a\u0004\u0018\u00010C\u0012\b\u0010H\u001a\u0004\u0018\u00010F\u0012\b\b\u0002\u0010K\u001a\u00020I\u0012\u0006\u0010N\u001a\u00020L¢\u0006\u0004\bc\u0010dJ\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0006\u0010\u000fJ)\u0010\u0006\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0006\u0010\u0013J\u0017\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0006\u001a\u00060\u0010j\u0002`\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0006\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0006\u0010#J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010%J)\u0010\u0006\u001a\u00020\u00052\u0006\u0010$\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b\u0006\u0010(JC\u0010\u0006\u001a\u00020,2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010)\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b\u0006\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010/J\u001b\u00100\u001a\u0004\u0018\u00010\u00162\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b0\u0010\u0018J\u0017\u00101\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b3\u0010\u001eJ\u0019\u00100\u001a\u0004\u0018\u00010*2\u0006\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b0\u00104J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u00105J\u000f\u0010\u0017\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010/J1\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010+\u001a\u00020*2\b\u00106\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b\u0006\u00107J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u00102J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u00102J\u0019\u00108\u001a\u00020\u000b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b8\u0010\u001eJ\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\b2\u0006\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010;J\u0017\u0010.\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b.\u0010<R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010>R\u0014\u0010B\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010AR\u0016\u0010E\u001a\u0004\u0018\u00010C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010DR\u0016\u0010H\u001a\u0004\u0018\u00010F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010GR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010JR\u0014\u0010N\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010MR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00160O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010PR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020\b0R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010SR \u0010X\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00160U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0016\u0010^\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006e"}, d2 = {"Lcom/chartboost/sdk/impl/sb;", "Lcom/chartboost/sdk/impl/tb$a;", "Lcom/chartboost/sdk/impl/qb;", "Landroid/content/Context;", "context", "", "a", "(Landroid/content/Context;)V", "", "url", "filename", "", "showImmediately", "Lcom/chartboost/sdk/impl/l0;", TextureRenderKeys.KEY_IS_CALLBACK, "(Ljava/lang/String;Ljava/lang/String;ZLcom/chartboost/sdk/impl/l0;)V", "", "repeat", "forceDownload", "(Ljava/lang/String;IZ)V", "videoFilename", "(Ljava/lang/String;)Z", "Lcom/chartboost/sdk/impl/gb;", "b", "(Ljava/lang/String;)Lcom/chartboost/sdk/impl/gb;", "asset", "Lcom/chartboost/sdk/internal/video/repository/DownloadState;", "(Lcom/chartboost/sdk/impl/gb;)I", "videoAsset", "g", "(Lcom/chartboost/sdk/impl/gb;)Z", "videoFileName", "", "expectedContentSize", "adUnitVideoPrecacheTempCallback", "(Ljava/lang/String;Ljava/lang/String;JLcom/chartboost/sdk/impl/l0;)V", VideoThumbInfo.KEY_URI, "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/chartboost/sdk/internal/Model/CBError;", "error", "(Ljava/lang/String;Ljava/lang/String;Lcom/chartboost/sdk/internal/Model/CBError;)V", "isDownloadingOrDownloaded", "Ljava/io/File;", "dest", "Lcom/chartboost/sdk/impl/sb$a;", "(Ljava/lang/String;Ljava/lang/String;ZLcom/chartboost/sdk/impl/l0;ZLjava/io/File;)Lcom/chartboost/sdk/impl/sb$a;", "c", "()Z", "d", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/chartboost/sdk/impl/gb;)V", "f", "(Lcom/chartboost/sdk/impl/gb;)Ljava/io/File;", "()V", "destDir", "(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/io/File;)V", "e", "nextUrl", "nextFilename", "(Ljava/lang/String;Ljava/lang/String;)Z", "(Ljava/lang/String;)V", "Lcom/chartboost/sdk/impl/g2;", "Lcom/chartboost/sdk/impl/g2;", "networkRequestService", "Lcom/chartboost/sdk/impl/kb;", "Lcom/chartboost/sdk/impl/kb;", "policy", "Lcom/chartboost/sdk/impl/h2;", "Lcom/chartboost/sdk/impl/h2;", "reachability", "Lcom/chartboost/sdk/impl/f5;", "Lcom/chartboost/sdk/impl/f5;", "fileCache", "Lcom/chartboost/sdk/impl/z9;", "Lcom/chartboost/sdk/impl/z9;", "tempHelper", "Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "backgroundExecutor", "Ljava/util/Queue;", "Ljava/util/Queue;", "videoQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "downloadList", "Ljava/util/concurrent/ConcurrentHashMap;", "i", "Ljava/util/concurrent/ConcurrentHashMap;", "adUnitCallbackMap", "j", "videoMap", "Ljava/util/concurrent/atomic/AtomicInteger;", "k", "Ljava/util/concurrent/atomic/AtomicInteger;", "repeatDownloadHandler", "Ljava/lang/Runnable;", "l", "Ljava/lang/Runnable;", "downloadRunnable", "<init>", "(Lcom/chartboost/sdk/impl/g2;Lcom/chartboost/sdk/impl/kb;Lcom/chartboost/sdk/impl/h2;Lcom/chartboost/sdk/impl/f5;Lcom/chartboost/sdk/impl/z9;Ljava/util/concurrent/ScheduledExecutorService;)V", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nVideoRepositoryMediaPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoRepositoryMediaPlayer.kt\ncom/chartboost/sdk/internal/video/repository/mediaplayer/VideoRepositoryMediaPlayer\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,527:1\n13579#2,2:528\n32#3,2:530\n1#4:532\n1855#5,2:533\n*S KotlinDebug\n*F\n+ 1 VideoRepositoryMediaPlayer.kt\ncom/chartboost/sdk/internal/video/repository/mediaplayer/VideoRepositoryMediaPlayer\n*L\n81#1:528,2\n244#1:530,2\n343#1:533,2\n*E\n"})
/* loaded from: classes4.dex */
public final class sb implements tb.a, qb {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final g2 networkRequestService;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final kb policy;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public final h2 reachability;

    /* renamed from: d, reason: from kotlin metadata */
    @Nullable
    public final f5 fileCache;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final z9 tempHelper;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ScheduledExecutorService backgroundExecutor;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Queue<VideoAsset> videoQueue;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentLinkedQueue<String> downloadList;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, l0> adUnitCallbackMap;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<String, VideoAsset> videoMap;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public AtomicInteger repeatDownloadHandler;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Runnable downloadRunnable;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/chartboost/sdk/impl/sb$a;", "", "<init>", "(Ljava/lang/String;I)V", "b", "c", "d", "ChartboostMonetization-9.8.3_productionRelease"}, k = 1, mv = {1, 8, 0})
    public enum a {
        CAN_NOT_DOWNLOAD,
        CREATE_ASSET_AND_DOWNLOAD,
        BRING_TO_FRONT_QUEUE_AND_DOWNLOAD
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.CAN_NOT_DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.CREATE_ASSET_AND_DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.BRING_TO_FRONT_QUEUE_AND_DOWNLOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 VideoRepositoryMediaPlayer.kt\ncom/chartboost/sdk/internal/video/repository/mediaplayer/VideoRepositoryMediaPlayer\n*L\n1#1,328:1\n343#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Long.valueOf(((VideoAsset) t).getCreationDate()), Long.valueOf(((VideoAsset) t2).getCreationDate()));
        }
    }

    public sb(@NotNull g2 networkRequestService, @NotNull kb policy, @Nullable h2 h2Var, @Nullable f5 f5Var, @NotNull z9 tempHelper, @NotNull ScheduledExecutorService backgroundExecutor) {
        Intrinsics.checkNotNullParameter(networkRequestService, "networkRequestService");
        Intrinsics.checkNotNullParameter(policy, "policy");
        Intrinsics.checkNotNullParameter(tempHelper, "tempHelper");
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        this.networkRequestService = networkRequestService;
        this.policy = policy;
        this.reachability = h2Var;
        this.fileCache = f5Var;
        this.tempHelper = tempHelper;
        this.backgroundExecutor = backgroundExecutor;
        this.videoQueue = new ConcurrentLinkedQueue();
        this.downloadList = new ConcurrentLinkedQueue<>();
        this.adUnitCallbackMap = new ConcurrentHashMap<>();
        this.videoMap = new ConcurrentHashMap<>();
        this.repeatDownloadHandler = new AtomicInteger(1);
        this.downloadRunnable = new Runnable() { // from class: o0OoOƺo0OoOပƺ.O0oOOŲO0oOOࢲŲ
            @Override // java.lang.Runnable
            public final void run() {
                sb.a(this.f17114oOOoooOOoo);
            }
        };
    }

    public final a a(String url, String filename, boolean showImmediately, l0 callback, boolean isDownloadingOrDownloaded, File dest) {
        l0 l0Var;
        String str;
        String str2;
        String str3;
        sb sbVar;
        if (showImmediately) {
            if (isDownloadingOrDownloaded) {
                if (this.adUnitCallbackMap.containsKey(url)) {
                    b7.a("Already downloading for show operation: " + filename, (Throwable) null, 2, (Object) null);
                    k9.a("Already downloading for show operation: " + filename);
                    a(url, filename, dest != null ? dest.length() : 0L, callback);
                    return a.CAN_NOT_DOWNLOAD;
                }
                str3 = url;
                l0Var = callback;
                str = "Register callback for show operation: ";
                str2 = filename;
                if (l0Var != null) {
                    b7.a(str + str2, (Throwable) null, 2, (Object) null);
                    k9.a(str + str2);
                    a(str3, str2, dest != null ? dest.length() : 0L, l0Var);
                    return a.CAN_NOT_DOWNLOAD;
                }
                sbVar = this;
            } else {
                l0Var = callback;
                str = "Register callback for show operation: ";
                str2 = filename;
                str3 = url;
                sbVar = this;
                b7.a("Not downloading for show operation: " + str2, (Throwable) null, 2, (Object) null);
                if (l0Var != null) {
                    VideoAsset videoAsset = sbVar.videoMap.get(str2);
                    if (Intrinsics.areEqual(videoAsset != null ? videoAsset.getFilename() : null, str2) || sbVar.adUnitCallbackMap.containsKey(str3)) {
                        sbVar.adUnitCallbackMap.put(str3, l0Var);
                        return a.BRING_TO_FRONT_QUEUE_AND_DOWNLOAD;
                    }
                }
            }
            if (l0Var != null) {
                b7.a(str + str2, (Throwable) null, 2, (Object) null);
                k9.a(str + str2);
                sbVar.adUnitCallbackMap.put(str3, l0Var);
            }
        } else if (b(url, filename) || isDownloadingOrDownloaded) {
            b7.a("Already queued or downloading for cache operation: " + filename, (Throwable) null, 2, (Object) null);
            k9.a("Already queued or downloading for cache operation: " + filename);
            return a.CAN_NOT_DOWNLOAD;
        }
        return a.CREATE_ASSET_AND_DOWNLOAD;
    }

    @Override // com.chartboost.sdk.impl.qb
    @Nullable
    public VideoAsset b(@NotNull String filename) {
        Intrinsics.checkNotNullParameter(filename, "filename");
        return this.videoMap.get(filename);
    }

    public final boolean c() {
        h2 h2Var = this.reachability;
        return h2Var != null && h2Var.e() && !this.policy.g() && this.downloadList.isEmpty();
    }

    public final File d(VideoAsset asset) {
        return this.tempHelper.a(asset.getDirectory(), asset.getFilename());
    }

    public final boolean e(VideoAsset asset) {
        f5 f5Var;
        if (asset == null || asset.getLocalFile() == null || (f5Var = this.fileCache) == null) {
            return false;
        }
        return f5Var.c(asset.getLocalFile());
    }

    public final boolean f(VideoAsset asset) {
        return this.tempHelper.b(asset.getDirectory(), asset.getFilename());
    }

    public boolean g(@Nullable VideoAsset videoAsset) {
        if (videoAsset == null || !e(videoAsset)) {
            return false;
        }
        File localFile = videoAsset.getLocalFile();
        String filename = videoAsset.getFilename();
        f5 f5Var = this.fileCache;
        if (f5Var == null || !f5Var.a(localFile)) {
            return false;
        }
        this.videoMap.remove(filename);
        return true;
    }

    public final void h(VideoAsset videoAsset) {
        b7.a("startDownloadNow: " + videoAsset.getUrl(), (Throwable) null, 2, (Object) null);
        if (a(videoAsset.getFilename())) {
            k9.a("File already downloaded or downloading: " + videoAsset.getFilename());
            String url = videoAsset.getUrl();
            l0 l0VarRemove = this.adUnitCallbackMap.remove(url);
            if (l0VarRemove != null) {
                l0VarRemove.a(url);
                return;
            }
            return;
        }
        k9.a("Start downloading " + videoAsset.getUrl());
        this.policy.a();
        this.downloadList.add(videoAsset.getUrl());
        h2 h2Var = this.reachability;
        File localFile = videoAsset.getLocalFile();
        Intrinsics.checkNotNull(localFile);
        this.networkRequestService.a(new tb(h2Var, localFile, videoAsset.getUrl(), this, k8.NORMAL, this.networkRequestService.getAppId()));
    }

    public final VideoAsset d(String filename) {
        VideoAsset videoAssetPoll;
        if (filename == null) {
            videoAssetPoll = this.videoQueue.poll();
        } else {
            VideoAsset videoAsset = null;
            for (VideoAsset videoAsset2 : this.videoQueue) {
                if (Intrinsics.areEqual(videoAsset2.getFilename(), filename)) {
                    videoAsset = videoAsset2;
                }
            }
            videoAssetPoll = videoAsset;
        }
        VideoAsset videoAsset3 = videoAssetPoll;
        if (videoAsset3 != null) {
            c(videoAsset3);
        }
        return videoAsset3;
    }

    public final boolean b(String nextUrl, String nextFilename) {
        if (this.videoQueue.size() <= 0) {
            return false;
        }
        for (VideoAsset videoAsset : this.videoQueue) {
            if (Intrinsics.areEqual(videoAsset.getUrl(), nextUrl) && Intrinsics.areEqual(videoAsset.getFilename(), nextFilename)) {
                return true;
            }
        }
        return false;
    }

    public final void c(VideoAsset videoAsset) {
        if (k9.a.d()) {
            File file = new File(videoAsset.getQueueFilePath());
            if (file.exists()) {
                file.delete();
            }
        }
    }

    public final boolean b() {
        f5 f5Var = this.fileCache;
        if (f5Var == null) {
            return false;
        }
        return this.policy.b(f5Var.b(f5Var.b()));
    }

    public final void c(String url) {
        for (VideoAsset videoAsset : new LinkedList(this.videoQueue)) {
            if (videoAsset != null && Intrinsics.areEqual(videoAsset.getUrl(), url)) {
                this.videoQueue.remove(videoAsset);
            }
        }
    }

    public final void b(VideoAsset videoAsset) throws IOException {
        if (k9.a.d()) {
            File file = new File(videoAsset.getQueueFilePath());
            try {
                file.createNewFile();
                file.setLastModified(x9.a());
            } catch (IOException e) {
                b7.b("Error while creating queue empty file: " + e, null, 2, null);
            }
        }
    }

    public final void a() {
        if (b()) {
            Collection<VideoAsset> collectionValues = this.videoMap.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "videoMap.values");
            Iterator it = CollectionsKt.sortedWith(collectionValues, new c()).iterator();
            while (it.hasNext()) {
                g((VideoAsset) it.next());
                if (!b()) {
                    return;
                }
            }
        }
    }

    public final void a(String url, String filename, File dest, File destDir) throws IOException {
        File fileD;
        StringBuilder sb = new StringBuilder();
        f5 f5Var = this.fileCache;
        sb.append((f5Var == null || (fileD = f5Var.d()) == null) ? null : fileD.getAbsolutePath());
        sb.append(File.separator);
        sb.append(filename);
        VideoAsset videoAsset = new VideoAsset(url, filename, dest, destDir, 0L, sb.toString(), 0L, 80, null);
        dest.setLastModified(videoAsset.getCreationDate());
        b(videoAsset);
        this.videoMap.putIfAbsent(filename, videoAsset);
        this.videoQueue.offer(videoAsset);
    }

    public static final void a(sb this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a((String) null, this$0.repeatDownloadHandler.incrementAndGet(), false);
    }

    @Override // com.chartboost.sdk.impl.qb
    public synchronized void a(@NotNull String url, @NotNull String filename, boolean showImmediately, @Nullable l0 callback) throws Throwable {
        Throwable th;
        File fileB;
        try {
            try {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(filename, "filename");
                b7.a("downloadVideoFile: " + url, (Throwable) null, 2, (Object) null);
                f5 f5Var = this.fileCache;
                if (f5Var != null) {
                    try {
                        fileB = f5Var.b();
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    fileB = null;
                }
                f5 f5Var2 = this.fileCache;
                int i = b.a[a(url, filename, showImmediately, callback, a(filename), f5Var2 != null ? f5Var2.a(fileB, filename) : null).ordinal()];
                if (i == 2) {
                    a(url, filename, new File(fileB, filename), fileB);
                    a(showImmediately ? filename : null, this.repeatDownloadHandler.get(), showImmediately);
                } else if (i == 3) {
                    qb.a.a(this, filename, 0, true, 2, null);
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    @Override // com.chartboost.sdk.impl.qb
    public int a(@Nullable VideoAsset asset) {
        if (asset == null) {
            return 0;
        }
        if (e(asset)) {
            return 5;
        }
        File fileD = d(asset);
        long length = fileD != null ? fileD.length() : 0L;
        if (asset.getExpectedFileSize() == 0) {
            return 0;
        }
        return c9.a(length / asset.getExpectedFileSize());
    }

    @Override // com.chartboost.sdk.impl.qb
    public void a(@NotNull Context context) {
        File[] precacheFiles;
        Intrinsics.checkNotNullParameter(context, "context");
        f5 f5Var = this.fileCache;
        if (f5Var == null || (precacheFiles = f5Var.c()) == null) {
            return;
        }
        Intrinsics.checkNotNullExpressionValue(precacheFiles, "precacheFiles");
        int length = precacheFiles.length;
        boolean z = false;
        int i = 0;
        while (i < length) {
            File file = precacheFiles[i];
            if (file.exists()) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "file.name");
                if (StringsKt.contains$default(name, bg.k, z, 2, (Object) null)) {
                    f5Var.a(file);
                    return;
                }
            }
            kb kbVar = this.policy;
            Intrinsics.checkNotNullExpressionValue(file, "file");
            if (kbVar.a(file)) {
                f5Var.a(file);
            } else {
                String name2 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "file.name");
                VideoAsset videoAsset = new VideoAsset("", name2, file, f5Var.b(), file.lastModified(), null, file.length(), 32, null);
                ConcurrentHashMap<String, VideoAsset> concurrentHashMap = this.videoMap;
                String name3 = file.getName();
                Intrinsics.checkNotNullExpressionValue(name3, "file.name");
                concurrentHashMap.put(name3, videoAsset);
            }
            i++;
            z = false;
        }
    }

    @Override // com.chartboost.sdk.impl.qb
    public boolean a(@NotNull String videoFilename) {
        Intrinsics.checkNotNullParameter(videoFilename, "videoFilename");
        VideoAsset videoAssetB = b(videoFilename);
        return (videoAssetB != null && f(videoAssetB)) || (videoAssetB != null && e(videoAssetB));
    }

    @Override // com.chartboost.sdk.impl.tb.a
    public void a(@NotNull String uri, @NotNull String videoFileName, @Nullable CBError error) throws IOException {
        String errorDesc;
        Unit unit;
        File localFile;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(videoFileName, "videoFileName");
        b7.a("onError: " + uri, (Throwable) null, 2, (Object) null);
        if (error == null || (errorDesc = error.getErrorDesc()) == null) {
            errorDesc = "Unknown error";
        }
        VideoAsset videoAssetB = b(videoFileName);
        if (videoAssetB != null && (localFile = videoAssetB.getLocalFile()) != null) {
            localFile.delete();
        }
        if (error == null || error.getType() != CBError.c.INTERNET_UNAVAILABLE) {
            c(uri);
            l0 l0Var = this.adUnitCallbackMap.get(uri);
            if (l0Var != null) {
                l0Var.a(uri);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                b7.b("Missing callback on error", null, 2, null);
            }
        } else if (videoAssetB != null) {
            this.videoQueue.add(videoAssetB);
            b(videoAssetB);
        }
        this.adUnitCallbackMap.remove(uri);
        this.videoMap.remove(videoFileName);
        a((String) null, this.repeatDownloadHandler.get(), false);
        b7.b("Video download failed: " + uri + " with error " + errorDesc, null, 2, null);
        k9.a("Video downloaded failed " + uri + " with error " + errorDesc);
        this.downloadList.remove(uri);
    }

    @Override // com.chartboost.sdk.impl.tb.a
    public void a(@NotNull String uri, @NotNull String videoFileName) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(videoFileName, "videoFileName");
        b7.a("onSuccess: " + uri, (Throwable) null, 2, (Object) null);
        k9.a("Video downloaded success " + uri);
        a();
        this.downloadList.remove(uri);
        this.adUnitCallbackMap.remove(uri);
        this.repeatDownloadHandler = new AtomicInteger(1);
        c(uri);
        a((String) null, this.repeatDownloadHandler.get(), false);
    }

    @Override // com.chartboost.sdk.impl.qb
    public void a(@Nullable String filename, int repeat, boolean forceDownload) {
        b7.a("startDownloadIfPossible: " + filename, (Throwable) null, 2, (Object) null);
        if (this.videoQueue.size() > 0) {
            if (!forceDownload && !c()) {
                k9.a("Can't cache next video at the moment");
                this.backgroundExecutor.schedule(this.downloadRunnable, repeat * 5000, TimeUnit.MILLISECONDS);
                return;
            }
            VideoAsset videoAssetD = d(filename);
            if (videoAssetD != null) {
                h(videoAssetD);
            }
        }
    }

    @Override // com.chartboost.sdk.impl.tb.a
    public void a(@NotNull String url, @NotNull String videoFileName, long expectedContentSize, @Nullable l0 adUnitVideoPrecacheTempCallback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(videoFileName, "videoFileName");
        b7.a("tempFileIsReady: " + videoFileName, (Throwable) null, 2, (Object) null);
        VideoAsset videoAssetB = b(videoFileName);
        if (expectedContentSize > 0 && videoAssetB != null) {
            videoAssetB.a(expectedContentSize);
        }
        if (videoAssetB != null) {
            this.videoMap.remove(videoFileName);
            this.videoMap.putIfAbsent(videoFileName, videoAssetB);
        }
        if (adUnitVideoPrecacheTempCallback == null) {
            adUnitVideoPrecacheTempCallback = this.adUnitCallbackMap.get(url);
        }
        if (adUnitVideoPrecacheTempCallback != null) {
            adUnitVideoPrecacheTempCallback.a(url);
        }
    }
}
