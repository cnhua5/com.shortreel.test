package androidx.media3.exoplayer.audio;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.audio.AudioManagerCompat;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.collect.AbstractC5188Oo0OoOo0Oo;
import com.google.common.collect.AbstractC5192Oo0oOOo0oO;
import com.google.common.collect.AbstractC5226o0O0oo0O0o;
import com.google.common.collect.Oo00oOo00o;
import com.google.common.primitives.O00ooO00oo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes.dex */
public final class AudioCapabilities {
    static final int DEFAULT_MAX_CHANNEL_COUNT = 10;
    static final int DEFAULT_SAMPLE_RATE_HZ = 48000;
    private static final String EXTERNAL_SURROUND_SOUND_KEY = "external_surround_sound_enabled";
    private static final String FORCE_EXTERNAL_SURROUND_SOUND_KEY = "use_external_surround_sound_flag";
    private final SparseArray<AudioProfile> encodingToAudioProfile;
    private final int maxChannelCount;
    public static final AudioCapabilities DEFAULT_AUDIO_CAPABILITIES = new AudioCapabilities(Oo00oOo00o.m10883OOOoOOOo(AudioProfile.DEFAULT_AUDIO_PROFILE));
    private static final Oo00oOo00o EXTERNAL_SURROUND_SOUND_ENCODINGS = Oo00oOo00o.m10885OOoOOOoO(2, 5, 6);
    static final AbstractC5188Oo0OoOo0Oo ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS = new AbstractC5188Oo0OoOo0Oo.oOooOoOooO().m10923O00ooO00oo(5, 6).m10923O00ooO00oo(17, 6).m10923O00ooO00oo(7, 6).m10923O00ooO00oo(30, 10).m10923O00ooO00oo(18, 6).m10923O00ooO00oo(6, 8).m10923O00ooO00oo(8, 8).m10923O00ooO00oo(14, 8).m10928oOoOoOoO();

    public static final class Api23 {
        private Api23() {
        }

        private static AbstractC5192Oo0oOOo0oO getAllBluetoothDeviceTypes() {
            AbstractC5192Oo0oOOo0oO.oOooOoOooO ooooooooooM10959O0OooO0Ooo = new AbstractC5192Oo0oOOo0oO.oOooOoOooO().m10959O0OooO0Ooo(8, 7);
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                ooooooooooM10959O0OooO0Ooo.m10959O0OooO0Ooo(26, 27);
            }
            if (i >= 33) {
                ooooooooooM10959O0OooO0Ooo.mo10872oOooOoOooO(30);
            }
            return ooooooooooM10959O0OooO0Ooo.m10962O0o0oO0o0o();
        }

