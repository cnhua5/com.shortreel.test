package p043O0ooO0oo;

import androidx.browser.trusted.sharing.ShareTarget;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: O0ooŵO0ooॷŵ.oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C1010oOooooOooo implements O00ooO00oo {
    @Override // p043O0ooO0oo.O00ooO00oo
    /* renamed from: oOooOęoOooOၑę */
    public oOOoooOOoo mo919oOooOoOooO(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
        httpURLConnection.connect();
        return new C1009oOooOoOooO(httpURLConnection);
    }
}
