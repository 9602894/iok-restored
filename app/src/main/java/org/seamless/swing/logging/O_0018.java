package org.seamless.swing.logging;

import java.awt.Component;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0018 extends DefaultTableCellRenderer {
    protected SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm:ss:SSS");

    public abstract ImageIcon getDebugIcon();

    public abstract ImageIcon getInfoIcon();

    public Component getTableCellRendererComponent(JTable jTable, Object obj, boolean z, boolean z2, int i, int i2) {
        O_0022 o_0022 = (O_0022) obj;
        if (i2 != 0) {
            if (i2 == 1) {
                return super.getTableCellRendererComponent(jTable, this.dateFormat.format(new Date(o_0022.O_0001().longValue())), z, z2, i, i2);
            }
            if (i2 != 2) {
                return i2 != 3 ? super.getTableCellRendererComponent(jTable, o_0022.O_0003().replaceAll("\n", "<NL>").replaceAll("\r", "<CR>"), z, z2, i, i2) : super.getTableCellRendererComponent(jTable, o_0022.O_0006(), z, z2, i, i2);
            }
            return super.getTableCellRendererComponent(jTable, o_0022.O_0005(), z, z2, i, i2);
        }
        if (o_0022.O_0002().equals(Level.SEVERE) || o_0022.O_0002().equals(Level.WARNING)) {
            return new JLabel(getWarnErrorIcon());
        }
        if (o_0022.O_0002().equals(Level.FINE)) {
            return new JLabel(getDebugIcon());
        }
        return (o_0022.O_0002().equals(Level.FINER) || o_0022.O_0002().equals(Level.FINEST)) ? new JLabel(getTraceIcon()) : new JLabel(getInfoIcon());
    }

    public abstract ImageIcon getTraceIcon();

    public abstract ImageIcon getWarnErrorIcon();
}
