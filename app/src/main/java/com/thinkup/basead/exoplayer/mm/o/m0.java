package com.thinkup.basead.exoplayer.mm.o;

import android.util.SparseArray;
import com.thinkup.basead.exoplayer.mm.o.o;
import com.thinkup.basead.exoplayer.mn.m00;
import com.thinkup.basead.exoplayer.mn.om0;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Random;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes7.dex */
final class m0 {
    private static final int m = 2;
    private static final int n = 1;
    public static final String o = "cached_content_index.exi";
    private final SecretKeySpec m0;
    private boolean mm;
    private om0 mn;
    private final boolean mo;
    private final HashMap<String, on> o0;
    private final com.thinkup.basead.exoplayer.mn.m om;
    private final Cipher on;
    private final SparseArray<String> oo;

    private m0(File file) {
        this(file, null);
    }

    private static Cipher m0() {
        if (m00.o == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    private boolean om() throws Throwable {
        DataInputStream dataInputStream = null;
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(this.om.n());
            DataInputStream dataInputStream2 = new DataInputStream(bufferedInputStream);
            try {
                int i = dataInputStream2.readInt();
                if (i >= 0 && i <= 2) {
                    if ((dataInputStream2.readInt() & 1) != 0) {
                        if (this.on == null) {
                            m00.o((Closeable) dataInputStream2);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream2.readFully(bArr);
                        try {
                            this.on.init(2, this.m0, new IvParameterSpec(bArr));
                            dataInputStream2 = new DataInputStream(new CipherInputStream(bufferedInputStream, this.on));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.mo) {
                        this.mm = true;
                    }
                    int i2 = dataInputStream2.readInt();
                    int iO = 0;
                    for (int i3 = 0; i3 < i2; i3++) {
                        on onVarO = on.o(i, dataInputStream2);
                        o(onVarO);
                        iO += onVarO.o(i);
                    }
                    int i4 = dataInputStream2.readInt();
                    boolean z = dataInputStream2.read() == -1;
                    if (i4 == iO && z) {
                        m00.o((Closeable) dataInputStream2);
                        return true;
                    }
                    m00.o((Closeable) dataInputStream2);
                    return false;
                }
                m00.o((Closeable) dataInputStream2);
                return false;
            } catch (IOException unused) {
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    m00.o((Closeable) dataInputStream);
                }
                return false;
            } catch (Throwable th) {
                th = th;
                dataInputStream = dataInputStream2;
                if (dataInputStream != null) {
                    m00.o((Closeable) dataInputStream);
                }
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void on() throws Throwable {
        Closeable closeable = null;
        try {
            try {
                OutputStream outputStreamM = this.om.m();
                om0 om0Var = this.mn;
                if (om0Var == null) {
                    this.mn = new om0(outputStreamM);
                } else {
                    om0Var.o(outputStreamM);
                }
                DataOutputStream dataOutputStream = new DataOutputStream(this.mn);
                try {
                    dataOutputStream.writeInt(2);
                    dataOutputStream.writeInt(this.mo ? 1 : 0);
                    if (this.mo) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            this.on.init(1, this.m0, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(this.mn, this.on));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream.writeInt(this.o0.size());
                    int iO = 0;
                    for (on onVar : this.o0.values()) {
                        onVar.o(dataOutputStream);
                        iO += onVar.o(2);
                    }
                    dataOutputStream.writeInt(iO);
                    this.om.o(dataOutputStream);
                    m00.o((Closeable) null);
                } catch (IOException e3) {
                    e = e3;
                    throw new o.C0469o(e);
                } catch (Throwable th) {
                    th = th;
                    closeable = dataOutputStream;
                    m00.o(closeable);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void m() throws Throwable {
        if (!this.mm) {
            return;
        }
        Closeable closeable = null;
        try {
            try {
                OutputStream outputStreamM = this.om.m();
                om0 om0Var = this.mn;
                if (om0Var == null) {
                    this.mn = new om0(outputStreamM);
                } else {
                    om0Var.o(outputStreamM);
                }
                DataOutputStream dataOutputStream = new DataOutputStream(this.mn);
                try {
                    dataOutputStream.writeInt(2);
                    dataOutputStream.writeInt(this.mo ? 1 : 0);
                    if (this.mo) {
                        byte[] bArr = new byte[16];
                        new Random().nextBytes(bArr);
                        dataOutputStream.write(bArr);
                        try {
                            this.on.init(1, this.m0, new IvParameterSpec(bArr));
                            dataOutputStream.flush();
                            dataOutputStream = new DataOutputStream(new CipherOutputStream(this.mn, this.on));
                        } catch (InvalidAlgorithmParameterException e) {
                            e = e;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e2) {
                            e = e2;
                            throw new IllegalStateException(e);
                        }
                    }
                    dataOutputStream.writeInt(this.o0.size());
                    int iO = 0;
                    for (on onVar : this.o0.values()) {
                        onVar.o(dataOutputStream);
                        iO += onVar.o(2);
                    }
                    dataOutputStream.writeInt(iO);
                    this.om.o(dataOutputStream);
                    m00.o((Closeable) null);
                    this.mm = false;
                } catch (IOException e3) {
                    e = e3;
                    throw new o.C0469o(e);
                } catch (Throwable th) {
                    th = th;
                    closeable = dataOutputStream;
                    m00.o(closeable);
                    throw th;
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Collection<on> n() {
        return this.o0.values();
    }

    public final void o() {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mm);
        if (om()) {
            return;
        }
        this.om.o();
        this.o0.clear();
        this.oo.clear();
    }

    public final void o0(String str) {
        on onVar = this.o0.get(str);
        if (onVar == null || !onVar.o0() || onVar.m()) {
            return;
        }
        this.o0.remove(str);
        this.oo.remove(onVar.o);
        this.mm = true;
    }

    public final Set<String> oo() {
        return this.o0.keySet();
    }

    private m0(File file, byte[] bArr) {
        this(file, bArr, bArr != null);
    }

    public final int n(String str) {
        return o(str).o;
    }

    public final mo oo(String str) {
        on onVarM = m(str);
        return onVarM != null ? onVarM.o() : n0.m;
    }

    public m0(File file, byte[] bArr, boolean z) {
        this.mo = z;
        if (bArr != null) {
            com.thinkup.basead.exoplayer.mn.o.o(bArr.length == 16);
            try {
                this.on = m0();
                this.m0 = new SecretKeySpec(bArr, "AES");
            } catch (NoSuchAlgorithmException | NoSuchPaddingException e) {
                throw new IllegalStateException(e);
            }
        } else {
            com.thinkup.basead.exoplayer.mn.o.m(!z);
            this.on = null;
            this.m0 = null;
        }
        this.o0 = new HashMap<>();
        this.oo = new SparseArray<>();
        this.om = new com.thinkup.basead.exoplayer.mn.m(new File(file, "cached_content_index.exi"));
    }

    public final on o(String str) {
        on onVar = this.o0.get(str);
        if (onVar != null) {
            return onVar;
        }
        SparseArray<String> sparseArray = this.oo;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        on onVar2 = new on(iKeyAt, str);
        o(onVar2);
        this.mm = true;
        return onVar2;
    }

    public final void o0() {
        int size = this.o0.size();
        String[] strArr = new String[size];
        this.o0.keySet().toArray(strArr);
        for (int i = 0; i < size; i++) {
            o0(strArr[i]);
        }
    }

    public final String o(int i) {
        return this.oo.get(i);
    }

    public final void o(String str, mn mnVar) {
        if (o(str).o(mnVar)) {
            this.mm = true;
        }
    }

    private void o(on onVar) {
        this.o0.put(onVar.m, onVar);
        this.oo.put(onVar.o, onVar.m);
    }

    private static int o(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i < size && i == sparseArray.keyAt(i)) {
            i++;
        }
        return i;
    }

    private on om(String str) {
        SparseArray<String> sparseArray = this.oo;
        int size = sparseArray.size();
        int i = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt < 0) {
            while (i < size && i == sparseArray.keyAt(i)) {
                i++;
            }
            iKeyAt = i;
        }
        on onVar = new on(iKeyAt, str);
        o(onVar);
        this.mm = true;
        return onVar;
    }

    public final on m(String str) {
        return this.o0.get(str);
    }
}
