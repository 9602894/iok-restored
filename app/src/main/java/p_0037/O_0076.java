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
public final class O_0076 extends RecyclerView.Adapter implements View.OnClickListener, View.OnLongClickListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1220O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public LivePlayActivity f1221O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0061 f1222O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1223O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public ArrayList f1224O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public ArrayList f1225O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public AddressItem f1226O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0003 f1227O_0010;

    public final void O_0001(int i) {
        ArrayList arrayList = this.f1225O_0009;
        if (i >= ((p_0033.O_0005) arrayList.get(0)).f914O_0006.size()) {
            return;
        }
        p_0033.O_0009 o_0009 = (p_0033.O_0009) ((p_0033.O_0005) arrayList.get(0)).f914O_0006.get(i);
        int i2 = o_0009.f940O_0002;
        int i3 = o_0009.f954O_0016.f911O_0001;
        int i4 = o_0009.f939O_0001;
        if (!p_0023.O_0018.O_0004().O_0020()) {
            i4++;
        }
        int i5 = i4;
        com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 = i5;
        com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 = i3;
        com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 = i2;
        this.f1221O_0002.O_0018(i5, i3, i2, false, false);
        LivePlayActivity.f2958O_0069.f3096O_0055.O_0009();
    }

    public final void O_0002(ArrayList arrayList) {
        ArrayList arrayList2 = this.f1225O_0009;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1225O_0009;
        if (arrayList == null || arrayList.isEmpty() || ((p_0033.O_0005) arrayList.get(0)).f914O_0006 == null) {
            return 0;
        }
        return ((p_0033.O_0005) arrayList.get(0)).f914O_0006.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        O_0073 o_0073 = (O_0073) viewHolder;
        int layoutPosition = o_0073.getLayoutPosition();
        Integer numValueOf = Integer.valueOf(layoutPosition);
        TextView textView = o_0073.f1217O_0001;
        textView.setTag(numValueOf);
        Integer numValueOf2 = Integer.valueOf(layoutPosition);
        ImageView imageView = o_0073.f1219O_0003;
        imageView.setTag(numValueOf2);
        Integer numValueOf3 = Integer.valueOf(layoutPosition);
        ImageView imageView2 = o_0073.f1218O_0002;
        imageView2.setTag(numValueOf3);
        textView.setText(((p_0033.O_0009) ((p_0033.O_0005) this.f1225O_0009.get(0)).f914O_0006.get(layoutPosition)).f942O_0006);
        textView.setTextColor(-1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (this.f1220O_0001 == layoutPosition) {
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setBackgroundResource(R.drawable.shape_recycleview_item_selected);
        } else {
            textView.setBackgroundResource(R.drawable.shape_recycleview_item_no_selected);
        }
        textView.setOnLongClickListener(this);
        textView.setOnClickListener(this);
        textView.setOnFocusChangeListener(this);
        imageView2.setOnClickListener(this);
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        Integer num = (Integer) view.getTag();
        int iIntValue = num.intValue();
        LivePlayActivity livePlayActivity = this.f1221O_0002;
        ArrayList arrayList = this.f1225O_0009;
        switch (id) {
            case R.id.cancel /* 2131427492 */:
                com.github.tvbox.osc.ui.dialog.O_0003 o_0003 = this.f1227O_0010;
                if (o_0003 != null) {
                    o_0003.dismiss();
                }
                break;
            case R.id.ok /* 2131427906 */:
                this.f1224O_0005.remove(iIntValue);
                livePlayActivity.O_0053(4);
                O_0002(p_0051.O_0001.O_0002().f883O_0006);
                com.github.tvbox.osc.ui.dialog.O_0003 o_00032 = this.f1227O_0010;
                if (o_00032 != null) {
                    o_00032.dismiss();
                }
                break;
            case R.id.urlCopyButton /* 2131428157 */:
                try {
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", ((p_0033.O_0009) ((p_0033.O_0005) arrayList.get(0)).f914O_0006.get(iIntValue)).O_0002()));
                    p_0023.O_0011.O_0016(0, "已复制");
                } catch (Exception e) {
                    p_0008.O_0001.O_0026(e, new StringBuilder("复制失败，请重新复制或重新打开界面再复制，错误信息："), 0);
                    return;
                }
                break;
            case R.id.urlDeButton /* 2131428158 */:
                String strO_0002 = ((p_0033.O_0009) ((p_0033.O_0005) arrayList.get(0)).f914O_0006.get(iIntValue)).O_0002();
                if (this.f1227O_0010 == null) {
                    this.f1227O_0010 = new com.github.tvbox.osc.ui.dialog.O_0003(livePlayActivity, R.style.CustomDialogStyleDim);
                }
                this.f1227O_0010.setContentView(R.layout.dialog_delete);
                this.f1227O_0010.setCanceledOnTouchOutside(true);
                TextView textView = (TextView) this.f1227O_0010.findViewById(R.id.title);
                ((TextView) this.f1227O_0010.findViewById(R.id.mes)).setText("是否删除 " + strO_0002 + " ?");
                TextView textView2 = (TextView) this.f1227O_0010.findViewById(R.id.ok);
                TextView textView3 = (TextView) this.f1227O_0010.findViewById(R.id.cancel);
                textView3.requestFocus();
                textView.setText("删除提示 !");
                textView2.setText("确定");
                textView3.setText("取消");
                this.f1227O_0010.show();
                textView2.setTag(num);
                textView3.setTag(num);
                textView2.setOnClickListener(this);
                textView3.setOnClickListener(this);
                break;
            case R.id.urlName /* 2131428160 */:
                O_0001(iIntValue);
                com.github.tvbox.osc.ui.dialog.O_0061 o_0061 = this.f1222O_0003;
                if (o_0061 != null) {
                    o_0061.dismiss();
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_url_edit, viewGroup, false);
        O_0073 o_0073 = new O_0073(viewO_0002);
        o_0073.f1217O_0001 = (TextView) viewO_0002.findViewById(R.id.urlName);
        o_0073.f1218O_0002 = (ImageView) viewO_0002.findViewById(R.id.urlDeButton);
        o_0073.f1219O_0003 = (ImageView) viewO_0002.findViewById(R.id.urlCopyButton);
        ((ImageView) viewO_0002.findViewById(R.id.toTop)).setVisibility(8);
        return o_0073;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (!z) {
            iIntValue = -1;
        }
        LivePlayActivity.O_0082.f3301O_0025.f3131O_0006.post(new O_0013(this, iIntValue, 4));
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id = view.getId();
        AddressItem addressItem = (AddressItem) this.f1224O_0005.get(((Integer) view.getTag()).intValue());
        this.f1226O_0008 = addressItem;
        if (addressItem == null) {
            return true;
        }
        String liveUrlName = addressItem.getLiveUrlName();
        String liveUrl = this.f1226O_0008.getLiveUrl();
        if (id == R.id.urlName) {
            com.github.tvbox.osc.ui.dialog.O_0061 o_0061 = this.f1222O_0003;
            o_0061.f3189O_0001.setText(liveUrlName);
            o_0061.f3190O_0002.setText(liveUrl);
            this.f1223O_0006 = true;
        }
        return true;
    }
}
