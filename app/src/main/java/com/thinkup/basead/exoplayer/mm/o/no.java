package com.thinkup.basead.exoplayer.mm.o;

import android.os.ConditionVariable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.thinkup.basead.exoplayer.mm.o.o;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;
import java.util.TreeSet;

/* loaded from: classes7.dex */
public final class no implements o {
    private static final HashSet<File> m = new HashSet<>();
    private static boolean n = false;
    private static final String o = "SimpleCache";
    private long m0;
    private boolean mo;
    private final File o0;
    private final m0 om;
    private final HashMap<String, ArrayList<o.m>> on;
    private final o0 oo;

    private no(File file, o0 o0Var) {
        this(file, o0Var, null, false);
    }

    @Deprecated
    private static synchronized void o0() {
        n = true;
        m.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.thinkup.basead.exoplayer.mm.o.o
    /* renamed from: om, reason: merged with bridge method [inline-methods] */
    public synchronized nm m(String str, long j) {
        nm nmVarO;
        nm nmVarM;
        try {
            com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
            on onVarM = this.om.m(str);
            if (onVarM == null) {
                nmVarM = nm.m(str, j);
            } else {
                while (true) {
                    nmVarO = onVarM.o(j);
                    if (!nmVarO.o0 || nmVarO.oo.exists()) {
                        break;
                    }
                    om();
                }
                nmVarM = nmVarO;
            }
            if (!nmVarM.o0) {
                on onVarO = this.om.o(str);
                if (onVarO.m()) {
                    return null;
                }
                onVarO.o(true);
                return nmVarM;
            }
            nm nmVarM2 = this.om.m(str).m(nmVarM);
            ArrayList<o.m> arrayList = this.on.get(nmVarM.o);
            if (arrayList != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    arrayList.get(size);
                }
            }
            return nmVarM2;
        } catch (Throwable th) {
            throw th;
        }
    }

