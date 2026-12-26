package androidx.media3.extractor.metadata.flac;

import p_0047.O_0001;
import androidx.annotation.Nullable;
import androidx.media3.common.Format;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.O_0003;
import androidx.media3.common.O_0008;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
@Deprecated
public class VorbisComment implements Metadata.Entry {
    public final String key;
    public final String value;

    public VorbisComment(String str, String str2) {
        this.key = O_0001.O_0038(str);
        this.value = str2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        VorbisComment vorbisComment = (VorbisComment) obj;
        return this.key.equals(vorbisComment.key) && this.value.equals(vorbisComment.value);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final /* synthetic */ byte[] getWrappedMetadataBytes() {
        return O_0008.O_0001(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final /* synthetic */ Format getWrappedMetadataFormat() {
        return O_0008.O_0002(this);
    }

    public int hashCode() {
        return this.value.hashCode() + O_0003.O_0001(527, 31, this.key);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str = this.key;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numO_0022 = com.bumptech.glide.O_0003.O_0022(this.value);
                if (numO_0022 != null) {
                    builder.setTotalTrackCount(numO_0022);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numO_00222 = com.bumptech.glide.O_0003.O_0022(this.value);
                if (numO_00222 != null) {
                    builder.setTotalDiscCount(numO_00222);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numO_00223 = com.bumptech.glide.O_0003.O_0022(this.value);
                if (numO_00223 != null) {
                    builder.setTrackNumber(numO_00223);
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
                Integer numO_00224 = com.bumptech.glide.O_0003.O_0022(this.value);
                if (numO_00224 != null) {
                    builder.setDiscNumber(numO_00224);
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
