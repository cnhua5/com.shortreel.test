package com.kwai.network.a;

import android.view.View;
import com.kwai.network.a.b0;
import com.kwai.network.a.hn;
import com.kwai.network.a.lt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class kt implements ob {
    public final /* synthetic */ b0.d a;
    public final /* synthetic */ String b;

    public kt(lt.a aVar, b0.d dVar, String str) {
        this.a = dVar;
        this.b = str;
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view) {
    }

    @Override // com.kwai.network.a.ob
    public void b(String str, View view) {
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
            return lt.a.a(byteArrayOutputStream.toByteArray());
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view, nb nbVar) {
        y5 y5Var;
        WeakReference weakReference;
        nd.d("ImageServiceImpl", "fetch onLoadingComplete url : " + this.b);
        b0.d dVar = this.a;
        if (dVar == null || (weakReference = (y5Var = (y5) dVar).a) == null || weakReference.get() == null) {
            return;
        }
        ((hn.b) y5Var.a.get()).onSuccess();
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view, mb mbVar) {
        if (this.a != null) {
            Exception exc = (mbVar == null || mbVar.b == null) ? new Exception("unkown error.") : new Exception(mbVar.b);
            y5 y5Var = (y5) this.a;
            WeakReference weakReference = y5Var.a;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            ((hn.b) y5Var.a.get()).a(exc);
        }
    }
}
