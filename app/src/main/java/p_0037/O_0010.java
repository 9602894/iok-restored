package p_0037;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.player.ku9pz.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.fourthline.cling.UpnpService;
import org.fourthline.cling.android.AndroidUpnpService;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.meta.Device;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f1112O_0001 = new ArrayList();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0008 f1113O_0002;

    public O_0010() {
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1112O_0001;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        O_0009 o_0009 = (O_0009) viewHolder;
        int layoutPosition = o_0009.getLayoutPosition();
        p_0033.O_0001 o_0001 = (p_0033.O_0001) this.f1112O_0001.get(layoutPosition);
        o_0009.itemView.setTag(Integer.valueOf(layoutPosition));
        o_0009.f1109O_0001.setText(o_0001.f892O_0001);
        o_0009.f1111O_0003.setText(o_0001.f893O_0002);
        o_0009.f1110O_0002.setImageResource(R.drawable.icon_cast_tv);
        o_0009.itemView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        p_0007.O_0013 o_0013;
        int iIntValue = ((Integer) view.getTag()).intValue();
        O_0008 o_0008 = this.f1113O_0002;
        if (o_0008 != null) {
            Device device = ((p_0033.O_0001) this.f1112O_0001.get(iIntValue)).f894O_0003;
            com.github.tvbox.osc.ui.dialog.O_0022 o_0022 = (com.github.tvbox.osc.ui.dialog.O_0022) o_0008;
            o_0022.f3118O_0005 = device;
            o_0022.f3117O_0006.getClass();
            kotlin.jvm.internal.O_0007.O_0005(device, "device");
            AndroidUpnpService androidUpnpService = p_0010.O_0002.f60O_0007;
            UpnpService upnpService = androidUpnpService != null ? androidUpnpService.get() : null;
            if (upnpService == null) {
                o_0013 = p_0007.O_0004.f97O_0001;
            } else {
                LinkedHashMap linkedHashMap = p_0010.O_0002.f63O_0013;
                p_0007.O_0013 o_0010 = (p_0007.O_0013) linkedHashMap.get(device);
                if (o_0010 == null) {
                    ControlPoint controlPoint = upnpService.getControlPoint();
                    kotlin.jvm.internal.O_0007.O_0006(controlPoint, "getControlPoint(...)");
                    o_0010 = new p_0007.O_0010(controlPoint, device, o_0022);
                    linkedHashMap.put(device, o_0010);
                }
                o_0013 = o_0010;
            }
            o_0022.f3115O_0002 = o_0013;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0009(p_0008.O_0001.O_0002(viewGroup, R.layout.item_cast, viewGroup, false));
    }

    public void setOnSelectListener(O_0008 o_0008) {
        this.f1113O_0002 = o_0008;
    }
}
