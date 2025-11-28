package com.facebook.imagepipeline.request;

import android.net.Uri;
import com.facebook.imagepipeline.common.BytesRange;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.DownsampleMode;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.request.oOooOoOooO;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p215o0o0Oo0o0O.AbstractC6389O0OooO0Ooo;
import p259oOOOOoOOOO.C6521oOooooOooo;
import p274oOo0OoOo0O.oOoOoOoO;
import p285oOoooOoo.InterfaceC6543oOooooOooo;

/* loaded from: classes4.dex */
public class ImageRequestBuilder {

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final Set f9241OOOoOOOo = new HashSet();

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public oOoOoOoO f9251O0oO0O0oO0;

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public int f9256O0ooO0oo;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public Uri f9259oOooOoOooO = null;

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public oOooOoOooO.oOoOoOoO f9260oOooooOooo = oOooOoOooO.oOoOoOoO.FULL_FETCH;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public int f9258oOoOoOoO = 0;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public ResizeOptions f9257oOOoooOOoo = null;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public RotationOptions f9242O000oO000o = null;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public C6521oOooooOooo f9243O00ooO00oo = C6521oOooooOooo.m18076oOooOoOooO();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public oOooOoOooO.oOooooOooo f9244O0O0oO0O0o = oOooOoOooO.oOooooOooo.DEFAULT;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public boolean f9245O0OOoO0OOo = ImagePipelineConfig.m7552oOoOoOoO().getIsProgressiveRenderingEnabled();

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public boolean f9246O0Oo0O0Oo0 = false;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean f9247O0OooO0Ooo = false;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public Priority f9248O0o00O0o00 = Priority.f8993O00ooO00oo;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public InterfaceC6543oOooooOooo f9249O0o0OO0o0O = null;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public Boolean f9250O0o0oO0o0o = null;

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public BytesRange f9252O0oOOO0oOO = null;

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public Boolean f9253O0oOoO0oOo = null;

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public DownsampleMode f9254O0oo0O0oo0 = null;

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public String f9255O0oooO0ooo = null;

