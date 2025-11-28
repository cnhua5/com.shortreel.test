package com.kuaishou.weapon.p0;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import androidx.camera.video.AudioStats;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes3.dex */
public class bm {
    public static int a(Context context) {
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            if (sensorManager != null) {
                List<Sensor> sensorList = sensorManager.getSensorList(-1);
                if (sensorList.size() > 0) {
                    ListIterator<Sensor> listIterator = sensorList.listIterator();
                    while (listIterator.hasNext()) {
                        if (listIterator.next().getType() == 9) {
                            return 0;
                        }
                    }
                    return 1;
                }
            }
        } catch (Exception unused) {
        }
        return 0;
    }

    public static long b() throws IOException {
        BufferedReader bufferedReader;
        long j;
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(Runtime.getRuntime().exec("cat /proc/uptime").getInputStream());
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream2));
                double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        String[] strArrSplit = a(line).split(";");
                        if (strArrSplit != null && strArrSplit.length != 0) {
                            dDoubleValue = Double.valueOf(strArrSplit[0]).doubleValue();
                        }
                    } catch (Throwable unused) {
                        dataInputStream = dataInputStream2;
                        if (dataInputStream != null) {
                            try {
                                dataInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        j = -1;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return j;
                    }
                }
                System.currentTimeMillis();
                j = (long) (dDoubleValue * 1000.0d);
                try {
                    dataInputStream2.close();
                } catch (IOException unused3) {
                }
            } catch (Throwable unused4) {
                bufferedReader = null;
            }
        } catch (Throwable unused5) {
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused6) {
        }
        return j;
    }

    public static long a() throws IOException {
        BufferedReader bufferedReader;
        long jCurrentTimeMillis;
        DataInputStream dataInputStream = null;
        try {
            DataInputStream dataInputStream2 = new DataInputStream(Runtime.getRuntime().exec("cat /proc/uptime").getInputStream());
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream2));
                double dDoubleValue = AudioStats.AUDIO_AMPLITUDE_NONE;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        String[] strArrSplit = a(line).split(";");
                        if (strArrSplit != null && strArrSplit.length != 0) {
                            dDoubleValue = Double.valueOf(strArrSplit[0]).doubleValue();
                        }
                    } catch (Throwable unused) {
                        dataInputStream = dataInputStream2;
                        if (dataInputStream != null) {
                            try {
                                dataInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        jCurrentTimeMillis = -1;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return jCurrentTimeMillis;
                    }
                }
                jCurrentTimeMillis = System.currentTimeMillis() - ((long) (dDoubleValue * 1000.0d));
                try {
                    dataInputStream2.close();
                } catch (IOException unused3) {
                }
            } catch (Throwable unused4) {
                bufferedReader = null;
            }
        } catch (Throwable unused5) {
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
        } catch (IOException unused6) {
        }
        return jCurrentTimeMillis;
    }

    public static String a(String str) {
        try {
            return str.replace("      ", ";").replace("     ", ";").replace("    ", ";").replace("   ", ";").replace("  ", ";").replace(" ", ";");
        } catch (Throwable unused) {
            return null;
        }
    }
}
