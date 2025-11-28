package com.ss.ttvideoengine.selector.shift;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import com.ss.ttvideoengine.model.IVideoInfo;
import com.ss.ttvideoengine.selector.SelectedInfo;
import com.ss.ttvideoengine.selector.Selector;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes7.dex */
public class SpeedShiftSelector implements Selector {
    public static final int PARAMS_NETWORK_SPEED = 1;
    protected IAutoBitrateSet autoBitrateSet;
    protected List<? extends IBandwidthSet> bandwidthSets;
    protected final IGearConfig gearConfig;
    protected List<? extends IGearSet> gearSets;
    private Shift[] mShifts;

    public static class Params {
        private double mSpeed;

        public Map<Integer, Object> build() {
            HashMap map = new HashMap();
            map.put(1, Double.valueOf(this.mSpeed));
            return map;
        }

        public Params speed(double d) {
            this.mSpeed = d;
            return this;
        }
    }

    public SpeedShiftSelector(SpeedShiftConfig speedShiftConfig) {
        if (speedShiftConfig != null) {
            this.gearConfig = speedShiftConfig.getIGearConfig();
            this.gearSets = speedShiftConfig.getIGearSets();
            this.bandwidthSets = speedShiftConfig.getIBandwidthSets();
            this.autoBitrateSet = speedShiftConfig.getIAutoBitrateSet();
        } else {
            this.gearConfig = null;
        }
        initShifts(this.gearSets);
    }

    private BitrateInfo calculateBitrateInfoByAutoBitrateSet(double d) {
        IAutoBitrateSet iAutoBitrateSet;
        if (d <= AudioStats.AUDIO_AMPLITUDE_NONE || (iAutoBitrateSet = this.autoBitrateSet) == null) {
            return null;
        }
        return new BitrateInfo(Math.max((iAutoBitrateSet.getFirstParam() * d * d * d) + (this.autoBitrateSet.getSecondParam() * d * d) + (this.autoBitrateSet.getThirdParam() * d) + this.autoBitrateSet.getFourthParam(), this.autoBitrateSet.getMinBitrate()), true);
    }

