package androidx.media3.extractor.metadata.flac;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.AbstractC5168oOoOoOoO;
import com.google.common.primitives.O00ooO00oo;
import com.ss.ttvideoengine.TTVideoEngineInterface;

@UnstableApi
@Deprecated
/* loaded from: classes3.dex */
public class VorbisComment implements Metadata.Entry {
    public final String key;
    public final String value;

    public VorbisComment(String str, String str2) {
        this.key = AbstractC5168oOoOoOoO.m10736O00ooO00oo(str);
        this.value = str2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.key.equals(vorbisComment.key) && this.value.equals(vorbisComment.value)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + this.key.hashCode()) * 31) + this.value.hashCode();
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str = this.key;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numM11178O0oOOO0oOO = O00ooO00oo.m11178O0oOOO0oOO(this.value);
                if (numM11178O0oOOO0oOO != null) {
                    builder.setTotalTrackCount(numM11178O0oOOO0oOO);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numM11178O0oOOO0oOO2 = O00ooO00oo.m11178O0oOOO0oOO(this.value);
                if (numM11178O0oOOO0oOO2 != null) {
                    builder.setTotalDiscCount(numM11178O0oOOO0oOO2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numM11178O0oOOO0oOO3 = O00ooO00oo.m11178O0oOOO0oOO(this.value);
                if (numM11178O0oOOO0oOO3 != null) {
                    builder.setTrackNumber(numM11178O0oOOO0oOO3);
                    break;
                }
                break;
            case "ALBUM":
                builder.setAlbumTitle(this.value);
                break;
            case "GENRE":
                builder.setGenre(this.value);
                break;
            case "TITLE":
                builder.setTitle(this.value);
                break;
            case "DESCRIPTION":
                builder.setDescription(this.value);
                break;
            case "DISCNUMBER":
                Integer numM11178O0oOOO0oOO4 = O00ooO00oo.m11178O0oOOO0oOO(this.value);
                if (numM11178O0oOOO0oOO4 != null) {
                    builder.setDiscNumber(numM11178O0oOOO0oOO4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                builder.setAlbumArtist(this.value);
                break;
            case "ARTIST":
                builder.setArtist(this.value);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.key + "=" + this.value;
    }
}
