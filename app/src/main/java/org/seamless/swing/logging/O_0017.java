package org.seamless.swing.logging;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.tencent.smtt.sdk.TbsListener;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;
import org.fourthline.cling.support.shared.MainController;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0017 extends org.seamless.swing.O_0001 {
    public O_0017(MainController arg0, List<O_0002> arg1) { this(arg0, O_0016.SIXTY_SECONDS, arg1); }

    private final JButton clearButton;
    private final JButton configureButton;
    private final JButton copyButton;
    private final JButton expandButton;
    private final JComboBox expirationComboBox;
    private final O_0009 logCategorySelector;
    public final JTable logTable;
    public final O_0021 logTableModel;
    private final JButton pauseButton;
    private final JLabel pauseLabel;
    private final JToolBar toolBar;

    public O_0017(org.seamless.swing.O_0003 o_0003, O_0016 o_0016, List list) {
        super(new JPanel(new BorderLayout()), o_0003);
        JToolBar jToolBar = new JToolBar();
        this.toolBar = jToolBar;
        this.configureButton = createConfigureButton();
        this.clearButton = createClearButton();
        this.copyButton = createCopyButton();
        this.expandButton = createExpandButton();
        this.pauseButton = createPauseButton();
        this.pauseLabel = new JLabel(" (Active)");
        this.expirationComboBox = new JComboBox(O_0016.values());
        this.logCategorySelector = new O_0009(list);
        O_0021 o_0021 = new O_0021(o_0016.getSeconds());
        this.logTableModel = o_0021;
        JTable jTable = new JTable(o_0021);
        this.logTable = jTable;
        jTable.setDefaultRenderer(O_0022.class, new O_0008(this));
        jTable.setCellSelectionEnabled(false);
        jTable.setRowSelectionAllowed(true);
        jTable.getSelectionModel().addListSelectionListener(new O_0010());
        adjustTableUI();
        initializeToolBar(o_0016);
        getView().setPreferredSize(new Dimension(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 100));
        getView().setMinimumSize(new Dimension(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 50));
        getView().add(new JScrollPane(jTable), "Center");
        getView().add(jToolBar, "South");
    }

    public void adjustTableUI() {
        this.logTable.setFocusable(false);
        this.logTable.setRowHeight(18);
        this.logTable.getTableHeader().setReorderingAllowed(false);
        this.logTable.setBorder(BorderFactory.createEmptyBorder());
        this.logTable.getColumnModel().getColumn(0).setMinWidth(30);
        this.logTable.getColumnModel().getColumn(0).setMaxWidth(30);
        this.logTable.getColumnModel().getColumn(0).setResizable(false);
        this.logTable.getColumnModel().getColumn(1).setMinWidth(90);
        this.logTable.getColumnModel().getColumn(1).setMaxWidth(90);
        this.logTable.getColumnModel().getColumn(1).setResizable(false);
        this.logTable.getColumnModel().getColumn(2).setMinWidth(100);
        this.logTable.getColumnModel().getColumn(2).setMaxWidth(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        this.logTable.getColumnModel().getColumn(3).setPreferredWidth(TbsListener.ErrorCode.STARTDOWNLOAD_API_LEVEL_BELOW_FROYO);
        this.logTable.getColumnModel().getColumn(3).setMaxWidth(TbsListener.ErrorCode.INFO_CODE_BASE);
        this.logTable.getColumnModel().getColumn(4).setPreferredWidth(600);
    }

    public JButton createClearButton() {
        return new JButton("Clear Log", org.seamless.swing.O_0002.O_0005(O_0017.class, "img/removetext.png"));
    }

    public JButton createConfigureButton() {
        return new JButton("Options...", org.seamless.swing.O_0002.O_0005(O_0017.class, "img/configure.png"));
    }

    public JButton createCopyButton() {
        return new JButton("Copy", org.seamless.swing.O_0002.O_0005(O_0017.class, "img/copyclipboard.png"));
    }

    public JButton createExpandButton() {
        return new JButton("Expand", org.seamless.swing.O_0002.O_0005(O_0017.class, "img/viewtext.png"));
    }

    public JButton createPauseButton() {
        return new JButton("Pause/Continue Log", org.seamless.swing.O_0002.O_0005(O_0017.class, "img/pause.png"));
    }

    public ImageIcon getDebugIcon() {
        return org.seamless.swing.O_0002.O_0006(O_0017.class, "img/debug.png");
    }

    public int getExpandMessageCharacterLimit() {
        return 100;
    }

    public ImageIcon getInfoIcon() {
        return org.seamless.swing.O_0002.O_0006(O_0017.class, "img/info.png");
    }

    public O_0021 getLogTableModel() {
        return this.logTableModel;
    }

    public List<O_0022> getSelectedMessages() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.logTable.getSelectedRows()) {
            arrayList.add((O_0022) this.logTableModel.O_0003(i));
        }
        return arrayList;
    }

    public ImageIcon getTraceIcon() {
        return org.seamless.swing.O_0002.O_0006(O_0017.class, "img/trace.png");
    }

    public ImageIcon getWarnErrorIcon() {
        return org.seamless.swing.O_0002.O_0006(O_0017.class, "img/warn.png");
    }

    public void initializeToolBar(O_0016 o_0016) {
        this.configureButton.setFocusable(false);
        this.configureButton.addActionListener(new O_0012());
        this.clearButton.setFocusable(false);
        this.clearButton.addActionListener(new O_0014());
        this.copyButton.setFocusable(false);
        this.copyButton.setEnabled(false);
        this.copyButton.addActionListener(new O_0013());
        this.expandButton.setFocusable(false);
        this.expandButton.setEnabled(false);
        this.expandButton.addActionListener(new O_0004());
        this.pauseButton.setFocusable(false);
        this.pauseButton.addActionListener(new O_0011());
        this.expirationComboBox.setSelectedItem(o_0016);
        this.expirationComboBox.setMaximumSize(new Dimension(100, 32));
        this.expirationComboBox.addActionListener(new O_0015());
        this.toolBar.setFloatable(false);
        this.toolBar.add(this.copyButton);
        this.toolBar.add(this.expandButton);
        this.toolBar.add(Box.createHorizontalGlue());
        this.toolBar.add(this.configureButton);
        this.toolBar.add(this.clearButton);
        this.toolBar.add(this.pauseButton);
        this.toolBar.add(this.pauseLabel);
        this.toolBar.add(Box.createHorizontalGlue());
        this.toolBar.add(new JLabel("Clear after:"));
        this.toolBar.add(this.expirationComboBox);
    }

    public void pushMessage(O_0022 o_0022) {
        SwingUtilities.invokeLater(new O_0007(this, o_0022));
    }
}