    private BitrateInfo calculateBitrateInfoByBandwidthSet(double d) {
        List<? extends IBandwidthSet> list;
        IBandwidthSet next;
        if (d <= AudioStats.AUDIO_AMPLITUDE_NONE || (list = this.bandwidthSets) == null || list.size() == 0) {
            return null;
        }
        Iterator<? extends IBandwidthSet> it = this.bandwidthSets.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next != null && d <= next.getSpeed()) {
                break;
            }
        }
        if (next == null) {
            List<? extends IBandwidthSet> list2 = this.bandwidthSets;
            next = list2.get(list2.size() - 1);
        }
        if (next == null) {
            return null;
        }
        return new BitrateInfo(next.getBitrate(), true);
    }

    private BitrateInfo calculateBitrateInfoByGearSet(double d) {
        Shift[] shiftArr;
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE && (shiftArr = this.mShifts) != null) {
            double d2 = Double.MAX_VALUE;
            Shift shift = null;
            for (Shift shift2 : shiftArr) {
                double dAbs = Math.abs(shift2.getMedianThreshold() - d);
                if (dAbs < d2) {
                    shift = shift2;
                    d2 = dAbs;
                }
            }
            if (shift != null) {
                return new BitrateInfo(shift.mRate, false);
            }
        }
        return null;
    }

    @Nullable
    private <T extends IVideoInfo> T findBitRate(BitrateInfo bitrateInfo, List<T> list) throws BitrateNotMatchException {
        if (bitrateInfo == null) {
            if (this.gearConfig != null) {
                return (T) getDefaultBitrate(list);
            }
            throw new BitrateNotMatchException(6, "gear config is null");
        }
        List<T> listFilter = filter(list);
        if (listFilter == null || listFilter.isEmpty()) {
            throw new BitrateNotMatchException(5, "Intersection bitrate list is empty.");
        }
        return bitrateInfo.maxBitrate ? (T) findMaxBitrate(bitrateInfo.bitrate, listFilter) : (T) findNearestBitrate(bitrateInfo.bitrate, listFilter);
    }

    @Nullable
    private <T extends IVideoInfo> T findMaxBitrate(double d, List<T> list) {
        T t = null;
        if (list != null) {
            for (T t2 : list) {
                if (t != null) {
                    if (t.getValueInt(3) > d) {
                        if (t2.getValueInt(3) < t.getValueInt(3)) {
                        }
                    } else if (d < t2.getValueInt(3) || t2.getValueInt(3) < t.getValueInt(3)) {
                    }
                }
                t = t2;
            }
        }
        return t;
    }

    @Nullable
    private <T extends IVideoInfo> T findNearestBitrate(double d, List<T> list) {
        T t = null;
        if (list != null) {
            for (T t2 : list) {
                if (t == null || Math.abs(t2.getValueInt(3) - d) < Math.abs(t.getValueInt(3) - d)) {
                    t = t2;
                }
            }
        }
        return t;
    }

    private void initShifts(List<? extends IGearSet> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.mShifts = new Shift[list.size()];
        for (int i = 0; i < list.size(); i++) {
            IGearSet iGearSet = list.get(i);
            this.mShifts[i] = new Shift(iGearSet.getBitRate(), iGearSet.getNetworkLower() * 8000.0d, 8000.0d * iGearSet.getNetworkUpper());
        }
    }

    private SelectedInfo select(List<? extends IVideoInfo> list, Map<Integer, Object> map) throws BitrateNotMatchException {
        double dDoubleValue;
        Error error;
        Object obj;
        if (list == null || list.isEmpty()) {
            return new SelectedInfo(new Error(Error.Selector, Error.VideoInfoEmpty, "bitrate list is empty..."));
        }
        if (map == null || (obj = map.get(1)) == null) {
            dDoubleValue = -1.0d;
        } else {
            try {
                dDoubleValue = ((Double) obj).doubleValue();
            } catch (ClassCastException e) {
                TTVideoEngineLog.e(Selector.TAG, e.getMessage());
            }
        }
        BitrateInfo bitrateInfoCalculateBitrateInfoByAutoBitrateSet = this.autoBitrateSet != null ? calculateBitrateInfoByAutoBitrateSet(dDoubleValue) : this.bandwidthSets != null ? calculateBitrateInfoByBandwidthSet(dDoubleValue) : calculateBitrateInfoByGearSet(dDoubleValue);
        IVideoInfo iVideoInfoFindBitRate = null;
        try {
            error = null;
            iVideoInfoFindBitRate = findBitRate(bitrateInfoCalculateBitrateInfoByAutoBitrateSet, list);
        } catch (BitrateNotMatchException e2) {
            error = new Error(Error.Selector, Error.MissingSelectorConfig, e2.getMessage());
        }
        if (iVideoInfoFindBitRate == null) {
            iVideoInfoFindBitRate = list.get(0);
        }
        SelectedInfo selectedInfo = new SelectedInfo(iVideoInfoFindBitRate, error);
        if (bitrateInfoCalculateBitrateInfoByAutoBitrateSet != null) {
            selectedInfo.setDoubleValue(0, bitrateInfoCalculateBitrateInfoByAutoBitrateSet.bitrate);
        }
        return selectedInfo;
    }

    public <T extends IVideoInfo> List<T> filter(List<T> list) {
        ArrayList arrayList = new ArrayList();
        if (this.gearConfig != null && !list.isEmpty()) {
            Pair<Double, Double> bitrateInterval = this.gearConfig.getBitrateInterval();
            Set<String> gearGroup = this.gearConfig.getGearGroup();
            boolean z = bitrateInterval != null && this.gearConfig.getDefaultBitrate() > AudioStats.AUDIO_AMPLITUDE_NONE;
            for (T t : list) {
                if (z) {
                    double valueInt = t.getValueInt(3);
                    if (valueInt >= ((Double) bitrateInterval.first).doubleValue() && valueInt <= ((Double) bitrateInterval.second).doubleValue()) {
                        arrayList.add(t);
                    }
                } else if (gearGroup != null && gearGroup.contains(t.getValueStr(7))) {
                    arrayList.add(t);
                }
            }
            if (arrayList.isEmpty()) {
                if (z) {
                    T t2 = null;
                    for (T t3 : list) {
                        if (t2 == null || Math.abs(t3.getValueInt(3) - this.gearConfig.getDefaultBitrate()) < Math.abs(t2.getValueInt(3) - this.gearConfig.getDefaultBitrate())) {
                            t2 = t3;
                        }
                    }
                    arrayList.add(t2);
                    return arrayList;
                }
                arrayList.add(list.get(0));
            }
        }
        return arrayList;
    }

    public <T extends IVideoInfo> T getDefaultBitrate(List<T> list) throws BitrateNotMatchException {
        String defaultGearName = this.gearConfig.getDefaultGearName();
        double defaultBitrate = this.gearConfig.getDefaultBitrate();
        if (defaultBitrate > AudioStats.AUDIO_AMPLITUDE_NONE) {
            T t = null;
            double d = Double.MAX_VALUE;
            for (T t2 : list) {
                double dAbs = Math.abs(t2.getValueInt(3) - defaultBitrate);
                if (d > dAbs) {
                    t = t2;
                    d = dAbs;
                }
            }
            return t;
        }
        for (T t3 : list) {
            if (TextUtils.equals(t3.getValueStr(7), defaultGearName)) {
                return t3;
            }
        }
        throw new BitrateNotMatchException(4, "defaultGearName = " + defaultGearName + " bitrates = " + list.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    @Override // com.ss.ttvideoengine.selector.Selector
    @androidx.annotation.NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.ss.ttvideoengine.selector.SelectedInfo select(@androidx.annotation.Nullable com.ss.ttvideoengine.model.IVideoModel r15, @androidx.annotation.Nullable java.util.Map<java.lang.Integer, java.lang.Object> r16) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ttvideoengine.selector.shift.SpeedShiftSelector.select(com.ss.ttvideoengine.model.IVideoModel, java.util.Map):com.ss.ttvideoengine.selector.SelectedInfo");
    }
}
