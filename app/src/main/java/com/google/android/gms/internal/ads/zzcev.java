package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.Predicate;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;

/* loaded from: classes5.dex */
public class zzcev extends WebViewClient implements zzcgi {
    public static final /* synthetic */ int zzc = 0;

    @Nullable
    private zzdsm zzA;
    private boolean zzB;
    private boolean zzC;
    private int zzD;
    private boolean zzE;

    @Nullable
    private final zzecy zzG;
    private View.OnAttachStateChangeListener zzH;
    protected final zzcek zza;

    @Nullable
    protected zzbxf zzb;

    @Nullable
    private final zzbbh zzd;
    private com.google.android.gms.ads.internal.client.zza zzg;
    private com.google.android.gms.ads.internal.overlay.zzq zzh;
    private zzcgg zzi;
    private zzcgh zzj;
    private zzbib zzk;
    private zzbid zzl;
    private zzddz zzm;
    private boolean zzn;
    private boolean zzo;
    private boolean zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private com.google.android.gms.ads.internal.overlay.zzac zzw;

    @Nullable
    private zzbsa zzx;
    private com.google.android.gms.ads.internal.zzb zzy;
    private final HashMap zze = new HashMap();
    private final Object zzf = new Object();
    private int zzp = 0;
    private String zzq = "";
    private String zzr = "";
    private zzbrv zzz = null;
    private final HashSet zzF = new HashSet(Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzgg)).split(",")));

    @VisibleForTesting
    public zzcev(zzcek zzcekVar, @Nullable zzbbh zzbbhVar, boolean z, zzbsa zzbsaVar, @Nullable zzbrv zzbrvVar, @Nullable zzecy zzecyVar) {
        this.zzd = zzbbhVar;
        this.zza = zzcekVar;
        this.zzs = z;
        this.zzx = zzbsaVar;
        this.zzG = zzecyVar;
    }

    private final void zzaa(final View view, final zzbxf zzbxfVar, final int i) {
        if (!zzbxfVar.zzc() || i <= 0) {
            return;
        }
        zzbxfVar.zzd(view);
        if (zzbxfVar.zzc()) {
            com.google.android.gms.ads.internal.util.zzs.zza.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcet
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzS(view, zzbxfVar, i);
                }
            }, 100L);
        }
    }

    private final void zzab() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.zzH;
        if (onAttachStateChangeListener == null) {
            return;
        }
        ((View) this.zza).removeOnAttachStateChangeListener(onAttachStateChangeListener);
    }

    @Nullable
    private static WebResourceResponse zzac() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzaZ)).booleanValue()) {
            return new WebResourceResponse("", "", new ByteArrayInputStream(new byte[0]));
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x010c, code lost:
    
        com.google.android.gms.ads.internal.zzt.zzc();
        com.google.android.gms.ads.internal.zzt.zzc();
        r0 = r13.getContentType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x011a, code lost:
    
        r4 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x011e, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0120, code lost:
    
        r15 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0122, code lost:
    
        r15 = r0.split(";")[0].trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x012d, code lost:
    
        com.google.android.gms.ads.internal.zzt.zzc();
        r0 = r13.getContentType();
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0138, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) == false) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x013a, code lost:
    
        r16 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x013d, code lost:
    
        r0 = r0.split(";");
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0142, code lost:
    
        if (r0.length != 1) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0145, code lost:
    
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0147, code lost:
    
        if (r1 >= r0.length) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0155, code lost:
    
        if (r0[r1].trim().startsWith("charset") == false) goto L208;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0157, code lost:
    
        r2 = r0[r1].trim().split("=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0164, code lost:
    
        if (r2.length <= 1) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0166, code lost:
    
        r4 = r2[1].trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x016d, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0170, code lost:
    
        r0 = r13.getHeaderFields();
        r1 = new java.util.HashMap(r0.size());
        r0 = r0.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0189, code lost:
    
        if (r0.hasNext() == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x018b, code lost:
    
        r2 = r0.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0195, code lost:
    
        if (r2.getKey() == null) goto L202;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x019b, code lost:
    
        if (r2.getValue() == null) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x01a7, code lost:
    
        if (r2.getValue().isEmpty() != false) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x01a9, code lost:
    
        r1.put(r2.getKey(), r2.getValue().get(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x01bf, code lost:
    
        r9 = com.google.android.gms.ads.internal.zzt.zzf().zzc(r15, r16, r13.getResponseCode(), r13.getResponseMessage(), r1, r13.getInputStream());
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x01d5, code lost:
    
        android.net.TrafficStats.clearThreadStatsTag();
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x01d8, code lost:
    
        return r9;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final android.webkit.WebResourceResponse zzad(java.lang.String r22, java.util.Map r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcev.zzad(java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    /* renamed from: zzae */
    public final void zzY(Map map, List list, String str) {
        if (com.google.android.gms.ads.internal.util.zze.zzc()) {
            com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(str));
            for (String str2 : map.keySet()) {
                String str3 = (String) map.get(str2);
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 4 + String.valueOf(str3).length());
                sb.append("  ");
                sb.append(str2);
                sb.append(": ");
                sb.append(str3);
                com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbjl) it.next()).zza(this.zza, map);
        }
    }

    /* renamed from: zzaf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final /* synthetic */ void zzW(boolean z, long j) {
        this.zza.zzu(z, j);
    }

    private static final boolean zzag(zzcek zzcekVar) {
        return zzcekVar.zzC() != null && zzcekVar.zzC().zzb();
    }

    private static final boolean zzah(boolean z, zzcek zzcekVar) {
        return (!z || zzcekVar.zzN().zzg() || zzcekVar.zzO().equals("interstitial_mb")) ? false : true;
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
        if (zzaVar != null) {
            zzaVar.onAdClicked();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.zza("Loading resource: ".concat(String.valueOf(str)));
        Uri uri = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uri.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uri.getHost())) {
            zzO(uri);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        synchronized (this.zzf) {
            try {
                zzcek zzcekVar = this.zza;
                if (zzcekVar.zzX()) {
                    com.google.android.gms.ads.internal.util.zze.zza("Blank page loaded, 1...");
                    zzcekVar.zzY();
                    return;
                }
                this.zzB = true;
                zzcgh zzcghVar = this.zzj;
                if (zzcghVar != null) {
                    zzcghVar.zza();
                    this.zzj = null;
                }
                zzu();
                zzcek zzcekVar2 = this.zza;
                if (zzcekVar2.zzL() != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzmJ)).booleanValue()) {
                        zzcekVar2.zzL().zzz(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        this.zzo = true;
        this.zzp = i;
        this.zzq = str;
        this.zzr = str2;
    }

    @Override // android.webkit.WebViewClient
    @Nullable
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return zzJ(str, Collections.EMPTY_MAP);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 79 || keyCode == 222) {
            return true;
        }
        switch (keyCode) {
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 91:
                return true;
            default:
                switch (keyCode) {
                    case 126:
                    case 127:
                    case 128:
                    case 129:
                    case 130:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        com.google.android.gms.ads.internal.util.zze.zza("AdWebView shouldOverrideUrlLoading: ".concat(String.valueOf(str)));
        Uri uriZzd = Uri.parse(str);
        if ("gmsg".equalsIgnoreCase(uriZzd.getScheme()) && "mobileads.google.com".equalsIgnoreCase(uriZzd.getHost())) {
            zzO(uriZzd);
        } else {
            if (this.zzn && webView == this.zza.zzD()) {
                String scheme = uriZzd.getScheme();
                if (ProxyConfig.MATCH_HTTP.equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    com.google.android.gms.ads.internal.client.zza zzaVar = this.zzg;
                    if (zzaVar != null) {
                        zzaVar.onAdClicked();
                        zzbxf zzbxfVar = this.zzb;
                        if (zzbxfVar != null) {
                            zzbxfVar.zzb(str);
                        }
                        this.zzg = null;
                    }
                    zzddz zzddzVar = this.zzm;
                    if (zzddzVar != null) {
                        zzddzVar.zzdz();
                        this.zzm = null;
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
            }
            zzcek zzcekVar = this.zza;
            if (zzcekVar.zzD().willNotDraw()) {
                com.google.android.gms.ads.internal.util.client.zzo.zzi("AdWebView unable to handle URL: ".concat(String.valueOf(str)));
            } else {
                try {
                    zzauu zzauuVarZzS = zzcekVar.zzS();
                    zzfdg zzfdgVarZzT = zzcekVar.zzT();
                    if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzmN)).booleanValue() || zzfdgVarZzT == null) {
                        if (zzauuVarZzS != null && zzauuVarZzS.zza(uriZzd)) {
                            uriZzd = zzauuVarZzS.zzd(uriZzd, zzcekVar.getContext(), (View) zzcekVar, zzcekVar.zzj());
                        }
                    } else if (zzauuVarZzS != null && zzauuVarZzS.zza(uriZzd)) {
                        uriZzd = zzfdgVarZzT.zza(uriZzd, zzcekVar.getContext(), (View) zzcekVar, zzcekVar.zzj());
                    }
                } catch (zzauv unused) {
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Unable to append parameter to URL: ".concat(String.valueOf(str)));
                }
                com.google.android.gms.ads.internal.zzb zzbVar = this.zzy;
                if (zzbVar == null || zzbVar.zzb()) {
                    com.google.android.gms.ads.internal.overlay.zzc zzcVar = new com.google.android.gms.ads.internal.overlay.zzc("android.intent.action.VIEW", uriZzd.toString(), null, null, null, null, null, null);
                    zzcek zzcekVar2 = this.zza;
                    zzv(zzcVar, true, false, zzcekVar2 != null ? zzcekVar2.zzn() : "");
                } else {
                    zzbVar.zzc(str);
                }
            }
        }
        return true;
    }

    public final void zzA(AdOverlayInfoParcel adOverlayInfoParcel) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        zzbrv zzbrvVar = this.zzz;
        boolean zZzd = zzbrvVar != null ? zzbrvVar.zzd() : false;
        com.google.android.gms.ads.internal.zzt.zzb();
        com.google.android.gms.ads.internal.overlay.zzm.zza(this.zza.getContext(), adOverlayInfoParcel, !zZzd, this.zzA);
        zzbxf zzbxfVar = this.zzb;
        if (zzbxfVar != null) {
            String str = adOverlayInfoParcel.zzl;
            if (str == null && (zzcVar = adOverlayInfoParcel.zza) != null) {
                str = zzcVar.zzb;
            }
            zzbxfVar.zzb(str);
        }
    }

    public final void zzB(String str, zzbjl zzbjlVar) {
        synchronized (this.zzf) {
            try {
                HashMap map = this.zze;
                List copyOnWriteArrayList = (List) map.get(str);
                if (copyOnWriteArrayList == null) {
                    copyOnWriteArrayList = new CopyOnWriteArrayList();
                    map.put(str, copyOnWriteArrayList);
                }
                copyOnWriteArrayList.add(zzbjlVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzC(String str, zzbjl zzbjlVar) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.remove(zzbjlVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzD(String str) {
        synchronized (this.zzf) {
            try {
                List list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                list.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzE(String str, Predicate predicate) {
        synchronized (this.zzf) {
            try {
                List<zzbjl> list = (List) this.zze.get(str);
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (zzbjl zzbjlVar : list) {
                    if (predicate.apply(zzbjlVar)) {
                        arrayList.add(zzbjlVar);
                    }
                }
                list.removeAll(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zzF() {
        zzbxf zzbxfVar = this.zzb;
        if (zzbxfVar != null) {
            zzbxfVar.zzf();
            this.zzb = null;
        }
        zzab();
        synchronized (this.zzf) {
            try {
                this.zze.clear();
                this.zzg = null;
                this.zzh = null;
                this.zzi = null;
                this.zzj = null;
                this.zzk = null;
                this.zzl = null;
                this.zzn = false;
                this.zzs = false;
                this.zzt = false;
                this.zzu = false;
                this.zzw = null;
                this.zzy = null;
                this.zzx = null;
                zzbrv zzbrvVar = this.zzz;
                if (zzbrvVar != null) {
                    zzbrvVar.zzb(true);
                    this.zzz = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzG(zzcgg zzcggVar) {
        this.zzi = zzcggVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzH(zzcgh zzcghVar) {
        this.zzj = zzcghVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final zzdsm zzI() {
        return this.zzA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:141:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x020e A[Catch: all -> 0x01bb, TryCatch #12 {all -> 0x01bb, blocks: (B:188:0x01a0, B:190:0x01b2, B:194:0x01be, B:198:0x01fc, B:200:0x020e, B:201:0x0215), top: B:228:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02cd A[Catch: NoClassDefFoundError -> 0x0020, Exception -> 0x0023, TryCatch #11 {Exception -> 0x0023, NoClassDefFoundError -> 0x0020, blocks: (B:120:0x000c, B:122:0x0019, B:127:0x0026, B:129:0x0036, B:131:0x003d, B:133:0x004b, B:135:0x0067, B:137:0x0080, B:139:0x0097, B:140:0x009a, B:142:0x009d, B:145:0x00b9, B:147:0x00cd, B:150:0x00e8, B:195:0x01c8, B:167:0x017c, B:214:0x02cd, B:217:0x02dd, B:219:0x02e3, B:221:0x02f1, B:203:0x024b, B:204:0x027e, B:202:0x0219, B:166:0x014b, B:149:0x00db, B:205:0x027f, B:207:0x0289, B:209:0x028f, B:211:0x02c2), top: B:229:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02e3 A[Catch: NoClassDefFoundError -> 0x0020, Exception -> 0x0023, TryCatch #11 {Exception -> 0x0023, NoClassDefFoundError -> 0x0020, blocks: (B:120:0x000c, B:122:0x0019, B:127:0x0026, B:129:0x0036, B:131:0x003d, B:133:0x004b, B:135:0x0067, B:137:0x0080, B:139:0x0097, B:140:0x009a, B:142:0x009d, B:145:0x00b9, B:147:0x00cd, B:150:0x00e8, B:195:0x01c8, B:167:0x017c, B:214:0x02cd, B:217:0x02dd, B:219:0x02e3, B:221:0x02f1, B:203:0x024b, B:204:0x027e, B:202:0x0219, B:166:0x014b, B:149:0x00db, B:205:0x027f, B:207:0x0289, B:209:0x028f, B:211:0x02c2), top: B:229:0x000c }] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.webkit.WebResourceResponse zzJ(java.lang.String r21, java.util.Map r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzcev.zzJ(java.lang.String, java.util.Map):android.webkit.WebResourceResponse");
    }

    public final void zzK(boolean z) {
        this.zzn = false;
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzL() {
        synchronized (this.zzf) {
            this.zzn = false;
            this.zzs = true;
            zzbzh.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcer
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() throws JSONException {
                    zzcek zzcekVar = this.zza.zza;
                    zzcekVar.zzah();
                    com.google.android.gms.ads.internal.overlay.zzl zzlVarZzL = zzcekVar.zzL();
                    if (zzlVarZzL != null) {
                        zzlVarZzL.zzv();
                    }
                }
            });
        }
    }

    public final void zzM(boolean z) {
        this.zzE = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzN(int i, int i2) {
        zzbrv zzbrvVar = this.zzz;
        if (zzbrvVar != null) {
            zzbrvVar.zze(i, i2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzO(Uri uri) {
        com.google.android.gms.ads.internal.util.zze.zza("Received GMSG: ".concat(String.valueOf(uri)));
        HashMap map = this.zze;
        String path = uri.getPath();
        List list = (List) map.get(path);
        if (path == null || list == null) {
            com.google.android.gms.ads.internal.util.zze.zza("No GMSG handler found for GMSG: ".concat(String.valueOf(uri)));
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzhf)).booleanValue() || com.google.android.gms.ads.internal.zzt.zzh().zza() == null) {
                return;
            }
            final String strSubstring = (path == null || path.length() < 2) ? AbstractJsonLexerKt.NULL : path.substring(1);
            zzbzh.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzces
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() throws Throwable {
                    int i = zzcev.zzc;
                    com.google.android.gms.ads.internal.zzt.zzh().zza().zze(strSubstring);
                }
            });
            return;
        }
        String encodedQuery = uri.getEncodedQuery();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzgf)).booleanValue() && this.zzF.contains(path) && encodedQuery != null) {
            if (encodedQuery.length() >= ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzgh)).intValue()) {
                com.google.android.gms.ads.internal.util.zze.zza("Parsing gmsg query params on BG thread: ".concat(path));
                zzgot.zzq(com.google.android.gms.ads.internal.zzt.zzc().zzf(uri), new zzcem(this, list, path, uri), zzbzh.zzf);
                return;
            }
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        zzY(com.google.android.gms.ads.internal.util.zzs.zzU(uri), list, path);
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzP(boolean z) {
        synchronized (this.zzf) {
            this.zzt = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzQ(boolean z) {
        synchronized (this.zzf) {
            this.zzu = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzR(boolean z) {
        synchronized (this.zzf) {
            this.zzv = z;
        }
    }

    public final /* synthetic */ void zzS(View view, zzbxf zzbxfVar, int i) {
        zzaa(view, zzbxfVar, i - 1);
    }

    public final /* synthetic */ void zzT(boolean z, long j) {
        zzW(true, j);
    }

    public final /* synthetic */ void zzX(View view, zzbxf zzbxfVar, int i) {
        zzaa(view, zzbxfVar, 10);
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzZ(@Nullable com.google.android.gms.ads.internal.client.zza zzaVar, @Nullable zzbib zzbibVar, @Nullable com.google.android.gms.ads.internal.overlay.zzq zzqVar, @Nullable zzbid zzbidVar, @Nullable com.google.android.gms.ads.internal.overlay.zzac zzacVar, boolean z, @Nullable zzbjo zzbjoVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzbsc zzbscVar, @Nullable zzbxf zzbxfVar, @Nullable zzecn zzecnVar, @Nullable zzfjv zzfjvVar, @Nullable zzdsm zzdsmVar, @Nullable zzbkg zzbkgVar, @Nullable zzddz zzddzVar, @Nullable zzbkf zzbkfVar, @Nullable zzbjz zzbjzVar, @Nullable zzbjm zzbjmVar, @Nullable zzcmi zzcmiVar, @Nullable zzdtp zzdtpVar, @Nullable zzcur zzcurVar) {
        com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar == null ? new com.google.android.gms.ads.internal.zzb(this.zza.getContext(), zzbxfVar, null) : zzbVar;
        zzcek zzcekVar = this.zza;
        this.zzz = new zzbrv(zzcekVar, zzbscVar);
        this.zzb = zzbxfVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzbg)).booleanValue()) {
            zzB("/adMetadata", new zzbia(zzbibVar));
        }
        if (zzbidVar != null) {
            zzB("/appEvent", new zzbic(zzbidVar));
        }
        zzB("/backButton", zzbjk.zzj);
        zzB("/refresh", zzbjk.zzk);
        zzB("/canOpenApp", zzbjk.zzb);
        zzB("/canOpenURLs", zzbjk.zza);
        zzB("/canOpenIntents", zzbjk.zzc);
        zzB("/close", zzbjk.zzd);
        zzB("/customClose", zzbjk.zze);
        zzB("/instrument", zzbjk.zzn);
        zzB("/delayPageLoaded", zzbjk.zzp);
        zzB("/delayPageClosed", zzbjk.zzq);
        zzB("/getLocationInfo", zzbjk.zzr);
        zzB("/log", zzbjk.zzg);
        zzB("/mraid", new zzbjs(zzbVar2, this.zzz, zzbscVar));
        zzbsa zzbsaVar = this.zzx;
        if (zzbsaVar != null) {
            zzB("/mraidLoaded", zzbsaVar);
        }
        com.google.android.gms.ads.internal.zzb zzbVar3 = zzbVar2;
        zzB("/open", new zzbjy(zzbVar3, this.zzz, zzecnVar, zzdsmVar, zzcmiVar, zzcurVar));
        zzB("/precache", new zzccr());
        zzB("/touch", zzbjk.zzi);
        zzB("/video", zzbjk.zzl);
        zzB("/videoMeta", zzbjk.zzm);
        if (zzecnVar == null || zzfjvVar == null) {
            zzB("/click", zzbjk.zzb(zzddzVar, zzcmiVar));
            zzB("/httpTrack", zzbjk.zzf);
        } else {
            zzB("/click", zzfdn.zza(zzecnVar, zzfjvVar, zzcmiVar, zzddzVar));
            zzB("/httpTrack", zzfdn.zzb(zzecnVar, zzfjvVar));
        }
        if (com.google.android.gms.ads.internal.zzt.zzD().zza(zzcekVar.getContext())) {
            Map map = new HashMap();
            if (zzcekVar.zzC() != null) {
                map = zzcekVar.zzC().zzaw;
            }
            zzB("/logScionEvent", new zzbjr(zzcekVar.getContext(), map));
        }
        if (zzbjoVar != null) {
            zzB("/setInterstitialProperties", new zzbjn(zzbjoVar));
        }
        if (zzbkgVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzjI)).booleanValue()) {
                zzB("/inspectorNetworkExtras", zzbkgVar);
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzkb)).booleanValue() && zzbkfVar != null) {
            zzB("/shareSheet", zzbkfVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzio)).booleanValue() && zzdtpVar != null) {
            zzB("/onDeviceStorageEvent", new zzbjt(zzdtpVar));
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzkg)).booleanValue() && zzbjzVar != null) {
            zzB("/inspectorOutOfContextTest", zzbjzVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzkl)).booleanValue() && zzbjmVar != null) {
            zzB("/inspectorStorage", zzbjmVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzmo)).booleanValue()) {
            zzB("/bindPlayStoreOverlay", zzbjk.zzu);
            zzB("/presentPlayStoreOverlay", zzbjk.zzv);
            zzB("/expandPlayStoreOverlay", zzbjk.zzw);
            zzB("/collapsePlayStoreOverlay", zzbjk.zzx);
            zzB("/closePlayStoreOverlay", zzbjk.zzy);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzdI)).booleanValue()) {
            zzB("/setPAIDPersonalizationEnabled", zzbjk.zzA);
            zzB("/resetPAID", zzbjk.zzz);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzmI)).booleanValue() && zzcekVar.zzC() != null && zzcekVar.zzC().zzar) {
            zzB("/writeToLocalStorage", zzbjk.zzB);
            zzB("/clearLocalStorageKeys", zzbjk.zzC);
        }
        this.zzg = zzaVar;
        this.zzh = zzqVar;
        this.zzk = zzbibVar;
        this.zzl = zzbidVar;
        this.zzw = zzacVar;
        this.zzy = zzbVar3;
        this.zzm = zzddzVar;
        this.zzA = zzdsmVar;
        this.zzn = z;
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zza(int i, int i2, boolean z) {
        zzbsa zzbsaVar = this.zzx;
        if (zzbsaVar != null) {
            zzbsaVar.zzb(i, i2);
        }
        zzbrv zzbrvVar = this.zzz;
        if (zzbrvVar != null) {
            zzbrvVar.zzc(i, i2, false);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzb(zzfcj zzfcjVar) {
        zzcek zzcekVar = this.zza;
        if (com.google.android.gms.ads.internal.zzt.zzD().zza(zzcekVar.getContext())) {
            zzD("/logScionEvent");
            new HashMap();
            zzB("/logScionEvent", new zzbjr(zzcekVar.getContext(), zzfcjVar.zzaw));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzc(zzcmi zzcmiVar) {
        zzD("/click");
        zzB("/click", zzbjk.zzb(this.zzm, zzcmiVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzd(zzcmi zzcmiVar, @Nullable zzecn zzecnVar, @Nullable zzfjv zzfjvVar) {
        zzD("/click");
        if (zzecnVar == null || zzfjvVar == null) {
            zzB("/click", zzbjk.zzb(this.zzm, zzcmiVar));
        } else {
            zzB("/click", zzfdn.zza(zzecnVar, zzfjvVar, zzcmiVar, this.zzm));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddz
    public final void zzdV() {
        zzddz zzddzVar = this.zzm;
        if (zzddzVar != null) {
            zzddzVar.zzdV();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzddz
    public final void zzdz() {
        zzddz zzddzVar = this.zzm;
        if (zzddzVar != null) {
            zzddzVar.zzdz();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zze(zzcmi zzcmiVar, @Nullable zzecn zzecnVar, @Nullable zzdsm zzdsmVar) {
        zzD("/open");
        zzB("/open", new zzbjy(this.zzy, this.zzz, zzecnVar, zzdsmVar, zzcmiVar, null));
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final com.google.android.gms.ads.internal.zzb zzh() {
        return this.zzy;
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzi(@Nullable com.google.android.gms.ads.internal.zzb zzbVar) {
        this.zzy = zzbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzj(zzbxf zzbxfVar) {
        this.zzb = zzbxfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final boolean zzk() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzs;
        }
        return z;
    }

    public final boolean zzl() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzt;
        }
        return z;
    }

    public final boolean zzm() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzu;
        }
        return z;
    }

    public final boolean zzn() {
        boolean z;
        synchronized (this.zzf) {
            z = this.zzv;
        }
        return z;
    }

    public final ViewTreeObserver.OnGlobalLayoutListener zzo() {
        synchronized (this.zzf) {
        }
        return null;
    }

    public final ViewTreeObserver.OnScrollChangedListener zzp() {
        synchronized (this.zzf) {
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzq() {
        zzbxf zzbxfVar = this.zzb;
        if (zzbxfVar != null) {
            zzcek zzcekVar = this.zza;
            WebView webViewZzD = zzcekVar.zzD();
            if (ViewCompat.isAttachedToWindow(webViewZzD)) {
                zzaa(webViewZzD, zzbxfVar, 10);
                return;
            }
            zzab();
            zzcel zzcelVar = new zzcel(this, zzbxfVar);
            this.zzH = zzcelVar;
            ((View) zzcekVar).addOnAttachStateChangeListener(zzcelVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzr() {
        synchronized (this.zzf) {
        }
        this.zzD++;
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzs() {
        this.zzD--;
        zzu();
    }

    @Override // com.google.android.gms.internal.ads.zzcgi
    public final void zzt() {
        zzbbh zzbbhVar = this.zzd;
        if (zzbbhVar != null) {
            zzbbhVar.zzc(10005);
        }
        this.zzC = true;
        this.zzp = 10004;
        this.zzq = "Page loaded delay cancel.";
        zzu();
        this.zza.destroy();
    }

    public final void zzu() {
        if (this.zzi != null && ((this.zzB && this.zzD <= 0) || this.zzC || this.zzo)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzcd)).booleanValue()) {
                zzcek zzcekVar = this.zza;
                if (zzcekVar.zzq() != null) {
                    zzbcp.zza(zzcekVar.zzq().zzc(), zzcekVar.zzi(), "awfllc");
                }
            }
            zzcgg zzcggVar = this.zzi;
            boolean z = false;
            if (!this.zzC && !this.zzo) {
                z = true;
            }
            zzcggVar.zza(z, this.zzp, this.zzq, this.zzr);
            this.zzi = null;
        }
        this.zza.zzap();
    }

    public final void zzv(com.google.android.gms.ads.internal.overlay.zzc zzcVar, boolean z, boolean z2, String str) {
        boolean z3;
        zzcek zzcekVar = this.zza;
        boolean zZzW = zzcekVar.zzW();
        boolean z4 = false;
        boolean z5 = zzah(zZzW, zzcekVar) || z2;
        if (z5 || !z) {
            z3 = zZzW;
            z4 = true;
        } else {
            z3 = zZzW;
        }
        zzA(new AdOverlayInfoParcel(zzcVar, z5 ? null : this.zzg, z3 ? null : this.zzh, this.zzw, zzcekVar.zzs(), zzcekVar, z4 ? null : this.zzm, str));
    }

    public final void zzw(String str, String str2, int i) {
        zzecy zzecyVar = this.zzG;
        zzcek zzcekVar = this.zza;
        zzA(new AdOverlayInfoParcel(zzcekVar, zzcekVar.zzs(), str, str2, 14, zzecyVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [com.google.android.gms.internal.ads.zzbsp] */
    /* JADX WARN: Type inference failed for: r9v2 */
    public final void zzx(boolean z, int i, boolean z2) {
        com.google.android.gms.ads.internal.client.zza zzaVar;
        zzddz zzddzVar;
        ?? r9;
        int i2;
        com.google.android.gms.ads.internal.client.zza zzaVar2;
        boolean z3;
        zzcek zzcekVar = this.zza;
        boolean zZzah = zzah(zzcekVar.zzW(), zzcekVar);
        boolean z4 = true;
        if (!zZzah && z2) {
            z4 = false;
        }
        if (zZzah) {
            zzaVar = null;
            zzddzVar = null;
        } else {
            zzaVar = this.zzg;
            zzddzVar = null;
        }
        com.google.android.gms.ads.internal.overlay.zzq zzqVar = this.zzh;
        zzddz zzddzVar2 = zzddzVar;
        com.google.android.gms.ads.internal.overlay.zzac zzacVar = this.zzw;
        VersionInfoParcel versionInfoParcelZzs = zzcekVar.zzs();
        zzddz zzddzVar3 = z4 ? zzddzVar2 : this.zzm;
        if (zzag(zzcekVar)) {
            r9 = this.zzG;
            z3 = z;
            i2 = i;
            zzaVar2 = zzaVar;
        } else {
            r9 = zzddzVar2;
            i2 = i;
            zzaVar2 = zzaVar;
            z3 = z;
        }
        zzA(new AdOverlayInfoParcel(zzaVar2, zzqVar, zzacVar, zzcekVar, z3, i2, versionInfoParcelZzs, zzddzVar3, r9));
    }

    public final void zzy(boolean z, int i, String str, boolean z2, boolean z3) {
        zzcek zzcekVar = this.zza;
        boolean zZzW = zzcekVar.zzW();
        boolean zZzah = zzah(zZzW, zzcekVar);
        boolean z4 = true;
        if (!zZzah && z2) {
            z4 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zZzah ? null : this.zzg;
        zzceu zzceuVar = zZzW ? null : new zzceu(zzcekVar, this.zzh);
        zzbib zzbibVar = this.zzk;
        zzecy zzecyVar = null;
        zzbid zzbidVar = this.zzl;
        boolean z5 = z4;
        zzceu zzceuVar2 = zzceuVar;
        com.google.android.gms.ads.internal.overlay.zzac zzacVar = this.zzw;
        VersionInfoParcel versionInfoParcelZzs = zzcekVar.zzs();
        zzddz zzddzVar = z5 ? null : this.zzm;
        if (zzag(zzcekVar)) {
            zzecyVar = this.zzG;
        }
        zzA(new AdOverlayInfoParcel(zzaVar, zzceuVar2, zzbibVar, zzbidVar, zzacVar, zzcekVar, z, i, str, versionInfoParcelZzs, zzddzVar, zzecyVar, z3));
    }

    public final void zzz(boolean z, int i, String str, String str2, boolean z2) {
        zzcek zzcekVar = this.zza;
        boolean zZzW = zzcekVar.zzW();
        boolean zZzah = zzah(zZzW, zzcekVar);
        boolean z3 = true;
        if (!zZzah && z2) {
            z3 = false;
        }
        com.google.android.gms.ads.internal.client.zza zzaVar = zZzah ? null : this.zzg;
        zzceu zzceuVar = zZzW ? null : new zzceu(zzcekVar, this.zzh);
        zzbib zzbibVar = this.zzk;
        zzecy zzecyVar = null;
        zzbid zzbidVar = this.zzl;
        boolean z4 = z3;
        zzceu zzceuVar2 = zzceuVar;
        com.google.android.gms.ads.internal.overlay.zzac zzacVar = this.zzw;
        VersionInfoParcel versionInfoParcelZzs = zzcekVar.zzs();
        zzddz zzddzVar = z4 ? null : this.zzm;
        if (zzag(zzcekVar)) {
            zzecyVar = this.zzG;
        }
        zzA(new AdOverlayInfoParcel(zzaVar, zzceuVar2, zzbibVar, zzbidVar, zzacVar, zzcekVar, z, i, str, str2, versionInfoParcelZzs, zzddzVar, zzecyVar));
    }
}
