package p185o00Oo00O;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import p153OooOOOooOO.AbstractC1400OoO0OoO0;
import p153OooOOOooOO.C1388O0o0oO0o0o;
import p176o000o000.C6147O0OooO0Ooo;
import p196o0O0o0O0.InterfaceC6335O0OooO0Ooo;
import p303oo0ooo0o.O00ooO00oo;
import p325ooo0ooo0.C6692O0o0oO0o0o;
import p333oooooooo.AbstractC6781OoOoOoOo;

/* renamed from: o00Oɽo00Oѳɽ.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes5.dex */
public class O000oO000o {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Charset f16382O000oO000o = Charset.forName("UTF-8");

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final int f16383O00ooO00oo = 15;

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final C6147O0OooO0Ooo f16384O0O0oO0O0o = new C6147O0OooO0Ooo();

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final Comparator f16385O0OOoO0OOo = new Comparator() { // from class: o00Oɽo00Oѳɽ.oOooOęoOooOၑę
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final FilenameFilter f16386O0Oo0O0Oo0 = new FilenameFilter() { // from class: o00Oɽo00Oѳɽ.oOoooĚoOoooюĚ
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final C1388O0o0oO0o0o f16387oOOoooOOoo;

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final InterfaceC6335O0OooO0Ooo f16388oOoOoOoO;

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final AtomicInteger f16389oOooOoOooO = new AtomicInteger(0);

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final O0O0oO0O0o f16390oOooooOooo;

    public O000oO000o(O0O0oO0O0o o0O0oO0O0o, InterfaceC6335O0OooO0Ooo interfaceC6335O0OooO0Ooo, C1388O0o0oO0o0o c1388O0o0oO0o0o) {
        this.f16390oOooooOooo = o0O0oO0O0o;
        this.f16388oOoOoOoO = interfaceC6335O0OooO0Ooo;
        this.f16387oOOoooOOoo = c1388O0o0oO0o0o;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static int m16288O00ooO00oo(List list, int i) {
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (size <= i) {
                break;
            }
            O0O0oO0O0o.m16321OOo0OOo0(file);
            size--;
        }
        return size;
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static long m16289O0OOoO0OOo(long j) {
        return j * 1000;
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static String m16290O0o0oO0o0o(int i, boolean z) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i)) + (z ? "_" : "");
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static String m16291O0oOOO0oOO(String str) {
        return str.substring(0, f16383O00ooO00oo);
    }

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static boolean m16292O0oooO0ooo(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static boolean m16293OOOoOOOo(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* renamed from: OOoOŽOOoOࣗŽ, reason: contains not printable characters */
    public static int m16294OOoOOOoO(File file, File file2) {
        return m16291O0oOOO0oOO(file.getName()).compareTo(m16291O0oOOO0oOO(file2.getName()));
    }

    /* renamed from: Oo0OoƃOo0Oo෦ƃ, reason: contains not printable characters */
    public static String m16295Oo0OoOo0Oo(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f16382O000oO000o);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    /* renamed from: OoO0OƌOoO0Oҏƌ, reason: contains not printable characters */
    public static void m16296OoO0OOoO0O(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f16382O000oO000o);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: OoOO0ƏOoOO0ҞƏ, reason: contains not printable characters */
    public static void m16297OoOO0OoOO0(File file, String str, long j) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f16382O000oO000o);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(m16289O0OOoO0OOo(j));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final SortedSet m16302O000oO000o(String str) {
        this.f16390oOooooOooo.m16340oOOoooOOoo();
        SortedSet sortedSetM16309O0oOoO0oOo = m16309O0oOoO0oOo();
        if (str != null) {
            sortedSetM16309O0oOoO0oOo.remove(str);
        }
        if (sortedSetM16309O0oOoO0oOo.size() > 8) {
            while (sortedSetM16309O0oOoO0oOo.size() > 8) {
                String str2 = (String) sortedSetM16309O0oOoO0oOo.last();
                O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Removing session over cap: " + str2);
                this.f16390oOooooOooo.m16325O000oO000o(str2);
                sortedSetM16309O0oOoO0oOo.remove(str2);
            }
        }
        return sortedSetM16309O0oOoO0oOo;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m16303O0O0oO0O0o() {
        int i = this.f16388oOoOoOoO.mo16841oOooOoOooO().f17070oOooOoOooO.f17076oOooooOooo;
        List listM16308O0oO0O0oO0 = m16308O0oO0O0oO0();
        int size = listM16308O0oO0O0oO0.size();
        if (size <= i) {
            return;
        }
        Iterator it = listM16308O0oO0O0oO0.subList(i, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public void m16304O0Oo0O0Oo0() {
        m16305O0OooO0Ooo(this.f16390oOooooOooo.m16335O0oOOO0oOO());
        m16305O0OooO0Ooo(this.f16390oOooooOooo.m16333O0o0oO0o0o());
        m16305O0OooO0Ooo(this.f16390oOooooOooo.m16330O0OooO0Ooo());
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public final void m16305O0OooO0Ooo(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public void m16306O0o00O0o00(String str, long j) {
        for (String str2 : m16302O000oO000o(str)) {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Finalizing report for session " + str2);
            m16316Oo0oOOo0oO(str2, j);
            this.f16390oOooooOooo.m16325O000oO000o(str2);
        }
        m16303O0O0oO0O0o();
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public void m16307O0o0OO0o0O(String str, AbstractC6781OoOoOoOo.oOOoooOOoo oooooooooo, AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        File fileM16337O0oo0O0oo0 = this.f16390oOooooOooo.m16337O0oo0O0oo0(str, "report");
        O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Writing native session report for " + str + " to file: " + fileM16337O0oo0O0oo0);
        m16315Oo0o0Oo0o0(fileM16337O0oo0O0oo0, oooooooooo, str, abstractC6787oOooOoOooO);
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public final List m16308O0oO0O0oO0() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f16390oOooooOooo.m16333O0o0oO0o0o());
        arrayList.addAll(this.f16390oOooooOooo.m16330O0OooO0Ooo());
        Comparator comparator = f16385O0OOoO0OOo;
        Collections.sort(arrayList, comparator);
        List listM16335O0oOOO0oOO = this.f16390oOooooOooo.m16335O0oOOO0oOO();
        Collections.sort(listM16335O0oOOO0oOO, comparator);
        arrayList.addAll(listM16335O0oOOO0oOO);
        return arrayList;
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public SortedSet m16309O0oOoO0oOo() {
        return new TreeSet(this.f16390oOooooOooo.m16326O00ooO00oo()).descendingSet();
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public long m16310O0oo0O0oo0(String str) {
        return this.f16390oOooooOooo.m16337O0oo0O0oo0(str, "start-time").lastModified();
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public boolean m16311O0ooO0oo() {
        return (this.f16390oOooooOooo.m16335O0oOOO0oOO().isEmpty() && this.f16390oOooooOooo.m16333O0o0oO0o0o().isEmpty() && this.f16390oOooooOooo.m16330O0OooO0Ooo().isEmpty()) ? false : true;
    }

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public List m16312OOo0OOo0() {
        List<File> listM16308O0oO0O0oO0 = m16308O0oO0O0oO0();
        ArrayList arrayList = new ArrayList();
        for (File file : listM16308O0oO0O0oO0) {
            try {
                arrayList.add(AbstractC1400OoO0OoO0.m3886oOooOoOooO(f16384O0O0oO0O0o.m16062OooOoOooOo(m16295Oo0OoOo0Oo(file)), file.getName(), file));
            } catch (IOException e) {
                O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Could not load report file " + file + "; deleting", e);
                file.delete();
            }
        }
        return arrayList;
    }

    /* renamed from: Oo00oƀOo00oરƀ, reason: contains not printable characters */
    public void m16313Oo00oOo00o(AbstractC6781OoOoOoOo.O000oO000o.oOOoooOOoo oooooooooo, String str, boolean z) {
        int i = this.f16388oOoOoOoO.mo16841oOooOoOooO().f17070oOooOoOooO.f17075oOooOoOooO;
        try {
            m16296OoO0OOoO0O(this.f16390oOooooOooo.m16337O0oo0O0oo0(str, m16290O0o0oO0o0o(this.f16389oOooOoOooO.getAndIncrement(), z)), f16384O0O0oO0O0o.m16061O0o00O0o00(oooooooooo));
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Could not persist event for session " + str, e);
        }
        m16317OoO0oOoO0o(str, i);
    }

    /* renamed from: Oo0OOƂOo0OOஐƂ, reason: contains not printable characters */
    public void m16314Oo0OOOo0OO(AbstractC6781OoOoOoOo abstractC6781OoOoOoOo) {
        AbstractC6781OoOoOoOo.O000oO000o o000oO000oMo19601O0oO0O0oO0 = abstractC6781OoOoOoOo.mo19601O0oO0O0oO0();
        if (o000oO000oMo19601O0oO0O0oO0 == null) {
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("Could not get session for report");
            return;
        }
        String strMo19370O0Oo0O0Oo0 = o000oO000oMo19601O0oO0O0oO0.mo19370O0Oo0O0Oo0();
        try {
            m16296OoO0OOoO0O(this.f16390oOooooOooo.m16337O0oo0O0oo0(strMo19370O0Oo0O0Oo0, "report"), f16384O0O0oO0O0o.m16063Oooo0Oooo0(abstractC6781OoOoOoOo));
            m16297OoOO0OoOO0(this.f16390oOooooOooo.m16337O0oo0O0oo0(strMo19370O0Oo0O0Oo0, "start-time"), "", o000oO000oMo19601O0oO0O0oO0.mo19372O0o0OO0o0O());
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18602oOoOoOoO("Could not persist report for session " + strMo19370O0Oo0O0Oo0, e);
        }
    }

    /* renamed from: Oo0o0ƄOo0o0కƄ, reason: contains not printable characters */
    public final void m16315Oo0o0Oo0o0(File file, AbstractC6781OoOoOoOo.oOOoooOOoo oooooooooo, String str, AbstractC6781OoOoOoOo.AbstractC6787oOooOoOooO abstractC6787oOooOoOooO) {
        String strM3770oOOoooOOoo = this.f16387oOOoooOOoo.m3770oOOoooOOoo(str);
        try {
            C6147O0OooO0Ooo c6147O0OooO0Ooo = f16384O0O0oO0O0o;
            m16296OoO0OOoO0O(this.f16390oOooooOooo.m16329O0Oo0O0Oo0(str), c6147O0OooO0Ooo.m16063Oooo0Oooo0(c6147O0OooO0Ooo.m16062OooOoOooOo(m16295Oo0OoOo0Oo(file)).m19608OOo0OOo0(oooooooooo).m19604O0oo0O0oo0(abstractC6787oOooOoOooO).m19603O0oOoO0oOo(strM3770oOOoooOOoo)));
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Could not synthesize final native report file for " + file, e);
        }
    }

    /* renamed from: Oo0oOƆOo0oOࡂƆ, reason: contains not printable characters */
    public final void m16316Oo0oOOo0oO(String str, long j) {
        boolean z;
        List<File> listM16338O0ooO0oo = this.f16390oOooooOooo.m16338O0ooO0oo(str, f16386O0Oo0O0Oo0);
        if (listM16338O0ooO0oo.isEmpty()) {
            O00ooO00oo.m18593O00ooO00oo().m18597O0Oo0O0Oo0("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listM16338O0ooO0oo);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z = false;
            for (File file : listM16338O0ooO0oo) {
                try {
                    arrayList.add(f16384O0O0oO0O0o.m16060O0OooO0Ooo(m16295Oo0OoOo0Oo(file)));
                } catch (IOException e) {
                    O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Could not add event to report for " + file, e);
                }
                if (z || m16292O0oooO0ooo(file.getName())) {
                    z = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            m16318OoO0OoO0(this.f16390oOooooOooo.m16337O0oo0O0oo0(str, "report"), arrayList, j, z, C6692O0o0oO0o0o.m19147O0OooO0Ooo(str, this.f16390oOooooOooo), this.f16387oOOoooOOoo.m3770oOOoooOOoo(str));
        } else {
            O00ooO00oo.m18593O00ooO00oo().m18599O0o00O0o00("Could not parse event files for session " + str);
        }
    }

    /* renamed from: OoO0oƋOoO0oǯƋ, reason: contains not printable characters */
    public final int m16317OoO0oOoO0o(String str, int i) {
        List listM16338O0ooO0oo = this.f16390oOooooOooo.m16338O0ooO0oo(str, new FilenameFilter() { // from class: o00Oɽo00Oѳɽ.oOoOŞoOoO๓Ş
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return O000oO000o.m16293OOOoOOOo(file, str2);
            }
        });
        Collections.sort(listM16338O0ooO0oo, new Comparator() { // from class: o00Oɽo00Oѳɽ.oOOooşoOOooವş
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return O000oO000o.m16294OOoOOOoO((File) obj, (File) obj2);
            }
        });
        return m16288O00ooO00oo(listM16338O0ooO0oo, i);
    }

    /* renamed from: OoO0ƊOoO0јƊ, reason: contains not printable characters */
    public final void m16318OoO0OoO0(File file, List list, long j, boolean z, String str, String str2) {
        try {
            C6147O0OooO0Ooo c6147O0OooO0Ooo = f16384O0O0oO0O0o;
            AbstractC6781OoOoOoOo abstractC6781OoOoOoOoM19606O0ooO0oo = c6147O0OooO0Ooo.m16062OooOoOooOo(m16295Oo0OoOo0Oo(file)).m19609OOoOOOoO(j, z, str).m19603O0oOoO0oOo(str2).m19606O0ooO0oo(list);
            AbstractC6781OoOoOoOo.O000oO000o o000oO000oMo19601O0oO0O0oO0 = abstractC6781OoOoOoOoM19606O0ooO0oo.mo19601O0oO0O0oO0();
            if (o000oO000oMo19601O0oO0O0oO0 == null) {
                return;
            }
            O00ooO00oo.m18593O00ooO00oo().m18604oOooooOooo("appQualitySessionId: " + str2);
            m16296OoO0OOoO0O(z ? this.f16390oOooooOooo.m16332O0o0OO0o0O(o000oO000oMo19601O0oO0O0oO0.mo19370O0Oo0O0Oo0()) : this.f16390oOooooOooo.m16334O0oO0O0oO0(o000oO000oMo19601O0oO0O0oO0.mo19370O0Oo0O0Oo0()), c6147O0OooO0Ooo.m16063Oooo0Oooo0(abstractC6781OoOoOoOoM19606O0ooO0oo));
        } catch (IOException e) {
            O00ooO00oo.m18593O00ooO00oo().m18600O0o0OO0o0O("Could not synthesize final report file for " + file, e);
        }
    }
}
