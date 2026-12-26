package p_0023;

import p_0037.O_0039;
import p_0037.O_0037;
import p_0037.O_0056;
import p_0037.O_0094;
import p_0037.O_0100;
import p_0037.O_0104;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.core.state.Interpolator;
import androidx.constraintlayout.core.state.Transition;
import androidx.core.view.inputmethod.InputConnectionCompat;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.ReorderingBufferQueue;
import androidx.media3.exoplayer.trackselection.DefaultTrackSelector;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.RandomTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelectionUtil;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.SubtitleExtractor;
import com.google.common.collect.O_0066;
import com.quickjs.JSArray;
import java.util.List;
import okhttp3.WebSocket;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0019 implements com.quickjs.O_0020, Interpolator, InputConnectionCompat.OnCommitContentListener, ListenerSet.IterationFinishedEvent, com.google.common.util.concurrent.O_0019, DefaultTrackSelector.TrackInfo.Factory, TrackSelectionUtil.AdaptiveTrackSelectionFactory, BinarySearchSeeker.SeekTimestampConverter, ReorderingBufferQueue.OutputConsumer, Consumer, p_0044.O_0009, p_0037.O_0055, p_0037.O_0035, O_0039, O_0037, O_0056, O_0094, O_0100, O_0104 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1517O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f1518O_0002;

    public /* synthetic */ O_0019(Object obj, int i) {
        this.f1517O_0001 = i;
        this.f1518O_0002 = obj;
    }

    @Override // p_0044.O_0009
    public void O_0001(int i) {
        try {
            O_0001Impl(i);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0001Impl(int i) throws Throwable {
        switch (this.f1517O_0001) {
            case 12:
                p_0037.O_0014 o_0014 = (p_0037.O_0014) this.f1518O_0002;
                int i2 = o_0014.f1321O_0003;
                o_0014.f1321O_0003 = i;
                if (i2 != -1) {
                    o_0014.notifyItemChanged(i2);
                }
                int i3 = o_0014.f1321O_0003;
                if (i3 != -1) {
                    o_0014.notifyItemChanged(i3);
                }
                break;
            default:
                com.github.tvbox.osc.ui.dialog.O_0037 o_0037 = (com.github.tvbox.osc.ui.dialog.O_0037) this.f1518O_0002;
                o_0037.f3309O_0001.post(new p_0037.O_0013(o_0037, i, 13));
                break;
        }
    }

    @Override // com.quickjs.O_0020
    public void O_0002(JSArray jSArray) {
        switch (this.f1517O_0001) {
            case 0:
                String strO_0004 = jSArray.O_0004(0);
                int iO_0011 = jSArray.O_0011();
                WebSocket webSocket = (WebSocket) this.f1518O_0002;
                if (iO_0011 > 1 && jSArray.O_0007(1)) {
                    webSocket.send(ByteString.decodeHex(strO_0004.toLowerCase()));
                } else {
                    webSocket.send(strO_0004);
                }
                break;
            default:
                O_0007 o_0007 = (O_0007) this.f1518O_0002;
                if (!jSArray.O_0007(0)) {
                    o_0007.error(jSArray.O_0004(1));
                }
                break;
        }
    }

    @Override // androidx.media3.common.util.Consumer
    public void accept(Object obj) {
        switch (this.f1517O_0001) {
            case 10:
                ((SubtitleExtractor) this.f1518O_0002).lambda$parseAndWriteToOutput$0((CuesWithTiming) obj);
                break;
            default:
                ((O_0066) this.f1518O_0002).O_0006((CuesWithTiming) obj);
                break;
        }
    }

    @Override // androidx.media3.container.ReorderingBufferQueue.OutputConsumer
    public void consume(long j, ParsableByteArray parsableByteArray) {
        ((FragmentedMp4Extractor) this.f1518O_0002).lambda$new$2(j, parsableByteArray);
    }

    @Override // androidx.media3.exoplayer.trackselection.DefaultTrackSelector.TrackInfo.Factory
    public List create(int i, TrackGroup trackGroup, int[] iArr) {
        return DefaultTrackSelector.lambda$selectImageTrack$5((DefaultTrackSelector.Parameters) this.f1518O_0002, i, trackGroup, iArr);
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
    public ExoTrackSelection createAdaptiveTrackSelection(ExoTrackSelection.Definition definition) {
        return ((RandomTrackSelection.Factory) this.f1518O_0002).lambda$createTrackSelections$0(definition);
    }

    @Override // androidx.constraintlayout.core.state.Interpolator
    public float getInterpolation(float f) {
        return Transition.lambda$getInterpolator$0((String) this.f1518O_0002, f);
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        ((SimpleBasePlayer) this.f1518O_0002).lambda$new$0((Player.Listener) obj, flagSet);
    }

    @Override // androidx.core.view.inputmethod.InputConnectionCompat.OnCommitContentListener
    public boolean onCommitContent(InputContentInfoCompat inputContentInfoCompat, int i, Bundle bundle) {
        return InputConnectionCompat.lambda$createOnCommitContentListenerUsingPerformReceiveContent$0((View) this.f1518O_0002, inputContentInfoCompat, i, bundle);
    }

    @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
    public long timeUsToTargetTime(long j) {
        return ((FlacStreamMetadata) this.f1518O_0002).getSampleNumber(j);
    }
}
