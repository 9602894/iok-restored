package p_0076;

import p_0037.O_0048;
import android.annotation.SuppressLint;
import androidx.annotation.OptIn;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Player;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.MappingTrackSelector;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.google.common.collect.O_0078;
import java.util.ArrayList;
import java.util.List;
import xyz.doikki.videoplayer.exo.ExoMediaPlayer;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 extends ExoMediaPlayer {
    public O_0001(Context arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public String f980O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public String f981O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public String f982O_0003;

    @SuppressLint({"UnsafeOptInUsageError"})
    private void getExoSelectedTrack() {
        this.f980O_0001 = "";
        this.f981O_0002 = "";
        this.f982O_0003 = "";
        O_0078 it = this.mMediaPlayer.getCurrentTracks().getGroups().iterator();
        while (it.hasNext()) {
            Tracks.Group group = (Tracks.Group) it.next();
            for (int i = 0; i < group.length; i++) {
                Format trackFormat = group.getTrackFormat(i);
                if (MimeTypes.isVideo(trackFormat.sampleMimeType)) {
                    if (group.isTrackSelected(i)) {
                        this.f980O_0001 = trackFormat.id;
                    }
                } else if (MimeTypes.isAudio(trackFormat.sampleMimeType)) {
                    if (group.isTrackSelected(i)) {
                        this.f981O_0002 = trackFormat.id;
                    }
                } else if (MimeTypes.isText(trackFormat.sampleMimeType) && group.isTrackSelected(i)) {
                    this.f982O_0003 = trackFormat.id;
                }
            }
        }
    }

    public final void O_0001(p_0033.O_0011 o_0011, boolean z, boolean z2) {
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = getTrackSelector().getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo == null || o_0011 == null) {
            return;
        }
        TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(o_0011.f972O_0001);
        DefaultTrackSelector.SelectionOverride selectionOverride = new DefaultTrackSelector.SelectionOverride(o_0011.f973O_0002, o_0011.f974O_0003);
        DefaultTrackSelector.Parameters.Builder builderBuildUponParameters = getTrackSelector().buildUponParameters();
        if (z2 && !z) {
            builderBuildUponParameters.setRendererDisabled(o_0011.f972O_0001, true);
            LivePlayActivity.f2960O_0092.setVisibility(8);
        } else {
            builderBuildUponParameters.setRendererDisabled(o_0011.f972O_0001, false);
        }
        builderBuildUponParameters.setSelectionOverride(o_0011.f972O_0001, trackGroups, selectionOverride);
        getTrackSelector().setParameters(builderBuildUponParameters);
    }

    @SuppressLint({"UnsafeOptInUsageError"})
    public List<p_0033.O_0011> getTrackInfo() {
        ArrayList arrayList = new ArrayList();
        MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo = getTrackSelector().getCurrentMappedTrackInfo();
        if (currentMappedTrackInfo != null) {
            getExoSelectedTrack();
            for (int i = 0; i < currentMappedTrackInfo.getRendererCount(); i++) {
                TrackGroupArray trackGroups = currentMappedTrackInfo.getTrackGroups(i);
                for (int i2 = 0; i2 < trackGroups.length; i2++) {
                    TrackGroup trackGroup = trackGroups.get(i2);
                    for (int i3 = 0; i3 < trackGroup.length; i3++) {
                        Format format = trackGroup.getFormat(i3);
                        if (MimeTypes.isVideo(format.sampleMimeType)) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(format.sampleMimeType);
                            sb.append(", ");
                            sb.append(this.trackNameProvider.getTrackName(format));
                            sb.append(", ");
                            String strO_0011 = p_0008.O_0001.O_0011(sb, "FPS", (int) format.frameRate);
                            String str = this.f980O_0001;
                            int i4 = p_0056.O_0010.f1604O_0001;
                            boolean z = (str == null || str.length() == 0 || !this.f980O_0001.equals(format.id)) ? false : true;
                            p_0033.O_0011 o_0011 = new p_0033.O_0011();
                            o_0011.f975O_0006 = p_0033.O_0004.VIDEO;
                            o_0011.f976O_0005 = strO_0011;
                            o_0011.f974O_0003 = i3;
                            o_0011.f977O_0009 = z;
                            o_0011.f973O_0002 = i2;
                            o_0011.f972O_0001 = i;
                            arrayList.add(o_0011);
                            if (z) {
                                O_0048.f1306O_0005.put("videoSelected", Integer.valueOf(arrayList.size() - 1));
                            }
                        } else if (MimeTypes.isAudio(format.sampleMimeType)) {
                            int i5 = format.sampleRate;
                            String str2 = format.sampleMimeType + ", " + this.trackNameProvider.getTrackName(format) + ", " + (i5 == -1 ? "-1" : i5 + "Hz");
                            String str3 = this.f981O_0002;
                            int i6 = p_0056.O_0010.f1604O_0001;
                            boolean z2 = (str3 == null || str3.length() == 0 || !this.f981O_0002.equals(format.id)) ? false : true;
                            p_0033.O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO1 = new p_0033.O_0011();
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f975O_0006 = p_0033.O_0004.AUDIO;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f976O_0005 = str2;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f974O_0003 = i3;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f977O_0009 = z2;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f973O_0002 = i2;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO1.f972O_0001 = i;
                            arrayList.add(o00000O00oOOo000000OOOo00OOOo0OooOO00OO1);
                            if (z2) {
                                O_0048.f1306O_0005.put("audioSelected", Integer.valueOf(arrayList.size() - 1));
                            }
                        } else if (MimeTypes.isText(format.sampleMimeType)) {
                            String str4 = format.sampleMimeType + ", " + this.trackNameProvider.getTrackName(format);
                            String str5 = this.f982O_0003;
                            int i7 = p_0056.O_0010.f1604O_0001;
                            boolean z3 = (str5 == null || str5.length() == 0 || !this.f982O_0003.equals(format.id)) ? false : true;
                            p_0033.O_0011 o00000O00oOOo000000OOOo00OOOo0OooOO00OO2 = new p_0033.O_0011();
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f975O_0006 = p_0033.O_0004.SUBTITLE;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f976O_0005 = str4;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f974O_0003 = i3;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f977O_0009 = z3;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f973O_0002 = i2;
                            o00000O00oOOo000000OOOo00OOOo0OooOO00OO2.f972O_0001 = i;
                            arrayList.add(o00000O00oOOo000000OOOo00OOOo0OooOO00OO2);
                            if (z3) {
                                O_0048.f1306O_0005.put("subSelected", Integer.valueOf(arrayList.size() - 1));
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // xyz.doikki.videoplayer.exo.ExoMediaPlayer, androidx.media3.common.Player.Listener
    public final void onCues(List list) {
        androidx.media3.common.O_0007.O_0005(this, list);
        if (list.isEmpty()) {
            LivePlayActivity.f2960O_0092.setVisibility(8);
        } else {
            LivePlayActivity.f2960O_0092.setCues(list);
            LivePlayActivity.f2960O_0092.setVisibility(0);
        }
    }

    @Override // xyz.doikki.videoplayer.exo.ExoMediaPlayer, androidx.media3.common.Player.Listener
    public final void onVideoSizeChanged(VideoSize videoSize) {
        super.onVideoSizeChanged(videoSize);
        this.mPlayerEventListener.onTrackList(getTrackInfo());
    }

    @OptIn(markerClass = {UnstableApi.class})
    public void setOnTimedTextListener(Player.Listener listener) {
        this.mMediaPlayer.addListener(listener);
    }
}
