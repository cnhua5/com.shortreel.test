package com.thinkup.basead.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class om implements on0 {
    public static final int m = 0;
    public static final int n = 1;
    public static final long o = 5000;
    public static final int o0 = 2;
    private static final String om = "DefaultRenderersFactory";
    protected static final int oo = 50;

    @Nullable
    private final com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> m0;
    private final long mm;
    private final int mo;
    private final Context on;

    @Retention(RetentionPolicy.SOURCE)
    public @interface o {
    }

    public om(Context context) {
        this(context, 0);
    }

    private static com.thinkup.basead.exoplayer.m.om[] m() {
        return new com.thinkup.basead.exoplayer.m.om[0];
    }

    private static void o() {
    }

    @Deprecated
    private om(Context context, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar) {
        this(context, onVar, (byte) 0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:82|(1:84)|122|85|86|(2:118|87)|120|95|96|(2:116|97)|124|105) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:118|87)|120|95|96|(2:116|97)|124|105) */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0120, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0128, code lost:
    
        throw new java.lang.RuntimeException("Error instantiating FFmpeg extension", r0);
     */
    @Override // com.thinkup.basead.exoplayer.on0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.thinkup.basead.exoplayer.omo[] o(android.os.Handler r17, com.thinkup.basead.exoplayer.n0.m0 r18, com.thinkup.basead.exoplayer.m.on r19, com.thinkup.basead.exoplayer.on.om r20, @androidx.annotation.Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> r21) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.om.o(android.os.Handler, com.thinkup.basead.exoplayer.n0.m0, com.thinkup.basead.exoplayer.m.on, com.thinkup.basead.exoplayer.on.om, com.thinkup.basead.exoplayer.o0.on):com.thinkup.basead.exoplayer.omo[]");
    }

    public om(Context context, int i) {
        this(context, null, i, 5000L);
    }

    @Deprecated
    private om(Context context, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, byte b) {
        this(context, onVar, 0, 5000L);
    }

    public om(Context context, int i, long j) {
        this(context, null, i, j);
    }

    @Deprecated
    private om(Context context, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, int i, long j) {
        this.on = context;
        this.mo = i;
        this.mm = j;
        this.m0 = onVar;
    }

    private static void o(Context context, @Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> onVar, long j, Handler handler, com.thinkup.basead.exoplayer.n0.m0 m0Var, int i, ArrayList<omo> arrayList) {
        arrayList.add(new com.thinkup.basead.exoplayer.n0.oo(context, com.thinkup.basead.exoplayer.om.n.o, j, onVar, handler, m0Var, 50));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            arrayList.add(size, (omo) Class.forName("com.thinkup.expressad.exoplayer.ext.vp9.LibvpxVideoRenderer").getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, com.thinkup.basead.exoplayer.n0.m0.class, Integer.TYPE).newInstance(Boolean.TRUE, Long.valueOf(j), handler, m0Var, 50));
            Log.i(om, "Loaded LibvpxVideoRenderer.");
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating VP9 extension", e);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:52|(1:54)|88|55|56|(2:84|57)|86|64|65|(2:82|66)|90|73|92) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void o(android.content.Context r14, @androidx.annotation.Nullable com.thinkup.basead.exoplayer.o0.on<com.thinkup.basead.exoplayer.o0.mn> r15, com.thinkup.basead.exoplayer.m.om[] r16, android.os.Handler r17, com.thinkup.basead.exoplayer.m.on r18, int r19, java.util.ArrayList<com.thinkup.basead.exoplayer.omo> r20) {
        /*
            r8 = r19
            r9 = r20
            java.lang.String r10 = "DefaultRenderersFactory"
            java.lang.Class<com.thinkup.basead.exoplayer.m.om[]> r11 = com.thinkup.basead.exoplayer.m.om[].class
            java.lang.Class<com.thinkup.basead.exoplayer.m.on> r12 = com.thinkup.basead.exoplayer.m.on.class
            java.lang.Class<android.os.Handler> r13 = android.os.Handler.class
            com.thinkup.basead.exoplayer.m.nn r0 = new com.thinkup.basead.exoplayer.m.nn
            com.thinkup.basead.exoplayer.om.n r2 = com.thinkup.basead.exoplayer.om.n.o
            com.thinkup.basead.exoplayer.m.n r6 = com.thinkup.basead.exoplayer.m.n.o(r14)
            r1 = r14
            r3 = r15
            r7 = r16
            r4 = r17
            r5 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r9.add(r0)
            if (r8 != 0) goto L26
            goto Lba
        L26:
            int r14 = r9.size()
            r15 = 2
            if (r8 != r15) goto L2f
            int r14 = r14 + (-1)
        L2f:
            java.lang.String r15 = "com.thinkup.expressad.exoplayer.ext.opus.LibopusAudioRenderer"
            java.lang.Class r15 = java.lang.Class.forName(r15)     // Catch: java.lang.Exception -> L54 java.lang.ClassNotFoundException -> L5e
            java.lang.Class[] r0 = new java.lang.Class[]{r13, r12, r11}     // Catch: java.lang.Exception -> L54 java.lang.ClassNotFoundException -> L5e
            java.lang.reflect.Constructor r15 = r15.getConstructor(r0)     // Catch: java.lang.Exception -> L54 java.lang.ClassNotFoundException -> L5e
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r5, r7}     // Catch: java.lang.Exception -> L54 java.lang.ClassNotFoundException -> L5e
            java.lang.Object r15 = r15.newInstance(r0)     // Catch: java.lang.Exception -> L54 java.lang.ClassNotFoundException -> L5e
            com.thinkup.basead.exoplayer.omo r15 = (com.thinkup.basead.exoplayer.omo) r15     // Catch: java.lang.Exception -> L54 java.lang.ClassNotFoundException -> L5e
            int r0 = r14 + 1
            r9.add(r14, r15)     // Catch: java.lang.ClassNotFoundException -> L52 java.lang.Exception -> L54
            java.lang.String r14 = "Loaded LibopusAudioRenderer."
            android.util.Log.i(r10, r14)     // Catch: java.lang.ClassNotFoundException -> L52 java.lang.Exception -> L54
            goto L5f
        L52:
            r14 = r0
            goto L5e
        L54:
            r0 = move-exception
            r14 = r0
            java.lang.RuntimeException r15 = new java.lang.RuntimeException
            java.lang.String r0 = "Error instantiating Opus extension"
            r15.<init>(r0, r14)
            throw r15
        L5e:
            r0 = r14
        L5f:
            java.lang.String r14 = "com.thinkup.expressad.exoplayer.ext.flac.LibflacAudioRenderer"
            java.lang.Class r14 = java.lang.Class.forName(r14)     // Catch: java.lang.Exception -> L84 java.lang.ClassNotFoundException -> L8e
            java.lang.Class[] r15 = new java.lang.Class[]{r13, r12, r11}     // Catch: java.lang.Exception -> L84 java.lang.ClassNotFoundException -> L8e
            java.lang.reflect.Constructor r14 = r14.getConstructor(r15)     // Catch: java.lang.Exception -> L84 java.lang.ClassNotFoundException -> L8e
            java.lang.Object[] r15 = new java.lang.Object[]{r4, r5, r7}     // Catch: java.lang.Exception -> L84 java.lang.ClassNotFoundException -> L8e
            java.lang.Object r14 = r14.newInstance(r15)     // Catch: java.lang.Exception -> L84 java.lang.ClassNotFoundException -> L8e
            com.thinkup.basead.exoplayer.omo r14 = (com.thinkup.basead.exoplayer.omo) r14     // Catch: java.lang.Exception -> L84 java.lang.ClassNotFoundException -> L8e
            int r15 = r0 + 1
            r9.add(r0, r14)     // Catch: java.lang.ClassNotFoundException -> L82 java.lang.Exception -> L84
            java.lang.String r14 = "Loaded LibflacAudioRenderer."
            android.util.Log.i(r10, r14)     // Catch: java.lang.ClassNotFoundException -> L82 java.lang.Exception -> L84
            goto L8f
        L82:
            r0 = r15
            goto L8e
        L84:
            r0 = move-exception
            r14 = r0
            java.lang.RuntimeException r15 = new java.lang.RuntimeException
            java.lang.String r0 = "Error instantiating FLAC extension"
            r15.<init>(r0, r14)
            throw r15
        L8e:
            r15 = r0
        L8f:
            java.lang.String r14 = "com.thinkup.expressad.exoplayer.ext.ffmpeg.FfmpegAudioRenderer"
            java.lang.Class r14 = java.lang.Class.forName(r14)     // Catch: java.lang.Exception -> Lb0 java.lang.ClassNotFoundException -> Lba
            java.lang.Class[] r0 = new java.lang.Class[]{r13, r12, r11}     // Catch: java.lang.Exception -> Lb0 java.lang.ClassNotFoundException -> Lba
            java.lang.reflect.Constructor r14 = r14.getConstructor(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.ClassNotFoundException -> Lba
            java.lang.Object[] r0 = new java.lang.Object[]{r4, r5, r7}     // Catch: java.lang.Exception -> Lb0 java.lang.ClassNotFoundException -> Lba
            java.lang.Object r14 = r14.newInstance(r0)     // Catch: java.lang.Exception -> Lb0 java.lang.ClassNotFoundException -> Lba
            com.thinkup.basead.exoplayer.omo r14 = (com.thinkup.basead.exoplayer.omo) r14     // Catch: java.lang.Exception -> Lb0 java.lang.ClassNotFoundException -> Lba
            r9.add(r15, r14)     // Catch: java.lang.Exception -> Lb0 java.lang.ClassNotFoundException -> Lba
            java.lang.String r14 = "Loaded FfmpegAudioRenderer."
            android.util.Log.i(r10, r14)     // Catch: java.lang.Exception -> Lb0 java.lang.ClassNotFoundException -> Lba
            goto Lba
        Lb0:
            r0 = move-exception
            r14 = r0
            java.lang.RuntimeException r15 = new java.lang.RuntimeException
            java.lang.String r0 = "Error instantiating FFmpeg extension"
            r15.<init>(r0, r14)
            throw r15
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.exoplayer.om.o(android.content.Context, com.thinkup.basead.exoplayer.o0.on, com.thinkup.basead.exoplayer.m.om[], android.os.Handler, com.thinkup.basead.exoplayer.m.on, int, java.util.ArrayList):void");
    }

    private static void o(com.thinkup.basead.exoplayer.on.om omVar, Looper looper, ArrayList<omo> arrayList) {
        arrayList.add(new com.thinkup.basead.exoplayer.on.on(omVar, looper));
    }
}
