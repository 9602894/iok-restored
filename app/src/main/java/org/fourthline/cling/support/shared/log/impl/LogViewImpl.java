package org.fourthline.cling.support.shared.log.impl;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.tencent.smtt.sdk.TbsListener;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.enterprise.event.Event;
import javax.inject.Inject;
import javax.inject.Singleton;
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
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import org.fourthline.cling.support.shared.CenterWindow;
import org.fourthline.cling.support.shared.log.LogView;
import org.seamless.swing.O_0002;
import org.seamless.swing.logging.O_0009;
import org.seamless.swing.logging.O_0016;
import org.seamless.swing.logging.O_0017;
import org.seamless.swing.logging.O_0022;
import org.seamless.swing.logging.O_0018;
import org.seamless.swing.logging.O_0021;

/* JADX INFO: loaded from: classes2.dex */
@Singleton
public class LogViewImpl extends JPanel implements LogView {

    @Inject
    protected Event<CenterWindow> centerWindowEvent;

    @Inject
    protected LogView.LogCategories logCategories;
    protected O_0009 logCategorySelector;
    protected JTable logTable;
    protected O_0021 logTableModel;
    protected LogView.Presenter presenter;
    protected final JToolBar toolBar = new JToolBar();
    protected final JButton configureButton = new JButton("Options...", O_0002.O_0005(O_0017.class, "img/configure.png"));
    protected final JButton clearButton = new JButton("Clear Log", O_0002.O_0005(O_0017.class, "img/removetext.png"));
    protected final JButton copyButton = new JButton("Copy", O_0002.O_0005(O_0017.class, "img/copyclipboard.png"));
    protected final JButton expandButton = new JButton("Expand", O_0002.O_0005(O_0017.class, "img/viewtext.png"));
    protected final JButton pauseButton = new JButton("Pause/Continue Log", O_0002.O_0005(O_0017.class, "img/pause.png"));
    protected final JLabel pauseLabel = new JLabel(" (Active)");
    protected final JComboBox expirationComboBox = new JComboBox(O_0016.values());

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
        this.logTable.getColumnModel().getColumn(2).setMinWidth(110);
        this.logTable.getColumnModel().getColumn(2).setMaxWidth(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        this.logTable.getColumnModel().getColumn(3).setPreferredWidth(TbsListener.ErrorCode.STARTDOWNLOAD_API_LEVEL_BELOW_FROYO);
        this.logTable.getColumnModel().getColumn(3).setMaxWidth(TbsListener.ErrorCode.INFO_CODE_BASE);
        this.logTable.getColumnModel().getColumn(4).setPreferredWidth(600);
    }

    @Override // org.fourthline.cling.support.shared.View
    public Component asUIComponent() {
        return this;
    }

    @Override // org.fourthline.cling.support.shared.log.LogView
    public void dispose() {
        this.logCategorySelector.dispose();
    }

    public ImageIcon getDebugIcon() {
        return O_0002.O_0006(O_0017.class, "img/debug.png");
    }

    public O_0016 getDefaultExpiration() {
        return O_0016.SIXTY_SECONDS;
    }

    public int getExpandMessageCharacterLimit() {
        return 100;
    }

    public ImageIcon getInfoIcon() {
        return O_0002.O_0006(O_0017.class, "img/info.png");
    }

    public List<O_0022> getSelectedMessages() {
        ArrayList arrayList = new ArrayList();
        for (int i : this.logTable.getSelectedRows()) {
            arrayList.add((O_0022) this.logTableModel.O_0003(i));
        }
        return arrayList;
    }

    public ImageIcon getTraceIcon() {
        return O_0002.O_0006(O_0017.class, "img/trace.png");
    }

    public ImageIcon getWarnErrorIcon() {
        return O_0002.O_0006(O_0017.class, "img/warn.png");
    }

