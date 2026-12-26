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
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0061 extends RecyclerView.Adapter implements View.OnClickListener, View.OnLongClickListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1196O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public LivePlayActivity f1197O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0053 f1198O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1199O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public ArrayList f1200O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public AddressItem f1201O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0003 f1202O_0008;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1200O_0005;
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
        O_0050 o_0050 = (O_0050) viewHolder;
        int layoutPosition = o_0050.getLayoutPosition();
        Integer numValueOf = Integer.valueOf(layoutPosition);
        TextView textView = o_0050.f1192O_0001;
        textView.setTag(numValueOf);
        Integer numValueOf2 = Integer.valueOf(layoutPosition);
        ImageView imageView = o_0050.f1194O_0003;
        imageView.setTag(numValueOf2);
        Integer numValueOf3 = Integer.valueOf(layoutPosition);
        ImageView imageView2 = o_0050.f1193O_0002;
        imageView2.setTag(numValueOf3);
        Integer numValueOf4 = Integer.valueOf(layoutPosition);
        ImageView imageView3 = o_0050.f1195O_0006;
        imageView3.setTag(numValueOf4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(((AddressItem) this.f1200O_0005.get(layoutPosition)).getLiveUrlName());
        textView.setTextColor(-1);
        if (this.f1196O_0001 == layoutPosition) {
            textView.setBackgroundResource(R.drawable.shape_recycleview_item_selected);
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        } else {
            textView.setBackgroundResource(R.drawable.shape_recycleview_item_no_selected);
        }
        textView.setOnLongClickListener(this);
        textView.setOnClickListener(this);
        textView.setOnFocusChangeListener(this);
        imageView2.setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView3.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        Integer num = (Integer) view.getTag();
        int iIntValue = num.intValue();
        switch (id) {
            case R.id.cancel /* 2131427492 */:
                com.github.tvbox.osc.ui.dialog.O_0003 o_0003 = this.f1202O_0008;
                if (o_0003 != null) {
                    o_0003.dismiss();
                    return;
                }
                return;
            case R.id.ok /* 2131427906 */:
                if (iIntValue == this.f1200O_0005.size()) {
                    return;
                }
                this.f1200O_0005.remove(iIntValue);
                notifyItemRemoved(iIntValue);
                notifyItemRangeChanged(iIntValue, this.f1200O_0005.size());
                p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
                ArrayList arrayList = this.f1200O_0005;
                o_0018O_0004.getClass();
                Hawk.put("live_json_list", arrayList);
                com.github.tvbox.osc.ui.dialog.O_0003 o_00032 = this.f1202O_0008;
                if (o_00032 != null) {
                    o_00032.dismiss();
                    return;
                }
                return;
            case R.id.toTop /* 2131428083 */:
                if (iIntValue < this.f1200O_0005.size() && iIntValue > 0) {
                    ArrayList arrayList2 = this.f1200O_0005;
                    arrayList2.add(0, (AddressItem) arrayList2.remove(iIntValue));
                    notifyItemRangeChanged(0, iIntValue + 1);
                    p_0023.O_0018 o_0018O_00042 = p_0023.O_0018.O_0004();
                    ArrayList arrayList3 = this.f1200O_0005;
                    o_0018O_00042.getClass();
                    Hawk.put("live_json_list", arrayList3);
                    this.f1199O_0006 = false;
                    return;
                }
                return;
            case R.id.urlCopyButton /* 2131428157 */:
                try {
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", ((AddressItem) this.f1200O_0005.get(iIntValue)).getLiveUrl()));
                    p_0023.O_0011.O_0016(0, "已复制");
                    return;
                } catch (Exception e) {
                    p_0008.O_0001.O_0026(e, new StringBuilder("复制失败，请重新复制或重新打开界面再复制，错误信息："), 1);
                    return;
                }
            case R.id.urlDeButton /* 2131428158 */:
                String liveUrl = ((AddressItem) this.f1200O_0005.get(iIntValue)).getLiveUrl();
                if (this.f1202O_0008 == null) {
                    this.f1202O_0008 = new com.github.tvbox.osc.ui.dialog.O_0003(this.f1197O_0002, R.style.CustomDialogStyleDim);
                }
                this.f1202O_0008.setContentView(R.layout.dialog_delete);
                this.f1202O_0008.setCanceledOnTouchOutside(true);
                TextView textView = (TextView) this.f1202O_0008.findViewById(R.id.title);
                ((TextView) this.f1202O_0008.findViewById(R.id.mes)).setText("是否删除 " + liveUrl + " ?");
                TextView textView2 = (TextView) this.f1202O_0008.findViewById(R.id.ok);
                TextView textView3 = (TextView) this.f1202O_0008.findViewById(R.id.cancel);
                textView3.requestFocus();
                textView.setText("删除提示 !");
                textView2.setText("确定");
                textView3.setText("取消");
                this.f1202O_0008.show();
                textView2.setTag(num);
                textView3.setTag(num);
                textView2.setOnClickListener(this);
                textView3.setOnClickListener(this);
                return;
            case R.id.urlName /* 2131428160 */:
                AddressItem addressItem = (AddressItem) this.f1200O_0005.get(iIntValue);
                synchronized (this) {
                    p_0047.O_0001.O_0013(new O_0038(addressItem, 1));
                }
                p_0023.O_0011.O_0016(0, "正在解析，解析结果点击JSON按钮刷新查看");
                return;
            default:
                return;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_url_edit, viewGroup, false);
        O_0050 o_0050 = new O_0050(viewO_0002);
        o_0050.f1192O_0001 = (TextView) viewO_0002.findViewById(R.id.urlName);
        o_0050.f1193O_0002 = (ImageView) viewO_0002.findViewById(R.id.urlDeButton);
        o_0050.f1194O_0003 = (ImageView) viewO_0002.findViewById(R.id.urlCopyButton);
        o_0050.f1195O_0006 = (ImageView) viewO_0002.findViewById(R.id.toTop);
        return o_0050;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (!z) {
            iIntValue = -1;
        }
        this.f1198O_0003.f3184O_0005.post(new O_0013(this, iIntValue, 3));
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id = view.getId();
        AddressItem addressItem = (AddressItem) this.f1200O_0005.get(((Integer) view.getTag()).intValue());
        this.f1201O_0009 = addressItem;
        String liveUrlName = addressItem.getLiveUrlName();
        String liveUrl = this.f1201O_0009.getLiveUrl();
        if (id == R.id.urlName) {
            com.github.tvbox.osc.ui.dialog.O_0053 o_0053 = this.f1198O_0003;
            o_0053.f3180O_0001.setText(liveUrlName);
            o_0053.f3181O_0002.setText(liveUrl);
            this.f1199O_0006 = true;
        }
        return true;
    }
}
