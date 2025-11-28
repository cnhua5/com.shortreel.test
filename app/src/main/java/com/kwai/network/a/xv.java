package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.d0;
import com.kwai.network.a.l;
import com.kwai.network.library.video.ExoMediaPlayer;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class xv implements d0 {
    @Override // com.kwai.network.a.d0
    public d0.a a(Context context) {
        l.b bVar;
        l.a aVar = new l.a();
        aVar.b = "";
        aVar.c = "";
        if (TextUtils.isEmpty("")) {
            if (TextUtils.isEmpty("")) {
                aVar.d = true;
            } else {
                aVar.d = c9.c.a(context, "");
            }
            bVar = l.b.URL;
        } else {
            aVar.d = ((ArrayList) sr.a("")).size() > 0 ? c9.c.a(context, "") : false;
            bVar = l.b.MANIFEST;
        }
        aVar.a = bVar;
        aVar.d = !sr.a();
        l lVar = new l(aVar);
        ExoMediaPlayer exoMediaPlayer = new ExoMediaPlayer(ServiceManager.getContext());
        try {
            exoMediaPlayer.f = lVar;
            return exoMediaPlayer;
        } catch (IOException e) {
            nd.d(e);
            nd.c("MediaServiceImpl", "setDataSource IOException, reason " + e);
            return exoMediaPlayer;
        }
    }
}