    private nm on(String str, long j) throws Throwable {
        nm nmVarO;
        on onVarM = this.om.m(str);
        if (onVarM == null) {
            return nm.m(str, j);
        }
        while (true) {
            nmVarO = onVarM.o(j);
            if (!nmVarO.o0 || nmVarO.oo.exists()) {
                break;
            }
            om();
        }
        return nmVarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.thinkup.basead.exoplayer.mm.o.o
    /* renamed from: oo, reason: merged with bridge method [inline-methods] */
    public synchronized nm o(String str, long j) {
        nm nmVarM;
        while (true) {
            nmVarM = m(str, j);
            if (nmVarM == null) {
                wait();
            }
        }
        return nmVarM;
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized long n() {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        return this.m0;
    }

    private no(File file, o0 o0Var, byte[] bArr) {
        this(file, o0Var, bArr, bArr != null);
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized void o() {
        if (this.mo) {
            return;
        }
        this.on.clear();
        try {
            om();
        } finally {
            o0(this.o0);
            this.mo = true;
        }
    }

    private no(File file, o0 o0Var, byte[] bArr, boolean z) {
        this(file, o0Var, new m0(file, bArr, z));
    }

    private static synchronized boolean m(File file) {
        return m.contains(file.getAbsoluteFile());
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized File n(String str, long j) {
        on onVarM;
        try {
            com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
            onVarM = this.om.m(str);
            com.thinkup.basead.exoplayer.mn.o.o(onVarM);
            com.thinkup.basead.exoplayer.mn.o.m(onVarM.m());
            if (!this.o0.exists()) {
                this.o0.mkdirs();
                om();
            }
        } catch (Throwable th) {
            throw th;
        }
        return nm.o(this.o0, onVarM.o, j, System.currentTimeMillis());
    }

    private no(File file, o0 o0Var, m0 m0Var) {
        if (n(file)) {
            this.o0 = file;
            this.oo = o0Var;
            this.om = m0Var;
            this.on = new HashMap<>();
            final ConditionVariable conditionVariable = new ConditionVariable();
            new Thread("SimpleCache.initialize()") { // from class: com.thinkup.basead.exoplayer.mm.o.no.1
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    synchronized (no.this) {
                        conditionVariable.open();
                        no.o(no.this);
                        o0 unused = no.this.oo;
                    }
                }
            }.start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException("Another SimpleCache instance uses the folder: ".concat(String.valueOf(file)));
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized void m(String str, o.m mVar) {
        if (this.mo) {
            return;
        }
        ArrayList<o.m> arrayList = this.on.get(str);
        if (arrayList != null) {
            arrayList.remove(mVar);
            if (arrayList.isEmpty()) {
                this.on.remove(str);
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized void o0(String str, long j) {
        mn mnVar = new mn();
        mm.o(mnVar, j);
        o(str, mnVar);
    }

    private void oo() throws Throwable {
        if (!this.o0.exists()) {
            this.o0.mkdirs();
            return;
        }
        this.om.o();
        File[] fileArrListFiles = this.o0.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (!file.getName().equals("cached_content_index.exi")) {
                nm nmVarO = file.length() > 0 ? nm.o(file, this.om) : null;
                if (nmVarO != null) {
                    o(nmVarO);
                } else {
                    file.delete();
                }
            }
        }
        this.om.o0();
        try {
            this.om.m();
        } catch (o.C0469o e) {
            Log.e(o, "Storing index file failed", e);
        }
    }

    private static synchronized void o0(File file) {
        if (!n) {
            m.remove(file.getAbsoluteFile());
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized Set<String> m() {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        return new HashSet(this.om.oo());
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized NavigableSet<oo> o(String str, o.m mVar) {
        try {
            com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
            ArrayList<o.m> arrayList = this.on.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.on.put(str, arrayList);
            }
            arrayList.add(mVar);
        } catch (Throwable th) {
            throw th;
        }
        return o(str);
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized void m(oo ooVar) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        o(ooVar, true);
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized mo n(String str) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        return this.om.oo(str);
    }

    private void n(oo ooVar) {
        ArrayList<o.m> arrayList = this.on.get(ooVar.o);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size);
            }
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized long m(String str, long j, long j2) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        on onVarM = this.om.m(str);
        if (onVarM != null) {
            return onVarM.o(j, j2);
        }
        return -j2;
    }

    private void n(nm nmVar) {
        ArrayList<o.m> arrayList = this.on.get(nmVar.o);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size);
            }
        }
    }

    private void om() throws Throwable {
        ArrayList arrayList = new ArrayList();
        Iterator<on> it = this.om.n().iterator();
        while (it.hasNext()) {
            Iterator<nm> it2 = it.next().n().iterator();
            while (it2.hasNext()) {
                nm next = it2.next();
                if (!next.oo.exists()) {
                    arrayList.add(next);
                }
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            o((oo) arrayList.get(i), false);
        }
        this.om.o0();
        this.om.m();
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    @NonNull
    public final synchronized NavigableSet<oo> o(String str) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        on onVarM = this.om.m(str);
        if (onVarM != null && !onVarM.o0()) {
            return new TreeSet((Collection) onVarM.n());
        }
        return new TreeSet();
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized long m(String str) {
        return mm.o(n(str));
    }

    private void m(nm nmVar) {
        ArrayList<o.m> arrayList = this.on.get(nmVar.o);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size);
            }
        }
    }

    private static synchronized boolean n(File file) {
        if (n) {
            return true;
        }
        return m.add(file.getAbsoluteFile());
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized void o(File file) {
        boolean z = true;
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        nm nmVarO = nm.o(file, this.om);
        com.thinkup.basead.exoplayer.mn.o.m(nmVarO != null);
        on onVarM = this.om.m(nmVarO.o);
        com.thinkup.basead.exoplayer.mn.o.o(onVarM);
        com.thinkup.basead.exoplayer.mn.o.m(onVarM.m());
        if (file.exists()) {
            if (file.length() == 0) {
                file.delete();
                return;
            }
            long jO = mm.o(onVarM.o());
            if (jO != -1) {
                if (nmVarO.m + nmVarO.n > jO) {
                    z = false;
                }
                com.thinkup.basead.exoplayer.mn.o.m(z);
            }
            o(nmVarO);
            this.om.m();
            notifyAll();
        }
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized void o(oo ooVar) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        on onVarM = this.om.m(ooVar.o);
        com.thinkup.basead.exoplayer.mn.o.o(onVarM);
        com.thinkup.basead.exoplayer.mn.o.m(onVarM.m());
        onVarM.o(false);
        this.om.o0(onVarM.m);
        notifyAll();
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized boolean o(String str, long j, long j2) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        on onVarM = this.om.m(str);
        if (onVarM != null) {
            if (onVarM.o(j, j2) >= j2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.thinkup.basead.exoplayer.mm.o.o
    public final synchronized void o(String str, mn mnVar) {
        com.thinkup.basead.exoplayer.mn.o.m(!this.mo);
        this.om.o(str, mnVar);
        this.om.m();
    }

    private void o(nm nmVar) {
        this.om.o(nmVar.o).o(nmVar);
        this.m0 += nmVar.n;
        m(nmVar);
    }

    private void o(oo ooVar, boolean z) {
        on onVarM = this.om.m(ooVar.o);
        if (onVarM == null || !onVarM.o(ooVar)) {
            return;
        }
        this.m0 -= ooVar.n;
        if (z) {
            try {
                this.om.o0(onVarM.m);
                this.om.m();
            } finally {
                n(ooVar);
            }
        }
    }

    public static /* synthetic */ void o(no noVar) throws Throwable {
        if (!noVar.o0.exists()) {
            noVar.o0.mkdirs();
            return;
        }
        noVar.om.o();
        File[] fileArrListFiles = noVar.o0.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (!file.getName().equals("cached_content_index.exi")) {
                    nm nmVarO = file.length() > 0 ? nm.o(file, noVar.om) : null;
                    if (nmVarO != null) {
                        noVar.o(nmVarO);
                    } else {
                        file.delete();
                    }
                }
            }
            noVar.om.o0();
            try {
                noVar.om.m();
            } catch (o.C0469o e) {
                Log.e(o, "Storing index file failed", e);
            }
        }
    }
}
