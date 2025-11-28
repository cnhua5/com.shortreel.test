package p165OoooOooo;

import android.text.TextUtils;
import com.google.common.base.AbstractC5168oOoOoOoO;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p232o0ooo0oo.AbstractC6447O0oo0O0oo0;
import p232o0ooo0oo.AbstractC6462OooOoOooOo;
import p232o0ooo0oo.AbstractC6466oOooOoOooO;
import p232o0ooo0oo.C6454Oo0oOOo0oO;
import p232o0ooo0oo.O0O0oO0O0o;

/* renamed from: OoooɖOoooෞɖ.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes4.dex */
public final class oOoOoOoO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final C6454Oo0oOOo0oO f4773oOooOoOooO = new C6454Oo0oOOo0oO();

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final StringBuilder f4774oOooooOooo = new StringBuilder();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final Pattern f4772oOoOoOoO = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Pattern f4771oOOoooOOoo = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static void m4165O000oO000o(String str, oOOoooOOoo oooooooooo) {
        Matcher matcher = f4771oOOoooOOoo.matcher(AbstractC5168oOoOoOoO.m10735O000oO000o(str));
        if (!matcher.matches()) {
            AbstractC6447O0oo0O0oo0.m17410O0Oo0O0Oo0("WebvttCssParser", "Invalid font-size: '" + str + "'.");
            return;
        }
        String str2 = (String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(2));
        str2.getClass();
        switch (str2) {
            case "%":
                oooooooooo.m4153OOOoOOOo(3);
                break;
            case "em":
                oooooooooo.m4153OOOoOOOo(2);
                break;
            case "px":
                oooooooooo.m4153OOOoOOOo(1);
                break;
            default:
                throw new IllegalStateException();
        }
        oooooooooo.m4151O0oooO0ooo(Float.parseFloat((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1))));
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static String m4166O00ooO00oo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, StringBuilder sb) {
        boolean z = false;
        sb.setLength(0);
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
        while (iM17487O00ooO00oo < iM17488O0O0oO0O0o && !z) {
            char c = (char) c6454Oo0oOOo0oO.m17486O000oO000o()[iM17487O00ooO00oo];
            if ((c < 'A' || c > 'Z') && ((c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_'))) {
                z = true;
            } else {
                iM17487O00ooO00oo++;
                sb.append(c);
            }
        }
        c6454Oo0oOOo0oO.m17530o00Oo00O(iM17487O00ooO00oo - c6454Oo0oOOo0oO.m17487O00ooO00oo());
        return sb.toString();
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static String m4167O0O0oO0O0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, StringBuilder sb) {
        m4174O0oO0O0oO0(c6454Oo0oOOo0oO);
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() == 0) {
            return null;
        }
        String strM4166O00ooO00oo = m4166O00ooO00oo(c6454Oo0oOOo0oO, sb);
        if (!"".equals(strM4166O00ooO00oo)) {
            return strM4166O00ooO00oo;
        }
        return "" + ((char) c6454Oo0oOOo0oO.m17514OoOooOoOoo());
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m4168O0OOoO0OOo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        boolean z = false;
        while (!z) {
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            String strM4167O0O0oO0O0o = m4167O0O0oO0O0o(c6454Oo0oOOo0oO, sb);
            if (strM4167O0O0oO0O0o == null) {
                return null;
            }
            if ("}".equals(strM4167O0O0oO0O0o) || ";".equals(strM4167O0O0oO0O0o)) {
                c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
                z = true;
            } else {
                sb2.append(strM4167O0O0oO0O0o);
            }
        }
        return sb2.toString();
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static String m4169O0Oo0O0Oo0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, StringBuilder sb) {
        m4174O0oO0O0oO0(c6454Oo0oOOo0oO);
        if (c6454Oo0oOOo0oO.m17533oOooOoOooO() < 5 || !"::cue".equals(c6454Oo0oOOo0oO.m17512OoOO0OoOO0(5))) {
            return null;
        }
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        String strM4167O0O0oO0O0o = m4167O0O0oO0O0o(c6454Oo0oOOo0oO, sb);
        if (strM4167O0O0oO0O0o == null) {
            return null;
        }
        if ("{".equals(strM4167O0O0oO0O0o)) {
            c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
            return "";
        }
        String strM4172O0o0OO0o0O = "(".equals(strM4167O0O0oO0O0o) ? m4172O0o0OO0o0O(c6454Oo0oOOo0oO) : null;
        if (")".equals(m4167O0O0oO0O0o(c6454Oo0oOOo0oO, sb))) {
            return strM4172O0o0OO0o0O;
        }
        return null;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static void m4170O0OooO0Ooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, oOOoooOOoo oooooooooo, StringBuilder sb) {
        m4174O0oO0O0oO0(c6454Oo0oOOo0oO);
        String strM4166O00ooO00oo = m4166O00ooO00oo(c6454Oo0oOOo0oO, sb);
        if (!"".equals(strM4166O00ooO00oo) && ":".equals(m4167O0O0oO0O0o(c6454Oo0oOOo0oO, sb))) {
            m4174O0oO0O0oO0(c6454Oo0oOOo0oO);
            String strM4168O0OOoO0OOo = m4168O0OOoO0OOo(c6454Oo0oOOo0oO, sb);
            if (strM4168O0OOoO0OOo == null || "".equals(strM4168O0OOoO0OOo)) {
                return;
            }
            int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
            String strM4167O0O0oO0O0o = m4167O0O0oO0O0o(c6454Oo0oOOo0oO, sb);
            if (!";".equals(strM4167O0O0oO0O0o)) {
                if (!"}".equals(strM4167O0O0oO0O0o)) {
                    return;
                } else {
                    c6454Oo0oOOo0oO.m17528o00O0o00O0(iM17487O00ooO00oo);
                }
            }
            if ("color".equals(strM4166O00ooO00oo)) {
                oooooooooo.m4150O0oo0O0oo0(O0O0oO0O0o.m17370oOooooOooo(strM4168O0OOoO0OOo));
                return;
            }
            if ("background-color".equals(strM4166O00ooO00oo)) {
                oooooooooo.m4147O0oO0O0oO0(O0O0oO0O0o.m17370oOooooOooo(strM4168O0OOoO0OOo));
                return;
            }
            boolean z = true;
            if ("ruby-position".equals(strM4166O00ooO00oo)) {
                if ("over".equals(strM4168O0OOoO0OOo)) {
                    oooooooooo.m4155OOoOOOoO(1);
                    return;
                } else {
                    if ("under".equals(strM4168O0OOoO0OOo)) {
                        oooooooooo.m4155OOoOOOoO(2);
                        return;
                    }
                    return;
                }
            }
            if ("text-combine-upright".equals(strM4166O00ooO00oo)) {
                if (!"all".equals(strM4168O0OOoO0OOo) && !strM4168O0OOoO0OOo.startsWith("digits")) {
                    z = false;
                }
                oooooooooo.m4149O0oOoO0oOo(z);
                return;
            }
            if ("text-decoration".equals(strM4166O00ooO00oo)) {
                if ("underline".equals(strM4168O0OOoO0OOo)) {
                    oooooooooo.m4160Oo0oOOo0oO(true);
                    return;
                }
                return;
            }
            if ("font-family".equals(strM4166O00ooO00oo)) {
                oooooooooo.m4152O0ooO0oo(strM4168O0OOoO0OOo);
                return;
            }
            if ("font-weight".equals(strM4166O00ooO00oo)) {
                if ("bold".equals(strM4168O0OOoO0OOo)) {
                    oooooooooo.m4148O0oOOO0oOO(true);
                }
            } else if ("font-style".equals(strM4166O00ooO00oo)) {
                if ("italic".equals(strM4168O0OOoO0OOo)) {
                    oooooooooo.m4154OOo0OOo0(true);
                }
            } else if ("font-size".equals(strM4166O00ooO00oo)) {
                m4165O000oO000o(strM4168O0OOoO0OOo, oooooooooo);
            }
        }
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static char m4171O0o00O0o00(C6454Oo0oOOo0oO c6454Oo0oOOo0oO, int i) {
        return (char) c6454Oo0oOOo0oO.m17486O000oO000o()[i];
    }

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static String m4172O0o0OO0o0O(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
        boolean z = false;
        while (iM17487O00ooO00oo < iM17488O0O0oO0O0o && !z) {
            int i = iM17487O00ooO00oo + 1;
            z = ((char) c6454Oo0oOOo0oO.m17486O000oO000o()[iM17487O00ooO00oo]) == ')';
            iM17487O00ooO00oo = i;
        }
        return c6454Oo0oOOo0oO.m17512OoOO0OoOO0((iM17487O00ooO00oo - 1) - c6454Oo0oOOo0oO.m17487O00ooO00oo()).trim();
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static void m4173O0o0oO0o0o(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        while (!TextUtils.isEmpty(c6454Oo0oOOo0oO.m17499O0oooO0ooo())) {
        }
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static void m4174O0oO0O0oO0(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        while (true) {
            for (boolean z = true; c6454Oo0oOOo0oO.m17533oOooOoOooO() > 0 && z; z = false) {
                if (m4175oOoOoOoO(c6454Oo0oOOo0oO) || m4176oOooooOooo(c6454Oo0oOOo0oO)) {
                    break;
                }
            }
            return;
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m4175oOoOoOoO(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        char cM4171O0o00O0o00 = m4171O0o00O0o00(c6454Oo0oOOo0oO, c6454Oo0oOOo0oO.m17487O00ooO00oo());
        if (cM4171O0o00O0o00 != '\t' && cM4171O0o00O0o00 != '\n' && cM4171O0o00O0o00 != '\f' && cM4171O0o00O0o00 != '\r' && cM4171O0o00O0o00 != ' ') {
            return false;
        }
        c6454Oo0oOOo0oO.m17530o00Oo00O(1);
        return true;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static boolean m4176oOooooOooo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        int iM17488O0O0oO0O0o = c6454Oo0oOOo0oO.m17488O0O0oO0O0o();
        byte[] bArrM17486O000oO000o = c6454Oo0oOOo0oO.m17486O000oO000o();
        if (iM17487O00ooO00oo + 2 > iM17488O0O0oO0O0o) {
            return false;
        }
        int i = iM17487O00ooO00oo + 1;
        if (bArrM17486O000oO000o[iM17487O00ooO00oo] != 47) {
            return false;
        }
        int i2 = iM17487O00ooO00oo + 2;
        if (bArrM17486O000oO000o[i] != 42) {
            return false;
        }
        while (true) {
            int i3 = i2 + 1;
            if (i3 >= iM17488O0O0oO0O0o) {
                c6454Oo0oOOo0oO.m17530o00Oo00O(iM17488O0O0oO0O0o - c6454Oo0oOOo0oO.m17487O00ooO00oo());
                return true;
            }
            if (((char) bArrM17486O000oO000o[i2]) == '*' && ((char) bArrM17486O000oO000o[i3]) == '/') {
                i2 += 2;
                iM17488O0O0oO0O0o = i2;
            } else {
                i2 = i3;
            }
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public List m4177oOOoooOOoo(C6454Oo0oOOo0oO c6454Oo0oOOo0oO) {
        this.f4774oOooooOooo.setLength(0);
        int iM17487O00ooO00oo = c6454Oo0oOOo0oO.m17487O00ooO00oo();
        m4173O0o0oO0o0o(c6454Oo0oOOo0oO);
        this.f4773oOooOoOooO.m17525o000Oo000O(c6454Oo0oOOo0oO.m17486O000oO000o(), c6454Oo0oOOo0oO.m17487O00ooO00oo());
        this.f4773oOooOoOooO.m17528o00O0o00O0(iM17487O00ooO00oo);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strM4169O0Oo0O0Oo0 = m4169O0Oo0O0Oo0(this.f4773oOooOoOooO, this.f4774oOooooOooo);
            if (strM4169O0Oo0O0Oo0 == null || !"{".equals(m4167O0O0oO0O0o(this.f4773oOooOoOooO, this.f4774oOooooOooo))) {
                break;
            }
            oOOoooOOoo oooooooooo = new oOOoooOOoo();
            m4178oOooOoOooO(oooooooooo, strM4169O0Oo0O0Oo0);
            String str = null;
            boolean z = false;
            while (!z) {
                int iM17487O00ooO00oo2 = this.f4773oOooOoOooO.m17487O00ooO00oo();
                String strM4167O0O0oO0O0o = m4167O0O0oO0O0o(this.f4773oOooOoOooO, this.f4774oOooooOooo);
                boolean z2 = strM4167O0O0oO0O0o == null || "}".equals(strM4167O0O0oO0O0o);
                if (!z2) {
                    this.f4773oOooOoOooO.m17528o00O0o00O0(iM17487O00ooO00oo2);
                    m4170O0OooO0Ooo(this.f4773oOooOoOooO, oooooooooo, this.f4774oOooooOooo);
                }
                str = strM4167O0O0oO0O0o;
                z = z2;
            }
            if ("}".equals(str)) {
                arrayList.add(oooooooooo);
            }
        }
        return arrayList;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m4178oOooOoOooO(oOOoooOOoo oooooooooo, String str) {
        if ("".equals(str)) {
            return;
        }
        int iIndexOf = str.indexOf(91);
        if (iIndexOf != -1) {
            Matcher matcher = f4772oOoOoOoO.matcher(str.substring(iIndexOf));
            if (matcher.matches()) {
                oooooooooo.m4159Oo0o0Oo0o0((String) AbstractC6466oOooOoOooO.m17693O000oO000o(matcher.group(1)));
            }
            str = str.substring(0, iIndexOf);
        }
        String[] strArrM17661oOO00oOO00 = AbstractC6462OooOoOooOo.m17661oOO00oOO00(str, "\\.");
        String str2 = strArrM17661oOO00oOO00[0];
        int iIndexOf2 = str2.indexOf(35);
        if (iIndexOf2 != -1) {
            oooooooooo.m4158Oo0OoOo0Oo(str2.substring(0, iIndexOf2));
            oooooooooo.m4157Oo0OOOo0OO(str2.substring(iIndexOf2 + 1));
        } else {
            oooooooooo.m4158Oo0OoOo0Oo(str2);
        }
        if (strArrM17661oOO00oOO00.length > 1) {
            oooooooooo.m4156Oo00oOo00o((String[]) AbstractC6462OooOoOooOo.m17653oO00ooO00o(strArrM17661oOO00oOO00, 1, strArrM17661oOO00oOO00.length));
        }
    }
}