        public static boolean isBluetoothConnected(AudioManager audioManager, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
            AudioDeviceInfo[] devices = audioDeviceInfoApi23 == null ? ((AudioManager) Assertions.checkNotNull(audioManager)).getDevices(2) : new AudioDeviceInfo[]{audioDeviceInfoApi23.audioDeviceInfo};
            AbstractC5192Oo0oOOo0oO allBluetoothDeviceTypes = getAllBluetoothDeviceTypes();
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                if (allBluetoothDeviceTypes.contains(Integer.valueOf(audioDeviceInfo.getType()))) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class Api29 {
        private Api29() {
        }

        public static Oo00oOo00o getDirectPlaybackSupportedEncodings(AudioAttributes audioAttributes) {
            Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
            AbstractC5226o0O0oo0O0o it = AudioCapabilities.ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS.keySet().iterator();
            while (it.hasNext()) {
                Integer num = (Integer) it.next();
                int iIntValue = num.intValue();
                if (Build.VERSION.SDK_INT >= Util.getApiLevelThatAudioFormatIntroducedAudioEncoding(iIntValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(iIntValue).setSampleRate(48000).build(), audioAttributes.getAudioAttributesV21().audioAttributes)) {
                    c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(num);
                }
            }
            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(2);
            return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
        }

        public static int getMaxSupportedChannelCountForPassthrough(int i, int i2, AudioAttributes audioAttributes) {
            for (int i3 = 10; i3 > 0; i3--) {
                int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i3);
                if (audioTrackChannelConfig != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i).setSampleRate(i2).setChannelMask(audioTrackChannelConfig).build(), audioAttributes.getAudioAttributesV21().audioAttributes)) {
                    return i3;
                }
            }
            return 0;
        }
    }

    public static final class Api33 {
        private Api33() {
        }

        public static AudioCapabilities getCapabilitiesInternalForDirectPlayback(AudioManager audioManager, AudioAttributes audioAttributes) {
            return new AudioCapabilities(AudioCapabilities.getAudioProfiles(audioManager.getDirectProfilesForAttributes(audioAttributes.getAudioAttributesV21().audioAttributes)));
        }

        public static AudioDeviceInfoApi23 getDefaultRoutedDeviceForAttributes(AudioManager audioManager, AudioAttributes audioAttributes) {
            List<AudioDeviceInfo> audioDevicesForAttributes = ((AudioManager) Assertions.checkNotNull(audioManager)).getAudioDevicesForAttributes(audioAttributes.getAudioAttributesV21().audioAttributes);
            if (audioDevicesForAttributes.isEmpty()) {
                return null;
            }
            return new AudioDeviceInfoApi23(audioDevicesForAttributes.get(0));
        }
    }

    private static boolean deviceMaySetExternalSurroundSoundGlobalSetting() {
        String str = Build.MANUFACTURER;
        return str.equals("Amazon") || str.equals("Xiaomi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Oo00oOo00o getAudioProfiles(List<android.media.AudioProfile> list) {
        HashMap map = new HashMap();
        map.put(2, new HashSet(O00ooO00oo.m11181oOoOoOoO(12)));
        for (int i = 0; i < list.size(); i++) {
            android.media.AudioProfile audioProfileM5324oOooOoOooO = C2099oOooOoOooO.m5324oOooOoOooO(list.get(i));
            if (audioProfileM5324oOooOoOooO.getEncapsulationType() != 1) {
                int format = audioProfileM5324oOooOoOooO.getFormat();
                if (Util.isEncodingLinearPcm(format) || ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS.containsKey(Integer.valueOf(format))) {
                    if (map.containsKey(Integer.valueOf(format))) {
                        ((Set) Assertions.checkNotNull((Set) map.get(Integer.valueOf(format)))).addAll(O00ooO00oo.m11181oOoOoOoO(audioProfileM5324oOooOoOooO.getChannelMasks()));
                    } else {
                        map.put(Integer.valueOf(format), new HashSet(O00ooO00oo.m11181oOoOoOoO(audioProfileM5324oOooOoOooO.getChannelMasks())));
                    }
                }
            }
        }
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        for (Map.Entry entry : map.entrySet()) {
            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(new AudioProfile(((Integer) entry.getKey()).intValue(), (Set<Integer>) entry.getValue()));
        }
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }

    @Deprecated
    public static AudioCapabilities getCapabilities(Context context) {
        return getCapabilities(context, AudioAttributes.DEFAULT, null);
    }

    public static AudioCapabilities getCapabilitiesInternal(Context context, AudioAttributes audioAttributes, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
        return getCapabilitiesInternal(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), audioAttributes, audioDeviceInfoApi23);
    }

    private static int getChannelConfigForPassthrough(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 <= 28) {
            if (i == 7) {
                i = 8;
            } else if (i == 3 || i == 4 || i == 5) {
                i = 6;
            }
        }
        if (i2 <= 26 && "fugu".equals(Build.DEVICE) && i == 1) {
            i = 2;
        }
        return Util.getAudioTrackChannelConfig(i);
    }

    public static Uri getExternalSurroundSoundGlobalSettingUri() {
        if (deviceMaySetExternalSurroundSoundGlobalSetting()) {
            return Settings.Global.getUriFor(EXTERNAL_SURROUND_SOUND_KEY);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioCapabilities)) {
            return false;
        }
        AudioCapabilities audioCapabilities = (AudioCapabilities) obj;
        return Util.contentEquals(this.encodingToAudioProfile, audioCapabilities.encodingToAudioProfile) && this.maxChannelCount == audioCapabilities.maxChannelCount;
    }

    @Deprecated
    public Pair<Integer, Integer> getEncodingAndChannelConfigForPassthrough(Format format) {
        return getEncodingAndChannelConfigForPassthrough(format, AudioAttributes.DEFAULT);
    }

    public int getMaxChannelCount() {
        return this.maxChannelCount;
    }

    public int hashCode() {
        return this.maxChannelCount + (Util.contentHashCode(this.encodingToAudioProfile) * 31);
    }

    @Deprecated
    public boolean isPassthroughPlaybackSupported(Format format) {
        return isPassthroughPlaybackSupported(format, AudioAttributes.DEFAULT);
    }

    public boolean supportsEncoding(int i) {
        return Util.contains(this.encodingToAudioProfile, i);
    }

    public String toString() {
        return "AudioCapabilities[maxChannelCount=" + this.maxChannelCount + ", audioProfiles=" + this.encodingToAudioProfile + "]";
    }

    @Deprecated
    public AudioCapabilities(int[] iArr, int i) {
        this(getAudioProfiles(iArr, i));
    }

    public static AudioCapabilities getCapabilities(Context context, AudioAttributes audioAttributes, AudioDeviceInfo audioDeviceInfo) {
        return getCapabilitiesInternal(context, audioAttributes, audioDeviceInfo != null ? new AudioDeviceInfoApi23(audioDeviceInfo) : null);
    }

    public Pair<Integer, Integer> getEncodingAndChannelConfigForPassthrough(Format format, AudioAttributes audioAttributes) {
        int encoding = MimeTypes.getEncoding((String) Assertions.checkNotNull(format.sampleMimeType), format.codecs);
        if (!ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS.containsKey(Integer.valueOf(encoding))) {
            return null;
        }
        if (encoding == 18 && !supportsEncoding(18)) {
            encoding = 6;
        } else if ((encoding == 8 && !supportsEncoding(8)) || (encoding == 30 && !supportsEncoding(30))) {
            encoding = 7;
        }
        if (!supportsEncoding(encoding)) {
            return null;
        }
        AudioProfile audioProfile = (AudioProfile) Assertions.checkNotNull(this.encodingToAudioProfile.get(encoding));
        int maxSupportedChannelCountForPassthrough = format.channelCount;
        if (maxSupportedChannelCountForPassthrough == -1 || encoding == 18) {
            int i = format.sampleRate;
            if (i == -1) {
                i = 48000;
            }
            maxSupportedChannelCountForPassthrough = audioProfile.getMaxSupportedChannelCountForPassthrough(i, audioAttributes);
        } else if (!format.sampleMimeType.equals(MimeTypes.AUDIO_DTS_X) || Build.VERSION.SDK_INT >= 33) {
            if (!audioProfile.supportsChannelCount(maxSupportedChannelCountForPassthrough)) {
                return null;
            }
        } else if (maxSupportedChannelCountForPassthrough > 10) {
            return null;
        }
        int channelConfigForPassthrough = getChannelConfigForPassthrough(maxSupportedChannelCountForPassthrough);
        if (channelConfigForPassthrough == 0) {
            return null;
        }
        return Pair.create(Integer.valueOf(encoding), Integer.valueOf(channelConfigForPassthrough));
    }

    public boolean isPassthroughPlaybackSupported(Format format, AudioAttributes audioAttributes) {
        return getEncodingAndChannelConfigForPassthrough(format, audioAttributes) != null;
    }

    private AudioCapabilities(List<AudioProfile> list) {
        this.encodingToAudioProfile = new SparseArray<>();
        for (int i = 0; i < list.size(); i++) {
            AudioProfile audioProfile = list.get(i);
            this.encodingToAudioProfile.put(audioProfile.encoding, audioProfile);
        }
        int iMax = 0;
        for (int i2 = 0; i2 < this.encodingToAudioProfile.size(); i2++) {
            iMax = Math.max(iMax, this.encodingToAudioProfile.valueAt(i2).maxChannelCount);
        }
        this.maxChannelCount = iMax;
    }

    public static AudioCapabilities getCapabilitiesInternal(Context context, Intent intent, AudioAttributes audioAttributes, AudioDeviceInfoApi23 audioDeviceInfoApi23) {
        AudioManager audioManager = AudioManagerCompat.getAudioManager(context);
        if (audioDeviceInfoApi23 == null) {
            audioDeviceInfoApi23 = Build.VERSION.SDK_INT >= 33 ? Api33.getDefaultRoutedDeviceForAttributes(audioManager, audioAttributes) : null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && (Util.isTv(context) || Util.isAutomotive(context))) {
            return Api33.getCapabilitiesInternalForDirectPlayback(audioManager, audioAttributes);
        }
        if (Api23.isBluetoothConnected(audioManager, audioDeviceInfoApi23)) {
            return DEFAULT_AUDIO_CAPABILITIES;
        }
        AbstractC5192Oo0oOOo0oO.oOooOoOooO oooooooooo = new AbstractC5192Oo0oOOo0oO.oOooOoOooO();
        oooooooooo.mo10872oOooOoOooO(2);
        if (i >= 29 && (Util.isTv(context) || Util.isAutomotive(context))) {
            oooooooooo.m10960O0o00O0o00(Api29.getDirectPlaybackSupportedEncodings(audioAttributes));
            return new AudioCapabilities(getAudioProfiles(O00ooO00oo.m11176O0o0oO0o0o(oooooooooo.m10962O0o0oO0o0o()), 10));
        }
        ContentResolver contentResolver = context.getContentResolver();
        boolean z = Settings.Global.getInt(contentResolver, FORCE_EXTERNAL_SURROUND_SOUND_KEY, 0) == 1;
        if ((z || deviceMaySetExternalSurroundSoundGlobalSetting()) && Settings.Global.getInt(contentResolver, EXTERNAL_SURROUND_SOUND_KEY, 0) == 1) {
            oooooooooo.m10960O0o00O0o00(EXTERNAL_SURROUND_SOUND_ENCODINGS);
        }
        if (intent != null && !z && intent.getIntExtra("android.media.extra.AUDIO_PLUG_STATE", 0) == 1) {
            int[] intArrayExtra = intent.getIntArrayExtra("android.media.extra.ENCODINGS");
            if (intArrayExtra != null) {
                oooooooooo.m10960O0o00O0o00(O00ooO00oo.m11181oOoOoOoO(intArrayExtra));
            }
            return new AudioCapabilities(getAudioProfiles(O00ooO00oo.m11176O0o0oO0o0o(oooooooooo.m10962O0o0oO0o0o()), intent.getIntExtra("android.media.extra.MAX_CHANNEL_COUNT", 10)));
        }
        return new AudioCapabilities(getAudioProfiles(O00ooO00oo.m11176O0o0oO0o0o(oooooooooo.m10962O0o0oO0o0o()), 10));
    }

    public static final class AudioProfile {
        public static final AudioProfile DEFAULT_AUDIO_PROFILE;
        private final AbstractC5192Oo0oOOo0oO channelMasks;
        public final int encoding;
        public final int maxChannelCount;

        static {
            DEFAULT_AUDIO_PROFILE = Build.VERSION.SDK_INT >= 33 ? new AudioProfile(2, getAllChannelMasksForMaxChannelCount(10)) : new AudioProfile(2, 10);
        }

        public AudioProfile(int i, Set<Integer> set) {
            this.encoding = i;
            AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oOM10947O0o0OO0o0O = AbstractC5192Oo0oOOo0oO.m10947O0o0OO0o0O(set);
            this.channelMasks = abstractC5192Oo0oOOo0oOM10947O0o0OO0o0O;
            AbstractC5226o0O0oo0O0o it = abstractC5192Oo0oOOo0oOM10947O0o0OO0o0O.iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
            }
            this.maxChannelCount = iMax;
        }

        private static AbstractC5192Oo0oOOo0oO getAllChannelMasksForMaxChannelCount(int i) {
            AbstractC5192Oo0oOOo0oO.oOooOoOooO oooooooooo = new AbstractC5192Oo0oOOo0oO.oOooOoOooO();
            for (int i2 = 1; i2 <= i; i2++) {
                oooooooooo.mo10872oOooOoOooO(Integer.valueOf(Util.getAudioTrackChannelConfig(i2)));
            }
            return oooooooooo.m10962O0o0oO0o0o();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioProfile)) {
                return false;
            }
            AudioProfile audioProfile = (AudioProfile) obj;
            return this.encoding == audioProfile.encoding && this.maxChannelCount == audioProfile.maxChannelCount && Objects.equals(this.channelMasks, audioProfile.channelMasks);
        }

        public int getMaxSupportedChannelCountForPassthrough(int i, AudioAttributes audioAttributes) {
            return this.channelMasks != null ? this.maxChannelCount : Build.VERSION.SDK_INT >= 29 ? Api29.getMaxSupportedChannelCountForPassthrough(this.encoding, i, audioAttributes) : ((Integer) Assertions.checkNotNull((Integer) AudioCapabilities.ALL_SURROUND_ENCODINGS_AND_MAX_CHANNELS.getOrDefault(Integer.valueOf(this.encoding), 0))).intValue();
        }

        public int hashCode() {
            int i = ((this.encoding * 31) + this.maxChannelCount) * 31;
            AbstractC5192Oo0oOOo0oO abstractC5192Oo0oOOo0oO = this.channelMasks;
            return i + (abstractC5192Oo0oOOo0oO == null ? 0 : abstractC5192Oo0oOOo0oO.hashCode());
        }

        public boolean supportsChannelCount(int i) {
            if (this.channelMasks == null) {
                return i <= this.maxChannelCount;
            }
            int audioTrackChannelConfig = Util.getAudioTrackChannelConfig(i);
            if (audioTrackChannelConfig == 0) {
                return false;
            }
            return this.channelMasks.contains(Integer.valueOf(audioTrackChannelConfig));
        }

        public String toString() {
            return "AudioProfile[format=" + this.encoding + ", maxChannelCount=" + this.maxChannelCount + ", channelMasks=" + this.channelMasks + "]";
        }

        public AudioProfile(int i, int i2) {
            this.encoding = i;
            this.maxChannelCount = i2;
            this.channelMasks = null;
        }
    }

    private static Oo00oOo00o getAudioProfiles(int[] iArr, int i) {
        Oo00oOo00o.C5186oOooOoOooO c5186oOooOoOooOM10875O0OooO0Ooo = Oo00oOo00o.m10875O0OooO0Ooo();
        if (iArr == null) {
            iArr = new int[0];
        }
        for (int i2 : iArr) {
            c5186oOooOoOooOM10875O0OooO0Ooo.mo10872oOooOoOooO(new AudioProfile(i2, i));
        }
        return c5186oOooOoOooOM10875O0OooO0Ooo.m10898O0o0oO0o0o();
    }
}
