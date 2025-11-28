package com.bytedance.sdk.component.rb.hm.gff.kg;

import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.os.Build;
import com.bytedance.sdk.component.rb.hm.gff.bh;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.component.utils.sg;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class fxn {

    /* renamed from: com.bytedance.sdk.component.rb.hm.gff.kg.fxn$fxn, reason: collision with other inner class name */
    public interface InterfaceC0163fxn {
        void fxn();

        void fxn(Drawable drawable);

        void fxn(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kg(byte[] bArr, bh bhVar, InterfaceC0163fxn interfaceC0163fxn) {
        File fileFxn;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            boolean zSg = bhVar.sg();
            fileFxn = sg.fxn(bhVar.fxn(), zSg, zSg ? "P_GIF_MUTIL_CACHE/" : "/P_GIF_CACHE/", "P_U_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileFxn);
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArr, 0, bArr.length);
            if (Build.VERSION.SDK_INT < 28) {
                if (interfaceC0163fxn != null) {
                    interfaceC0163fxn.fxn(bArr);
                }
                try {
                    fileOutputStream.close();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            }
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileFxn));
            if (interfaceC0163fxn != null) {
                interfaceC0163fxn.fxn(drawableDecodeDrawable);
            }
            try {
                fileOutputStream.close();
            } catch (Throwable unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            try {
                dx.fxn("PAGGifDefaultDecoder", "Gif  getSourceByFile fail : ", th);
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable unused3) {
                    }
                }
                if (interfaceC0163fxn != null) {
                    interfaceC0163fxn.fxn();
                }
            } catch (Throwable th3) {
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw th3;
            }
        }
    }

    public void fxn(byte[] bArr, bh bhVar, InterfaceC0163fxn interfaceC0163fxn) {
        if (Build.VERSION.SDK_INT <= 30) {
            fxn(bArr, interfaceC0163fxn, bhVar);
        } else {
            fxn(bArr, interfaceC0163fxn);
        }
    }

    public void fxn(byte[] bArr, InterfaceC0163fxn interfaceC0163fxn) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            if (interfaceC0163fxn != null) {
                interfaceC0163fxn.fxn(bArr);
                return;
            }
            return;
        }
        try {
            Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (interfaceC0163fxn != null) {
                interfaceC0163fxn.fxn(drawableDecodeDrawable);
            }
        } catch (Throwable th) {
            dx.gff("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0163fxn != null) {
                interfaceC0163fxn.fxn();
            }
        }
    }

    private void fxn(final byte[] bArr, final InterfaceC0163fxn interfaceC0163fxn, final bh bhVar) {
        try {
            bhVar.tw().submit(new Runnable() { // from class: com.bytedance.sdk.component.rb.hm.gff.kg.fxn.1
                @Override // java.lang.Runnable
                public void run() {
                    fxn.this.kg(bArr, bhVar, interfaceC0163fxn);
                }
            });
        } catch (Throwable th) {
            dx.gff("PAGGifDefaultDecoder", th.getMessage());
            if (interfaceC0163fxn != null) {
                interfaceC0163fxn.fxn();
            }
        }
    }
}
