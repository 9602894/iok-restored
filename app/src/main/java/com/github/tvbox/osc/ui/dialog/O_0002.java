package com.github.tvbox.osc.ui.dialog;

import android.content.SharedPreferences;
import android.view.View;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.player.ku9pz.R;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import org.fourthline.cling.model.ServiceReference;
import org.json.JSONObject;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 extends O_0003 implements View.OnClickListener {
    public O_0002(LivePlayActivity arg0) {
        super(arg0);
    }


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public CustomRecyclerView f3034O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public p_0037.O_0005 f3035O_0002;

    public static ArrayList O_0009() {
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(p_0023.O_0001.f1334O_0012 + ServiceReference.DELIMITER);
            File[] fileArrListFiles = file.listFiles();
            Arrays.sort(fileArrListFiles, new p_0042.O_0006(3));
            if (file.exists()) {
                for (File file2 : fileArrListFiles) {
                    if (arrayList.size() > 10) {
                        p_0089.O_0001.O_0001(file2);
                    } else if (file2.isDirectory()) {
                        arrayList.add(file2.getName());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    public final void O_0008(ArrayList arrayList) {
        boolean zIsEmpty = arrayList.isEmpty();
        CustomRecyclerView customRecyclerView = this.f3034O_0001;
        if (zIsEmpty) {
            customRecyclerView.setVisibility(8);
        } else {
            customRecyclerView.setVisibility(0);
        }
        p_0037.O_0005 o_0005 = this.f3035O_0002;
        ArrayList arrayList2 = o_0005.f1106O_0001;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        o_0005.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getId() == R.id.backup) {
            try {
                File file = new File(p_0023.O_0001.f1334O_0012 + ServiceReference.DELIMITER);
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(file, new SimpleDateFormat("yyyy-MM-dd-HHmmss").format(new Date()));
                file2.mkdirs();
                SharedPreferences sharedPreferences = App.f2953O_0001.getSharedPreferences("Hawk2", 0);
                JSONObject jSONObject = new JSONObject();
                for (String str : sharedPreferences.getAll().keySet()) {
                    jSONObject.put(str, sharedPreferences.getString(str, ""));
                }
                SharedPreferences sharedPreferences2 = App.f2953O_0001.getSharedPreferences("crypto.KEY_256", 0);
                for (String str2 : sharedPreferences2.getAll().keySet()) {
                    jSONObject.put(str2, sharedPreferences2.getString(str2, ""));
                }
                byte[] bytes = jSONObject.toString().getBytes("UTF-8");
                File file3 = new File(file2, "hawk");
                int i = p_0089.O_0001.f1608O_0001;
                try {
                    if (file3.exists()) {
                        file3.delete();
                    }
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3));
                    bufferedOutputStream.write(bytes);
                    bufferedOutputStream.close();
                    p_0023.O_0011.O_0016(0, "备份成功！");
                } catch (IOException e) {
                    e.printStackTrace();
                    file2.delete();
                    p_0023.O_0011.O_0016(1, "备份数据失败！");
                }
            } catch (Throwable th) {
                th.printStackTrace();
                p_0023.O_0011.O_0016(1, "备份失败！");
            }
            O_0008(O_0009());
        }
    }
}