    public static class BuilderException extends RuntimeException {
        public BuilderException(String str) {
            super("Invalid request builder: " + str);
        }
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static boolean m7774O0oooO0ooo(Uri uri) {
        Set set = f9241OOOoOOOo;
        if (set != null && uri != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(uri.getScheme())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public static ImageRequestBuilder m7775Oo0OOOo0OO(Uri uri) {
        return new ImageRequestBuilder().m7813o0000o0000(uri);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static ImageRequestBuilder m7776oOooooOooo(oOooOoOooO oooooooooo) {
        return m7775Oo0OOOo0OO(oooooooooo.m7833O0oooO0ooo()).m7801OoOO0OoOO0(oooooooooo.m7822O0O0oO0O0o()).m7795Oo0OoOo0Oo(oooooooooo.m7839oOooOoOooO()).m7796Oo0o0Oo0o0(oooooooooo.m7840oOooooOooo()).m7802OoOoOOoOoO(oooooooooo.m7824O0Oo0O0Oo0()).m7804OoOoOoOo(oooooooooo.m7823O0OOoO0OOo()).m7803OoOooOoOoo(oooooooooo.m7825O0OooO0Ooo()).m7797Oo0oOOo0oO(oooooooooo.m7838oOoOoOoO()).m7805Ooo00Ooo00(oooooooooo.m7826O0o00O0o00()).m7806Ooo0OOoo0O(oooooooooo.m7828O0o0oO0o0o()).m7808OooOoOooOo(oooooooooo.m7827O0o0OO0o0O()).m7809Oooo0Oooo0(oooooooooo.m7830O0oOOO0oOO()).m7807Ooo0oOoo0o(oooooooooo.m7829O0oO0O0oO0()).m7811OooooOoooo(oooooooooo.m7832O0oo0O0oo0()).m7810OoooOOoooO(oooooooooo.m7836OOoOOOoO()).m7800OoO0OoO0(oooooooooo.m7837oOOoooOOoo()).m7799OoO0oOoO0o(oooooooooo.m7820O000oO000o()).m7798OoO0OOoO0O(oooooooooo.m7821O00ooO00oo()).m7812OoooOooo(oooooooooo.m7831O0oOoO0oOo());
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public int m7777O000oO000o() {
        return this.f9258oOoOoOoO;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public int m7778O00ooO00oo() {
        return this.f9256O0ooO0oo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public String m7779O0O0oO0O0o() {
        return this.f9255O0oooO0ooo;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public DownsampleMode m7780O0OOoO0OOo() {
        return this.f9254O0oo0O0oo0;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public C6521oOooooOooo m7781O0Oo0O0Oo0() {
        return this.f9243O00ooO00oo;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public boolean m7782O0OooO0Ooo() {
        return this.f9247O0OooO0Ooo;
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public oOooOoOooO.oOoOoOoO m7783O0o00O0o00() {
        return this.f9260oOooooOooo;
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public InterfaceC6543oOooooOooo m7784O0o0OO0o0O() {
        return this.f9249O0o0OO0o0O;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public oOoOoOoO m7785O0o0oO0o0o() {
        return this.f9251O0oO0O0oO0;
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public Priority m7786O0oO0O0oO0() {
        return this.f9248O0o00O0o00;
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public ResizeOptions m7787O0oOOO0oOO() {
        return this.f9257oOOoooOOoo;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public Boolean m7788O0oOoO0oOo() {
        return this.f9253O0oOoO0oOo;
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public RotationOptions m7789O0oo0O0oo0() {
        return this.f9242O000oO000o;
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public Uri m7790O0ooO0oo() {
        return this.f9259oOooOoOooO;
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public boolean m7791OOOoOOOo() {
        if ((this.f9258oOoOoOoO & 48) == 0) {
            return p230o0ooOo0ooO.oOoOoOoO.m17353O0OooO0Ooo(this.f9259oOooOoOooO) || m7774O0oooO0ooo(this.f9259oOooOoOooO);
        }
        return false;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public boolean m7792OOo0OOo0() {
        return this.f9246O0Oo0O0Oo0;
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public boolean m7793OOoOOOoO() {
        return (this.f9258oOoOoOoO & 15) == 0;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public boolean m7794Oo00oOo00o() {
        return this.f9245O0OOoO0OOo;
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public ImageRequestBuilder m7795Oo0OoOo0Oo(BytesRange bytesRange) {
        this.f9252O0oOOO0oOO = bytesRange;
        return this;
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public ImageRequestBuilder m7796Oo0o0Oo0o0(oOooOoOooO.oOooooOooo oooooooooo) {
        this.f9244O0O0oO0O0o = oooooooooo;
        return this;
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final ImageRequestBuilder m7797Oo0oOOo0oO(int i) {
        this.f9258oOoOoOoO = i;
        if (this.f9244O0O0oO0O0o != oOooOoOooO.oOooooOooo.DYNAMIC) {
            this.f9255O0oooO0ooo = null;
        }
        return this;
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public ImageRequestBuilder m7798OoO0OOoO0O(DownsampleMode downsampleMode) {
        this.f9254O0oo0O0oo0 = downsampleMode;
        return this;
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public ImageRequestBuilder m7799OoO0oOoO0o(String str) {
        this.f9255O0oooO0ooo = str;
        return this;
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public ImageRequestBuilder m7800OoO0OoO0(int i) {
        this.f9256O0ooO0oo = i;
        return this;
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public ImageRequestBuilder m7801OoOO0OoOO0(C6521oOooooOooo c6521oOooooOooo) {
        this.f9243O00ooO00oo = c6521oOooooOooo;
        return this;
    }

    /* renamed from: OoOoOƓOoOoOಢƓ, reason: contains not printable characters */
    public ImageRequestBuilder m7802OoOoOOoOoO(boolean z) {
        this.f9246O0Oo0O0Oo0 = z;
        return this;
    }

    /* renamed from: OoOooƔOoOooғƔ, reason: contains not printable characters */
    public ImageRequestBuilder m7803OoOooOoOoo(oOooOoOooO.oOoOoOoO oooooooo) {
        this.f9260oOooooOooo = oooooooo;
        return this;
    }

    /* renamed from: OoOoƒOoOoतƒ, reason: contains not printable characters */
    public ImageRequestBuilder m7804OoOoOoOo(boolean z) {
        this.f9247O0OooO0Ooo = z;
        return this;
    }

    /* renamed from: Ooo00ƕOoo00ชƕ, reason: contains not printable characters */
    public ImageRequestBuilder m7805Ooo00Ooo00(InterfaceC6543oOooooOooo interfaceC6543oOooooOooo) {
        this.f9249O0o0OO0o0O = interfaceC6543oOooooOooo;
        return this;
    }

    /* renamed from: Ooo0OƗOoo0OઘƗ, reason: contains not printable characters */
    public ImageRequestBuilder m7806Ooo0OOoo0O(boolean z) {
        this.f9245O0OOoO0OOo = z;
        return this;
    }

    /* renamed from: Ooo0oƘOoo0oฑƘ, reason: contains not printable characters */
    public ImageRequestBuilder m7807Ooo0oOoo0o(oOoOoOoO oooooooo) {
        this.f9251O0oO0O0oO0 = oooooooo;
        return this;
    }

    /* renamed from: OooOoƛOooOo߰ƛ, reason: contains not printable characters */
    public ImageRequestBuilder m7808OooOoOooOo(Priority priority) {
        this.f9248O0o00O0o00 = priority;
        return this;
    }

    /* renamed from: Oooo0ƜOooo0भƜ, reason: contains not printable characters */
    public ImageRequestBuilder m7809Oooo0Oooo0(ResizeOptions resizeOptions) {
        this.f9257oOOoooOOoo = resizeOptions;
        return this;
    }

    /* renamed from: OoooOƟOoooOˡƟ, reason: contains not printable characters */
    public ImageRequestBuilder m7810OoooOOoooO(Boolean bool) {
        this.f9250O0o0oO0o0o = bool;
        return this;
    }

    /* renamed from: OooooƞOooooלƞ, reason: contains not printable characters */
    public ImageRequestBuilder m7811OooooOoooo(RotationOptions rotationOptions) {
        this.f9242O000oO000o = rotationOptions;
        return this;
    }

    /* renamed from: OoooƝOoooैƝ, reason: contains not printable characters */
    public ImageRequestBuilder m7812OoooOooo(Boolean bool) {
        this.f9253O0oOoO0oOo = bool;
        return this;
    }

    /* renamed from: o0000Ơo0000ୋƠ, reason: contains not printable characters */
    public ImageRequestBuilder m7813o0000o0000(Uri uri) {
        AbstractC6389O0OooO0Ooo.m17029oOOoooOOoo(uri);
        this.f9259oOooOoOooO = uri;
        return this;
    }

    /* renamed from: o000OƢo000OཱƢ, reason: contains not printable characters */
    public void m7814o000Oo000O() throws NumberFormatException {
        Uri uri = this.f9259oOooOoOooO;
        if (uri == null) {
            throw new BuilderException("Source must be set!");
        }
        if (p230o0ooOo0ooO.oOoOoOoO.m17352O0Oo0O0Oo0(uri)) {
            if (!this.f9259oOooOoOooO.isAbsolute()) {
                throw new BuilderException("Resource URI path must be absolute.");
            }
            if (this.f9259oOooOoOooO.getPath().isEmpty()) {
                throw new BuilderException("Resource URI must not be empty");
            }
            try {
                Integer.parseInt(this.f9259oOooOoOooO.getPath().substring(1));
            } catch (NumberFormatException unused) {
                throw new BuilderException("Resource URI path must be a resource id.");
            }
        }
        if (p230o0ooOo0ooO.oOoOoOoO.m17355oOOoooOOoo(this.f9259oOooOoOooO) && !this.f9259oOooOoOooO.isAbsolute()) {
            throw new BuilderException("Asset URI path must be absolute.");
        }
    }

    /* renamed from: o000ơo000ࠦơ, reason: contains not printable characters */
    public Boolean m7815o000o000() {
        return this.f9250O0o0oO0o0o;
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public oOooOoOooO.oOooooOooo m7816oOOoooOOoo() {
        return this.f9244O0O0oO0O0o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public BytesRange m7817oOoOoOoO() {
        return this.f9252O0oOOO0oOO;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public oOooOoOooO m7818oOooOoOooO() throws NumberFormatException {
        m7814o000Oo000O();
        return new oOooOoOooO(this);
    }
}
