package p116Oo0o0Oo0o0;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.fragment.app.FragmentTransaction;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.UByte;
import p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO;

/* renamed from: Oo0o0ƄOo0o0కƄ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes3.dex */
public class O000oO000o implements InterfaceC1189oOooOoOooO {

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static final String f3136OOo0OOo0 = "O000oŠO000o͗Š";

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public byte[] f3137O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public short[] f3138O00ooO00oo;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public byte[] f3139O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public byte[] f3140O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public byte[] f3141O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int[] f3142O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public int f3143O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public oOoOoOoO f3144O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public Bitmap f3145O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public boolean f3146O0oO0O0oO0;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public int f3147O0oOOO0oOO;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public int f3148O0oOoO0oOo;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public int f3149O0oo0O0oo0;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public Boolean f3150O0oooO0ooo;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f3151O0ooO0oo;

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public Bitmap.Config f3152OOOoOOOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public ByteBuffer f3153oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO f3154oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public int[] f3155oOooOoOooO;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final int[] f3156oOooooOooo;

    public O000oO000o(InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO interfaceC0033oOooOoOooO, oOoOoOoO oooooooo, ByteBuffer byteBuffer, int i) {
        this(interfaceC0033oOooOoOooO);
        m2562O0oo0O0oo0(oooooooo, byteBuffer, i);
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void mo2550O000oO000o() {
        this.f3143O0o00O0o00 = -1;
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int mo2551O00ooO00oo() {
        return this.f3143O0o00O0o00;
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public int mo2552O0O0oO0O0o() {
        return this.f3153oOOoooOOoo.limit() + this.f3141O0Oo0O0Oo0.length + (this.f3142O0OooO0Ooo.length * 4);
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public synchronized Bitmap mo2553O0OOoO0OOo() {
        try {
            if (this.f3144O0o0OO0o0O.f3171oOoOoOoO <= 0 || this.f3143O0o00O0o00 < 0) {
                String str = f3136OOo0OOo0;
                if (Log.isLoggable(str, 3)) {
                    Log.d(str, "Unable to decode frame, frameCount=" + this.f3144O0o0OO0o0O.f3171oOoOoOoO + ", framePointer=" + this.f3143O0o00O0o00);
                }
                this.f3147O0oOOO0oOO = 1;
            }
            int i = this.f3147O0oOOO0oOO;
            if (i != 1 && i != 2) {
                this.f3147O0oOOO0oOO = 0;
                if (this.f3137O000oO000o == null) {
                    this.f3137O000oO000o = this.f3154oOoOoOoO.mo2594oOooOoOooO(255);
                }
                C1190oOooooOooo c1190oOooooOooo = (C1190oOooooOooo) this.f3144O0o0OO0o0O.f3161O000oO000o.get(this.f3143O0o00O0o00);
                int i2 = this.f3143O0o00O0o00 - 1;
                C1190oOooooOooo c1190oOooooOooo2 = i2 >= 0 ? (C1190oOooooOooo) this.f3144O0o0OO0o0O.f3161O000oO000o.get(i2) : null;
                int[] iArr = c1190oOooooOooo.f3180O0o00O0o00;
                if (iArr == null) {
                    iArr = this.f3144O0o0OO0o0O.f3172oOooOoOooO;
                }
                this.f3155oOooOoOooO = iArr;
                if (iArr == null) {
                    String str2 = f3136OOo0OOo0;
                    if (Log.isLoggable(str2, 3)) {
                        Log.d(str2, "No valid color table found for frame #" + this.f3143O0o00O0o00);
                    }
                    this.f3147O0oOOO0oOO = 1;
                    return null;
                }
                if (c1190oOooooOooo.f3175O00ooO00oo) {
                    System.arraycopy(iArr, 0, this.f3156oOooooOooo, 0, iArr.length);
                    int[] iArr2 = this.f3156oOooooOooo;
                    this.f3155oOooOoOooO = iArr2;
                    iArr2[c1190oOooooOooo.f3177O0OOoO0OOo] = 0;
                    if (c1190oOooooOooo.f3176O0O0oO0O0o == 2 && this.f3143O0o00O0o00 == 0) {
                        this.f3150O0oooO0ooo = Boolean.TRUE;
                    }
                }
                return m2563O0ooO0oo(c1190oOooooOooo, c1190oOooooOooo2);
            }
            String str3 = f3136OOo0OOo0;
            if (Log.isLoggable(str3, 3)) {
                Log.d(str3, "Unable to decode frame, status=" + this.f3147O0oOOO0oOO);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void mo2554O0Oo0O0Oo0() {
        this.f3143O0o00O0o00 = (this.f3143O0o00O0o00 + 1) % this.f3144O0o0OO0o0O.f3171oOoOoOoO;
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public int mo2555O0OooO0Ooo() {
        int i;
        if (this.f3144O0o0OO0o0O.f3171oOoOoOoO <= 0 || (i = this.f3143O0o00O0o00) < 0) {
            return 0;
        }
        return m2558O0o0oO0o0o(i);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final void m2556O0o00O0o00(C1190oOooooOooo c1190oOooooOooo) {
        C1190oOooooOooo c1190oOooooOooo2 = c1190oOooooOooo;
        int[] iArr = this.f3142O0OooO0Ooo;
        int i = c1190oOooooOooo2.f3181oOOoooOOoo;
        int i2 = c1190oOooooOooo2.f3184oOooooOooo;
        int i3 = c1190oOooooOooo2.f3182oOoOoOoO;
        int i4 = c1190oOooooOooo2.f3183oOooOoOooO;
        boolean z = this.f3143O0o00O0o00 == 0;
        int i5 = this.f3151O0ooO0oo;
        byte[] bArr = this.f3141O0Oo0O0Oo0;
        int[] iArr2 = this.f3155oOooOoOooO;
        int i6 = 0;
        byte b = -1;
        while (i6 < i) {
            int i7 = (i6 + i2) * i5;
            int i8 = i7 + i4;
            int i9 = i8 + i3;
            int i10 = i7 + i5;
            if (i10 < i9) {
                i9 = i10;
            }
            int i11 = c1190oOooooOooo2.f3182oOoOoOoO * i6;
            int i12 = i8;
            while (i12 < i9) {
                byte b2 = bArr[i11];
                int[] iArr3 = iArr;
                int i13 = b2 & UByte.MAX_VALUE;
                if (i13 != b) {
                    int i14 = iArr2[i13];
                    if (i14 != 0) {
                        iArr3[i12] = i14;
                    } else {
                        b = b2;
                    }
                }
                i11++;
                i12++;
                iArr = iArr3;
            }
            i6++;
            c1190oOooooOooo2 = c1190oOooooOooo;
        }
        Boolean bool = this.f3150O0oooO0ooo;
        this.f3150O0oooO0ooo = Boolean.valueOf((bool != null && bool.booleanValue()) || (this.f3150O0oooO0ooo == null && z && b != -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v15, types: [short] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public final void m2557O0o0OO0o0O(C1190oOooooOooo c1190oOooooOooo) {
        int i;
        int i2;
        byte[] bArr;
        short s;
        O000oO000o o000oO000o = this;
        if (c1190oOooooOooo != null) {
            o000oO000o.f3153oOOoooOOoo.position(c1190oOooooOooo.f3179O0OooO0Ooo);
        }
        if (c1190oOooooOooo == null) {
            oOoOoOoO oooooooo = o000oO000o.f3144O0o0OO0o0O;
            i = oooooooo.f3162O00ooO00oo;
            i2 = oooooooo.f3163O0O0oO0O0o;
        } else {
            i = c1190oOooooOooo.f3182oOoOoOoO;
            i2 = c1190oOooooOooo.f3181oOOoooOOoo;
        }
        int i3 = i * i2;
        byte[] bArr2 = o000oO000o.f3141O0Oo0O0Oo0;
        if (bArr2 == null || bArr2.length < i3) {
            o000oO000o.f3141O0Oo0O0Oo0 = o000oO000o.f3154oOoOoOoO.mo2594oOooOoOooO(i3);
        }
        byte[] bArr3 = o000oO000o.f3141O0Oo0O0Oo0;
        if (o000oO000o.f3138O00ooO00oo == null) {
            o000oO000o.f3138O00ooO00oo = new short[4096];
        }
        short[] sArr = o000oO000o.f3138O00ooO00oo;
        if (o000oO000o.f3139O0O0oO0O0o == null) {
            o000oO000o.f3139O0O0oO0O0o = new byte[4096];
        }
        byte[] bArr4 = o000oO000o.f3139O0O0oO0O0o;
        if (o000oO000o.f3140O0OOoO0OOo == null) {
            o000oO000o.f3140O0OOoO0OOo = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        byte[] bArr5 = o000oO000o.f3140O0OOoO0OOo;
        int iM2561O0oOoO0oOo = o000oO000o.m2561O0oOoO0oOo();
        int i4 = 1 << iM2561O0oOoO0oOo;
        int i5 = i4 + 1;
        int i6 = i4 + 2;
        int i7 = iM2561O0oOoO0oOo + 1;
        int i8 = (1 << i7) - 1;
        byte b = 0;
        for (int i9 = 0; i9 < i4; i9++) {
            sArr[i9] = 0;
            bArr4[i9] = (byte) i9;
        }
        byte[] bArr6 = o000oO000o.f3137O000oO000o;
        int i10 = i7;
        int i11 = i6;
        int i12 = i8;
        int i13 = 0;
        int iM2560O0oOOO0oOO = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = -1;
        while (true) {
            if (i13 >= i3) {
                break;
            }
            if (iM2560O0oOOO0oOO == 0) {
                iM2560O0oOOO0oOO = o000oO000o.m2560O0oOOO0oOO();
                if (iM2560O0oOOO0oOO <= 0) {
                    o000oO000o.f3147O0oOOO0oOO = 3;
                    break;
                }
                i14 = b;
            }
            i16 += (bArr6[i14] & UByte.MAX_VALUE) << i15;
            i14++;
            iM2560O0oOOO0oOO--;
            int i21 = i15 + 8;
            int i22 = i11;
            int i23 = i10;
            int i24 = i20;
            short[] sArr2 = sArr;
            int i25 = i18;
            while (true) {
                bArr = bArr4;
                if (i21 < i23) {
                    i11 = i22;
                    i18 = i25;
                    break;
                }
                int i26 = i16 & i12;
                i16 >>= i23;
                i21 -= i23;
                if (i26 == i4) {
                    i23 = i7;
                    i22 = i6;
                    i12 = i8;
                    bArr4 = bArr;
                    i24 = -1;
                } else {
                    if (i26 == i5) {
                        i18 = i25;
                        i11 = i22;
                        break;
                    }
                    byte[] bArr7 = bArr5;
                    if (i24 == -1) {
                        bArr3[i17] = bArr[i26];
                        i17++;
                        i13++;
                        i24 = i26;
                        i25 = i24;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                    } else {
                        if (i26 >= i22) {
                            bArr7[i19] = (byte) i25;
                            i19++;
                            s = i24;
                        } else {
                            s = i26;
                        }
                        while (s >= i4) {
                            bArr7[i19] = bArr[s];
                            i19++;
                            s = sArr2[s];
                        }
                        int i27 = bArr[s] & UByte.MAX_VALUE;
                        byte b2 = (byte) i27;
                        bArr3[i17] = b2;
                        while (true) {
                            i17++;
                            i13++;
                            if (i19 <= 0) {
                                break;
                            }
                            i19--;
                            bArr3[i17] = bArr7[i19];
                        }
                        if (i22 < 4096) {
                            sArr2[i22] = (short) i24;
                            bArr[i22] = b2;
                            i22++;
                            if ((i22 & i12) == 0 && i22 < 4096) {
                                i23++;
                                i12 += i22;
                            }
                        }
                        i24 = i26;
                        bArr4 = bArr;
                        bArr5 = bArr7;
                        i25 = i27;
                    }
                }
            }
            i15 = i21;
            sArr = sArr2;
            bArr4 = bArr;
            b = 0;
            i20 = i24;
            i10 = i23;
            o000oO000o = this;
        }
        Arrays.fill(bArr3, i17, i3, b);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public int m2558O0o0oO0o0o(int i) {
        if (i < 0) {
            return -1;
        }
        oOoOoOoO oooooooo = this.f3144O0o0OO0o0O;
        if (i < oooooooo.f3171oOoOoOoO) {
            return ((C1190oOooooOooo) oooooooo.f3161O000oO000o.get(i)).f3178O0Oo0O0Oo0;
        }
        return -1;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final Bitmap m2559O0oO0O0oO0() {
        Boolean bool = this.f3150O0oooO0ooo;
        Bitmap bitmapMo2595oOooooOooo = this.f3154oOoOoOoO.mo2595oOooooOooo(this.f3151O0ooO0oo, this.f3149O0oo0O0oo0, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f3152OOOoOOOo);
        bitmapMo2595oOooooOooo.setHasAlpha(true);
        return bitmapMo2595oOooooOooo;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public final int m2560O0oOOO0oOO() {
        int iM2561O0oOoO0oOo = m2561O0oOoO0oOo();
        if (iM2561O0oOoO0oOo <= 0) {
            return iM2561O0oOoO0oOo;
        }
        ByteBuffer byteBuffer = this.f3153oOOoooOOoo;
        byteBuffer.get(this.f3137O000oO000o, 0, Math.min(iM2561O0oOoO0oOo, byteBuffer.remaining()));
        return iM2561O0oOoO0oOo;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public final int m2561O0oOoO0oOo() {
        return this.f3153oOOoooOOoo.get() & UByte.MAX_VALUE;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public synchronized void m2562O0oo0O0oo0(oOoOoOoO oooooooo, ByteBuffer byteBuffer, int i) {
        try {
            if (i <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i);
            }
            int iHighestOneBit = Integer.highestOneBit(i);
            this.f3147O0oOOO0oOO = 0;
            this.f3144O0o0OO0o0O = oooooooo;
            this.f3143O0o00O0o00 = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f3153oOOoooOOoo = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f3153oOOoooOOoo.order(ByteOrder.LITTLE_ENDIAN);
            this.f3146O0oO0O0oO0 = false;
            Iterator it = oooooooo.f3161O000oO000o.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((C1190oOooooOooo) it.next()).f3176O0O0oO0O0o == 3) {
                    this.f3146O0oO0O0oO0 = true;
                    break;
                }
            }
            this.f3148O0oOoO0oOo = iHighestOneBit;
            int i2 = oooooooo.f3162O00ooO00oo;
            this.f3151O0ooO0oo = i2 / iHighestOneBit;
            int i3 = oooooooo.f3163O0O0oO0O0o;
            this.f3149O0oo0O0oo0 = i3 / iHighestOneBit;
            this.f3141O0Oo0O0Oo0 = this.f3154oOoOoOoO.mo2594oOooOoOooO(i2 * i3);
            this.f3142O0OooO0Ooo = this.f3154oOoOoOoO.mo2592oOOoooOOoo(this.f3151O0ooO0oo * this.f3149O0oo0O0oo0);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public final Bitmap m2563O0ooO0oo(C1190oOooooOooo c1190oOooooOooo, C1190oOooooOooo c1190oOooooOooo2) {
        int i;
        int i2;
        Bitmap bitmap;
        int[] iArr = this.f3142O0OooO0Ooo;
        int i3 = 0;
        if (c1190oOooooOooo2 == null) {
            Bitmap bitmap2 = this.f3145O0o0oO0o0o;
            if (bitmap2 != null) {
                this.f3154oOoOoOoO.mo2593oOoOoOoO(bitmap2);
            }
            this.f3145O0o0oO0o0o = null;
            Arrays.fill(iArr, 0);
        }
        if (c1190oOooooOooo2 != null && c1190oOooooOooo2.f3176O0O0oO0O0o == 3 && this.f3145O0o0oO0o0o == null) {
            Arrays.fill(iArr, 0);
        }
        if (c1190oOooooOooo2 != null && (i2 = c1190oOooooOooo2.f3176O0O0oO0O0o) > 0) {
            if (i2 == 2) {
                if (!c1190oOooooOooo.f3175O00ooO00oo) {
                    oOoOoOoO oooooooo = this.f3144O0o0OO0o0O;
                    int i4 = oooooooo.f3168O0o0OO0o0O;
                    if (c1190oOooooOooo.f3180O0o00O0o00 == null || oooooooo.f3166O0OooO0Ooo != c1190oOooooOooo.f3177O0OOoO0OOo) {
                        i3 = i4;
                    }
                }
                int i5 = c1190oOooooOooo2.f3181oOOoooOOoo;
                int i6 = this.f3148O0oOoO0oOo;
                int i7 = i5 / i6;
                int i8 = c1190oOooooOooo2.f3184oOooooOooo / i6;
                int i9 = c1190oOooooOooo2.f3182oOoOoOoO / i6;
                int i10 = c1190oOooooOooo2.f3183oOooOoOooO / i6;
                int i11 = this.f3151O0ooO0oo;
                int i12 = (i8 * i11) + i10;
                int i13 = (i7 * i11) + i12;
                while (i12 < i13) {
                    int i14 = i12 + i9;
                    for (int i15 = i12; i15 < i14; i15++) {
                        iArr[i15] = i3;
                    }
                    i12 += this.f3151O0ooO0oo;
                }
            } else if (i2 == 3 && (bitmap = this.f3145O0o0oO0o0o) != null) {
                int i16 = this.f3151O0ooO0oo;
                bitmap.getPixels(iArr, 0, i16, 0, 0, i16, this.f3149O0oo0O0oo0);
            }
        }
        m2557O0o0OO0o0O(c1190oOooooOooo);
        if (c1190oOooooOooo.f3174O000oO000o || this.f3148O0oOoO0oOo != 1) {
            m2567oOooooOooo(c1190oOooooOooo);
        } else {
            m2556O0o00O0o00(c1190oOooooOooo);
        }
        if (this.f3146O0oO0O0oO0 && ((i = c1190oOooooOooo.f3176O0O0oO0O0o) == 0 || i == 1)) {
            if (this.f3145O0o0oO0o0o == null) {
                this.f3145O0o0oO0o0o = m2559O0oO0O0oO0();
            }
            Bitmap bitmap3 = this.f3145O0o0oO0o0o;
            int i17 = this.f3151O0ooO0oo;
            bitmap3.setPixels(iArr, 0, i17, 0, 0, i17, this.f3149O0oo0O0oo0);
        }
        Bitmap bitmapM2559O0oO0O0oO0 = m2559O0oO0O0oO0();
        int i18 = this.f3151O0ooO0oo;
        bitmapM2559O0oO0O0oO0.setPixels(iArr, 0, i18, 0, 0, i18, this.f3149O0oo0O0oo0);
        return bitmapM2559O0oO0O0oO0;
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    public void clear() {
        this.f3144O0o0OO0o0O = null;
        byte[] bArr = this.f3141O0Oo0O0Oo0;
        if (bArr != null) {
            this.f3154oOoOoOoO.mo2590O000oO000o(bArr);
        }
        int[] iArr = this.f3142O0OooO0Ooo;
        if (iArr != null) {
            this.f3154oOoOoOoO.mo2591O00ooO00oo(iArr);
        }
        Bitmap bitmap = this.f3145O0o0oO0o0o;
        if (bitmap != null) {
            this.f3154oOoOoOoO.mo2593oOoOoOoO(bitmap);
        }
        this.f3145O0o0oO0o0o = null;
        this.f3153oOOoooOOoo = null;
        this.f3150O0oooO0ooo = null;
        byte[] bArr2 = this.f3137O000oO000o;
        if (bArr2 != null) {
            this.f3154oOoOoOoO.mo2590O000oO000o(bArr2);
        }
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    public ByteBuffer getData() {
        return this.f3153oOOoooOOoo;
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void mo2564oOOoooOOoo(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f3152OOOoOOOo = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    @Override // p116Oo0o0Oo0o0.InterfaceC1189oOooOoOooO
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int mo2565oOoOoOoO() {
        return this.f3144O0o0OO0o0O.f3171oOoOoOoO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final int m2566oOooOoOooO(int i, int i2, int i3) {
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = i; i9 < this.f3148O0oOoO0oOo + i; i9++) {
            byte[] bArr = this.f3141O0Oo0O0Oo0;
            if (i9 >= bArr.length || i9 >= i2) {
                break;
            }
            int i10 = this.f3155oOooOoOooO[bArr[i9] & UByte.MAX_VALUE];
            if (i10 != 0) {
                i4 += (i10 >> 24) & 255;
                i5 += (i10 >> 16) & 255;
                i6 += (i10 >> 8) & 255;
                i7 += i10 & 255;
                i8++;
            }
        }
        int i11 = i + i3;
        for (int i12 = i11; i12 < this.f3148O0oOoO0oOo + i11; i12++) {
            byte[] bArr2 = this.f3141O0Oo0O0Oo0;
            if (i12 >= bArr2.length || i12 >= i2) {
                break;
            }
            int i13 = this.f3155oOooOoOooO[bArr2[i12] & UByte.MAX_VALUE];
            if (i13 != 0) {
                i4 += (i13 >> 24) & 255;
                i5 += (i13 >> 16) & 255;
                i6 += (i13 >> 8) & 255;
                i7 += i13 & 255;
                i8++;
            }
        }
        if (i8 == 0) {
            return 0;
        }
        return ((i4 / i8) << 24) | ((i5 / i8) << 16) | ((i6 / i8) << 8) | (i7 / i8);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m2567oOooooOooo(C1190oOooooOooo c1190oOooooOooo) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = this.f3142O0OooO0Ooo;
        int i5 = c1190oOooooOooo.f3181oOOoooOOoo;
        int i6 = this.f3148O0oOoO0oOo;
        int i7 = i5 / i6;
        int i8 = c1190oOooooOooo.f3184oOooooOooo / i6;
        int i9 = c1190oOooooOooo.f3182oOoOoOoO / i6;
        int i10 = c1190oOooooOooo.f3183oOooOoOooO / i6;
        boolean z = this.f3143O0o00O0o00 == 0;
        int i11 = this.f3151O0ooO0oo;
        int i12 = this.f3149O0oo0O0oo0;
        byte[] bArr = this.f3141O0Oo0O0Oo0;
        int[] iArr2 = this.f3155oOooOoOooO;
        Boolean bool = this.f3150O0oooO0ooo;
        int i13 = 8;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1;
        while (i15 < i7) {
            int[] iArr3 = iArr;
            if (c1190oOooooOooo.f3174O000oO000o) {
                if (i14 >= i7) {
                    int i17 = i16 + 1;
                    i = i7;
                    if (i17 == 2) {
                        i16 = i17;
                        i14 = 4;
                    } else if (i17 == 3) {
                        i16 = i17;
                        i13 = 4;
                        i14 = 2;
                    } else if (i17 != 4) {
                        i16 = i17;
                    } else {
                        i16 = i17;
                        i14 = 1;
                        i13 = 2;
                    }
                } else {
                    i = i7;
                }
                i2 = i14 + i13;
            } else {
                i = i7;
                i2 = i14;
                i14 = i15;
            }
            int i18 = i14 + i8;
            boolean z2 = i6 == 1;
            if (i18 < i12) {
                int i19 = i18 * i11;
                int i20 = i19 + i10;
                int i21 = i20 + i9;
                int i22 = i19 + i11;
                if (i22 < i21) {
                    i21 = i22;
                }
                i3 = i2;
                int i23 = i15 * i6 * c1190oOooooOooo.f3182oOoOoOoO;
                if (z2) {
                    int i24 = i20;
                    while (i24 < i21) {
                        int i25 = i24;
                        int i26 = iArr2[bArr[i23] & UByte.MAX_VALUE];
                        if (i26 != 0) {
                            iArr3[i25] = i26;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i23 += i6;
                        i24 = i25 + 1;
                    }
                } else {
                    int i27 = ((i21 - i20) * i6) + i23;
                    i4 = i6;
                    int i28 = i20;
                    while (i28 < i21) {
                        int i29 = i21;
                        int iM2566oOooOoOooO = m2566oOooOoOooO(i23, i27, c1190oOooooOooo.f3182oOoOoOoO);
                        if (iM2566oOooOoOooO != 0) {
                            iArr3[i28] = iM2566oOooOoOooO;
                        } else if (z && bool == null) {
                            bool = Boolean.TRUE;
                        }
                        i23 += i4;
                        i28++;
                        i21 = i29;
                    }
                    i15++;
                    i6 = i4;
                    iArr = iArr3;
                    i7 = i;
                    i14 = i3;
                }
            } else {
                i3 = i2;
            }
            i4 = i6;
            i15++;
            i6 = i4;
            iArr = iArr3;
            i7 = i;
            i14 = i3;
        }
        if (this.f3150O0oooO0ooo == null) {
            this.f3150O0oooO0ooo = Boolean.valueOf(bool == null ? false : bool.booleanValue());
        }
    }

    public O000oO000o(InterfaceC1189oOooOoOooO.InterfaceC0033oOooOoOooO interfaceC0033oOooOoOooO) {
        this.f3156oOooooOooo = new int[256];
        this.f3152OOOoOOOo = Bitmap.Config.ARGB_8888;
        this.f3154oOoOoOoO = interfaceC0033oOooOoOooO;
        this.f3144O0o0OO0o0O = new oOoOoOoO();
    }
}
