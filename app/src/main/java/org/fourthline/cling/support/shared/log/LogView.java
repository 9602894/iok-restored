package org.fourthline.cling.support.shared.log;

import java.util.List;
import org.fourthline.cling.support.shared.View;
import org.seamless.swing.logging.O_0002;
import org.seamless.swing.logging.O_0022;

/* JADX INFO: loaded from: classes2.dex */
public interface LogView extends View<LogView.Presenter> {

    public interface LogCategories extends List<O_0002> {
    }

    public interface Presenter {
        void init();

        void onExpand(O_0022 o_0022);

        void pushMessage(O_0022 o_0022);
    }

    void dispose();

    void pushMessage(O_0022 o_0022);
}
