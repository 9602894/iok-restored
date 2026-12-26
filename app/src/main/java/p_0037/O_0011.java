package p_0037;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0011 extends RecyclerView.Adapter implements View.OnClickListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1124O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0031 f1125O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f1126O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public ArrayList f1127O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public p_0033.O_0005 f1128O_0005;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1127O_0006;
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
        O_0004 o_0004 = (O_0004) viewHolder;
        int layoutPosition = o_0004.getLayoutPosition();
        Integer numValueOf = Integer.valueOf(layoutPosition);
        TextView textView = o_0004.f1121O_0001;
        textView.setTag(numValueOf);
        Integer numValueOf2 = Integer.valueOf(layoutPosition);
        ImageView imageView = o_0004.f1123O_0003;
        imageView.setTag(numValueOf2);
        Integer numValueOf3 = Integer.valueOf(layoutPosition);
        ImageView imageView2 = o_0004.f1122O_0002;
        imageView2.setTag(numValueOf3);
        p_0033.O_0005 o_0005 = (p_0033.O_0005) this.f1127O_0006.get(layoutPosition);
        textView.setText(o_0005.f912O_0002 + "（" + o_0005.f933O_0025.f909O_0001 + "）");
        textView.setTextColor(-1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (this.f1124O_0001 == layoutPosition) {
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            textView.setBackgroundResource(R.drawable.shape_recycleview_item_selected);
        } else {
            textView.setBackgroundResource(R.drawable.shape_recycleview_item_no_selected);
        }
        textView.setOnClickListener(this);
        textView.setOnFocusChangeListener(this);
        imageView2.setOnClickListener(this);
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id = view.getId();
        p_0033.O_0005 o_0005 = (p_0033.O_0005) this.f1127O_0006.get(((Integer) view.getTag()).intValue());
        this.f1128O_0005 = o_0005;
        if (o_0005 == null) {
        }
        switch (id) {
            case R.id.urlCopyButton /* 2131428157 */:
                try {
                    ((ClipboardManager) view.getContext().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", o_0005.O_0001()));
                    p_0023.O_0011.O_0016(0, "已复制");
                } catch (Exception e) {
                    p_0008.O_0001.O_0026(e, new StringBuilder("复制失败，请重新复制或重新打开界面再复制，错误信息："), 1);
                    return;
                }
                break;
            case R.id.urlDeButton /* 2131428158 */:
                o_0005.f916O_0009 = null;
                String strO_0001 = o_0005.O_0001();
                p_0051.O_0001 o_0001O_0002 = p_0051.O_0001.O_0002();
                p_0033.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = this.f1128O_0005;
                String[] strArrSplit = strO_0001.split("#");
                o_0001O_0002.getClass();
                p_0051.O_0001.O_0007(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1, strArrSplit);
                String str = "GROUP_CONFIG/" + this.f1128O_0005.f932O_0020 + "-" + this.f1128O_0005.f933O_0025.f909O_0001 + "-" + this.f1128O_0005.f912O_0002;
                p_0023.O_0018.O_0004().getClass();
                Hawk.put(str, null);
                p_0023.O_0011.O_0016(0, "已清除分组 " + this.f1128O_0005.f912O_0002 + " 配置");
                break;
            case R.id.urlName /* 2131428160 */:
                String str2 = o_0005.f912O_0002;
                String strO_00012 = o_0005.O_0001();
                com.github.tvbox.osc.ui.dialog.O_0031 o_0031 = this.f1125O_0002;
                o_0031.f3128O_0001.setText(str2);
                o_0031.f3129O_0002.setText(strO_00012);
                this.f1126O_0003 = true;
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0004(p_0008.O_0001.O_0002(viewGroup, R.layout.item_url_edit, viewGroup, false));
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (!z) {
            iIntValue = -1;
        }
        LivePlayActivity.O_0082.f3301O_0025.f3131O_0006.post(new O_0013(this, iIntValue, 0));
    }
}
