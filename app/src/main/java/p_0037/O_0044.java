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
public final class O_0044 extends RecyclerView.Adapter implements View.OnClickListener, View.OnLongClickListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1250O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public LivePlayActivity f1251O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0070 f1252O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1253O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public ArrayList f1254O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0037 f1255O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public AddressItem f1256O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0003 f1257O_0010;

    public final synchronized void O_0001(AddressItem addressItem) {
        p_0047.O_0001.O_0007(new O_0047(this, addressItem, 0));
    }

    public final synchronized void O_0002(AddressItem addressItem) {
        p_0047.O_0001.O_0013(new O_0047(this, addressItem, 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1254O_0005;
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
        O_0060 o_0060 = (O_0060) viewHolder;
        int layoutPosition = o_0060.getLayoutPosition();
        Integer numValueOf = Integer.valueOf(layoutPosition);
        TextView textView = o_0060.f1246O_0001;
        textView.setTag(numValueOf);
        Integer numValueOf2 = Integer.valueOf(layoutPosition);
        ImageView imageView = o_0060.f1248O_0003;
        imageView.setTag(numValueOf2);
        Integer numValueOf3 = Integer.valueOf(layoutPosition);
        ImageView imageView2 = o_0060.f1247O_0002;
        imageView2.setTag(numValueOf3);
        Integer numValueOf4 = Integer.valueOf(layoutPosition);
        ImageView imageView3 = o_0060.f1249O_0006;
        imageView3.setTag(numValueOf4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        ArrayList arrayList = this.f1254O_0005;
        String liveUrlName = ((AddressItem) arrayList.get(layoutPosition)).getLiveUrlName();
        textView.setText(liveUrlName);
        if (((AddressItem) arrayList.get(layoutPosition)).isSelected()) {
            textView.setText("√ " + liveUrlName);
            textView.setTextColor(this.f1251O_0002.O_0007());
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        } else {
            textView.setText(liveUrlName);
            textView.setTextColor(-1);
        }
        if (this.f1250O_0001 == layoutPosition) {
            textView.setTextColor(-1);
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
                com.github.tvbox.osc.ui.dialog.O_0003 o_0003 = this.f1257O_0010;
                if (o_0003 != null) {
                    o_0003.dismiss();
                    return;
                }
                return;
            case R.id.ok /* 2131427906 */:
                if (iIntValue == this.f1254O_0005.size()) {
                    return;
                }
                AddressItem addressItem = (AddressItem) this.f1254O_0005.get(iIntValue);
                if (addressItem.isSelected()) {
                    O_0001(addressItem);
                }
                this.f1254O_0005.remove(iIntValue);
                notifyItemRemoved(iIntValue);
                notifyItemRangeChanged(iIntValue, this.f1254O_0005.size());
                p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
                ArrayList arrayList = this.f1254O_0005;
                o_0018O_0004.getClass();
                p_0023.O_0018.O_0083(arrayList);
                com.github.tvbox.osc.ui.dialog.O_0003 o_00032 = this.f1257O_0010;
                if (o_00032 != null) {
                    o_00032.dismiss();
                    return;
                }
                return;
            case R.id.toTop /* 2131428083 */:
                if (iIntValue < this.f1254O_0005.size() && iIntValue > 0) {
                    ArrayList arrayList2 = this.f1254O_0005;
                    arrayList2.add(0, (AddressItem) arrayList2.remove(iIntValue));
                    notifyItemRangeChanged(0, iIntValue + 1);
                    p_0023.O_0018 o_0018O_00042 = p_0023.O_0018.O_0004();
                    ArrayList arrayList3 = this.f1254O_0005;
                    o_0018O_00042.getClass();
                    p_0023.O_0018.O_0083(arrayList3);
                    this.f1253O_0006 = false;
                    synchronized (this) {
                        p_0047.O_0001.O_0007(new p_0007.O_0003(this, 3));
                    }
                    return;
                }
                return;
            case R.id.urlCopyButton /* 2131428157 */:
                try {
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", ((AddressItem) this.f1254O_0005.get(iIntValue)).getLiveUrl()));
                    p_0023.O_0011.O_0016(0, "已复制");
                    return;
                } catch (Exception e) {
                    p_0008.O_0001.O_0026(e, new StringBuilder("复制失败，请重新复制或重新打开界面再复制，错误信息："), 1);
                    return;
                }
            case R.id.urlDeButton /* 2131428158 */:
                String liveUrl = ((AddressItem) this.f1254O_0005.get(iIntValue)).getLiveUrl();
                if (this.f1257O_0010 == null) {
                    this.f1257O_0010 = new com.github.tvbox.osc.ui.dialog.O_0003(this.f1251O_0002, R.style.CustomDialogStyleDim);
                }
                this.f1257O_0010.setContentView(R.layout.dialog_delete);
                this.f1257O_0010.setCanceledOnTouchOutside(true);
                TextView textView = (TextView) this.f1257O_0010.findViewById(R.id.title);
                ((TextView) this.f1257O_0010.findViewById(R.id.mes)).setText("是否删除 " + liveUrl + " ?");
                TextView textView2 = (TextView) this.f1257O_0010.findViewById(R.id.ok);
                TextView textView3 = (TextView) this.f1257O_0010.findViewById(R.id.cancel);
                textView3.requestFocus();
                textView.setText("删除提示 !");
                textView2.setText("确定");
                textView3.setText("取消");
                this.f1257O_0010.show();
                textView2.setTag(num);
                textView3.setTag(num);
                textView2.setOnClickListener(this);
                textView3.setOnClickListener(this);
                return;
            case R.id.urlName /* 2131428160 */:
                O_0044 o_0044 = ((com.github.tvbox.osc.ui.dialog.O_0070) ((p_0023.O_0019) this.f1255O_0009).f1518O_0002).f3211O_0003;
                if (iIntValue != -1) {
                    o_0044.notifyItemChanged(iIntValue);
                } else {
                    o_0044.getClass();
                }
                AddressItem addressItem2 = (AddressItem) this.f1254O_0005.get(iIntValue);
                boolean zIsSelected = addressItem2.isSelected();
                addressItem2.setSelected(!zIsSelected);
                p_0023.O_0018 o_0018O_00043 = p_0023.O_0018.O_0004();
                ArrayList arrayList4 = this.f1254O_0005;
                o_0018O_00043.getClass();
                p_0023.O_0018.O_0083(arrayList4);
                if (zIsSelected) {
                    p_0023.O_0011.O_0016(0, "取消选中 " + addressItem2.getLiveUrlName());
                    O_0001(addressItem2);
                    return;
                }
                p_0023.O_0011.O_0016(0, "已选中 " + addressItem2.getLiveUrlName());
                if (TextUtils.isEmpty(addressItem2.getRequestUrl())) {
                    return;
                }
                O_0002(addressItem2);
                return;
            default:
                return;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_url_edit, viewGroup, false);
        O_0060 o_0060 = new O_0060(viewO_0002);
        o_0060.f1246O_0001 = (TextView) viewO_0002.findViewById(R.id.urlName);
        o_0060.f1247O_0002 = (ImageView) viewO_0002.findViewById(R.id.urlDeButton);
        o_0060.f1248O_0003 = (ImageView) viewO_0002.findViewById(R.id.urlCopyButton);
        o_0060.f1249O_0006 = (ImageView) viewO_0002.findViewById(R.id.toTop);
        return o_0060;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (!z) {
            iIntValue = -1;
        }
        LivePlayActivity.O_0082.f3295O_0017.f3213O_0005.post(new O_0013(this, iIntValue, 6));
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id = view.getId();
        AddressItem addressItem = (AddressItem) this.f1254O_0005.get(((Integer) view.getTag()).intValue());
        this.f1256O_0008 = addressItem;
        String liveUrlName = addressItem.getLiveUrlName();
        String liveUrl = this.f1256O_0008.getLiveUrl();
        if (id == R.id.urlName) {
            com.github.tvbox.osc.ui.dialog.O_0070 o_0070 = this.f1252O_0003;
            o_0070.f3209O_0001.setText(liveUrlName);
            o_0070.f3210O_0002.setText(liveUrl);
            this.f1253O_0006 = true;
        }
        return true;
    }

    public void setOnSelectListener(O_0037 o_0037) {
        this.f1255O_0009 = o_0037;
    }
}
