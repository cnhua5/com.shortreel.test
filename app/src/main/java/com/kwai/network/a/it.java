package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.a6;
import com.kwai.network.a.b0;
import com.kwai.network.a.hn;
import com.kwai.network.a.lt;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class it implements ob {
    public final /* synthetic */ b0.c a;
    public final /* synthetic */ lt.a b;

    public it(lt.a aVar, b0.c cVar) {
        this.b = aVar;
        this.a = cVar;
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view) {
    }

    @Override // com.kwai.network.a.ob
    public void b(String str, View view) {
    }

    @Override // com.kwai.network.a.ob
    public boolean a(String str, InputStream inputStream, nb nbVar) {
        return false;
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view, nb nbVar) {
        b0.c cVar = this.a;
        Bitmap bitmap = nbVar.a;
        hn.a aVar = (hn.a) ((a6.a) cVar).a.get();
        if (aVar != null) {
            aVar.a(bitmap);
        } else {
            nd.c("LoadImageService", "weak listener 为空");
        }
    }

    @Override // com.kwai.network.a.ob
    public void a(String str, View view, mb mbVar) {
        Bitmap bitmapDecodeResource = this.b.d != 0 ? BitmapFactory.decodeResource(ServiceManager.getContext().getResources(), this.b.d) : null;
        BitmapDrawable bitmapDrawable = bitmapDecodeResource != null ? new BitmapDrawable(ServiceManager.getContext().getResources(), bitmapDecodeResource) : null;
        Exception exc = (mbVar == null || mbVar.b == null) ? new Exception("unkown error.") : new Exception(mbVar.b);
        hn.a aVar = (hn.a) ((a6.a) this.a).a.get();
        if (aVar != null) {
            aVar.a(exc, bitmapDrawable);
        } else {
            nd.c("LoadImageService", "weak listener 为空");
        }
    }
}
