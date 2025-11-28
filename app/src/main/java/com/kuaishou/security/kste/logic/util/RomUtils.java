package com.kuaishou.security.kste.logic.util;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public class RomUtils {
    public static final String KEY_VERSION_EMUI = "ro.build.version.emui";
    public static final String KEY_VERSION_MIUI = "ro.miui.ui.version.name";
    public static final String KEY_VERSION_ONEPLUS = "ro.product.system.manufacturer";
    public static final String KEY_VERSION_OPPO = "ro.build.version.opporom";
    public static final String KEY_VERSION_SAMSUNG = "ro.product.manufacturer";
    public static final String KEY_VERSION_SMARTISAN = "ro.smartisan.version";
    public static final String KEY_VERSION_VIVO = "ro.vivo.os.version";
    public static final String PATTERN_EMOTIONUI = "EmotionUI";
    public static final String PATTERN_MAGICUI = "MagicUI";
    public static final String ROM_360 = "360";
    public static final String ROM_EMOTION = "EMOTION";
    public static final String ROM_EMUI = "EMUI";
    public static final String ROM_FLYME = "FLYME";
    public static final String ROM_MAGIC = "MAGIC";
    public static final String ROM_MIUI = "MIUI";
    public static final String ROM_ONEPLUS = "OnePlus";
    public static final String ROM_OPPO = "OPPO";
    public static final String ROM_QIKU = "QIKU";
    public static final String ROM_SAMSUNG = "SAMSUNG";
    public static final String ROM_SMARTISAN = "SMARTISAN";
    public static final String ROM_VIVO = "VIVO";
    public static String sName;
    public static String sVersion;

    public class SystemProperties {
        public static String get(String str) throws ClassNotFoundException {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static boolean check(String str) throws ClassNotFoundException {
        if (sName == null) {
            setRomInfo();
        }
        return ((str.equals(ROM_EMOTION) || str.equals(ROM_MAGIC)) ? getRealName(getProp(KEY_VERSION_EMUI)) : sName).equals(str);
    }

    public static void clearCache() {
        sName = null;
    }

    public static String getName() throws ClassNotFoundException {
        if (sName == null) {
            setRomInfo();
        }
        return sName;
    }

    public static String getName2() throws ClassNotFoundException {
        if (sName == null) {
            setRomInfo();
        }
        return getRealName(getProp(KEY_VERSION_EMUI));
    }

    public static String getProp(String str) throws ClassNotFoundException {
        String str2 = SystemProperties.get(str);
        return str2 != null ? str2 : "";
    }

    public static String getRealName(String str) {
        String str2 = sName;
        return str2 == null ? "" : !str2.equals(ROM_EMUI) ? sName : str.contains(PATTERN_EMOTIONUI) ? ROM_EMOTION : str.contains(PATTERN_MAGICUI) ? ROM_MAGIC : sName;
    }

    public static String getVersion() throws ClassNotFoundException {
        if (sVersion == null) {
            setRomInfo();
        }
        return sVersion;
    }

    public static boolean is360() {
        return check(ROM_QIKU) || check(ROM_360);
    }

    public static boolean isEmotion() {
        return check(ROM_EMOTION);
    }

    public static boolean isEmui() {
        return check(ROM_EMUI) || isEmotion() || isMagic();
    }

    public static boolean isFlyme() {
        return check(ROM_FLYME);
    }

    public static boolean isM5() {
        try {
            return Build.MODEL.toUpperCase().contains("M5");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isMagic() {
        return check(ROM_MAGIC);
    }

    public static boolean isMeitu() {
        try {
            return Build.MANUFACTURER.toUpperCase().contains("MEITU");
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean isMiui() {
        return check(ROM_MIUI);
    }

    public static boolean isOnePlus() {
        return check(ROM_ONEPLUS);
    }

    public static boolean isOppo() {
        return check(ROM_OPPO);
    }

    public static boolean isSamsung() {
        return check(ROM_SAMSUNG);
    }

    public static boolean isSmartisan() {
        return check(ROM_SMARTISAN);
    }

    public static boolean isVivo() {
        return check(ROM_VIVO);
    }

    public static void setRomInfo() throws ClassNotFoundException {
        String upperCase;
        String prop = getProp(KEY_VERSION_OPPO);
        sVersion = prop;
        if (TextUtils.isEmpty(prop)) {
            String prop2 = getProp(KEY_VERSION_VIVO);
            sVersion = prop2;
            if (TextUtils.isEmpty(prop2)) {
                String prop3 = getProp(KEY_VERSION_EMUI);
                sVersion = prop3;
                if (TextUtils.isEmpty(prop3)) {
                    String prop4 = getProp(KEY_VERSION_MIUI);
                    sVersion = prop4;
                    if (TextUtils.isEmpty(prop4)) {
                        String prop5 = getProp(KEY_VERSION_ONEPLUS);
                        sVersion = prop5;
                        if (TextUtils.isEmpty(prop5)) {
                            String prop6 = getProp(KEY_VERSION_SMARTISAN);
                            sVersion = prop6;
                            if (!TextUtils.isEmpty(prop6)) {
                                upperCase = ROM_SMARTISAN;
                            } else {
                                if (getProp(KEY_VERSION_SAMSUNG).toUpperCase().contains(ROM_SAMSUNG)) {
                                    sName = ROM_SAMSUNG;
                                    return;
                                }
                                String str = Build.DISPLAY;
                                sVersion = str;
                                if (str.toUpperCase().contains(ROM_FLYME)) {
                                    sName = ROM_FLYME;
                                    return;
                                } else {
                                    sVersion = "unknown";
                                    upperCase = Build.MANUFACTURER.toUpperCase();
                                }
                            }
                        } else {
                            upperCase = ROM_ONEPLUS;
                        }
                    } else {
                        upperCase = ROM_MIUI;
                    }
                } else {
                    upperCase = ROM_EMUI;
                }
            } else {
                upperCase = ROM_VIVO;
            }
        } else {
            upperCase = ROM_OPPO;
        }
        sName = upperCase;
    }
}
