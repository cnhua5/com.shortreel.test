package sg.bigo.ads.core.player.a;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* loaded from: classes7.dex */
public final class g {
    HttpURLConnection a;
    InputStream b;
    String c;

    public g(String str) {
        this.c = str;
    }

    public final int a(byte[] bArr) {
        StringBuilder sb;
        String str;
        InputStream inputStream = this.b;
        if (inputStream == null) {
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Error reading data from " + this.c + ": connection is absent!");
            return 0;
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            e = e;
            sb = new StringBuilder("Reading source ");
            sb.append(this.c);
            str = " is interrupted, error message is : ";
            sb.append(str);
            sb.append(e.toString());
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", sb.toString());
            return 0;
        } catch (IOException e2) {
            e = e2;
            sb = new StringBuilder("Error reading data from ");
            sb.append(this.c);
            str = ", error message is : ";
            sb.append(str);
            sb.append(e.toString());
            sg.bigo.ads.common.t.a.a(0, "ProxyCache", sb.toString());
            return 0;
        }
    }

    public final HttpURLConnection b() throws IOException {
        HttpURLConnection httpURLConnection;
        String headerField = this.c;
        HttpURLConnection httpURLConnection2 = null;
        int i = 0;
        while (true) {
            try {
                sg.bigo.ads.common.t.a.a(0, 3, "ProxyCache", "Open connection  to " + headerField);
                httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
                if (httpURLConnection == null) {
                    break;
                }
                try {
                    int responseCode = httpURLConnection.getResponseCode();
                    boolean z = responseCode == 301 || responseCode == 302 || responseCode == 303;
                    if (z) {
                        headerField = httpURLConnection.getHeaderField("Location");
                        i++;
                        httpURLConnection.disconnect();
                    }
                    if (i > 5) {
                        sg.bigo.ads.common.t.a.a(0, "ProxyCache", "Too many redirects: ".concat(String.valueOf(i)));
                    }
                    if (!z) {
                        break;
                    }
                    httpURLConnection2 = httpURLConnection;
                } catch (IOException e) {
                    e = e;
                    httpURLConnection2 = httpURLConnection;
                    sg.bigo.ads.common.t.a.a(0, "ProxyCache", "PingHttpUrlSource#openConnection, error message is : " + e.toString());
                    return httpURLConnection2;
                }
            } catch (IOException e2) {
                e = e2;
            }
        }
        return httpURLConnection;
    }

    public final void a() {
        StringBuilder sb;
        HttpURLConnection httpURLConnection = this.a;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (ArrayIndexOutOfBoundsException e) {
                e = e;
                sb = new StringBuilder("Error closing connection correctly, the error message is : ");
                sb.append(e.toString());
                sg.bigo.ads.common.t.a.a(0, "ProxyCache", sb.toString());
            } catch (IllegalArgumentException e2) {
                e = e2;
                sb = new StringBuilder("connection disconnect error..., the error message is : ");
                sb.append(e.toString());
                sg.bigo.ads.common.t.a.a(0, "ProxyCache", sb.toString());
            } catch (NullPointerException e3) {
                e = e3;
                sb = new StringBuilder("connection disconnect error..., the error message is : ");
                sb.append(e.toString());
                sg.bigo.ads.common.t.a.a(0, "ProxyCache", sb.toString());
            }
        }
    }
}
