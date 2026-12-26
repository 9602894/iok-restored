package p_0037;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0137 extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public LivePlayActivity f1315O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public ArrayList f1316O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0044 f1317O_0003;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1316O_0002;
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
        O_0081 o_0081 = (O_0081) viewHolder;
        int layoutPosition = o_0081.getLayoutPosition();
        Integer numValueOf = Integer.valueOf(layoutPosition);
        TextView textView = o_0081.f1311O_0001;
        textView.setTag(numValueOf);
        Integer numValueOf2 = Integer.valueOf(layoutPosition);
        ImageView imageView = o_0081.f1312O_0002;
        imageView.setTag(numValueOf2);
        Integer numValueOf3 = Integer.valueOf(layoutPosition);
        ImageView imageView2 = o_0081.f1313O_0003;
        imageView2.setTag(numValueOf3);
        textView.setText(((AddressItem) this.f1316O_0002.get(layoutPosition)).getLiveUrlName());
        textView.setTextColor(-1);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        AddressItem addressItem = (AddressItem) this.f1316O_0002.get(((Integer) view.getTag()).intValue());
        addressItem.setSelected(false);
        ArrayList arrayList = LivePlayActivity.O_0082.f3295O_0017.f3211O_0003.f1254O_0005;
        switch (id) {
            case R.id.urlCopyButton /* 2131428157 */:
                try {
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", addressItem.getLiveUrl()));
                    p_0023.O_0011.O_0016(0, "已复制");
                } catch (Exception e) {
                    p_0008.O_0001.O_0026(e, new StringBuilder("复制失败，请重新复制或重新打开界面再复制，错误信息："), 1);
                }
                break;
            case R.id.urlDeButton /* 2131428158 */:
                if (!arrayList.contains(addressItem)) {
                    addressItem.setSelected(true);
                    LivePlayActivity.O_0082.f3295O_0017.O_0009(addressItem);
                    O_0044 o_0044 = LivePlayActivity.O_0082.f3295O_0017.f3211O_0003;
                    int iIndexOf = o_0044.f1254O_0005.indexOf(addressItem);
                    if (iIndexOf != -1) {
                        o_0044.notifyItemChanged(iIndexOf);
                    }
                    LivePlayActivity.O_0082.f3295O_0017.f3211O_0003.O_0002(addressItem);
                    p_0023.O_0011.O_0016(0, "已选中线路");
                } else {
                    p_0023.O_0011.O_0016(2, "列表已存在相同项，请勿重复添加");
                }
                break;
            case R.id.urlName /* 2131428160 */:
                if (!arrayList.contains(addressItem)) {
                    LivePlayActivity.O_0082.f3295O_0017.O_0009(addressItem);
                    p_0023.O_0011.O_0016(0, "已添加至订阅列表");
                } else {
                    p_0023.O_0011.O_0016(2, "列表已存在相同项，请勿重复添加");
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0081(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_url_edit, viewGroup, false));
    }
}
