package com.github.tvbox.osc.ui.dialog;

import p_0037.O_0089;
import androidx.recyclerview.widget.GridLayoutManager;
import com.github.tvbox.osc.bean.ShortcutsMenuItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0084 extends O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final CustomRecyclerView f3215O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0089 f3216O_0002;

    public O_0084(LivePlayActivity livePlayActivity) {
        super(livePlayActivity);
        setContentView(R.layout.dialog_shortcuts_menu);
        setCanceledOnTouchOutside(true);
        CustomRecyclerView customRecyclerView = (CustomRecyclerView) findViewById(R.id.shortcuts_GridView);
        this.f3215O_0001 = customRecyclerView;
        customRecyclerView.setLayoutManager(new GridLayoutManager(livePlayActivity, 5));
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        ArrayList arrayList = new ArrayList();
        o_0018O_0004.getClass();
        ArrayList arrayList2 = (ArrayList) Hawk.get("Shortcuts_ENU_list", arrayList);
        for (ShortcutsMenuItem shortcutsMenuItem : ShortcutsMenuItem.menuItems) {
            shortcutsMenuItem.setSelected(arrayList2.contains(shortcutsMenuItem.getFunction()));
        }
        O_0089 o_0089 = new O_0089(livePlayActivity, ShortcutsMenuItem.menuItems);
        this.f3216O_0002 = o_0089;
        this.f3215O_0001.setAdapter(o_0089);
        o_0089.setOnSelectListener(new p_0023.O_0019(this, 17));
    }
}
