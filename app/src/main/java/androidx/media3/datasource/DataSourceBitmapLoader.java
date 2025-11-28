package androidx.media3.datasource;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import com.google.common.base.InterfaceC5165OOoOOOoO;
import com.google.common.base.Oo00oOo00o;
import com.google.common.util.concurrent.InterfaceExecutorServiceC5254Oo0OoOo0Oo;
import com.google.common.util.concurrent.Oo0o0Oo0o0;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final InterfaceC5165OOoOOOoO DEFAULT_EXECUTOR_SERVICE = Oo00oOo00o.m10725oOooOoOooO(new InterfaceC5165OOoOOOoO() { // from class: androidx.media3.datasource.oOoooĚoOoooюĚ
        @Override // com.google.common.base.InterfaceC5165OOoOOOoO
        public final Object get() {
            return Oo0o0Oo0o0.m11251oOooooOooo(Executors.newSingleThreadExecutor());
        }
    });
    private final DataSource.Factory dataSourceFactory;
    private final InterfaceExecutorServiceC5254Oo0OoOo0Oo listeningExecutorService;
    private final int maximumOutputDimension;
    private final BitmapFactory.Options options;

    public DataSourceBitmapLoader(Context context) {
        this((InterfaceExecutorServiceC5254Oo0OoOo0Oo) Assertions.checkStateNotNull((InterfaceExecutorServiceC5254Oo0OoOo0Oo) DEFAULT_EXECUTOR_SERVICE.get()), new DefaultDataSource.Factory(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap load(DataSource dataSource, Uri uri, BitmapFactory.Options options, int i) throws IOException {
        try {
            dataSource.open(new DataSpec(uri));
            byte[] toEnd = DataSourceUtil.readToEnd(dataSource);
            return BitmapUtil.decode(toEnd, toEnd.length, options, i);
        } finally {
            dataSource.close();
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static /* synthetic */ Bitmap m5085oOooOoOooO(DataSourceBitmapLoader dataSourceBitmapLoader, byte[] bArr) {
        dataSourceBitmapLoader.getClass();
        return BitmapUtil.decode(bArr, bArr.length, dataSourceBitmapLoader.options, dataSourceBitmapLoader.maximumOutputDimension);
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public com.google.common.util.concurrent.Oo00oOo00o decodeBitmap(final byte[] bArr) {
        return this.listeningExecutorService.submit(new Callable() { // from class: androidx.media3.datasource.oOoOŞoOoO๓Ş
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return DataSourceBitmapLoader.m5085oOooOoOooO(this.f6061oOOoooOOoo, bArr);
            }
        });
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public com.google.common.util.concurrent.Oo00oOo00o loadBitmap(final Uri uri) {
        return this.listeningExecutorService.submit(new Callable() { // from class: androidx.media3.datasource.oOOooşoOOooವş
            @Override // java.util.concurrent.Callable
            public final Object call() {
                DataSourceBitmapLoader dataSourceBitmapLoader = this.f6059oOOoooOOoo;
                return DataSourceBitmapLoader.load(dataSourceBitmapLoader.dataSourceFactory.createDataSource(), uri, dataSourceBitmapLoader.options, dataSourceBitmapLoader.maximumOutputDimension);
            }
        });
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public boolean supportsMimeType(String str) {
        return Util.isBitmapFactorySupportedMimeType(str);
    }

    public DataSourceBitmapLoader(InterfaceExecutorServiceC5254Oo0OoOo0Oo interfaceExecutorServiceC5254Oo0OoOo0Oo, DataSource.Factory factory) {
        this(interfaceExecutorServiceC5254Oo0OoOo0Oo, factory, null);
    }

    public DataSourceBitmapLoader(InterfaceExecutorServiceC5254Oo0OoOo0Oo interfaceExecutorServiceC5254Oo0OoOo0Oo, DataSource.Factory factory, BitmapFactory.Options options) {
        this(interfaceExecutorServiceC5254Oo0OoOo0Oo, factory, options, -1);
    }

    public DataSourceBitmapLoader(InterfaceExecutorServiceC5254Oo0OoOo0Oo interfaceExecutorServiceC5254Oo0OoOo0Oo, DataSource.Factory factory, BitmapFactory.Options options, int i) {
        this.listeningExecutorService = interfaceExecutorServiceC5254Oo0OoOo0Oo;
        this.dataSourceFactory = factory;
        this.options = options;
        this.maximumOutputDimension = i;
    }
}
