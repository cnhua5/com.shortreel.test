package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.io.O00ooO00oo;
import com.thinkup.expressad.om.o.m;
import j$.util.DesugarTimeZone;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* renamed from: com.fasterxml.jackson.databind.util.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C4760O0OooO0Ooo extends DateFormat {

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final Pattern f9851O0O0oO0O0o = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final Pattern f9852O0OOoO0OOo;

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final String[] f9853O0Oo0O0Oo0;

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final TimeZone f9854O0OooO0Ooo;

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final Locale f9855O0o00O0o00;

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final DateFormat f9856O0o0OO0o0O;

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final C4760O0OooO0Ooo f9857O0o0oO0o0o;

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final Calendar f9858O0oO0O0oO0;

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public transient Calendar f9859O000oO000o;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public transient DateFormat f9860O00ooO00oo;
    protected Boolean _lenient;
    protected final Locale _locale;
    private boolean _tzSerializedWithColon;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public transient TimeZone f9861oOOoooOOoo;

    static {
        try {
            f9852O0OOoO0OOo = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
            f9853O0Oo0O0Oo0 = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
            TimeZone timeZone = DesugarTimeZone.getTimeZone("UTC");
            f9854O0OooO0Ooo = timeZone;
            Locale locale = Locale.US;
            f9855O0o00O0o00 = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            f9856O0o0OO0o0O = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            f9857O0o0oO0o0o = new C4760O0OooO0Ooo();
            f9858O0oO0O0oO0 = new GregorianCalendar(timeZone, locale);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public C4760O0OooO0Ooo() {
        this._tzSerializedWithColon = true;
        this._locale = f9855O0o00O0o00;
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static int m8140O0O0oO0O0o(String str, int i) {
        return ((str.charAt(i) - '0') * 10) + (str.charAt(i + 1) - '0');
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static int m8141O0OOoO0OOo(String str, int i) {
        return ((str.charAt(i) - '0') * 1000) + ((str.charAt(i + 1) - '0') * 100) + ((str.charAt(i + 2) - '0') * 10) + (str.charAt(i + 3) - '0');
    }

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static void m8142O0oO0O0oO0(StringBuffer stringBuffer, int i) {
        int i2 = i / 10;
        if (i2 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i2 + 48));
            i -= i2 * 10;
        }
        stringBuffer.append((char) (i + 48));
    }

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static void m8143O0oOOO0oOO(StringBuffer stringBuffer, int i) {
        int i2 = i / 100;
        if (i2 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i2 + 48));
            i -= i2 * 100;
        }
        m8142O0oO0O0oO0(stringBuffer, i);
    }

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static void m8144O0oOoO0oOo(StringBuffer stringBuffer, int i) {
        int i2 = i / 100;
        if (i2 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i2 > 99) {
                stringBuffer.append(i2);
            } else {
                m8142O0oO0O0oO0(stringBuffer, i2);
            }
            i -= i2 * 100;
        }
        m8142O0oO0O0oO0(stringBuffer, i);
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static boolean m8145oOoOoOoO(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return obj != null && obj.equals(obj2);
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final DateFormat m8146oOooooOooo(DateFormat dateFormat, String str, TimeZone timeZone, Locale locale, Boolean bool) {
        DateFormat simpleDateFormat;
        if (locale.equals(f9855O0o00O0o00)) {
            simpleDateFormat = (DateFormat) dateFormat.clone();
            if (timeZone != null) {
                simpleDateFormat.setTimeZone(timeZone);
            }
        } else {
            simpleDateFormat = new SimpleDateFormat(str, locale);
            if (timeZone == null) {
                timeZone = f9854O0OooO0Ooo;
            }
            simpleDateFormat.setTimeZone(timeZone);
        }
        if (bool != null) {
            simpleDateFormat.setLenient(bool.booleanValue());
        }
        return simpleDateFormat;
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public void m8147O000oO000o(StringBuffer stringBuffer, int i) {
        if (i == 1) {
            stringBuffer.append("+0000");
        } else {
            stringBuffer.append('-');
            m8144O0oOoO0oOo(stringBuffer, i - 1);
        }
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public Calendar m8148O00ooO00oo(TimeZone timeZone) {
        Calendar calendar = this.f9859O000oO000o;
        if (calendar == null) {
            calendar = (Calendar) f9858O0oO0O0oO0.clone();
            this.f9859O000oO000o = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        return calendar;
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public Date m8149O0Oo0O0Oo0(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i;
        int i2;
        int i3;
        int iM8140O0O0oO0O0o;
        int length = str.length();
        TimeZone timeZone = f9854O0OooO0Ooo;
        if (this.f9861oOOoooOOoo != null && 'Z' != str.charAt(length - 1)) {
            timeZone = this.f9861oOOoooOOoo;
        }
        Calendar calendarM8148O00ooO00oo = m8148O00ooO00oo(timeZone);
        calendarM8148O00ooO00oo.clear();
        int iCharAt = 0;
        if (length > 10) {
            Matcher matcher = f9852O0OOoO0OOo.matcher(str);
            if (matcher.matches()) {
                int iStart = matcher.start(2);
                int iEnd = matcher.end(2);
                int i4 = iEnd - iStart;
                if (i4 > 1) {
                    i = 2;
                    int iM8140O0O0oO0O0o2 = m8140O0O0oO0O0o(str, iStart + 1) * m.mmm0;
                    if (i4 >= 5) {
                        iM8140O0O0oO0O0o2 += m8140O0O0oO0O0o(str, iEnd - 2) * 60;
                    }
                    calendarM8148O00ooO00oo.set(15, str.charAt(iStart) == '-' ? iM8140O0O0oO0O0o2 * (-1000) : iM8140O0O0oO0O0o2 * 1000);
                    calendarM8148O00ooO00oo.set(16, 0);
                } else {
                    i = 2;
                }
                int iM8141O0OOoO0OOo = m8141O0OOoO0OOo(str, 0);
                int iM8140O0O0oO0O0o3 = m8140O0O0oO0O0o(str, 5) - 1;
                int iM8140O0O0oO0O0o4 = m8140O0O0oO0O0o(str, 8);
                int iM8140O0O0oO0O0o5 = m8140O0O0oO0O0o(str, 11);
                int iM8140O0O0oO0O0o6 = m8140O0O0oO0O0o(str, 14);
                if (length <= 16 || str.charAt(16) != ':') {
                    i2 = iM8140O0O0oO0O0o3;
                    i3 = iM8141O0OOoO0OOo;
                    iM8140O0O0oO0O0o = 0;
                } else {
                    i2 = iM8140O0O0oO0O0o3;
                    i3 = iM8141O0OOoO0OOo;
                    iM8140O0O0oO0O0o = m8140O0O0oO0O0o(str, 17);
                }
                int i5 = i;
                calendarM8148O00ooO00oo.set(i3, i2, iM8140O0O0oO0O0o4, iM8140O0O0oO0O0o5, iM8140O0O0oO0O0o6, iM8140O0O0oO0O0o);
                int iStart2 = matcher.start(1);
                int i6 = iStart2 + 1;
                int iEnd2 = matcher.end(1);
                if (i6 >= iEnd2) {
                    calendarM8148O00ooO00oo.set(14, 0);
                } else {
                    int i7 = iEnd2 - i6;
                    if (i7 != 0) {
                        if (i7 != 1) {
                            if (i7 != i5) {
                                if (i7 != 3 && i7 > 9) {
                                    throw new ParseException(String.format("Cannot parse date \"%s\": invalid fractional seconds '%s'; can use at most 9 digits", str, matcher.group(1).substring(1)), i6);
                                }
                                iCharAt = str.charAt(iStart2 + 3) - '0';
                            }
                            iCharAt += (str.charAt(iStart2 + i5) - '0') * 10;
                        }
                        iCharAt += (str.charAt(i6) - '0') * 100;
                    }
                    calendarM8148O00ooO00oo.set(14, iCharAt);
                }
                return calendarM8148O00ooO00oo.getTime();
            }
            str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
        } else {
            if (f9851O0O0oO0O0o.matcher(str).matches()) {
                calendarM8148O00ooO00oo.set(m8141O0OOoO0OOo(str, 0), m8140O0O0oO0O0o(str, 5) - 1, m8140O0O0oO0O0o(str, 8), 0, 0, 0);
                calendarM8148O00ooO00oo.set(14, 0);
                return calendarM8148O00ooO00oo.getTime();
            }
            str2 = "yyyy-MM-dd";
        }
        throw new ParseException(String.format("Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", str, str2, this._lenient), 0);
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public Date m8150O0OooO0Ooo(String str, ParsePosition parsePosition) {
        if (m8153O0o0oO0o0o(str)) {
            return m8154O0oo0O0oo0(str, parsePosition);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt < '0' || cCharAt > '9') {
                if (length > 0 || cCharAt != '-') {
                    break;
                }
            }
        }
        return (length >= 0 || !(str.charAt(0) == '-' || O00ooO00oo.m8048oOooOoOooO(str, false))) ? m8155O0ooO0oo(str, parsePosition) : m8151O0o00O0o00(str, parsePosition);
    }

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public final Date m8151O0o00O0o00(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return new Date(O00ooO00oo.m8047oOoOoOoO(str));
        } catch (NumberFormatException unused) {
            throw new ParseException(String.format("Timestamp value %s out of 64-bit value range", str), parsePosition.getErrorIndex());
        }
    }

    @Override // java.text.DateFormat, java.text.Format
    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public C4760O0OooO0Ooo clone() {
        return new C4760O0OooO0Ooo(this.f9861oOOoooOOoo, this._locale, this._lenient, this._tzSerializedWithColon);
    }

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public boolean m8153O0o0oO0o0o(String str) {
        return str.length() >= 7 && Character.isDigit(str.charAt(0)) && Character.isDigit(str.charAt(3)) && str.charAt(4) == '-' && Character.isDigit(str.charAt(5));
    }

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public Date m8154O0oo0O0oo0(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return m8149O0Oo0O0Oo0(str, parsePosition);
        } catch (IllegalArgumentException e) {
            throw new ParseException(String.format("Cannot parse date \"%s\", problem: %s", str, e.getMessage()), parsePosition.getErrorIndex());
        }
    }

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public Date m8155O0ooO0oo(String str, ParsePosition parsePosition) {
        if (this.f9860O00ooO00oo == null) {
            this.f9860O00ooO00oo = m8146oOooooOooo(f9856O0o0OO0o0O, "EEE, dd MMM yyyy HH:mm:ss zzz", this.f9861oOOoooOOoo, this._locale, this._lenient);
        }
        return this.f9860O00ooO00oo.parse(str, parsePosition);
    }

    @Override // java.text.DateFormat
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.f9861oOOoooOOoo;
        if (timeZone == null) {
            timeZone = f9854O0OooO0Ooo;
        }
        m8156oOOoooOOoo(timeZone, this._locale, date, stringBuffer);
        return stringBuffer;
    }

    @Override // java.text.DateFormat
    public TimeZone getTimeZone() {
        return this.f9861oOOoooOOoo;
    }

    @Override // java.text.DateFormat
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // java.text.DateFormat
    public boolean isLenient() {
        Boolean bool = this._lenient;
        return bool == null || bool.booleanValue();
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public void m8156oOOoooOOoo(TimeZone timeZone, Locale locale, Date date, StringBuffer stringBuffer) {
        Calendar calendarM8148O00ooO00oo = m8148O00ooO00oo(timeZone);
        calendarM8148O00ooO00oo.setTime(date);
        int i = calendarM8148O00ooO00oo.get(1);
        if (calendarM8148O00ooO00oo.get(0) == 0) {
            m8147O000oO000o(stringBuffer, i);
        } else {
            if (i > 9999) {
                stringBuffer.append('+');
            }
            m8144O0oOoO0oOo(stringBuffer, i);
        }
        stringBuffer.append('-');
        m8142O0oO0O0oO0(stringBuffer, calendarM8148O00ooO00oo.get(2) + 1);
        stringBuffer.append('-');
        m8142O0oO0O0oO0(stringBuffer, calendarM8148O00ooO00oo.get(5));
        stringBuffer.append('T');
        m8142O0oO0O0oO0(stringBuffer, calendarM8148O00ooO00oo.get(11));
        stringBuffer.append(AbstractJsonLexerKt.COLON);
        m8142O0oO0O0oO0(stringBuffer, calendarM8148O00ooO00oo.get(12));
        stringBuffer.append(AbstractJsonLexerKt.COLON);
        m8142O0oO0O0oO0(stringBuffer, calendarM8148O00ooO00oo.get(13));
        stringBuffer.append('.');
        m8143O0oOOO0oOO(stringBuffer, calendarM8148O00ooO00oo.get(14));
        int offset = timeZone.getOffset(calendarM8148O00ooO00oo.getTimeInMillis());
        if (offset == 0) {
            if (this._tzSerializedWithColon) {
                stringBuffer.append("+00:00");
                return;
            } else {
                stringBuffer.append("+0000");
                return;
            }
        }
        int i2 = offset / 60000;
        int iAbs = Math.abs(i2 / 60);
        int iAbs2 = Math.abs(i2 % 60);
        stringBuffer.append(offset < 0 ? '-' : '+');
        m8142O0oO0O0oO0(stringBuffer, iAbs);
        if (this._tzSerializedWithColon) {
            stringBuffer.append(AbstractJsonLexerKt.COLON);
        }
        m8142O0oO0O0oO0(stringBuffer, iAbs2);
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m8157oOooOoOooO() {
        this.f9860O00ooO00oo = null;
    }

    @Override // java.text.DateFormat
    public Date parse(String str) throws ParseException {
        String strTrim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date dateM8150O0OooO0Ooo = m8150O0OooO0Ooo(strTrim, parsePosition);
        if (dateM8150O0OooO0Ooo != null) {
            return dateM8150O0OooO0Ooo;
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : f9853O0Oo0O0Oo0) {
            if (sb.length() > 0) {
                sb.append("\", \"");
            } else {
                sb.append('\"');
            }
            sb.append(str2);
        }
        sb.append('\"');
        throw new ParseException(String.format("Cannot parse date \"%s\": not compatible with any of standard forms (%s)", strTrim, sb.toString()), parsePosition.getErrorIndex());
    }

    @Override // java.text.DateFormat
    public void setLenient(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        if (m8145oOoOoOoO(boolValueOf, this._lenient)) {
            return;
        }
        this._lenient = boolValueOf;
        m8157oOooOoOooO();
    }

    @Override // java.text.DateFormat
    public void setTimeZone(TimeZone timeZone) {
        if (timeZone.equals(this.f9861oOOoooOOoo)) {
            return;
        }
        m8157oOooOoOooO();
        this.f9861oOOoooOOoo = timeZone;
    }

    public String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", getClass().getName(), this.f9861oOOoooOOoo, this._locale, this._lenient);
    }

    public C4760O0OooO0Ooo(TimeZone timeZone, Locale locale, Boolean bool, boolean z) {
        this.f9861oOOoooOOoo = timeZone;
        this._locale = locale;
        this._lenient = bool;
        this._tzSerializedWithColon = z;
    }

    @Override // java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        try {
            return m8150O0OooO0Ooo(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
