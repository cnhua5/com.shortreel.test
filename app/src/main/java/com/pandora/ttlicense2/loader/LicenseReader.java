package com.pandora.ttlicense2.loader;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pandora.ttlicense2.License;
import com.pandora.ttlicense2.LicenseFile;
import com.pandora.ttlicense2.LicenseLogger;
import com.pandora.ttlicense2.loader.Loader;
import com.pandora.ttlicense2.utils.Asserts;
import com.pandora.ttlicense2.utils.L;
import com.pandora.ttlicense2.utils.Scheme;
import com.thinkup.expressad.foundation.on.o;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class LicenseReader {
    private final AssetManager assetManager;
    private final DiskCache diskCache;
    private final Handler handler;
    private final Loader loader;
    private final Map<String, FileReadTask> taskMap;

    /* renamed from: com.pandora.ttlicense2.loader.LicenseReader$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$pandora$ttlicense2$utils$Scheme;

        static {
            int[] iArr = new int[Scheme.values().length];
            $SwitchMap$com$pandora$ttlicense2$utils$Scheme = iArr;
            try {
                iArr[Scheme.FILE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$pandora$ttlicense2$utils$Scheme[Scheme.ASSETS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface Callback {
        void onReadCanceled(@NonNull Request request);

        void onReadComplete(@NonNull Request request, @NonNull Result result);

        void onReadCompleteSync(@NonNull Request request, @NonNull Result result);

        void onReadError(@NonNull Request request, @NonNull IOException iOException);

        void onReadProgressChanged(@NonNull Request request, float f);

        void onReadStart(@NonNull Request request);
    }

    public static class FileReadTask implements Loader.Loadable {
        private final AssetManager assetManager;
        private final Callback callback;
        private volatile boolean canceled;
        private final DiskCache diskCache;
        private final Request request;
        private Result result;

        public FileReadTask(Request request, DiskCache diskCache, AssetManager assetManager, Callback callback) {
            this.request = request;
            this.diskCache = diskCache;
            this.assetManager = assetManager;
            this.callback = callback;
        }

        private InputStream inputStream(String str) throws IOException {
            int i = AnonymousClass2.$SwitchMap$com$pandora$ttlicense2$utils$Scheme[Scheme.ofUri(str).ordinal()];
            if (i == 1) {
                return new FileInputStream(Uri.parse(str).getPath());
            }
            if (i != 2) {
                throw new IllegalArgumentException("Unexpected scheme! " + str);
            }
            String path = Uri.parse(str).getPath();
            if (!TextUtils.isEmpty(path)) {
                if (path.indexOf("/") == 0) {
                    path = path.substring(1);
                }
                return this.assetManager.open(path);
            }
            throw new IOException("Can't parse license real assets path! " + str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        private String read(String str) throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            Throwable th;
            InputStream inputStream;
            try {
                try {
                    InputStream inputStream2 = inputStream(str);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = inputStream2.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr, 0, i);
                            }
                            String string = byteArrayOutputStream2.toString(o.moo0);
                            try {
                                inputStream2.close();
                            } catch (IOException unused) {
                            }
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException unused2) {
                            }
                            return string;
                        } catch (IOException e) {
                            throw e;
                        }
                    } catch (IOException e2) {
                        throw e2;
                    } catch (Throwable th2) {
                        byteArrayOutputStream = null;
                        th = th2;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (IOException unused3) {
                            }
                        }
                        if (byteArrayOutputStream == null) {
                            throw th;
                        }
                        try {
                            byteArrayOutputStream.close();
                            throw th;
                        } catch (IOException unused4) {
                            throw th;
                        }
                    }
                } catch (IOException e3) {
                    throw e3;
                } catch (Throwable th3) {
                    byteArrayOutputStream = null;
                    th = th3;
                    inputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream = str;
            }
        }

        @Nullable
        private LicenseFile readCachedLicenseFile(String str) {
            LicenseFile licenseFile = null;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            File file = this.diskCache.get(str);
            if (file != null && file.exists() && file.length() > 0) {
                String strValueOf = String.valueOf(Uri.fromFile(file));
                if (!TextUtils.isEmpty(strValueOf)) {
                    try {
                        licenseFile = readLicenseFile(strValueOf);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    L.v(this, "loadCache", Long.valueOf(System.nanoTime() - jNanoTime));
                }
            }
            return licenseFile;
        }

        @NonNull
        private LicenseFile readLicenseFile(String str) throws IOException {
            try {
                return LicenseFile.parse(read(str));
            } catch (Exception e) {
                throw new IOException(e);
            }
        }

        @Override // com.pandora.ttlicense2.loader.Cancelable
        public void cancel(boolean z, boolean z2, String str) {
            this.canceled = true;
        }

        @Override // com.pandora.ttlicense2.loader.Cancelable
        public boolean isCanceled() {
            return this.canceled;
        }

        @Override // com.pandora.ttlicense2.loader.Loader.Loadable
        public void load(Loader.ProgressNotifier progressNotifier) throws JSONException, IllegalAccessException, NoSuchMethodException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
            long jNanoTime = System.nanoTime();
            LicenseFile licenseFile = readLicenseFile(this.request.uri);
            L.v(this, "load", Long.valueOf(System.nanoTime() - jNanoTime));
            if (this.request.uploadLog) {
                LicenseLogger.getInstance().upLoadLicenseLog(new License(licenseFile.getContent()));
            }
            LicenseFile cachedLicenseFile = (this.request.ignoreCache || !licenseFile.isUpdateAble()) ? null : readCachedLicenseFile(licenseFile.cacheKey());
            if (cachedLicenseFile == null || cachedLicenseFile.getFileVersion() <= licenseFile.getFileVersion()) {
                this.result = new Result(this.request, licenseFile, false);
            } else {
                this.result = new Result(this.request, cachedLicenseFile, true);
            }
            Callback callback = this.callback;
            if (callback != null) {
                callback.onReadCompleteSync(this.request, this.result);
            }
        }
    }

    public static class Request {
        public final boolean ignoreCache;
        public final Object tag;
        public final boolean uploadLog;
        public final String uri;

        public Request(@NonNull String str, boolean z, @Nullable Object obj, boolean z2) {
            this.uri = str;
            this.ignoreCache = z;
            this.tag = obj;
            this.uploadLog = z2;
        }

        public String toString() {
            return "Request{uri='" + this.uri + "', ignoreCache=" + this.ignoreCache + ", uploadLog=" + this.uploadLog + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public static class Result {
        public final boolean hintCache;
        public final LicenseFile licenseFile;
        public final Request request;

        public Result(@NonNull Request request, @NonNull LicenseFile licenseFile, boolean z) {
            this.request = request;
            this.licenseFile = licenseFile;
            this.hintCache = z;
        }

        public String toString() {
            return "Result{hintCache=" + this.hintCache + ", request=" + this.request + ", licenseFile=" + this.licenseFile + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public LicenseReader(@NonNull ThreadPoolExecutor threadPoolExecutor, DiskCache diskCache, AssetManager assetManager) {
        Looper mainLooper = Looper.getMainLooper();
        this.loader = new Loader(mainLooper, threadPoolExecutor);
        this.handler = new Handler(mainLooper);
        this.diskCache = diskCache;
        this.assetManager = assetManager;
        this.taskMap = new LinkedHashMap();
    }

    private void run(Runnable runnable) {
        if (this.handler.getLooper() != Looper.myLooper()) {
            this.handler.post(runnable);
        } else {
            runnable.run();
        }
    }

    public void cancel(Request request) {
        Asserts.checkThread(this.handler.getLooper());
        cancel(request.uri);
    }

    public void cancelAll() {
        Asserts.checkThread(this.handler.getLooper());
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, FileReadTask>> it = this.taskMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        this.taskMap.clear();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((FileReadTask) it2.next()).cancel(true, true, null);
        }
    }

    public void release() {
        Asserts.checkThread(this.handler.getLooper());
        this.loader.cancel(true, true, null);
    }

    @MainThread
    public void startReadAsync(@NonNull Request request, @Nullable final Callback callback) {
        Asserts.checkThread(this.handler.getLooper());
        FileReadTask fileReadTask = new FileReadTask(request, this.diskCache, this.assetManager, callback);
        this.taskMap.put(request.uri, fileReadTask);
        this.loader.startLoad(fileReadTask, new Loader.Callback<FileReadTask>() { // from class: com.pandora.ttlicense2.loader.LicenseReader.1
            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadCanceled(FileReadTask fileReadTask2, String str) {
                LicenseReader.this.taskMap.remove(fileReadTask2.request.uri);
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadCanceled(fileReadTask2.request);
                }
            }

            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadComplete(FileReadTask fileReadTask2) {
                LicenseReader.this.taskMap.remove(fileReadTask2.request.uri);
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadComplete(fileReadTask2.request, fileReadTask2.result);
                }
            }

            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadError(FileReadTask fileReadTask2, IOException iOException) {
                LicenseReader.this.taskMap.remove(fileReadTask2.request.uri);
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadError(fileReadTask2.request, iOException);
                }
            }

            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadProgressChanged(FileReadTask fileReadTask2, float f) {
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadProgressChanged(fileReadTask2.request, f);
                }
            }

            @Override // com.pandora.ttlicense2.loader.Loader.Callback
            public void onLoadStart(FileReadTask fileReadTask2) {
                Callback callback2 = callback;
                if (callback2 != null) {
                    callback2.onReadStart(fileReadTask2.request);
                }
            }
        });
    }

    @AnyThread
    public void startReadSync(@NonNull final Request request, @Nullable final Callback callback) throws JSONException, IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        final FileReadTask fileReadTask = new FileReadTask(request, this.diskCache, this.assetManager, callback);
        if (callback != null) {
            try {
                run(new Runnable() { // from class: com.pandora.ttlicense2.loader.oOooOęoOooOၑę
                    @Override // java.lang.Runnable
                    public final void run() {
                        callback.onReadStart(request);
                    }
                });
            } catch (IOException e) {
                if (callback != null) {
                    run(new Runnable() { // from class: com.pandora.ttlicense2.loader.oOoOŞoOoO๓Ş
                        @Override // java.lang.Runnable
                        public final void run() {
                            callback.onReadError(request, e);
                        }
                    });
                    return;
                }
                return;
            }
        }
        fileReadTask.load(null);
        if (callback != null) {
            Asserts.checkNotNull(fileReadTask.result);
            run(new Runnable() { // from class: com.pandora.ttlicense2.loader.oOoooĚoOoooюĚ
                @Override // java.lang.Runnable
                public final void run() {
                    callback.onReadComplete(request, fileReadTask.result);
                }
            });
        }
    }

    public void cancel(String str) {
        Asserts.checkThread(this.handler.getLooper());
        FileReadTask fileReadTaskRemove = this.taskMap.remove(str);
        if (fileReadTaskRemove != null) {
            fileReadTaskRemove.cancel(true, true, null);
        }
    }
}
