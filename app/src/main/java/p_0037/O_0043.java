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
public final class O_0043 extends RecyclerView.Adapter implements View.OnClickListener, View.OnLongClickListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1171O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public LivePlayActivity f1172O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0041 f1173O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1174O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public ArrayList f1175O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0055 f1176O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public AddressItem f1177O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0003 f1178O_0010;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1175O_0005;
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
        O_0041 o_0041 = (O_0041) viewHolder;
        int layoutPosition = o_0041.getLayoutPosition();
        Integer numValueOf = Integer.valueOf(layoutPosition);
        TextView textView = o_0041.f1167O_0001;
        textView.setTag(numValueOf);
        Integer numValueOf2 = Integer.valueOf(layoutPosition);
        ImageView imageView = o_0041.f1169O_0003;
        imageView.setTag(numValueOf2);
        Integer numValueOf3 = Integer.valueOf(layoutPosition);
        ImageView imageView2 = o_0041.f1168O_0002;
        imageView2.setTag(numValueOf3);
        Integer numValueOf4 = Integer.valueOf(layoutPosition);
        ImageView imageView3 = o_0041.f1170O_0006;
        imageView3.setTag(numValueOf4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        AddressItem addressItem = (AddressItem) this.f1175O_0005.get(layoutPosition);
        String liveUrlName = addressItem.getLiveUrlName();
        String requestUrl = addressItem.getRequestUrl();
        String format = addressItem.getFormat();
        if (TextUtils.isEmpty(format)) {
            format = (requestUrl.contains(".xml") || requestUrl.endsWith(".gz")) ? "XML" : "DIYP";
            addressItem.setFormat(format);
        }
        String str = "[ " + format + " ] " + liveUrlName;
        textView.setText(str);
        if (addressItem.isSelected()) {
            textView.setText("√ " + str);
            textView.setTextColor(this.f1172O_0002.O_0007());
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        } else {
            textView.setText(str);
            textView.setTextColor(-1);
        }
        if (this.f1171O_0001 == layoutPosition) {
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
        ArrayList arrayList = this.f1175O_0005;
        switch (id) {
            case R.id.cancel /* 2131427492 */:
                com.github.tvbox.osc.ui.dialog.O_0003 o_0003 = this.f1178O_0010;
                if (o_0003 != null) {
                    o_0003.dismiss();
                }
                break;
            case R.id.ok /* 2131427906 */:
                if (iIntValue != arrayList.size()) {
                    arrayList.remove(iIntValue);
                    notifyItemRemoved(iIntValue);
                    notifyItemRangeChanged(iIntValue, arrayList.size());
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("live_epg_list", arrayList);
                    com.github.tvbox.osc.ui.dialog.O_0003 o_00032 = this.f1178O_0010;
                    if (o_00032 != null) {
                        o_00032.dismiss();
                    }
                    break;
                }
                break;
            case R.id.toTop /* 2131428083 */:
                if (iIntValue < arrayList.size() && iIntValue > 0) {
                    arrayList.add(0, (AddressItem) arrayList.remove(iIntValue));
                    notifyItemRangeChanged(0, iIntValue + 1);
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("live_epg_list", arrayList);
                    this.f1174O_0006 = false;
                }
                break;
            case R.id.urlCopyButton /* 2131428157 */:
                try {
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", ((AddressItem) arrayList.get(iIntValue)).getLiveUrl()));
                    p_0023.O_0011.O_0016(0, "已复制");
                } catch (Exception e) {
                    p_0008.O_0001.O_0026(e, new StringBuilder("复制失败，请重新复制或重新打开界面再复制，错误信息："), 1);
                    return;
                }
                break;
            case R.id.urlDeButton /* 2131428158 */:
                String liveUrl = ((AddressItem) arrayList.get(iIntValue)).getLiveUrl();
                if (this.f1178O_0010 == null) {
                    this.f1178O_0010 = new com.github.tvbox.osc.ui.dialog.O_0003(this.f1172O_0002, R.style.CustomDialogStyleDim);
                }
                this.f1178O_0010.setContentView(R.layout.dialog_delete);
                this.f1178O_0010.setCanceledOnTouchOutside(true);
                TextView textView = (TextView) this.f1178O_0010.findViewById(R.id.title);
                ((TextView) this.f1178O_0010.findViewById(R.id.mes)).setText("是否删除 " + liveUrl + " ?");
                TextView textView2 = (TextView) this.f1178O_0010.findViewById(R.id.ok);
                TextView textView3 = (TextView) this.f1178O_0010.findViewById(R.id.cancel);
                textView3.requestFocus();
                textView.setText("删除提示 !");
                textView2.setText("确定");
                textView3.setText("取消");
                this.f1178O_0010.show();
                textView2.setTag(num);
                textView3.setTag(num);
                textView2.setOnClickListener(this);
                textView3.setOnClickListener(this);
                break;
            case R.id.urlName /* 2131428160 */:
                O_0043 o_0043 = ((com.github.tvbox.osc.ui.dialog.O_0041) ((p_0023.O_0019) this.f1176O_0009).f1518O_0002).f3159O_0003;
                if (iIntValue != -1) {
                    o_0043.notifyItemChanged(iIntValue);
                } else {
                    o_0043.getClass();
                }
                AddressItem addressItem = (AddressItem) arrayList.get(iIntValue);
                boolean zIsSelected = addressItem.isSelected();
                String format = addressItem.getFormat();
                addressItem.setSelected(!zIsSelected);
                p_0023.O_0018.O_0004().getClass();
                Hawk.put("live_epg_list", arrayList);
                StringBuilder sb = new StringBuilder();
                sb.append(!zIsSelected ? "选中 " : "取消选中 ");
                sb.append(addressItem.getLiveUrlName());
                p_0023.O_0011.O_0016(0, sb.toString());
                if (!TextUtils.isEmpty(addressItem.getRequestUrl()) && !zIsSelected && "XML".equals(format)) {
                    p_0047.O_0001.O_0013(new O_0038(addressItem, 0));
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_url_edit, viewGroup, false);
        O_0041 o_0041 = new O_0041(viewO_0002);
        o_0041.f1167O_0001 = (TextView) viewO_0002.findViewById(R.id.urlName);
        o_0041.f1168O_0002 = (ImageView) viewO_0002.findViewById(R.id.urlDeButton);
        o_0041.f1169O_0003 = (ImageView) viewO_0002.findViewById(R.id.urlCopyButton);
        o_0041.f1170O_0006 = (ImageView) viewO_0002.findViewById(R.id.toTop);
        return o_0041;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (!z) {
            iIntValue = -1;
        }
        LivePlayActivity.O_0082.f3296O_0022.f3164O_0010.post(new O_0013(this, iIntValue, 1));
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id = view.getId();
        AddressItem addressItem = (AddressItem) this.f1175O_0005.get(((Integer) view.getTag()).intValue());
        this.f1177O_0008 = addressItem;
        String liveUrlName = addressItem.getLiveUrlName();
        String liveUrl = this.f1177O_0008.getLiveUrl();
        String format = this.f1177O_0008.getFormat();
        if (TextUtils.isEmpty(format)) {
            format = "XML";
        }
        if (id == R.id.urlName) {
            com.github.tvbox.osc.ui.dialog.O_0041 o_0041 = this.f1173O_0003;
            o_0041.f3157O_0001.setText(liveUrlName);
            o_0041.f3158O_0002.setText(liveUrl);
            o_0041.f3162O_0009.setText(format);
            this.f1174O_0006 = true;
        }
        return true;
    }

    public void setOnSelectListener(O_0055 o_0055) {
        this.f1176O_0009 = o_0055;
    }
}
