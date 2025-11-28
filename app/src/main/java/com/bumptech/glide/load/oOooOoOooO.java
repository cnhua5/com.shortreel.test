package com.bumptech.glide.load;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import p126OoO0OOoO0O.InterfaceC1233oOooooOooo;
import p147Ooo0OOoo0O.OoOO0OoOO0;
import p180o00OOo00OO.AbstractC6162oOooOoOooO;

/* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class oOooOoOooO {

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$O000oŠO000o͗Š, reason: invalid class name */
    public class O000oO000o implements O0o00O0o00 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ InputStream f8079oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1233oOooooOooo f8080oOooooOooo;

        public O000oO000o(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f8079oOooOoOooO = inputStream;
            this.f8080oOooooOooo = interfaceC1233oOooooOooo;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.O0o00O0o00
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public int mo6822oOooOoOooO(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo3584oOoOoOoO(this.f8079oOooOoOooO, this.f8080oOooooOooo);
            } finally {
                this.f8079oOooOoOooO.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$O00ooťO00ooӂť, reason: invalid class name */
    public class O00ooO00oo implements O0o00O0o00 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ ParcelFileDescriptorRewinder f8081oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1233oOooooOooo f8082oOooooOooo;

        public O00ooO00oo(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f8081oOooOoOooO = parcelFileDescriptorRewinder;
            this.f8082oOooooOooo = interfaceC1233oOooooOooo;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.O0o00O0o00
        /* renamed from: oOooOęoOooOၑę */
        public int mo6822oOooOoOooO(ImageHeaderParser imageHeaderParser) throws Throwable {
            OoOO0OoOO0 ooOO0OoOO0;
            OoOO0OoOO0 ooOO0OoOO02 = null;
            try {
                ooOO0OoOO0 = new OoOO0OoOO0(new FileInputStream(this.f8081oOooOoOooO.mo3676oOooOoOooO().getFileDescriptor()), this.f8082oOooooOooo);
            } catch (Throwable th) {
                th = th;
            }
            try {
                int iMo3584oOoOoOoO = imageHeaderParser.mo3584oOoOoOoO(ooOO0OoOO0, this.f8082oOooooOooo);
                ooOO0OoOO0.release();
                this.f8081oOooOoOooO.mo3676oOooOoOooO();
                return iMo3584oOoOoOoO;
            } catch (Throwable th2) {
                th = th2;
                ooOO0OoOO02 = ooOO0OoOO0;
                if (ooOO0OoOO02 != null) {
                    ooOO0OoOO02.release();
                }
                this.f8081oOooOoOooO.mo3676oOooOoOooO();
                throw th;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$O0O0oŦO0O0oࢼŦ, reason: invalid class name */
    public class O0O0oO0O0o implements InterfaceC2751O0OooO0Ooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ ByteBuffer f8083oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1233oOooooOooo f8084oOooooOooo;

        public O0O0oO0O0o(ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f8083oOooOoOooO = byteBuffer;
            this.f8084oOooooOooo = interfaceC1233oOooooOooo;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.InterfaceC2751O0OooO0Ooo
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public boolean mo6823oOooOoOooO(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo3583oOOoooOOoo(this.f8083oOooOoOooO, this.f8084oOooooOooo);
            } finally {
                AbstractC6162oOooOoOooO.m16139oOOoooOOoo(this.f8083oOooOoOooO);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$O0OOoŨO0OOoચŨ, reason: invalid class name */
    public class O0OOoO0OOo implements InterfaceC2751O0OooO0Ooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ InputStream f8085oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1233oOooooOooo f8086oOooooOooo;

        public O0OOoO0OOo(InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f8085oOooOoOooO = inputStream;
            this.f8086oOooooOooo = interfaceC1233oOooooOooo;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.InterfaceC2751O0OooO0Ooo
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo6823oOooOoOooO(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo3582O00ooO00oo(this.f8085oOooOoOooO, this.f8086oOooooOooo);
            } finally {
                this.f8085oOooOoOooO.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
    public class O0Oo0O0Oo0 implements InterfaceC2751O0OooO0Ooo {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ ParcelFileDescriptorRewinder f8087oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1233oOooooOooo f8088oOooooOooo;

        public O0Oo0O0Oo0(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f8087oOooOoOooO = parcelFileDescriptorRewinder;
            this.f8088oOooooOooo = interfaceC1233oOooooOooo;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.InterfaceC2751O0OooO0Ooo
        /* renamed from: oOooOęoOooOၑę */
        public boolean mo6823oOooOoOooO(ImageHeaderParser imageHeaderParser) throws Throwable {
            OoOO0OoOO0 ooOO0OoOO0;
            OoOO0OoOO0 ooOO0OoOO02 = null;
            try {
                ooOO0OoOO0 = new OoOO0OoOO0(new FileInputStream(this.f8087oOooOoOooO.mo3676oOooOoOooO().getFileDescriptor()), this.f8088oOooooOooo);
            } catch (Throwable th) {
                th = th;
            }
            try {
                boolean zMo3582O00ooO00oo = imageHeaderParser.mo3582O00ooO00oo(ooOO0OoOO0, this.f8088oOooooOooo);
                ooOO0OoOO0.release();
                this.f8087oOooOoOooO.mo3676oOooOoOooO();
                return zMo3582O00ooO00oo;
            } catch (Throwable th2) {
                th = th2;
                ooOO0OoOO02 = ooOO0OoOO0;
                if (ooOO0OoOO02 != null) {
                    ooOO0OoOO02.release();
                }
                this.f8087oOooOoOooO.mo3676oOooOoOooO();
                throw th;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC2751O0OooO0Ooo {
        /* renamed from: oOooOęoOooOၑę */
        boolean mo6823oOooOoOooO(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$O0o00ŬO0o00̹Ŭ, reason: invalid class name */
    public interface O0o00O0o00 {
        /* renamed from: oOooOęoOooOၑę */
        int mo6822oOooOoOooO(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
    public interface InterfaceC2752O0o0OO0o0O {
        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        ImageHeaderParser.ImageType mo6824oOooOoOooO(ImageHeaderParser imageHeaderParser);
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$oOOooşoOOooವş, reason: invalid class name */
    public class oOOoooOOoo implements O0o00O0o00 {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ ByteBuffer f8089oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1233oOooooOooo f8090oOooooOooo;

        public oOOoooOOoo(ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f8089oOooOoOooO = byteBuffer;
            this.f8090oOooooOooo = interfaceC1233oOooooOooo;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.O0o00O0o00
        /* renamed from: oOooOęoOooOၑę */
        public int mo6822oOooOoOooO(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo3585oOooOoOooO(this.f8089oOooOoOooO, this.f8090oOooooOooo);
            } finally {
                AbstractC6162oOooOoOooO.m16139oOOoooOOoo(this.f8089oOooOoOooO);
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$oOoOŞoOoO๓Ş, reason: invalid class name */
    public class oOoOoOoO implements InterfaceC2752O0o0OO0o0O {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ ParcelFileDescriptorRewinder f8091oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final /* synthetic */ InterfaceC1233oOooooOooo f8092oOooooOooo;

        public oOoOoOoO(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
            this.f8091oOooOoOooO = parcelFileDescriptorRewinder;
            this.f8092oOooooOooo = interfaceC1233oOooooOooo;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.InterfaceC2752O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public ImageHeaderParser.ImageType mo6824oOooOoOooO(ImageHeaderParser imageHeaderParser) throws Throwable {
            OoOO0OoOO0 ooOO0OoOO0;
            OoOO0OoOO0 ooOO0OoOO02 = null;
            try {
                ooOO0OoOO0 = new OoOO0OoOO0(new FileInputStream(this.f8091oOooOoOooO.mo3676oOooOoOooO().getFileDescriptor()), this.f8092oOooooOooo);
            } catch (Throwable th) {
                th = th;
            }
            try {
                ImageHeaderParser.ImageType imageTypeMo3586oOooooOooo = imageHeaderParser.mo3586oOooooOooo(ooOO0OoOO0);
                ooOO0OoOO0.release();
                this.f8091oOooOoOooO.mo3676oOooOoOooO();
                return imageTypeMo3586oOooooOooo;
            } catch (Throwable th2) {
                th = th2;
                ooOO0OoOO02 = ooOO0OoOO0;
                if (ooOO0OoOO02 != null) {
                    ooOO0OoOO02.release();
                }
                this.f8091oOooOoOooO.mo3676oOooOoOooO();
                throw th;
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public class C0120oOooOoOooO implements InterfaceC2752O0o0OO0o0O {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ InputStream f8093oOooOoOooO;

        public C0120oOooOoOooO(InputStream inputStream) {
            this.f8093oOooOoOooO = inputStream;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.InterfaceC2752O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public ImageHeaderParser.ImageType mo6824oOooOoOooO(ImageHeaderParser imageHeaderParser) throws IOException {
            try {
                return imageHeaderParser.mo3586oOooooOooo(this.f8093oOooOoOooO);
            } finally {
                this.f8093oOooOoOooO.reset();
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.oOooOęoOooOၑę$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public class C2753oOooooOooo implements InterfaceC2752O0o0OO0o0O {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public final /* synthetic */ ByteBuffer f8094oOooOoOooO;

        public C2753oOooooOooo(ByteBuffer byteBuffer) {
            this.f8094oOooOoOooO = byteBuffer;
        }

        @Override // com.bumptech.glide.load.oOooOoOooO.InterfaceC2752O0o0OO0o0O
        /* renamed from: oOooOęoOooOၑę */
        public ImageHeaderParser.ImageType mo6824oOooOoOooO(ImageHeaderParser imageHeaderParser) {
            try {
                return imageHeaderParser.mo3581O000oO000o(this.f8094oOooOoOooO);
            } finally {
                AbstractC6162oOooOoOooO.m16139oOOoooOOoo(this.f8094oOooOoOooO);
            }
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static ImageHeaderParser.ImageType m6810O000oO000o(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return m6813O0OOoO0OOo(list, new oOoOoOoO(parcelFileDescriptorRewinder, interfaceC1233oOooooOooo));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static ImageHeaderParser.ImageType m6811O00ooO00oo(List list, InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new OoOO0OoOO0(inputStream, interfaceC1233oOooooOooo);
        }
        inputStream.mark(5242880);
        return m6813O0OOoO0OOo(list, new C0120oOooOoOooO(inputStream));
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static ImageHeaderParser.ImageType m6812O0O0oO0O0o(List list, ByteBuffer byteBuffer) {
        return byteBuffer == null ? ImageHeaderParser.ImageType.UNKNOWN : m6813O0OOoO0OOo(list, new C2753oOooooOooo(byteBuffer));
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static ImageHeaderParser.ImageType m6813O0OOoO0OOo(List list, InterfaceC2752O0o0OO0o0O interfaceC2752O0o0OO0o0O) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ImageHeaderParser.ImageType imageTypeMo6824oOooOoOooO = interfaceC2752O0o0OO0o0O.mo6824oOooOoOooO((ImageHeaderParser) list.get(i));
            if (imageTypeMo6824oOooOoOooO != ImageHeaderParser.ImageType.UNKNOWN) {
                return imageTypeMo6824oOooOoOooO;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m6814O0Oo0O0Oo0(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return m6817O0o0OO0o0O(list, new O0Oo0O0Oo0(parcelFileDescriptorRewinder, interfaceC1233oOooooOooo));
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m6815O0OooO0Ooo(List list, InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        if (inputStream == null) {
            return false;
        }
        if (!inputStream.markSupported()) {
            inputStream = new OoOO0OoOO0(inputStream, interfaceC1233oOooooOooo);
        }
        inputStream.mark(5242880);
        return m6817O0o0OO0o0O(list, new O0OOoO0OOo(inputStream, interfaceC1233oOooooOooo));
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static boolean m6816O0o00O0o00(List list, ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        if (byteBuffer == null) {
            return false;
        }
        return m6817O0o0OO0o0O(list, new O0O0oO0O0o(byteBuffer, interfaceC1233oOooooOooo));
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static boolean m6817O0o0OO0o0O(List list, InterfaceC2751O0OooO0Ooo interfaceC2751O0OooO0Ooo) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (interfaceC2751O0OooO0Ooo.mo6823oOooOoOooO((ImageHeaderParser) list.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static int m6818oOOoooOOoo(List list, O0o00O0o00 o0o00O0o00) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            int iMo6822oOooOoOooO = o0o00O0o00.mo6822oOooOoOooO((ImageHeaderParser) list.get(i));
            if (iMo6822oOooOoOooO != -1) {
                return iMo6822oOooOoOooO;
            }
        }
        return -1;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static int m6819oOoOoOoO(List list, ByteBuffer byteBuffer, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        if (byteBuffer == null) {
            return -1;
        }
        return m6818oOOoooOOoo(list, new oOOoooOOoo(byteBuffer, interfaceC1233oOooooOooo));
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static int m6820oOooOoOooO(List list, ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        return m6818oOOoooOOoo(list, new O00ooO00oo(parcelFileDescriptorRewinder, interfaceC1233oOooooOooo));
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static int m6821oOooooOooo(List list, InputStream inputStream, InterfaceC1233oOooooOooo interfaceC1233oOooooOooo) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new OoOO0OoOO0(inputStream, interfaceC1233oOooooOooo);
        }
        inputStream.mark(5242880);
        return m6818oOOoooOOoo(list, new O000oO000o(inputStream, interfaceC1233oOooooOooo));
    }
}
