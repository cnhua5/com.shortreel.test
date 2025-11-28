package com.kwai.network.a;

import android.view.View;
import android.widget.ImageView;
import com.kwai.network.a.b0;
import com.kwai.network.a.lt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class jt implements ob {
    public boolean a = false;
    public final /* synthetic */ b0.b b;
    public final /* synthetic */ ImageView c;

    public class a implements Runnable {
        public final /* synthetic */ byte[] a;

        public a(byte[] bArr) {
            this.a = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((z5) jt.this.b).a(this.a, null, true);
        }
    }

    public jt(lt.a aVar, b0.b bVar, ImageView imageView) {
        this.b = bVar;
        this.c = imageView;
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view) {
    }

    @Override // com.kwai.network.a.ob
    public void b(String str, View view) {
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view, nb nbVar) {
        if (this.a) {
            return;
        }
        ((z5) this.b).a(null, nbVar.a, false);
        nd.a("ImageServiceImpl", "onLoadingComplete finish");
    }

    @Override // com.kwai.network.a.ob
    public boolean a(String str, InputStream inputStream, nb nbVar) throws IOException {
        nd.a("ImageServiceImpl", "onDecode in");
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (!lt.a.a(byteArray)) {
                nd.a("ImageServiceImpl", "onDecode finish return false");
                return false;
            }
            this.c.post(new a(byteArray));
            this.a = true;
            nd.a("ImageServiceImpl", "onDecode finish return true");
            return true;
        } catch (Exception unused) {
            ((z5) this.b).getClass();
            return false;
        }
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view, mb mbVar) {
        b0.b bVar = this.b;
        new Exception(mbVar.b);
        ((z5) bVar).getClass();
    }
}
