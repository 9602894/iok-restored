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
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class O_0042 extends RecyclerView.Adapter implements View.OnClickListener, View.OnLongClickListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1232O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f1233O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public LivePlayActivity f1234O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0045 f1235O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public boolean f1236O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public ArrayList f1237O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public O_0039 f1238O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public AddressItem f1239O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public boolean f1240O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public Map f1241O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0003 f1242O_0014;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1237O_0009;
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
        O_0063 o_0063 = (O_0063) viewHolder;
        int layoutPosition = o_0063.getLayoutPosition();
        Integer numValueOf = Integer.valueOf(layoutPosition);
        TextView textView = o_0063.f1228O_0001;
        textView.setTag(numValueOf);
        Integer numValueOf2 = Integer.valueOf(layoutPosition);
        ImageView imageView = o_0063.f1230O_0003;
        imageView.setTag(numValueOf2);
        Integer numValueOf3 = Integer.valueOf(layoutPosition);
        ImageView imageView2 = o_0063.f1229O_0002;
        imageView2.setTag(numValueOf3);
        Integer numValueOf4 = Integer.valueOf(layoutPosition);
        ImageView imageView3 = o_0063.f1231O_0006;
        imageView3.setTag(numValueOf4);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        ArrayList arrayList = this.f1237O_0009;
        String liveUrlName = ((AddressItem) arrayList.get(layoutPosition)).getLiveUrlName();
        textView.setText(liveUrlName);
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        HashMap map = new HashMap();
        o_0018O_0004.getClass();
        String str = (String) ((Map) Hawk.get("all_headers_hashmap", map)).get("User-Agent");
        if (str == null || !str.equals(((AddressItem) arrayList.get(layoutPosition)).getLiveUrl())) {
            textView.setText(liveUrlName);
            textView.setTextColor(-1);
        } else {
            textView.setText("√ " + liveUrlName);
            textView.setTextColor(this.f1234O_0003.O_0007());
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            p_0023.O_0018 o_0018O_00042 = p_0023.O_0018.O_0004();
            Integer numValueOf5 = Integer.valueOf(layoutPosition);
            o_0018O_00042.getClass();
            Hawk.put("UaSelected", numValueOf5);
        }
        if (this.f1233O_0002 == layoutPosition) {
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
        LivePlayActivity livePlayActivity = this.f1234O_0003;
        ArrayList arrayList = this.f1237O_0009;
        switch (id) {
            case R.id.cancel /* 2131427492 */:
                com.github.tvbox.osc.ui.dialog.O_0003 o_0003 = this.f1242O_0014;
                if (o_0003 != null) {
                    o_0003.dismiss();
                }
                break;
            case R.id.ok /* 2131427906 */:
                p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
                HashMap map = new HashMap();
                o_0018O_0004.getClass();
                Map map2 = (Map) Hawk.get("all_headers_hashmap", map);
                this.f1241O_0012 = map2;
                String str = (String) map2.get("User-Agent");
                if (iIntValue != arrayList.size()) {
                    String liveUrl = ((AddressItem) arrayList.get(iIntValue)).getLiveUrl();
                    if (liveUrl != null && liveUrl.equals(str)) {
                        this.f1241O_0012.remove("User-Agent");
                        p_0023.O_0018 o_0018O_00042 = p_0023.O_0018.O_0004();
                        Map map3 = this.f1241O_0012;
                        o_0018O_00042.getClass();
                        Hawk.put("all_headers_hashmap", map3);
                        livePlayActivity.O_0026();
                    }
                    arrayList.remove(iIntValue);
                    notifyItemRemoved(iIntValue);
                    notifyItemRangeChanged(iIntValue, arrayList.size());
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("live_ua_list", arrayList);
                    com.github.tvbox.osc.ui.dialog.O_0003 o_00032 = this.f1242O_0014;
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
                    Hawk.put("live_ua_list", arrayList);
                    this.f1236O_0005 = false;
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
                String liveUrl2 = ((AddressItem) arrayList.get(iIntValue)).getLiveUrl();
                if (this.f1242O_0014 == null) {
                    this.f1242O_0014 = new com.github.tvbox.osc.ui.dialog.O_0003(livePlayActivity, R.style.CustomDialogStyleDim);
                }
                this.f1242O_0014.setContentView(R.layout.dialog_delete);
                this.f1242O_0014.setCanceledOnTouchOutside(true);
                TextView textView = (TextView) this.f1242O_0014.findViewById(R.id.title);
                ((TextView) this.f1242O_0014.findViewById(R.id.mes)).setText("是否删除 " + liveUrl2 + " ?");
                TextView textView2 = (TextView) this.f1242O_0014.findViewById(R.id.ok);
                TextView textView3 = (TextView) this.f1242O_0014.findViewById(R.id.cancel);
                textView3.requestFocus();
                textView.setText("删除提示 !");
                textView2.setText("确定");
                textView3.setText("取消");
                this.f1242O_0014.show();
                textView2.setTag(num);
                textView3.setTag(num);
                textView2.setOnClickListener(this);
                textView3.setOnClickListener(this);
                break;
            case R.id.urlName /* 2131428160 */:
                O_0042 o_0042 = ((com.github.tvbox.osc.ui.dialog.O_0045) ((p_0023.O_0019) this.f1238O_0008).f1518O_0002).f3199O_0003;
                o_0042.getClass();
                p_0023.O_0018.O_0004().getClass();
                int iIntValue2 = ((Integer) Hawk.get("UaSelected", -1)).intValue();
                if (iIntValue2 != -1) {
                    o_0042.notifyItemChanged(iIntValue2);
                }
                int i = o_0042.f1232O_0001;
                o_0042.f1232O_0001 = iIntValue;
                if (i != -1) {
                    o_0042.notifyItemChanged(i);
                }
                int i2 = o_0042.f1232O_0001;
                if (i2 != -1) {
                    o_0042.notifyItemChanged(i2);
                }
                String liveUrl3 = ((AddressItem) arrayList.get(iIntValue)).getLiveUrl();
                p_0023.O_0018.O_0004().getClass();
                Map map4 = (Map) Hawk.get("all_headers_hashmap", null);
                this.f1241O_0012 = map4;
                if (map4 == null) {
                    this.f1241O_0012 = new HashMap();
                }
                this.f1241O_0012.put("User-Agent", liveUrl3);
                p_0023.O_0018 o_0018O_00043 = p_0023.O_0018.O_0004();
                Map map5 = this.f1241O_0012;
                o_0018O_00043.getClass();
                Hawk.put("all_headers_hashmap", map5);
                livePlayActivity.O_0026();
                p_0023.O_0011.O_0016(0, "UA配置已切换");
                p_0023.O_0018.O_0004().getClass();
                Hawk.put("UaSelected", num);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_url_edit, viewGroup, false);
        O_0063 o_0063 = new O_0063(viewO_0002);
        o_0063.f1228O_0001 = (TextView) viewO_0002.findViewById(R.id.urlName);
        o_0063.f1229O_0002 = (ImageView) viewO_0002.findViewById(R.id.urlDeButton);
        o_0063.f1230O_0003 = (ImageView) viewO_0002.findViewById(R.id.urlCopyButton);
        o_0063.f1231O_0006 = (ImageView) viewO_0002.findViewById(R.id.toTop);
        return o_0063;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (!z) {
            iIntValue = -1;
        }
        LivePlayActivity.O_0082.f3298O_0021.f3201O_0005.post(new O_0013(this, iIntValue, 5));
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id = view.getId();
        AddressItem addressItem = (AddressItem) this.f1237O_0009.get(((Integer) view.getTag()).intValue());
        this.f1239O_0010 = addressItem;
        String liveUrlName = addressItem.getLiveUrlName();
        String liveUrl = this.f1239O_0010.getLiveUrl();
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        HashMap map = new HashMap();
        o_0018O_0004.getClass();
        this.f1240O_0007 = liveUrl != null && liveUrl.equals((String) ((Map) Hawk.get("all_headers_hashmap", map)).get("User-Agent"));
        if (id == R.id.urlName) {
            com.github.tvbox.osc.ui.dialog.O_0045 o_0045 = this.f1235O_0006;
            o_0045.f3197O_0001.setText(liveUrlName);
            o_0045.f3198O_0002.setText(liveUrl);
            this.f1236O_0005 = true;
        }
        return true;
    }

    public void setOnSelectListener(O_0039 o_0039) {
        this.f1238O_0008 = o_0039;
    }
}
