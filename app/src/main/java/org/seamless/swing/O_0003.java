package org.seamless.swing;

import java.awt.Container;
import java.awt.event.ActionListener;
import java.awt.event.WindowListener;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface O_0003 extends ActionListener, WindowListener {
    void dispose();

    void fireEvent(O_0009 o_0009, boolean z);

    List getSubControllers();

    Container getView();
}
