package org.seamless.swing.logging;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import javax.swing.table.AbstractTableModel;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0021 extends AbstractTableModel {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f4527O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f4528O_0002 = false;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ArrayList f4529O_0003 = new ArrayList();

    public O_0021(int i) {
        this.f4527O_0001 = i;
    }

    @Override // javax.swing.table.TableModel
    public int getRowCount() {
        return O_0002();
    }

    @Override // javax.swing.table.TableModel
    public int getColumnCount() {
        return 5;
    }

    @Override // javax.swing.table.TableModel
    public Object getValueAt(int i, int i2) {
        return O_0003(i);
    }

    @Override // javax.swing.table.AbstractTableModel, javax.swing.table.TableModel
    public Class<?> getColumnClass(int i) {
        return O_0022.class;
    }

    @Override // javax.swing.table.AbstractTableModel, javax.swing.table.TableModel
    public String getColumnName(int i) {
        switch (i) {
            case 0:
                return "";
            case 1:
                return "Time";
            case 2:
                return "Thread";
            case 3:
                return "Category";
            case 4:
                return "Message";
            default:
                return super.getColumnName(i);
        }
    }

    public final void O_0001() {
        this.f4529O_0003.clear();
        fireTableDataChanged();
    }

    public final int O_0002() {
        return this.f4529O_0003.size();
    }

    public final Object O_0003(int i) {
        return this.f4529O_0003.get(i);
    }

    public final boolean O_0006() {
        return this.f4528O_0002;
    }

    public final synchronized void O_0005(O_0022 o_0022) {
        try {
            if (this.f4528O_0002) {
                return;
            }
            if (this.f4527O_0001 != Integer.MAX_VALUE) {
                Iterator it = this.f4529O_0003.iterator();
                long time = new Date().getTime();
                while (it.hasNext()) {
                    O_0022 o_00222 = (O_0022) it.next();
                    if (o_00222.O_0001().longValue() + ((long) (this.f4527O_0001 * 1000)) < time) {
                        it.remove();
                    }
                }
            }
            this.f4529O_0003.add(o_0022);
            fireTableDataChanged();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void O_0009(int i) {
        this.f4527O_0001 = i;
    }

    public final void O_0008(boolean z) {
        this.f4528O_0002 = z;
    }
}
