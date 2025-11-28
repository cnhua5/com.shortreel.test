package com.tramini.plugin.o.om;

import android.net.Uri;
import android.text.TextUtils;
import com.unity3d.services.core.fid.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public class om {

    public interface n {
        o m(Object obj);

        boolean o(Object obj);
    }

    public static void m(Class cls, List<Method> list) {
        if (cls != null) {
            try {
                if (cls.getName().equals(Object.class.getName())) {
                    return;
                }
                Method[] declaredMethods = cls.getDeclaredMethods();
                if (declaredMethods != null && declaredMethods.length > 0) {
                    list.addAll(Arrays.asList(declaredMethods));
                }
                m(cls.getSuperclass(), list);
            } catch (Throwable unused) {
            }
        }
    }

    public static String n(String str) throws IOException {
        Properties properties = new Properties();
        try {
            properties.load(new StringReader("unicodedString=".concat(String.valueOf(str))));
        } catch (IOException unused) {
        }
        return properties.getProperty("unicodedString");
    }

    private static String o0(String str, String str2) {
        return m(str, str2, 1);
    }

    public static class m {
        private static String m(String str, String str2) {
            return om.n(str, str2 + ".*?\\>(.*?)(</span>|</div>)");
        }

        private static String n(String str, String str2) {
            return om.m(str, "<(img|IMG).*?" + str2 + "(.*?)(/>|></img>|>)", 2);
        }

        private static String o(String str) {
            return om.m(str, "(src|SRC)=(\"|')(.*?)(\"|')", 3);
        }

        private static String o0(String str, String str2) {
            return om.m(str, "(" + str2 + ")(http.*?)(" + str2 + ")", 2);
        }

        private static String om(String str, String str2) {
            Matcher matcher = Pattern.compile(str2, 34).matcher(str);
            return matcher.find() ? matcher.group(1) : "";
        }

        private static String on(String str, String str2) {
            return om.n(str, "'" + str2 + "'\\s*:\\s*'(.*?)'");
        }

        private static String oo(String str, String str2) {
            return om.m(str, str2 + "=(\"|')(.*?)(\"|')", 2);
        }

        public static String o(String str, String str2) {
            for (String str3 : str2.split(",")) {
                str = om.n(str, str3.replaceAll("#01;", ","));
            }
            return !TextUtils.isEmpty(str) ? str : "";
        }
    }

    public static void o(Class cls, List<Field> list) {
        if (cls != null) {
            try {
                if (cls.getName().equals(Object.class.getName())) {
                    return;
                }
                Field[] declaredFields = cls.getDeclaredFields();
                if (declaredFields != null && declaredFields.length > 0) {
                    list.addAll(Arrays.asList(declaredFields));
                }
                o(cls.getSuperclass(), list);
            } catch (Throwable unused) {
            }
        }
    }

    public static String o0(String str) {
        try {
            return URLDecoder.decode(str.replaceAll("%(?![0-9a-fA-F]{2})", "%25"), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return str;
        }
    }

    public static class o {
        public static final int m = 0;
        public static final int n = 1;
        public static final int o = -1;
        public int o0;
        public Object oo;

        public static o m(Object obj) {
            o oVar = new o();
            oVar.o0 = -1;
            oVar.oo = obj;
            return oVar;
        }

        public static o o(Object obj) {
            o oVar = new o();
            oVar.o0 = 1;
            oVar.oo = obj;
            return oVar;
        }

        public static o o() {
            o oVar = new o();
            oVar.o0 = 0;
            return oVar;
        }
    }

    public static Object m(String str, String str2) {
        try {
            return Class.forName(str).getMethod(str2, null).invoke(null, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ String n(String str, String str2) {
        return m(str, str2, 1);
    }

    public static Object o(String str, String str2) {
        try {
            Object objInvoke = Class.forName(str).getMethod(Constants.GET_INSTANCE, null).invoke(null, null);
            Field[] declaredFields = objInvoke.getClass().getDeclaredFields();
            if (declaredFields != null) {
                for (Field field : declaredFields) {
                    field.setAccessible(true);
                    if (field.get(objInvoke) instanceof Map) {
                        Map map = (Map) field.get(objInvoke);
                        if (map == null) {
                            return null;
                        }
                        Object obj = map.get(str2);
                        if (obj instanceof WeakReference) {
                            return ((WeakReference) obj).get();
                        }
                        return map.get(str2);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Object m(Object obj, String str) {
        try {
            Field declaredField = obj.getClass().getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static class o0 {
        public static final String o = "<!\\[CDATA\\[(.*?)\\]\\]>";

        public static String m(String str, String str2) {
            try {
                String strN = om.n(str, "<" + str2 + ">(.*?)</" + str2 + ">");
                if (TextUtils.isEmpty(strN)) {
                    return "";
                }
                String[] strArrSplit = strN.split(":");
                return String.valueOf(Integer.parseInt(strArrSplit[2].substring(0, 2)) + (Integer.parseInt(strArrSplit[1].substring(0, 2)) * 60) + (Integer.parseInt(strArrSplit[0].substring(0, 2)) * com.thinkup.expressad.om.o.m.mmm0));
            } catch (Throwable unused) {
                return "";
            }
        }

        private static String n(String str, String str2) {
            return om.n(str, "<" + str2 + ".*?>(.*?)</" + str2 + ">");
        }

        public static String o(String str, String str2) {
            for (String str3 : str2.split(",")) {
                if (str3.contains("#")) {
                    String[] strArrSplit = str3.split("#");
                    String str4 = strArrSplit[0];
                    str = om.n(str, ".*<" + str4 + ".*?>(.*?" + strArrSplit[1] + ".*?)</" + str4 + ">");
                } else {
                    str = om.n(str, "<" + str3 + ".*?>(.*?)</" + str3 + ">");
                }
            }
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            String strN = om.n(str, o);
            return !TextUtils.isEmpty(strN) ? strN : str;
        }

        private static String o0(String str, String str2) {
            String strN = om.n(str, str2 + "=\"(.*?)\"");
            return !TextUtils.isEmpty(strN) ? strN.replace("\"", "") : "";
        }

        private static String o(String str, String str2, String str3) {
            return om.n(str, ".*<" + str2 + ".*?>(.*?" + str3 + ".*?)</" + str2 + ">");
        }

        private static String o(String str) {
            return om.n(str, o);
        }
    }

    public static String m(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            String queryParameter = Uri.parse(str).getQueryParameter("adurl");
            if (TextUtils.isEmpty(queryParameter)) {
                return "";
            }
            return o(queryParameter);
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String m(final String str, final String str2, final int i) {
        final ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2);
        final String[] strArr = new String[1];
        executorServiceNewFixedThreadPool.submit(new Runnable() { // from class: com.tramini.plugin.o.om.om.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    Matcher matcher = Pattern.compile(str2, 34).matcher(new com.tramini.plugin.o.m0.o.o(str));
                    if (matcher.find()) {
                        strArr[0] = matcher.group(i);
                    }
                } catch (Throwable unused) {
                }
                try {
                    synchronized (executorServiceNewFixedThreadPool) {
                        executorServiceNewFixedThreadPool.notifyAll();
                    }
                } catch (Throwable unused2) {
                }
            }
        });
        try {
            synchronized (executorServiceNewFixedThreadPool) {
                executorServiceNewFixedThreadPool.wait(500L);
            }
            executorServiceNewFixedThreadPool.shutdown();
            String str3 = strArr[0];
            return str3 != null ? str3 : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static Object o(Object obj, String str) {
        try {
            return obj.getClass().getMethod(str, null).invoke(obj, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Object o(Object obj, String str, StringBuffer stringBuffer, n nVar) {
        Object obj2;
        Object objO;
        Object objO2;
        if (nVar != null && obj != null && obj.getClass().getName().startsWith(str)) {
            stringBuffer.append(obj.getClass().getName() + ",");
            try {
                ArrayList<Field> arrayList = new ArrayList();
                for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                    arrayList.addAll(Arrays.asList(superclass.getDeclaredFields()));
                }
                if (arrayList.size() != 0) {
                    for (Field field : arrayList) {
                        field.setAccessible(true);
                        Object obj3 = field.get(obj);
                        if (obj3 != null) {
                            if (nVar.o(obj3)) {
                                o oVarM = nVar.m(obj3);
                                int i = oVarM.o0;
                                if (i == 0) {
                                    continue;
                                } else {
                                    if (i == 1) {
                                        return oVarM.oo;
                                    }
                                    if (i == -1 && (obj2 = oVarM.oo) != null && !stringBuffer.toString().contains(obj2.getClass().getName()) && (objO = o(obj2, str, stringBuffer, nVar)) != null) {
                                        return objO;
                                    }
                                }
                            } else if (!stringBuffer.toString().contains(obj3.getClass().getName()) && (objO2 = o(obj3, str, stringBuffer, nVar)) != null) {
                                return objO2;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static String o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return Uri.parse(str).getQueryParameter("id");
        } catch (Throwable unused) {
            return "";
        }
    }
}
