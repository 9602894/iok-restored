package org.seamless.swing.logging;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.Iterator;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JToolBar;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 extends JDialog {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final JPanel f4517O_0001;

    public O_0009(List list) {
        JPanel jPanel = new JPanel();
        this.f4517O_0001 = jPanel;
        setTitle("Select logging categories...");
        jPanel.setLayout(new BoxLayout(jPanel, 1));
        jPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            O_0001((O_0002) it.next());
        }
        JScrollPane jScrollPane = new JScrollPane(this.f4517O_0001);
        jScrollPane.setBorder(BorderFactory.createEmptyBorder());
        add(jScrollPane);
        setMaximumSize(new Dimension(750, 550));
        setResizable(false);
        pack();
    }

    public static void O_0002(O_0002 o_0002, JPanel jPanel) {
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new BoxLayout(jPanel2, 1));
        Iterator it = o_0002.O_0001().iterator();
        while (it.hasNext()) {
            JCheckBox jCheckBox = new JCheckBox(((O_0001) it.next()).O_0001());
            jCheckBox.setSelected(false);
            jCheckBox.setFocusable(false);
            jCheckBox.addItemListener(new O_0003());
            jPanel2.add(jCheckBox);
        }
        JToolBar jToolBar = new JToolBar();
        jToolBar.setFloatable(false);
        JButton jButton = new JButton("All");
        jButton.setFocusable(false);
        jButton.addActionListener(new O_0006());
        jToolBar.add(jButton);
        JButton jButton2 = new JButton("None");
        jButton2.setFocusable(false);
        jButton2.addActionListener(new O_0005());
        jToolBar.add(jButton2);
        jPanel.add(jPanel2, "Center");
        jPanel.add(jToolBar, "North");
    }

    public final void O_0001(O_0002 o_0002) {
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setBorder(BorderFactory.createTitledBorder(o_0002.O_0002()));
        O_0002(o_0002, jPanel);
        this.f4517O_0001.add(jPanel);
    }
}
