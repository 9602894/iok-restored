package p_0037;

import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.fourthline.cling.model.ServiceReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public ArrayList f1106O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public LivePlayActivity f1107O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0003 f1108O_0003;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1106O_0001;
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
        O_0006 o_0006 = (O_0006) viewHolder;
        int layoutPosition = o_0006.getLayoutPosition();
        Integer numValueOf = Integer.valueOf(layoutPosition);
        TextView textView = o_0006.f1104O_0001;
        textView.setTag(numValueOf);
        Integer numValueOf2 = Integer.valueOf(layoutPosition);
        ImageView imageView = o_0006.f1105O_0002;
        imageView.setTag(numValueOf2);
        textView.setText((String) this.f1106O_0001.get(layoutPosition));
        textView.setTextColor(-1);
        textView.setOnClickListener(this);
        imageView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.github.tvbox.osc.ui.dialog.O_0003 o_0003;
        byte[] bArr;
        Integer num = (Integer) view.getTag();
        int iIntValue = num.intValue();
        int id = view.getId();
        ArrayList arrayList = this.f1106O_0001;
        if (id == R.id.urlName) {
            try {
                File file = new File(new File(p_0023.O_0001.f1334O_0012 + ServiceReference.DELIMITER + ((String) arrayList.get(iIntValue))), "hawk");
                int i = p_0089.O_0001.f1608O_0001;
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    bArr = new byte[bufferedInputStream.available()];
                    bufferedInputStream.read(bArr);
                    bufferedInputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                    bArr = null;
                }
                if (bArr == null) {
                    p_0023.O_0011.O_0016(1, "数据恢复失败！");
                    return;
                }
                JSONObject jSONObject = new JSONObject(new String(bArr, "UTF-8"));
                Iterator<String> itKeys = jSONObject.keys();
                SharedPreferences sharedPreferences = App.f2953O_0001.getSharedPreferences("Hawk2", 0);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = jSONObject.getString(next);
                    if (next.equals("cipher_key")) {
                        App.f2953O_0001.getSharedPreferences("crypto.KEY_256", 0).edit().putString(next, string).commit();
                    } else {
                        sharedPreferences.edit().putString(next, string).commit();
                    }
                }
                p_0023.O_0011.O_0016(0, "恢复成功，请重启应用");
                return;
            } catch (Throwable th) {
                p_0023.O_0011.O_0016(1, "数据恢复失败" + th.getMessage());
                th.printStackTrace();
                return;
            }
        }
        if (id == R.id.urlDeButton) {
            String str = (String) arrayList.get(iIntValue);
            if (this.f1108O_0003 == null) {
                this.f1108O_0003 = new com.github.tvbox.osc.ui.dialog.O_0003(this.f1107O_0002, R.style.CustomDialogStyleDim);
            }
            this.f1108O_0003.setContentView(R.layout.dialog_delete);
            this.f1108O_0003.setCanceledOnTouchOutside(true);
            TextView textView = (TextView) this.f1108O_0003.findViewById(R.id.title);
            ((TextView) this.f1108O_0003.findViewById(R.id.mes)).setText("是否删除备份文件 " + str + " ?");
            TextView textView2 = (TextView) this.f1108O_0003.findViewById(R.id.ok);
            TextView textView3 = (TextView) this.f1108O_0003.findViewById(R.id.cancel);
            textView3.requestFocus();
            textView.setText("删除提示 !");
            textView2.setText("确定");
            textView3.setText("取消");
            this.f1108O_0003.show();
            textView2.setTag(num);
            textView3.setTag(num);
            textView2.setOnClickListener(this);
            textView3.setOnClickListener(this);
            return;
        }
        if (id != R.id.ok) {
            if (id != R.id.cancel || (o_0003 = this.f1108O_0003) == null) {
                return;
            }
            o_0003.dismiss();
            return;
        }
        if (iIntValue == arrayList.size()) {
            return;
        }
        try {
            p_0089.O_0001.O_0001(new File(p_0023.O_0001.f1334O_0012 + ServiceReference.DELIMITER + ((String) arrayList.get(iIntValue))));
            p_0023.O_0011.O_0016(0, "备份已删除！");
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        arrayList.remove(iIntValue);
        notifyItemRemoved(iIntValue);
        notifyItemRangeChanged(iIntValue, arrayList.size());
        com.github.tvbox.osc.ui.dialog.O_0003 o_00032 = this.f1108O_0003;
        if (o_00032 != null) {
            o_00032.dismiss();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewO_0002 = p_0008.O_0001.O_0002(viewGroup, R.layout.item_backup, viewGroup, false);
        O_0006 o_0006 = new O_0006(viewO_0002);
        o_0006.f1104O_0001 = (TextView) viewO_0002.findViewById(R.id.urlName);
        o_0006.f1105O_0002 = (ImageView) viewO_0002.findViewById(R.id.urlDeButton);
        return o_0006;
    }
}
