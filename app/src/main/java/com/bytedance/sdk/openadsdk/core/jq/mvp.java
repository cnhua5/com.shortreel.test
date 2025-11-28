package com.bytedance.sdk.openadsdk.core.jq;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.wc;
import com.bytedance.sdk.openadsdk.utils.yws;
import com.thinkup.expressad.foundation.on.o;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class mvp {
    private static String fxn;
    private static String kg;

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$1 */
    public static class AnonymousClass1 implements com.bytedance.sdk.component.adexpress.fxn.fxn.kg {
        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.kg
        public int fxn(String str, ContentValues contentValues, String str2, String[] strArr) {
            return com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str, contentValues, str2, strArr);
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.kg
        public Cursor fxn(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
            return new com.bytedance.sdk.openadsdk.multipro.aidl.gff(com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str, strArr, str2, strArr2, str3, str4, str5));
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.kg
        public int fxn(String str, String str2, String[] strArr) {
            return com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str, str2, strArr);
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.kg
        public void fxn(String str, ContentValues contentValues) {
            com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str, contentValues);
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2 */
    public static class AnonymousClass2 implements com.bytedance.sdk.component.adexpress.fxn.fxn.gff {

        /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ MessageQueue[] fxn;
            final /* synthetic */ int gff;
            final /* synthetic */ int kg;

            public AnonymousClass1(MessageQueue[] messageQueueArr, int i, int i2) {
                this.fxn = messageQueueArr;
                this.kg = i;
                this.gff = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.fxn[0] = Looper.myQueue();
                AnonymousClass2.this.fxn(this.fxn[0], this.kg, this.gff);
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2$2 */
        public class RunnableC01932 implements Runnable {
            final /* synthetic */ int fxn;
            final /* synthetic */ int gff;
            final /* synthetic */ int hm;
            final /* synthetic */ MessageQueue kg;

            public RunnableC01932(int i, MessageQueue messageQueue, int i2, int i3) {
                i = i;
                messageQueue = messageQueue;
                i = i2;
                i = i3;
            }

            @Override // java.lang.Runnable
            public void run() {
                AnonymousClass2.this.kg(messageQueue, i);
                AnonymousClass2.this.fxn(messageQueue, i);
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2$3 */
        public class AnonymousClass3 implements MessageQueue.IdleHandler {
            final /* synthetic */ int fxn;
            final /* synthetic */ MessageQueue kg;

            public AnonymousClass3(int i, MessageQueue messageQueue) {
                i = i;
                messageQueue = messageQueue;
            }

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                new com.bytedance.sdk.openadsdk.core.widget.fxn.kg(i, true, messageQueue).kg();
                return false;
            }
        }

        /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2$4 */
        public class AnonymousClass4 implements MessageQueue.IdleHandler {
            final /* synthetic */ int fxn;
            final /* synthetic */ MessageQueue kg;

            public AnonymousClass4(int i, MessageQueue messageQueue) {
                i = i;
                messageQueue = messageQueue;
            }

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                new com.bytedance.sdk.openadsdk.core.widget.fxn.kg(i, false, messageQueue).kg();
                return false;
            }
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public com.bytedance.sdk.component.sg.kg.fxn bh() {
            com.bytedance.sdk.component.sg.kg.fxn fxnVarHm = com.bytedance.sdk.openadsdk.je.kg.kg().gff().hm();
            fxnVarHm.fxn(8);
            fxnVarHm.fxn("express_down");
            return fxnVarHm;
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public int ckl() {
            return wc.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn());
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public int dgx() {
            return com.bytedance.sdk.openadsdk.core.rmu.hm().xtn();
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public Handler gff() {
            return com.bytedance.sdk.openadsdk.core.zu.gff();
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public int hie() {
            return com.bytedance.sdk.openadsdk.core.rmu.hm().pjf();
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public void hm() {
            int iPjf = com.bytedance.sdk.openadsdk.core.rmu.hm().pjf();
            int iXtn = com.bytedance.sdk.openadsdk.core.rmu.hm().xtn();
            if (iPjf == 0 && iXtn == 0) {
                return;
            }
            com.bytedance.sdk.component.adexpress.rb.rb.fxn().fxn(iPjf);
            com.bytedance.sdk.component.adexpress.rb.rb.fxn().kg(iXtn);
            int iBh = com.bytedance.sdk.openadsdk.ums.fxn.bh();
            int iRb = com.bytedance.sdk.openadsdk.ums.fxn.rb();
            if (iBh == 0 && iRb == 0) {
                return;
            }
            fxn(com.bytedance.sdk.openadsdk.core.zu.gff().getLooper().getQueue(), iRb, iBh);
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public int je() {
            return com.bytedance.sdk.openadsdk.ums.fxn.fxn("gaussian_blur_type", 0);
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public int jq() {
            return 1;
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public int mvp() {
            return 0;
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public com.bytedance.sdk.component.adexpress.fxn.gff.fxn rb() {
            return com.bytedance.sdk.openadsdk.core.rmu.gff().fxn();
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public ExecutorService rlu() {
            if (yws.mvp()) {
                return yws.rb();
            }
            return null;
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public boolean rmu() {
            return com.bytedance.sdk.openadsdk.ums.fxn.fxn("destroy_render_script", true);
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public com.bytedance.sdk.component.sg.kg.kg sg() {
            com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
            kgVarGff.fxn(8);
            kgVarGff.fxn("express_get");
            return kgVarGff;
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public String tw() {
            return com.bytedance.sdk.openadsdk.core.jq.kg().hm();
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public int xdg() {
            return wc.rb(com.bytedance.sdk.openadsdk.core.rmu.fxn());
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public ExecutorService zu() {
            if (yws.mvp()) {
                return yws.hie();
            }
            return null;
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public Context kg() {
            return com.bytedance.sdk.openadsdk.core.rmu.fxn();
        }

        public void kg(MessageQueue messageQueue, int i) {
            if (messageQueue == null || i <= 0) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.2.4
                final /* synthetic */ int fxn;
                final /* synthetic */ MessageQueue kg;

                public AnonymousClass4(int i2, MessageQueue messageQueue2) {
                    i = i2;
                    messageQueue = messageQueue2;
                }

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new com.bytedance.sdk.openadsdk.core.widget.fxn.kg(i, false, messageQueue).kg();
                    return false;
                }
            });
        }

        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
        public int fxn() {
            if (com.bytedance.sdk.openadsdk.core.rmu.hm() == null) {
                return 0;
            }
            return com.bytedance.sdk.openadsdk.core.rmu.hm().hm();
        }

        public void fxn(MessageQueue messageQueue, int i, int i2) {
            if (messageQueue != null) {
                int iFxn = com.bytedance.sdk.openadsdk.ums.fxn.fxn("ad_load_and_render_opt", "w_p_delay", 500);
                RunnableC01932 runnableC01932 = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.2.2
                    final /* synthetic */ int fxn;
                    final /* synthetic */ int gff;
                    final /* synthetic */ int hm;
                    final /* synthetic */ MessageQueue kg;

                    public RunnableC01932(int iFxn2, MessageQueue messageQueue2, int i3, int i22) {
                        i = iFxn2;
                        messageQueue = messageQueue2;
                        i = i3;
                        i = i22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass2.this.kg(messageQueue, i);
                        AnonymousClass2.this.fxn(messageQueue, i);
                    }
                };
                if (iFxn2 > 0) {
                    com.bytedance.sdk.openadsdk.core.zu.gff().postDelayed(runnableC01932, iFxn2);
                } else {
                    runnableC01932.run();
                }
            }
        }

        public void fxn(MessageQueue messageQueue, int i) {
            if (messageQueue == null || i <= 0) {
                return;
            }
            messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.2.3
                final /* synthetic */ int fxn;
                final /* synthetic */ MessageQueue kg;

                public AnonymousClass3(int i2, MessageQueue messageQueue2) {
                    i = i2;
                    messageQueue = messageQueue2;
                }

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new com.bytedance.sdk.openadsdk.core.widget.fxn.kg(i, true, messageQueue).kg();
                    return false;
                }
            });
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$3 */
    public static class AnonymousClass3 implements com.bytedance.sdk.component.adexpress.fxn.fxn.hm {
        @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.hm
        public void fxn(int i) {
            com.bytedance.sdk.openadsdk.ckl.gff.fxn().fxn(com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().kg(i).bh(com.bytedance.sdk.openadsdk.core.tw.fxn(i)));
        }
    }

    public static void fxn() {
        com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().fxn(new com.bytedance.sdk.component.adexpress.fxn.fxn.kg() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.1
            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.kg
            public int fxn(String str, ContentValues contentValues, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str, contentValues, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.kg
            public Cursor fxn(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
                return new com.bytedance.sdk.openadsdk.multipro.aidl.gff(com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str, strArr, str2, strArr2, str3, str4, str5));
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.kg
            public int fxn(String str, String str2, String[] strArr) {
                return com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str, str2, strArr);
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.kg
            public void fxn(String str, ContentValues contentValues) {
                com.bytedance.sdk.openadsdk.multipro.fxn.fxn.fxn(com.bytedance.sdk.openadsdk.core.rmu.fxn(), str, contentValues);
            }
        });
        com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().fxn(new com.bytedance.sdk.component.adexpress.fxn.fxn.gff() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.2

            /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ MessageQueue[] fxn;
                final /* synthetic */ int gff;
                final /* synthetic */ int kg;

                public AnonymousClass1(MessageQueue[] messageQueueArr, int i, int i2) {
                    this.fxn = messageQueueArr;
                    this.kg = i;
                    this.gff = i2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.fxn[0] = Looper.myQueue();
                    AnonymousClass2.this.fxn(this.fxn[0], this.kg, this.gff);
                }
            }

            /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2$2 */
            public class RunnableC01932 implements Runnable {
                final /* synthetic */ int fxn;
                final /* synthetic */ int gff;
                final /* synthetic */ int hm;
                final /* synthetic */ MessageQueue kg;

                public RunnableC01932(int iFxn2, MessageQueue messageQueue2, int i3, int i22) {
                    i = iFxn2;
                    messageQueue = messageQueue2;
                    i = i3;
                    i = i22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    AnonymousClass2.this.kg(messageQueue, i);
                    AnonymousClass2.this.fxn(messageQueue, i);
                }
            }

            /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2$3 */
            public class AnonymousClass3 implements MessageQueue.IdleHandler {
                final /* synthetic */ int fxn;
                final /* synthetic */ MessageQueue kg;

                public AnonymousClass3(int i2, MessageQueue messageQueue2) {
                    i = i2;
                    messageQueue = messageQueue2;
                }

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new com.bytedance.sdk.openadsdk.core.widget.fxn.kg(i, true, messageQueue).kg();
                    return false;
                }
            }

            /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$2$4 */
            public class AnonymousClass4 implements MessageQueue.IdleHandler {
                final /* synthetic */ int fxn;
                final /* synthetic */ MessageQueue kg;

                public AnonymousClass4(int i2, MessageQueue messageQueue2) {
                    i = i2;
                    messageQueue = messageQueue2;
                }

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    new com.bytedance.sdk.openadsdk.core.widget.fxn.kg(i, false, messageQueue).kg();
                    return false;
                }
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public com.bytedance.sdk.component.sg.kg.fxn bh() {
                com.bytedance.sdk.component.sg.kg.fxn fxnVarHm = com.bytedance.sdk.openadsdk.je.kg.kg().gff().hm();
                fxnVarHm.fxn(8);
                fxnVarHm.fxn("express_down");
                return fxnVarHm;
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public int ckl() {
                return wc.gff(com.bytedance.sdk.openadsdk.core.rmu.fxn());
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public int dgx() {
                return com.bytedance.sdk.openadsdk.core.rmu.hm().xtn();
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public Handler gff() {
                return com.bytedance.sdk.openadsdk.core.zu.gff();
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public int hie() {
                return com.bytedance.sdk.openadsdk.core.rmu.hm().pjf();
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public void hm() {
                int iPjf = com.bytedance.sdk.openadsdk.core.rmu.hm().pjf();
                int iXtn = com.bytedance.sdk.openadsdk.core.rmu.hm().xtn();
                if (iPjf == 0 && iXtn == 0) {
                    return;
                }
                com.bytedance.sdk.component.adexpress.rb.rb.fxn().fxn(iPjf);
                com.bytedance.sdk.component.adexpress.rb.rb.fxn().kg(iXtn);
                int iBh = com.bytedance.sdk.openadsdk.ums.fxn.bh();
                int iRb = com.bytedance.sdk.openadsdk.ums.fxn.rb();
                if (iBh == 0 && iRb == 0) {
                    return;
                }
                fxn(com.bytedance.sdk.openadsdk.core.zu.gff().getLooper().getQueue(), iRb, iBh);
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public int je() {
                return com.bytedance.sdk.openadsdk.ums.fxn.fxn("gaussian_blur_type", 0);
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public int jq() {
                return 1;
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public int mvp() {
                return 0;
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public com.bytedance.sdk.component.adexpress.fxn.gff.fxn rb() {
                return com.bytedance.sdk.openadsdk.core.rmu.gff().fxn();
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public ExecutorService rlu() {
                if (yws.mvp()) {
                    return yws.rb();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public boolean rmu() {
                return com.bytedance.sdk.openadsdk.ums.fxn.fxn("destroy_render_script", true);
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public com.bytedance.sdk.component.sg.kg.kg sg() {
                com.bytedance.sdk.component.sg.kg.kg kgVarGff = com.bytedance.sdk.openadsdk.je.kg.kg().gff().gff();
                kgVarGff.fxn(8);
                kgVarGff.fxn("express_get");
                return kgVarGff;
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public String tw() {
                return com.bytedance.sdk.openadsdk.core.jq.kg().hm();
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public int xdg() {
                return wc.rb(com.bytedance.sdk.openadsdk.core.rmu.fxn());
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public ExecutorService zu() {
                if (yws.mvp()) {
                    return yws.hie();
                }
                return null;
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public Context kg() {
                return com.bytedance.sdk.openadsdk.core.rmu.fxn();
            }

            public void kg(MessageQueue messageQueue2, int i2) {
                if (messageQueue2 == null || i2 <= 0) {
                    return;
                }
                messageQueue2.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.2.4
                    final /* synthetic */ int fxn;
                    final /* synthetic */ MessageQueue kg;

                    public AnonymousClass4(int i22, MessageQueue messageQueue22) {
                        i = i22;
                        messageQueue = messageQueue22;
                    }

                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.fxn.kg(i, false, messageQueue).kg();
                        return false;
                    }
                });
            }

            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.gff
            public int fxn() {
                if (com.bytedance.sdk.openadsdk.core.rmu.hm() == null) {
                    return 0;
                }
                return com.bytedance.sdk.openadsdk.core.rmu.hm().hm();
            }

            public void fxn(MessageQueue messageQueue2, int i3, int i22) {
                if (messageQueue2 != null) {
                    int iFxn2 = com.bytedance.sdk.openadsdk.ums.fxn.fxn("ad_load_and_render_opt", "w_p_delay", 500);
                    RunnableC01932 runnableC01932 = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.2.2
                        final /* synthetic */ int fxn;
                        final /* synthetic */ int gff;
                        final /* synthetic */ int hm;
                        final /* synthetic */ MessageQueue kg;

                        public RunnableC01932(int iFxn22, MessageQueue messageQueue22, int i32, int i222) {
                            i = iFxn22;
                            messageQueue = messageQueue22;
                            i = i32;
                            i = i222;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnonymousClass2.this.kg(messageQueue, i);
                            AnonymousClass2.this.fxn(messageQueue, i);
                        }
                    };
                    if (iFxn22 > 0) {
                        com.bytedance.sdk.openadsdk.core.zu.gff().postDelayed(runnableC01932, iFxn22);
                    } else {
                        runnableC01932.run();
                    }
                }
            }

            public void fxn(MessageQueue messageQueue2, int i2) {
                if (messageQueue2 == null || i2 <= 0) {
                    return;
                }
                messageQueue2.addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.2.3
                    final /* synthetic */ int fxn;
                    final /* synthetic */ MessageQueue kg;

                    public AnonymousClass3(int i22, MessageQueue messageQueue22) {
                        i = i22;
                        messageQueue = messageQueue22;
                    }

                    @Override // android.os.MessageQueue.IdleHandler
                    public boolean queueIdle() {
                        new com.bytedance.sdk.openadsdk.core.widget.fxn.kg(i, true, messageQueue).kg();
                        return false;
                    }
                });
            }
        });
        com.bytedance.sdk.component.adexpress.fxn.fxn.fxn.fxn().fxn(new com.bytedance.sdk.component.adexpress.fxn.fxn.hm() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.3
            @Override // com.bytedance.sdk.component.adexpress.fxn.fxn.hm
            public void fxn(int i) {
                com.bytedance.sdk.openadsdk.ckl.gff.fxn().fxn(com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().kg(i).bh(com.bytedance.sdk.openadsdk.core.tw.fxn(i)));
            }
        });
        com.bytedance.sdk.component.jq.fxn.fxn.fxn().fxn(new com.bytedance.sdk.component.jq.fxn.kg() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.4

            /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$4$1 */
            public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
                final /* synthetic */ String fxn;
                final /* synthetic */ JSONObject gff;
                final /* synthetic */ JSONObject kg;

                public AnonymousClass1(String str, JSONObject jSONObject, JSONObject jSONObject2) {
                    str = str;
                    jSONObject = jSONObject;
                    jSONObject = jSONObject2;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    return jSONObject;
                }

                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject gff() {
                    return jSONObject;
                }
            }

            @Override // com.bytedance.sdk.component.jq.fxn.kg
            public void fxn(String str, String str2, JSONObject jSONObject) {
                com.bytedance.sdk.openadsdk.hm.gff.gff(com.bytedance.sdk.openadsdk.utils.kg.kg(), str, str2, jSONObject);
            }

            @Override // com.bytedance.sdk.component.jq.fxn.kg
            public void fxn(com.bytedance.sdk.component.jq.kg.fxn fxnVar, String str, String str2, JSONObject jSONObject, long j) {
                com.bytedance.sdk.openadsdk.core.model.jz jzVar = new com.bytedance.sdk.openadsdk.core.model.jz();
                jzVar.bx(fxnVar.fxn());
                jzVar.ke(fxnVar.kg());
                jzVar.jz(fxnVar.gff());
                com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str, str2, jSONObject, j);
            }

            @Override // com.bytedance.sdk.component.jq.fxn.kg
            public void fxn(com.bytedance.sdk.component.jq.kg.fxn fxnVar, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
                if (fxnVar != null) {
                    com.bytedance.sdk.openadsdk.core.model.jz jzVar = new com.bytedance.sdk.openadsdk.core.model.jz();
                    jzVar.bx(fxnVar.fxn());
                    jzVar.ke(fxnVar.kg());
                    jzVar.jz(fxnVar.gff());
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, str, str2, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.4.1
                        final /* synthetic */ String fxn;
                        final /* synthetic */ JSONObject gff;
                        final /* synthetic */ JSONObject kg;

                        public AnonymousClass1(String str22, JSONObject jSONObject22, JSONObject jSONObject3) {
                            str = str22;
                            jSONObject = jSONObject22;
                            jSONObject = jSONObject3;
                        }

                        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                        public JSONObject fxn() {
                            return jSONObject;
                        }

                        @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                        public JSONObject gff() {
                            return jSONObject;
                        }
                    });
                }
            }
        });
    }

    public static String gff() {
        Map<String, com.bytedance.sdk.component.adexpress.fxn.gff.fxn> mapFxn;
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVar;
        String strGff;
        if (kg == null) {
            kg = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("tt_sp", "js_render_v3_ver", "");
        }
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarKg = com.bytedance.sdk.component.adexpress.fxn.kg.tw.kg();
        if (fxnVarKg != null && (mapFxn = fxnVarKg.fxn()) != null && (fxnVar = mapFxn.get(o.mn)) != null && (strGff = fxnVar.gff()) != null && !strGff.equals(kg)) {
            kg = strGff;
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_sp", "js_render_v3_ver", strGff);
        }
        return kg;
    }

    @NonNull
    public static String kg() {
        String strGff;
        if (fxn == null) {
            fxn = com.bytedance.sdk.openadsdk.multipro.hm.hm.kg("tt_sp", "js_render_ver", "");
        }
        com.bytedance.sdk.component.adexpress.fxn.gff.fxn fxnVarKg = com.bytedance.sdk.component.adexpress.fxn.kg.tw.kg();
        if (fxnVarKg != null && (strGff = fxnVarKg.gff()) != null && !strGff.equals(fxn)) {
            fxn = strGff;
            com.bytedance.sdk.openadsdk.multipro.hm.hm.fxn("tt_sp", "js_render_ver", strGff);
        }
        return fxn;
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$4 */
    public static class AnonymousClass4 implements com.bytedance.sdk.component.jq.fxn.kg {

        /* renamed from: com.bytedance.sdk.openadsdk.core.jq.mvp$4$1 */
        public class AnonymousClass1 extends com.bytedance.sdk.openadsdk.ckl.gff.fxn {
            final /* synthetic */ String fxn;
            final /* synthetic */ JSONObject gff;
            final /* synthetic */ JSONObject kg;

            public AnonymousClass1(String str22, JSONObject jSONObject22, JSONObject jSONObject3) {
                str = str22;
                jSONObject = jSONObject22;
                jSONObject = jSONObject3;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject fxn() {
                return jSONObject;
            }

            @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
            public JSONObject gff() {
                return jSONObject;
            }
        }

        @Override // com.bytedance.sdk.component.jq.fxn.kg
        public void fxn(String str, String str2, JSONObject jSONObject) {
            com.bytedance.sdk.openadsdk.hm.gff.gff(com.bytedance.sdk.openadsdk.utils.kg.kg(), str, str2, jSONObject);
        }

        @Override // com.bytedance.sdk.component.jq.fxn.kg
        public void fxn(com.bytedance.sdk.component.jq.kg.fxn fxnVar, String str, String str2, JSONObject jSONObject, long j) {
            com.bytedance.sdk.openadsdk.core.model.jz jzVar = new com.bytedance.sdk.openadsdk.core.model.jz();
            jzVar.bx(fxnVar.fxn());
            jzVar.ke(fxnVar.kg());
            jzVar.jz(fxnVar.gff());
            com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str, str2, jSONObject, j);
        }

        @Override // com.bytedance.sdk.component.jq.fxn.kg
        public void fxn(com.bytedance.sdk.component.jq.kg.fxn fxnVar, String str, String str22, JSONObject jSONObject3, JSONObject jSONObject22) {
            if (fxnVar != null) {
                com.bytedance.sdk.openadsdk.core.model.jz jzVar = new com.bytedance.sdk.openadsdk.core.model.jz();
                jzVar.bx(fxnVar.fxn());
                jzVar.ke(fxnVar.kg());
                jzVar.jz(fxnVar.gff());
                com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, str, str22, new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.core.jq.mvp.4.1
                    final /* synthetic */ String fxn;
                    final /* synthetic */ JSONObject gff;
                    final /* synthetic */ JSONObject kg;

                    public AnonymousClass1(String str222, JSONObject jSONObject222, JSONObject jSONObject32) {
                        str = str222;
                        jSONObject = jSONObject222;
                        jSONObject = jSONObject32;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() {
                        return jSONObject;
                    }

                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject gff() {
                        return jSONObject;
                    }
                });
            }
        }
    }
}
