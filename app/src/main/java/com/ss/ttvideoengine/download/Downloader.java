package com.ss.ttvideoengine.download;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.FeatureManager;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.database.KVDBManager;
import com.ss.ttvideoengine.download.DownloadTask;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.vmp.VMPHelper;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.thinkup.expressad.foundation.on.m.m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class Downloader {
    private static final int MESSAGE_COMPLETE = 3;
    private static final int MESSAGE_FAIL = 1;
    private static final int MESSAGE_LOADTASKS = 4;
    private static final int MESSAGE_OPEN_DB_FAIL = 5;
    private static final int MESSAGE_PROGRESS = 0;
    private static final int MESSAGE_SUSPEND = 2;
    private static final long MIN_FREE_SIZE = 1073741824;
    private static final int PRIVATE_MESSAGE_LOADALLTASK = 10;
    private static final int PRIVATE_MESSAGE_SAVETASK = 11;
    private static final String TAG = "TTVideoEngine.Downloader";
    private static final String dataBaseName = "TTVideoEngine_download_database_v01";
    private static final Downloader ourInstance = new Downloader();
    private static final String tasksIndex = "TTVideoEngine_download_index_v01";
    private ArrayList<DownloadTask> allTasks;
    private ArrayList<Long> indexArray;
    private long limitFreeDiskSize;
    private long maxDownloadOperationCount;
    private long maxTaskId;
    private boolean readAllTask;
    private ArrayList<DownloadTask> runingTasks;
    private ArrayList<DownloadTask> waitingTasks;
    private IDownloaderListener listener = null;
    private ArrayList<DownloadTask> temLoadedTasks = null;
    private boolean loadData = false;
    private Handler mHandler = null;
    private Context mContext = null;
    private KVDBManager dbObject = null;
    private TaskThread taskThread = new TaskThread();

    /* renamed from: com.ss.ttvideoengine.download.Downloader$1 */
    public class AnonymousClass1 extends Handler {
        final /* synthetic */ Downloader val$downloader;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Looper looper, Downloader downloader) {
            super(looper);
            downloader = downloader;
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            boolean z;
            long jLongValue;
            long jLongValue2;
            DownloadTask downloadTask;
            Downloader downloader;
            try {
                super.handleMessage(message);
                int i = message.what;
                int i2 = 0;
                if (i == 1) {
                    Object obj = message.obj;
                    if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        DownloadTask downloadTaskTaskForKey = Downloader.this.taskForKey((String) arrayList.get(0));
                        if (downloadTaskTaskForKey != null) {
                            Error error = (Error) arrayList.get(1);
                            if (!downloadTaskTaskForKey._shouldRetry(error)) {
                                downloadTaskTaskForKey.setState(5);
                            }
                            downloadTaskTaskForKey.receiveError(error);
                            ArrayList<String> arrayList2 = downloadTaskTaskForKey.mediaKeys;
                            if (arrayList2 == null || arrayList2.size() <= 0) {
                                return;
                            }
                            while (i2 < downloadTaskTaskForKey.mediaKeys.size()) {
                                DataLoaderHelper.getDataLoader().suspendedDownload(downloadTaskTaskForKey.mediaKeys.get(i2));
                                i2++;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i == 2) {
                    DownloadTask downloadTaskTaskForKey2 = Downloader.this.taskForKey((String) message.obj);
                    if (downloadTaskTaskForKey2 != null) {
                        if (downloadTaskTaskForKey2.getState() != 5 && downloadTaskTaskForKey2.getState() != 3) {
                            downloadTaskTaskForKey2.setState(3);
                        }
                        TTVideoEngineLog.d(Downloader.TAG, "[downloader] task did suspended " + downloadTaskTaskForKey2.toString());
                        Downloader.this.tryNextWaitingTask(downloadTaskTaskForKey2);
                        return;
                    }
                    return;
                }
                if (i != 0) {
                    if (i == 5) {
                        downloader.loadData = false;
                        TTVideoEngineLog.e(Downloader.TAG, "[downloader] create KV db fail");
                        if (downloader.listener != null) {
                            downloader.listener.downloaderDidLoadAllTask(downloader, null, new Error(Error.Download, Error.CreateDBFail, 0, "create kv db fail"));
                            return;
                        }
                        return;
                    }
                    if (i != 4 || downloader.listener == null) {
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList(downloader.temLoadedTasks);
                    if (arrayList3.size() > 0) {
                        downloader.maxTaskId = ((DownloadTask) arrayList3.get(arrayList3.size() - 1)).taskIdentifier;
                    }
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        downloader.indexArray.add(Long.valueOf(((DownloadTask) it.next()).taskIdentifier));
                    }
                    downloader.allTasks.clear();
                    downloader.allTasks.addAll(arrayList3);
                    downloader.readAllTask = true;
                    downloader.loadData = false;
                    TTVideoEngineLog.d(Downloader.TAG, "[downloader] did load alltask. size = " + arrayList3.size());
                    downloader.listener.downloaderDidLoadAllTask(downloader, arrayList3, null);
                    return;
                }
                try {
                    String[] strArrSplit = ((String) message.obj).split(",");
                    if (strArrSplit.length < 4) {
                        return;
                    }
                    long j = Long.parseLong(strArrSplit[0]);
                    long j2 = Long.parseLong(strArrSplit[1]);
                    TTVideoEngineLog.i(Downloader.TAG, "[downloader] download progress, bytesReceived = " + j + " expectedToReceive = " + j2);
                    if (j2 <= 0) {
                        return;
                    }
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[3];
                    DownloadTask downloadTaskTaskForKey3 = downloader.taskForKey(str);
                    if (downloadTaskTaskForKey3 == null) {
                        TTVideoEngineLog.e(Downloader.TAG, "[downloader] exect fail. key = " + str + ", task is null");
                        DataLoaderHelper.getDataLoader().suspendedDownload(str);
                        return;
                    }
                    if (downloadTaskTaskForKey3.getState() == 3 || downloadTaskTaskForKey3.getState() == 5) {
                        TTVideoEngineLog.i(Downloader.TAG, "[downloader] task should suspend. key = " + str + ", state = " + downloadTaskTaskForKey3.getState());
                        DataLoaderHelper.getDataLoader().suspendedDownload(str);
                        Downloader.this.tryNextWaitingTask(downloadTaskTaskForKey3);
                        return;
                    }
                    downloadTaskTaskForKey3.bytesReceivedMap.put(str, Long.valueOf(j));
                    downloadTaskTaskForKey3.bytesExpectedToReceiveMap.put(str, Long.valueOf(j2));
                    ArrayList<String> arrayList4 = downloadTaskTaskForKey3.mediaKeys;
                    if (arrayList4 == null || arrayList4.size() <= 0) {
                        z = false;
                        jLongValue = 0;
                        jLongValue2 = 0;
                    } else {
                        Iterator<String> it2 = downloadTaskTaskForKey3.mediaKeys.iterator();
                        z = true;
                        jLongValue = 0;
                        jLongValue2 = 0;
                        while (it2.hasNext()) {
                            String next = it2.next();
                            if (downloadTaskTaskForKey3.bytesReceivedMap.containsKey(next)) {
                                jLongValue += downloadTaskTaskForKey3.bytesReceivedMap.get(next).longValue();
                                jLongValue2 += downloadTaskTaskForKey3.bytesExpectedToReceiveMap.get(next).longValue();
                            } else {
                                z = false;
                            }
                        }
                    }
                    downloadTaskTaskForKey3.bytesReceived = jLongValue;
                    downloadTaskTaskForKey3.bytesExpectedToReceive = jLongValue2;
                    if (downloadTaskTaskForKey3.mFirstResumeCallback || (downloader = downloader) == null || downloader.listener == null) {
                        downloadTask = downloadTaskTaskForKey3;
                    } else {
                        downloader.listener.downloaderDidResume(downloader, downloadTaskTaskForKey3, downloadTaskTaskForKey3.bytesReceived, downloadTaskTaskForKey3.bytesExpectedToReceive);
                        downloadTask = downloadTaskTaskForKey3;
                        downloadTask.mFirstResumeCallback = true;
                    }
                    if (z) {
                        long j3 = downloadTask.bytesReceived;
                        if (j3 > 0 && j3 == downloadTask.bytesExpectedToReceive) {
                            downloadTask.availableLocalFilePath = str2;
                            downloadTask.downloadEnd();
                            return;
                        }
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j4 = jCurrentTimeMillis - downloadTask.updateTs;
                    if (j4 > 1000) {
                        long freeSize = TTHelper.getFreeSize(Downloader.this.mContext);
                        TTVideoEngineLog.i(Downloader.TAG, "[downloader] get free size, size = " + freeSize);
                        if (freeSize <= Downloader.this.getLimitFreeDiskSize()) {
                            downloadTask.receiveError(new Error(Error.Download, Error.NotEnoughDiskSpace, 0, "available size is less than " + Downloader.this.getLimitFreeDiskSize() + " Byte"));
                            if (downloadTask.mediaKeys != null) {
                                while (i2 < downloadTask.mediaKeys.size()) {
                                    DataLoaderHelper.getDataLoader().suspendedDownload(downloadTask.mediaKeys.get(i2));
                                    i2++;
                                }
                                return;
                            }
                            return;
                        }
                    }
                    if (downloadTask.updateTs < 1 || j4 >= 1000) {
                        TTVideoEngineLog.i(Downloader.TAG, "[downloader] notify listener. key = " + str);
                        Downloader downloader2 = downloader;
                        if (downloader2 != null && downloader2.listener != null && downloadTask.getState() != 3) {
                            downloader.listener.downloaderWriteData(downloader, downloadTask, downloadTask.bytesReceived - downloadTask.updateBytesReceived, j4);
                            DownloadTask downloadTask2 = downloadTask;
                            downloader.listener.downloaderProgress(downloader, downloadTask2, downloadTask.bytesReceived, downloadTask.bytesExpectedToReceive);
                            downloadTask = downloadTask2;
                        }
                        downloadTask.updateTs = jCurrentTimeMillis;
                        downloadTask.updateBytesReceived = downloadTask.bytesReceived;
                    }
                } catch (Throwable th) {
                    TTVideoEngineLog.d(th);
                }
            } catch (Throwable th2) {
                TTVideoEngineLog.d(th2);
            }
        }
    }

    public static class TaskThread {
        private Handler mHandler;
        private HandlerThread mHandlerThread;

        /* renamed from: com.ss.ttvideoengine.download.Downloader$TaskThread$1 */
        public class AnonymousClass1 extends Handler {
            public AnonymousClass1(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(@NonNull Message message) {
                SaveInfos saveInfos;
                try {
                    Object obj = message.obj;
                    if (!(obj instanceof ArrayList)) {
                        TTVideoEngineLog.d(Downloader.TAG, "[downloader] obj should instance of ArrayList");
                        return;
                    }
                    ArrayList arrayList = (ArrayList) obj;
                    Downloader downloader = (Downloader) arrayList.get(0);
                    int i = message.what;
                    if (i != 10) {
                        if (i == 11 && arrayList.size() == 2 && (saveInfos = (SaveInfos) arrayList.get(1)) != null) {
                            downloader.writeTask(saveInfos.task, saveInfos.alltasks);
                            return;
                        }
                        return;
                    }
                    downloader.dbObject = new KVDBManager(downloader.mContext, Downloader.dataBaseName);
                    if (!downloader.dbObject.isCreateDBSuccess()) {
                        if (downloader.mHandler != null) {
                            downloader.mHandler.sendMessage(Message.obtain(downloader.mHandler, 5));
                        }
                    } else {
                        TTVideoEngineLog.d(Downloader.TAG, "[downloader] open db success");
                        downloader.temLoadedTasks = downloader._loadAllTasks();
                        if (downloader.mHandler != null) {
                            downloader.mHandler.sendMessage(Message.obtain(downloader.mHandler, 4));
                        }
                    }
                } catch (Throwable th) {
                    TTVideoEngineLog.d(th);
                }
            }
        }

        public TaskThread() {
            try {
                HandlerThread handlerThread = new HandlerThread("vcloud.engine.download.tasks");
                this.mHandlerThread = handlerThread;
                handlerThread.start();
                this.mHandler = new Handler(this.mHandlerThread.getLooper()) { // from class: com.ss.ttvideoengine.download.Downloader.TaskThread.1
                    public AnonymousClass1(Looper looper) {
                        super(looper);
                    }

                    @Override // android.os.Handler
                    public void handleMessage(@NonNull Message message) {
                        SaveInfos saveInfos;
                        try {
                            Object obj = message.obj;
                            if (!(obj instanceof ArrayList)) {
                                TTVideoEngineLog.d(Downloader.TAG, "[downloader] obj should instance of ArrayList");
                                return;
                            }
                            ArrayList arrayList = (ArrayList) obj;
                            Downloader downloader = (Downloader) arrayList.get(0);
                            int i = message.what;
                            if (i != 10) {
                                if (i == 11 && arrayList.size() == 2 && (saveInfos = (SaveInfos) arrayList.get(1)) != null) {
                                    downloader.writeTask(saveInfos.task, saveInfos.alltasks);
                                    return;
                                }
                                return;
                            }
                            downloader.dbObject = new KVDBManager(downloader.mContext, Downloader.dataBaseName);
                            if (!downloader.dbObject.isCreateDBSuccess()) {
                                if (downloader.mHandler != null) {
                                    downloader.mHandler.sendMessage(Message.obtain(downloader.mHandler, 5));
                                }
                            } else {
                                TTVideoEngineLog.d(Downloader.TAG, "[downloader] open db success");
                                downloader.temLoadedTasks = downloader._loadAllTasks();
                                if (downloader.mHandler != null) {
                                    downloader.mHandler.sendMessage(Message.obtain(downloader.mHandler, 4));
                                }
                            }
                        } catch (Throwable th) {
                            TTVideoEngineLog.d(th);
                        }
                    }
                };
            } catch (Throwable th) {
                TTVideoEngineLog.d(th);
                this.mHandlerThread = null;
                this.mHandler = null;
            }
        }

        public void postMessage(ArrayList<Object> arrayList, int i) {
            if (this.mHandler == null || this.mHandlerThread == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.obj = arrayList;
            this.mHandler.sendMessage(messageObtain);
        }
    }

    private Downloader() {
        this.maxDownloadOperationCount = 0L;
        this.limitFreeDiskSize = 1073741824L;
        this.maxTaskId = 0L;
        this.allTasks = null;
        this.waitingTasks = null;
        this.runingTasks = null;
        this.indexArray = null;
        this.readAllTask = false;
        this.maxTaskId = -1L;
        this.allTasks = new ArrayList<>();
        this.indexArray = new ArrayList<>();
        this.waitingTasks = new ArrayList<>();
        this.runingTasks = new ArrayList<>();
        this.maxDownloadOperationCount = 1L;
        this.limitFreeDiskSize = 1073741824L;
        this.readAllTask = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x00bb A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #2 {all -> 0x00a5, blocks: (B:181:0x008e, B:183:0x00a0, B:186:0x00ad, B:188:0x00b5, B:190:0x00bb), top: B:281:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00dd A[Catch: all -> 0x01e3, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x01e3, blocks: (B:179:0x0077, B:195:0x00dd), top: B:279:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x01d2 A[Catch: all -> 0x01c9, TRY_LEAVE, TryCatch #3 {all -> 0x01c9, blocks: (B:257:0x01c5, B:260:0x01cb, B:262:0x01d2), top: B:283:0x01c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x01dc A[Catch: all -> 0x0039, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0039, blocks: (B:154:0x000b, B:160:0x0032, B:175:0x0057, B:176:0x0070, B:192:0x00d1, B:193:0x00d4, B:199:0x00fb, B:273:0x01f8, B:274:0x01fe, B:264:0x01dc, B:165:0x003c, B:172:0x004c, B:268:0x01ea), top: B:285:0x000b, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x01ed A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.ArrayList<com.ss.ttvideoengine.download.DownloadTask> _loadAllTasks() {
        /*
            Method dump skipped, instructions count: 515
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.download.Downloader._loadAllTasks():java.util.ArrayList");
    }

    private DownloadTask addTask(DownloadTask downloadTask) {
        DownloadTask downloadTask2;
        Throwable th;
        downloadTask.setDownloader(this);
        try {
            if (!this.readAllTask) {
                TTVideoEngineLog.e(TAG, "[downloader] should load all tasks first.");
                return null;
            }
            if (this.allTasks.contains(downloadTask)) {
                downloadTask2 = this.allTasks.get(this.allTasks.indexOf(downloadTask));
                try {
                    downloadTask2.setDownloader(this);
                    return downloadTask2;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        TTVideoEngineLog.d(th);
                    } catch (Throwable unused) {
                    }
                    return downloadTask2;
                }
            }
            long j = this.maxTaskId + 1;
            this.maxTaskId = j;
            downloadTask.taskIdentifier = j;
            if (this.indexArray.contains(Long.valueOf(j))) {
                TTVideoEngineLog.e(TAG, "[downloader] add task fail. taskIdentifier = " + this.maxTaskId);
                downloadTask = null;
            } else {
                this.indexArray.add(Long.valueOf(this.maxTaskId));
                this.allTasks.add(downloadTask);
            }
            saveTaskInfo(downloadTask);
            return downloadTask;
        } catch (Throwable th3) {
            downloadTask2 = downloadTask;
            th = th3;
        }
    }

    public static Downloader getInstance() {
        return ourInstance;
    }

    private String indexToString(ArrayList<Long> arrayList) {
        if (arrayList == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            sb.append(arrayList.get(i));
            if (i < arrayList.size() - 1) {
                sb.append(",");
            }
        }
        return sb.toString();
    }

    private void initHandle() {
        if (this.mHandler != null) {
            return;
        }
        this.mHandler = new Handler(TTHelper.getLooper()) { // from class: com.ss.ttvideoengine.download.Downloader.1
            final /* synthetic */ Downloader val$downloader;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Looper looper, Downloader this) {
                super(looper);
                downloader = this;
            }

            @Override // android.os.Handler
            public void handleMessage(@NonNull Message message) {
                boolean z;
                long jLongValue;
                long jLongValue2;
                DownloadTask downloadTask;
                Downloader downloader;
                try {
                    super.handleMessage(message);
                    int i = message.what;
                    int i2 = 0;
                    if (i == 1) {
                        Object obj = message.obj;
                        if (obj instanceof ArrayList) {
                            ArrayList arrayList = (ArrayList) obj;
                            DownloadTask downloadTaskTaskForKey = Downloader.this.taskForKey((String) arrayList.get(0));
                            if (downloadTaskTaskForKey != null) {
                                Error error = (Error) arrayList.get(1);
                                if (!downloadTaskTaskForKey._shouldRetry(error)) {
                                    downloadTaskTaskForKey.setState(5);
                                }
                                downloadTaskTaskForKey.receiveError(error);
                                ArrayList<String> arrayList2 = downloadTaskTaskForKey.mediaKeys;
                                if (arrayList2 == null || arrayList2.size() <= 0) {
                                    return;
                                }
                                while (i2 < downloadTaskTaskForKey.mediaKeys.size()) {
                                    DataLoaderHelper.getDataLoader().suspendedDownload(downloadTaskTaskForKey.mediaKeys.get(i2));
                                    i2++;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i == 2) {
                        DownloadTask downloadTaskTaskForKey2 = Downloader.this.taskForKey((String) message.obj);
                        if (downloadTaskTaskForKey2 != null) {
                            if (downloadTaskTaskForKey2.getState() != 5 && downloadTaskTaskForKey2.getState() != 3) {
                                downloadTaskTaskForKey2.setState(3);
                            }
                            TTVideoEngineLog.d(Downloader.TAG, "[downloader] task did suspended " + downloadTaskTaskForKey2.toString());
                            Downloader.this.tryNextWaitingTask(downloadTaskTaskForKey2);
                            return;
                        }
                        return;
                    }
                    if (i != 0) {
                        if (i == 5) {
                            downloader.loadData = false;
                            TTVideoEngineLog.e(Downloader.TAG, "[downloader] create KV db fail");
                            if (downloader.listener != null) {
                                downloader.listener.downloaderDidLoadAllTask(downloader, null, new Error(Error.Download, Error.CreateDBFail, 0, "create kv db fail"));
                                return;
                            }
                            return;
                        }
                        if (i != 4 || downloader.listener == null) {
                            return;
                        }
                        ArrayList arrayList3 = new ArrayList(downloader.temLoadedTasks);
                        if (arrayList3.size() > 0) {
                            downloader.maxTaskId = ((DownloadTask) arrayList3.get(arrayList3.size() - 1)).taskIdentifier;
                        }
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            downloader.indexArray.add(Long.valueOf(((DownloadTask) it.next()).taskIdentifier));
                        }
                        downloader.allTasks.clear();
                        downloader.allTasks.addAll(arrayList3);
                        downloader.readAllTask = true;
                        downloader.loadData = false;
                        TTVideoEngineLog.d(Downloader.TAG, "[downloader] did load alltask. size = " + arrayList3.size());
                        downloader.listener.downloaderDidLoadAllTask(downloader, arrayList3, null);
                        return;
                    }
                    try {
                        String[] strArrSplit = ((String) message.obj).split(",");
                        if (strArrSplit.length < 4) {
                            return;
                        }
                        long j = Long.parseLong(strArrSplit[0]);
                        long j2 = Long.parseLong(strArrSplit[1]);
                        TTVideoEngineLog.i(Downloader.TAG, "[downloader] download progress, bytesReceived = " + j + " expectedToReceive = " + j2);
                        if (j2 <= 0) {
                            return;
                        }
                        String str = strArrSplit[2];
                        String str2 = strArrSplit[3];
                        DownloadTask downloadTaskTaskForKey3 = downloader.taskForKey(str);
                        if (downloadTaskTaskForKey3 == null) {
                            TTVideoEngineLog.e(Downloader.TAG, "[downloader] exect fail. key = " + str + ", task is null");
                            DataLoaderHelper.getDataLoader().suspendedDownload(str);
                            return;
                        }
                        if (downloadTaskTaskForKey3.getState() == 3 || downloadTaskTaskForKey3.getState() == 5) {
                            TTVideoEngineLog.i(Downloader.TAG, "[downloader] task should suspend. key = " + str + ", state = " + downloadTaskTaskForKey3.getState());
                            DataLoaderHelper.getDataLoader().suspendedDownload(str);
                            Downloader.this.tryNextWaitingTask(downloadTaskTaskForKey3);
                            return;
                        }
                        downloadTaskTaskForKey3.bytesReceivedMap.put(str, Long.valueOf(j));
                        downloadTaskTaskForKey3.bytesExpectedToReceiveMap.put(str, Long.valueOf(j2));
                        ArrayList<String> arrayList4 = downloadTaskTaskForKey3.mediaKeys;
                        if (arrayList4 == null || arrayList4.size() <= 0) {
                            z = false;
                            jLongValue = 0;
                            jLongValue2 = 0;
                        } else {
                            Iterator<String> it2 = downloadTaskTaskForKey3.mediaKeys.iterator();
                            z = true;
                            jLongValue = 0;
                            jLongValue2 = 0;
                            while (it2.hasNext()) {
                                String next = it2.next();
                                if (downloadTaskTaskForKey3.bytesReceivedMap.containsKey(next)) {
                                    jLongValue += downloadTaskTaskForKey3.bytesReceivedMap.get(next).longValue();
                                    jLongValue2 += downloadTaskTaskForKey3.bytesExpectedToReceiveMap.get(next).longValue();
                                } else {
                                    z = false;
                                }
                            }
                        }
                        downloadTaskTaskForKey3.bytesReceived = jLongValue;
                        downloadTaskTaskForKey3.bytesExpectedToReceive = jLongValue2;
                        if (downloadTaskTaskForKey3.mFirstResumeCallback || (downloader = downloader) == null || downloader.listener == null) {
                            downloadTask = downloadTaskTaskForKey3;
                        } else {
                            downloader.listener.downloaderDidResume(downloader, downloadTaskTaskForKey3, downloadTaskTaskForKey3.bytesReceived, downloadTaskTaskForKey3.bytesExpectedToReceive);
                            downloadTask = downloadTaskTaskForKey3;
                            downloadTask.mFirstResumeCallback = true;
                        }
                        if (z) {
                            long j3 = downloadTask.bytesReceived;
                            if (j3 > 0 && j3 == downloadTask.bytesExpectedToReceive) {
                                downloadTask.availableLocalFilePath = str2;
                                downloadTask.downloadEnd();
                                return;
                            }
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j4 = jCurrentTimeMillis - downloadTask.updateTs;
                        if (j4 > 1000) {
                            long freeSize = TTHelper.getFreeSize(Downloader.this.mContext);
                            TTVideoEngineLog.i(Downloader.TAG, "[downloader] get free size, size = " + freeSize);
                            if (freeSize <= Downloader.this.getLimitFreeDiskSize()) {
                                downloadTask.receiveError(new Error(Error.Download, Error.NotEnoughDiskSpace, 0, "available size is less than " + Downloader.this.getLimitFreeDiskSize() + " Byte"));
                                if (downloadTask.mediaKeys != null) {
                                    while (i2 < downloadTask.mediaKeys.size()) {
                                        DataLoaderHelper.getDataLoader().suspendedDownload(downloadTask.mediaKeys.get(i2));
                                        i2++;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        if (downloadTask.updateTs < 1 || j4 >= 1000) {
                            TTVideoEngineLog.i(Downloader.TAG, "[downloader] notify listener. key = " + str);
                            Downloader downloader2 = downloader;
                            if (downloader2 != null && downloader2.listener != null && downloadTask.getState() != 3) {
                                downloader.listener.downloaderWriteData(downloader, downloadTask, downloadTask.bytesReceived - downloadTask.updateBytesReceived, j4);
                                DownloadTask downloadTask2 = downloadTask;
                                downloader.listener.downloaderProgress(downloader, downloadTask2, downloadTask.bytesReceived, downloadTask.bytesExpectedToReceive);
                                downloadTask = downloadTask2;
                            }
                            downloadTask.updateTs = jCurrentTimeMillis;
                            downloadTask.updateBytesReceived = downloadTask.bytesReceived;
                        }
                    } catch (Throwable th) {
                        TTVideoEngineLog.d(th);
                    }
                } catch (Throwable th2) {
                    TTVideoEngineLog.d(th2);
                }
            }
        };
    }

    @Nullable
    private ArrayList<String> stringToStringArray(String str) {
        ArrayList<String> arrayList = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(",");
            if (strArrSplit == null || strArrSplit.length <= 0) {
                return null;
            }
            ArrayList<String> arrayList2 = new ArrayList<>();
            try {
                for (String str2 : strArrSplit) {
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList2.add(str2);
                    }
                }
                return arrayList2;
            } catch (Throwable th) {
                th = th;
                arrayList = arrayList2;
                TTVideoEngineLog.d(th);
                return arrayList;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public DownloadTask taskForKey(String str) {
        DownloadTask downloadTask = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator it = new ArrayList(this.allTasks).iterator();
        while (it.hasNext()) {
            DownloadTask downloadTask2 = (DownloadTask) it.next();
            ArrayList<String> arrayList = downloadTask2.mediaKeys;
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<String> it2 = downloadTask2.mediaKeys.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (str.equals(it2.next())) {
                        downloadTask = downloadTask2;
                        break;
                    }
                }
            }
            if (downloadTask != null) {
                break;
            }
        }
        return downloadTask;
    }

    private void writeIndexesToDisk(ArrayList<DownloadTask> arrayList) {
        ArrayList<Long> arrayList2 = new ArrayList<>();
        Iterator<DownloadTask> it = arrayList.iterator();
        while (it.hasNext()) {
            DownloadTask next = it.next();
            if (!arrayList2.contains(Long.valueOf(next.taskIdentifier))) {
                arrayList2.add(Long.valueOf(next.taskIdentifier));
            }
        }
        Collections.sort(arrayList2);
        String strIndexToString = indexToString(arrayList2);
        this.dbObject.save("index", strIndexToString);
        SharedPreferences.Editor editorEdit = this.mContext.getSharedPreferences(tasksIndex, 0).edit();
        editorEdit.putString("index", strIndexToString);
        editorEdit.commit();
    }

    public void writeTask(DownloadTask downloadTask, ArrayList<DownloadTask> arrayList) {
        writeIndexesToDisk(arrayList);
        String string = downloadTask.jsonObject().toString();
        String strValueOf = String.valueOf(downloadTask.taskIdentifier);
        TTVideoEngineLog.i(TAG, "[downloader] write task. key " + strValueOf + " value: " + string);
        if (!arrayList.contains(downloadTask)) {
            if (this.dbObject.remove(strValueOf)) {
                return;
            }
            TTVideoEngineLog.e(TAG, "[downloader] remove task fail, videoid = " + downloadTask.videoId + " taskIdentifier = " + downloadTask.taskIdentifier);
            downloadTask.receiveError(new Error(Error.Download, Error.SaveTaskItem, -1, string));
            return;
        }
        String strEncryptDownloadTaskJson = VMPHelper.encryptDownloadTaskJson(this.mContext, string);
        if (TextUtils.isEmpty(strEncryptDownloadTaskJson)) {
            strEncryptDownloadTaskJson = string;
        }
        if (this.dbObject.save(strValueOf, strEncryptDownloadTaskJson)) {
            return;
        }
        TTVideoEngineLog.e(TAG, "[downloader] save task fail, videoid = " + downloadTask.videoId + " taskIdentifier = " + downloadTask.taskIdentifier);
        downloadTask.receiveError(new Error(Error.Download, Error.SaveTaskItem, -1, string));
    }

    public void cancel(DownloadTask downloadTask) {
        this.allTasks.remove(downloadTask);
        this.indexArray.remove(Long.valueOf(downloadTask.taskIdentifier));
        this.waitingTasks.remove(downloadTask);
        downloadTask.receiveError(new Error(Error.Download, Error.UserCancel, 0, "task info: " + downloadTask.toString()));
    }

    public void completeError(DownloadTask downloadTask, Error error) {
        DownloadTask downloadTask2;
        Downloader downloader;
        if (downloadTask.finished && !downloadTask.canceled) {
            TTVideoEngineLog.d(TAG, "[downloader] task did finished, info = " + downloadTask.toString());
            return;
        }
        if (error != null) {
            TTVideoEngineLog.d(TAG, "[downloader] error info " + error.toString());
        }
        downloadTask.finished = true;
        saveTaskInfo(downloadTask);
        IDownloaderListener iDownloaderListener = this.listener;
        if (iDownloaderListener != null) {
            if (error == null) {
                long j = downloadTask.bytesExpectedToReceive;
                downloader = this;
                downloadTask2 = downloadTask;
                iDownloaderListener.downloaderProgress(downloader, downloadTask2, j, j);
            } else {
                downloader = this;
                downloadTask2 = downloadTask;
            }
            downloader.listener.downloaderDidComplete(this, downloadTask2, error);
        } else {
            downloadTask2 = downloadTask;
        }
        TTVideoEngineLog.d(TAG, "[downloader] task complete, task info = " + downloadTask2.toString());
        tryNextWaitingTask(downloadTask2);
    }

    public void downloadDidSuspened(String str) {
        Handler handler;
        if (TextUtils.isEmpty(str) || (handler = this.mHandler) == null) {
            return;
        }
        handler.sendMessage(Message.obtain(handler, 2, str));
    }

    public void downloadFail(String str, Error error) {
        if (TextUtils.isEmpty(str) || error == null || this.mHandler == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(error);
        Handler handler = this.mHandler;
        handler.sendMessage(Message.obtain(handler, 1, arrayList));
    }

    public long getLimitFreeDiskSize() {
        return this.limitFreeDiskSize;
    }

    @Nullable
    public IDownloaderListener getListener() {
        return this.listener;
    }

    public long getMaxDownloadOperationCount() {
        return this.maxDownloadOperationCount;
    }

    public void invalidateAndCancelAllTasks() {
        ArrayList<DownloadTask> arrayList = this.allTasks;
        if (arrayList == null) {
            return;
        }
        Iterator<DownloadTask> it = arrayList.iterator();
        while (it.hasNext()) {
            DownloadTask next = it.next();
            if (next != null) {
                next.invalidateAndCancel();
            }
        }
    }

    public void loadAllTasks(Context context) {
        if (context == null) {
            TTVideoEngineLog.e(TAG, "[downloader] context == null");
            IDownloaderListener iDownloaderListener = this.listener;
            if (iDownloaderListener != null) {
                iDownloaderListener.downloaderDidLoadAllTask(this, null, new Error(Error.Download, -9999, 0, m.o));
                return;
            }
            return;
        }
        if (!DataLoaderHelper.getDataLoader().isRunning()) {
            TTVideoEngineLog.e(TAG, "[downloader] need start dataloader first.");
            IDownloaderListener iDownloaderListener2 = this.listener;
            if (iDownloaderListener2 != null) {
                iDownloaderListener2.downloaderDidLoadAllTask(this, null, new Error(Error.Download, Error.MediaLoaderNeedStart, 0, "need start medialoader"));
                return;
            }
            return;
        }
        if (this.readAllTask) {
            if (this.listener != null) {
                this.listener.downloaderDidLoadAllTask(this, new ArrayList(this.allTasks), null);
                return;
            }
            return;
        }
        if (this.loadData) {
            return;
        }
        this.loadData = true;
        this.mContext = context;
        initHandle();
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(this);
        this.taskThread.postMessage(arrayList, 10);
    }

    public void progress(String str) {
        Handler handler;
        if (TextUtils.isEmpty(str) || (handler = this.mHandler) == null) {
            return;
        }
        handler.sendMessage(Message.obtain(handler, 0, str));
    }

    public void resume(DownloadTask downloadTask) {
        IDownloaderListener iDownloaderListener;
        if (FeatureManager.hasPermission()) {
            if (!this.runingTasks.contains(downloadTask)) {
                this.runingTasks.add(downloadTask);
            }
            if (this.waitingTasks.contains(downloadTask)) {
                TTVideoEngineLog.i(TAG, "[downloader] resume task. is waiting,  task = " + downloadTask.toString());
                this.waitingTasks.remove(downloadTask);
            }
            long j = downloadTask.bytesReceived;
            if (j >= 1) {
                long j2 = downloadTask.bytesExpectedToReceive;
                if (j2 >= 1 && (iDownloaderListener = this.listener) != null) {
                    iDownloaderListener.downloaderDidResume(this, downloadTask, j, j2);
                }
            }
        }
    }

    public void resumeAllTasks() {
        ArrayList<DownloadTask> arrayList = this.allTasks;
        if (arrayList == null) {
            return;
        }
        Iterator<DownloadTask> it = arrayList.iterator();
        while (it.hasNext()) {
            DownloadTask next = it.next();
            if (next != null && (next.getState() == 3 || next.getState() == 0)) {
                next.resume();
            }
        }
    }

    public void saveTaskInfo(DownloadTask downloadTask) {
        SaveInfos saveInfos = new SaveInfos();
        saveInfos.task = downloadTask;
        saveInfos.alltasks = new ArrayList<>(this.allTasks);
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(this);
        arrayList.add(saveInfos);
        this.taskThread.postMessage(arrayList, 11);
    }

    public void setLimitFreeDiskSize(long j) {
        this.limitFreeDiskSize = j;
    }

    public void setListener(IDownloaderListener iDownloaderListener) {
        this.listener = iDownloaderListener;
    }

    public void setMaxDownloadOperationCount(long j) {
        this.maxDownloadOperationCount = j;
    }

    public boolean shouldResume(DownloadTask downloadTask) {
        if (this.runingTasks.size() >= this.maxDownloadOperationCount && (!this.runingTasks.contains(downloadTask) || (downloadTask.getState() != 3 && downloadTask.getState() != 5))) {
            downloadTask.setState(1);
            if (!this.waitingTasks.contains(downloadTask)) {
                this.waitingTasks.add(downloadTask);
            }
            TTVideoEngineLog.d(TAG, "[downloader] task is waiting, task info " + downloadTask.toString());
            return false;
        }
        long freeSize = TTHelper.getFreeSize(this.mContext);
        TTVideoEngineLog.i(TAG, "[downloader] get free size, size = " + freeSize + ", limite = " + getLimitFreeDiskSize());
        if (freeSize > getLimitFreeDiskSize()) {
            return true;
        }
        downloadTask.receiveError(new Error(Error.Download, Error.NotEnoughDiskSpace, 0, "available size is less than 1073741824 M"));
        return false;
    }

    public void suspendAllTasks() {
        ArrayList<DownloadTask> arrayList = this.allTasks;
        if (arrayList == null) {
            return;
        }
        Iterator<DownloadTask> it = arrayList.iterator();
        while (it.hasNext()) {
            DownloadTask next = it.next();
            if (next != null) {
                next.suspend();
            }
        }
    }

    public boolean suspended(DownloadTask downloadTask) {
        if (!this.waitingTasks.contains(downloadTask)) {
            return true;
        }
        this.waitingTasks.remove(downloadTask);
        TTVideoEngineLog.d(TAG, "[downloader] task is waiting. key =" + downloadTask.toString());
        downloadTask.setState(3);
        return true;
    }

    public void tryNextWaitingTask(DownloadTask downloadTask) {
        if (this.runingTasks.contains(downloadTask)) {
            this.runingTasks.remove(downloadTask);
        }
        if (this.runingTasks.size() >= this.maxDownloadOperationCount) {
            TTVideoEngineLog.d(TAG, "[downloader] running task count is " + this.runingTasks.size() + " max count is " + this.maxDownloadOperationCount);
            return;
        }
        if (this.waitingTasks.size() < 1) {
            TTVideoEngineLog.d(TAG, "[downloader] waiting task is empty");
            return;
        }
        DownloadTask downloadTask2 = this.waitingTasks.get(0);
        this.waitingTasks.remove(downloadTask2);
        downloadTask2.resume();
        TTVideoEngineLog.d(TAG, "[downloader] auto resume waiting task: " + downloadTask2.toString());
    }

    @Nullable
    public DownloadURLTask urlTask(String[] strArr, String str, @Nullable String str2, DownloadTask.EncryptVersion encryptVersion) {
        if (!FeatureManager.hasPermission()) {
            return null;
        }
        if (strArr == null || strArr.length < 1 || TextUtils.isEmpty(str)) {
            TTVideoEngineLog.e(TAG, "[downloader] urls or key is invalid.");
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        Collections.addAll(arrayList, strArr);
        DownloadURLTask downloadURLTaskTaskItem = DownloadURLTask.taskItem(str, arrayList, str2, encryptVersion);
        if (downloadURLTaskTaskItem != null && (downloadURLTaskTaskItem = (DownloadURLTask) addTask(downloadURLTaskTaskItem)) != null) {
            downloadURLTaskTaskItem.updateUrls(arrayList);
        }
        return downloadURLTaskTaskItem;
    }

    @Nullable
    public DownloadVidTask vidTask(String str, Resolution resolution, boolean z, boolean z2, boolean z3) {
        if (FeatureManager.hasPermission()) {
            return vidTask(str, resolution, z ? "h265" : "h264", z2, z3);
        }
        return null;
    }

    public class SaveInfos {
        ArrayList<DownloadTask> alltasks;
        DownloadTask task;

        private SaveInfos() {
            this.task = null;
            this.alltasks = null;
        }

        public /* synthetic */ SaveInfos(Downloader downloader, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    @Nullable
    public DownloadVidTask vidTask(String str, Resolution resolution, String str2, boolean z, boolean z2) {
        return vidTask(str, resolution, str2, z, z2, null);
    }

    @Nullable
    public DownloadVidTask vidTask(String str, Resolution resolution, String str2) {
        return vidTask(str, resolution, null, false, false, str2);
    }

    @Nullable
    public DownloadVidTask vidTask(String str, Resolution resolution, String str2, boolean z, boolean z2, String str3) {
        if (!FeatureManager.hasPermission()) {
            return null;
        }
        DownloadVidTask downloadVidTaskTaskItem = DownloadVidTask.taskItem(str, resolution, str2, z, z2, str3);
        if (downloadVidTaskTaskItem != null && (downloadVidTaskTaskItem = (DownloadVidTask) addTask(downloadVidTaskTaskItem)) != null) {
            downloadVidTaskTaskItem.mContext = this.mContext;
        }
        return downloadVidTaskTaskItem;
    }

    @Nullable
    public DownloadURLTask urlTask(String[] strArr, String str, @Nullable String str2) {
        if (!FeatureManager.hasPermission()) {
            return null;
        }
        if (strArr != null && strArr.length >= 1 && !TextUtils.isEmpty(str)) {
            ArrayList<String> arrayList = new ArrayList<>();
            for (String str3 : strArr) {
                arrayList.add(str3);
            }
            DownloadURLTask downloadURLTaskTaskItem = DownloadURLTask.taskItem(str, arrayList, str2);
            if (downloadURLTaskTaskItem != null && (downloadURLTaskTaskItem = (DownloadURLTask) addTask(downloadURLTaskTaskItem)) != null) {
                downloadURLTaskTaskItem.updateUrls(arrayList);
            }
            return downloadURLTaskTaskItem;
        }
        TTVideoEngineLog.e(TAG, "[downloader] urls or key is invalid.");
        return null;
    }

    @Nullable
    public DownloadVidTask vidTask(VideoModel videoModel, Resolution resolution) {
        if (!FeatureManager.hasPermission()) {
            return null;
        }
        DownloadVidTask downloadVidTaskTaskItem = DownloadVidTask.taskItem(videoModel, resolution);
        if (downloadVidTaskTaskItem != null && (downloadVidTaskTaskItem = (DownloadVidTask) addTask(downloadVidTaskTaskItem)) != null) {
            downloadVidTaskTaskItem.mContext = this.mContext;
            downloadVidTaskTaskItem.setVideoModel(videoModel);
        }
        return downloadVidTaskTaskItem;
    }
}