    @PostConstruct
    public void init() {
        setLayout(new BorderLayout());
        O_0016 defaultExpiration = getDefaultExpiration();
        this.logCategorySelector = new O_0009(this.logCategories);
        this.logTableModel = new O_0021(defaultExpiration.getSeconds());
        JTable jTable = new JTable(this.logTableModel);
        this.logTable = jTable;
        jTable.setDefaultRenderer(O_0022.class, new O_0018() { // from class: org.fourthline.cling.support.shared.log.impl.LogViewImpl.1
            @Override // org.seamless.swing.logging.O_0018
            public ImageIcon getDebugIcon() {
                return LogViewImpl.this.getDebugIcon();
            }

            @Override // org.seamless.swing.logging.O_0018
            public ImageIcon getInfoIcon() {
                return LogViewImpl.this.getInfoIcon();
            }

            @Override // org.seamless.swing.logging.O_0018
            public ImageIcon getTraceIcon() {
                return LogViewImpl.this.getTraceIcon();
            }

            @Override // org.seamless.swing.logging.O_0018
            public ImageIcon getWarnErrorIcon() {
                return LogViewImpl.this.getWarnErrorIcon();
            }
        });
        this.logTable.setCellSelectionEnabled(false);
        this.logTable.setRowSelectionAllowed(true);
        this.logTable.getSelectionModel().addListSelectionListener(new ListSelectionListener() { // from class: org.fourthline.cling.support.shared.log.impl.LogViewImpl.2
            public void valueChanged(ListSelectionEvent listSelectionEvent) {
                if (!listSelectionEvent.getValueIsAdjusting() && listSelectionEvent.getSource() == LogViewImpl.this.logTable.getSelectionModel()) {
                    int[] selectedRows = LogViewImpl.this.logTable.getSelectedRows();
                    if (selectedRows == null || selectedRows.length == 0) {
                        LogViewImpl.this.copyButton.setEnabled(false);
                        LogViewImpl.this.expandButton.setEnabled(false);
                    } else {
                        if (selectedRows.length != 1) {
                            LogViewImpl.this.copyButton.setEnabled(true);
                            LogViewImpl.this.expandButton.setEnabled(false);
                            return;
                        }
                        LogViewImpl.this.copyButton.setEnabled(true);
                        if (((O_0022) LogViewImpl.this.logTableModel.O_0003(selectedRows[0])).O_0003().length() > LogViewImpl.this.getExpandMessageCharacterLimit()) {
                            LogViewImpl.this.expandButton.setEnabled(true);
                        } else {
                            LogViewImpl.this.expandButton.setEnabled(false);
                        }
                    }
                }
            }
        });
        adjustTableUI();
        initializeToolBar(defaultExpiration);
        setPreferredSize(new Dimension(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 100));
        setMinimumSize(new Dimension(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 50));
        add(new JScrollPane(this.logTable), "Center");
        add(this.toolBar, "South");
    }

    public void initializeToolBar(O_0016 o_0016) {
        this.configureButton.setFocusable(false);
        this.configureButton.addActionListener(new ActionListener() { // from class: org.fourthline.cling.support.shared.log.impl.LogViewImpl.3
            public void actionPerformed(ActionEvent actionEvent) {
                LogViewImpl logViewImpl = LogViewImpl.this;
                logViewImpl.centerWindowEvent.fire(new CenterWindow(logViewImpl.logCategorySelector));
                O_0009 o_0009 = LogViewImpl.this.logCategorySelector;
                o_0009.setVisible(!o_0009.isVisible());
            }
        });
        this.clearButton.setFocusable(false);
        this.clearButton.addActionListener(new ActionListener() { // from class: org.fourthline.cling.support.shared.log.impl.LogViewImpl.4
            public void actionPerformed(ActionEvent actionEvent) {
                LogViewImpl.this.logTableModel.O_0001();
            }
        });
        this.copyButton.setFocusable(false);
        this.copyButton.setEnabled(false);
        this.copyButton.addActionListener(new ActionListener() { // from class: org.fourthline.cling.support.shared.log.impl.LogViewImpl.5
            public void actionPerformed(ActionEvent actionEvent) {
                StringBuilder sb = new StringBuilder();
                Iterator<O_0022> it = LogViewImpl.this.getSelectedMessages().iterator();
                while (it.hasNext()) {
                    sb.append(it.next().toString());
                    sb.append("\n");
                }
                O_0002.O_0003(sb.toString());
            }
        });
        this.expandButton.setFocusable(false);
        this.expandButton.setEnabled(false);
        this.expandButton.addActionListener(new ActionListener() { // from class: org.fourthline.cling.support.shared.log.impl.LogViewImpl.6
            public void actionPerformed(ActionEvent actionEvent) {
                List<O_0022> selectedMessages = LogViewImpl.this.getSelectedMessages();
                if (selectedMessages.size() != 1) {
                    return;
                }
                LogViewImpl.this.presenter.onExpand(selectedMessages.get(0));
            }
        });
        this.pauseButton.setFocusable(false);
        this.pauseButton.addActionListener(new ActionListener() { // from class: org.fourthline.cling.support.shared.log.impl.LogViewImpl.7
            public void actionPerformed(ActionEvent actionEvent) {
                O_0021 o_0021 = LogViewImpl.this.logTableModel;
                o_0021.O_0008(!o_0021.O_0006());
                if (LogViewImpl.this.logTableModel.O_0006()) {
                    LogViewImpl.this.pauseLabel.setText(" (Paused)");
                } else {
                    LogViewImpl.this.pauseLabel.setText(" (Active)");
                }
            }
        });
        this.expirationComboBox.setSelectedItem(o_0016);
        this.expirationComboBox.setMaximumSize(new Dimension(100, 32));
        this.expirationComboBox.addActionListener(new ActionListener() { // from class: org.fourthline.cling.support.shared.log.impl.LogViewImpl.8
            public void actionPerformed(ActionEvent actionEvent) {
                LogViewImpl.this.logTableModel.O_0009(((O_0016) ((JComboBox) actionEvent.getSource()).getSelectedItem()).getSeconds());
            }
        });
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

    @Override // org.fourthline.cling.support.shared.log.LogView
    public void pushMessage(O_0022 o_0022) {
        this.logTableModel.O_0005(o_0022);
        if (this.logTableModel.O_0006()) {
            return;
        }
        JTable jTable = this.logTable;
        jTable.scrollRectToVisible(jTable.getCellRect(this.logTableModel.O_0002() - 1, 0, true));
    }

    @Override // org.fourthline.cling.support.shared.View
    public void setPresenter(LogView.Presenter presenter) {
        this.presenter = presenter;
    }
}
