package org.fourthline.cling.support.shared.log.impl;

import javax.annotation.PreDestroy;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.event.Event;
import javax.inject.Inject;
import javax.swing.SwingUtilities;
import org.fourthline.cling.support.shared.TextExpand;
import org.fourthline.cling.support.shared.log.LogView;
import org.seamless.swing.logging.O_0022;

/* JADX INFO: loaded from: classes2.dex */
@ApplicationScoped
public class LogPresenter implements LogView.Presenter {

    @Inject
    protected Event<TextExpand> textExpandEvent;

    @Inject
    protected LogView view;

    @PreDestroy
    public void destroy() {
        SwingUtilities.invokeLater(new Runnable() { // from class: org.fourthline.cling.support.shared.log.impl.LogPresenter.1
            @Override // java.lang.Runnable
            public void run() {
                LogPresenter.this.view.dispose();
            }
        });
    }

    @Override // org.fourthline.cling.support.shared.log.LogView.Presenter
    public void init() {
        this.view.setPresenter(this);
    }

    @Override // org.fourthline.cling.support.shared.log.LogView.Presenter
    public void onExpand(O_0022 o_0022) {
        this.textExpandEvent.fire(new TextExpand(o_0022.O_0003()));
    }

    @Override // org.fourthline.cling.support.shared.log.LogView.Presenter
    public void pushMessage(final O_0022 o_0022) {
        SwingUtilities.invokeLater(new Runnable() { // from class: org.fourthline.cling.support.shared.log.impl.LogPresenter.2
            @Override // java.lang.Runnable
            public void run() {
                LogPresenter.this.view.pushMessage(o_0022);
            }
        });
    }
}
