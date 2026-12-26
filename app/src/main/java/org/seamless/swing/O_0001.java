package org.seamless.swing;

import java.awt.Container;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import javax.swing.AbstractButton;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 implements O_0003 {
    private static Logger log = Logger.getLogger(O_0001.class.getName());
    private O_0003 parentController;
    private Container view;
    private List<O_0003> subControllers = new ArrayList();
    private Map<String, O_0006> actions = new HashMap();
    private Map<Class, List<O_0008>> eventListeners = new HashMap();

    public O_0001(Container container) {
        this.view = container;
    }

    public void actionPerformed(ActionEvent actionEvent) {
        try {
            String actionCommand = ((AbstractButton) actionEvent.getSource()).getActionCommand();
            androidx.media3.common.O_0003.O_0009(this.actions.get(actionCommand));
            if (getParentController() != null) {
                log.fine("Passing action on to parent controller");
                this.parentController.actionPerformed(actionEvent);
            } else {
                throw new RuntimeException("Nobody is responsible for action command: " + actionCommand);
            }
        } catch (ClassCastException unused) {
            throw new IllegalArgumentException("Action source is not an Abstractbutton: " + actionEvent);
        }
    }

    public void deregisterAction(String str) {
        this.actions.remove(str);
    }

    @Override // org.seamless.swing.O_0003
    public void dispose() {
        log.fine("Disposing controller");
        Iterator<O_0003> it = this.subControllers.iterator();
        while (it.hasNext()) {
            it.next().dispose();
            it.remove();
        }
    }

    public void failedActionExecute() {
    }

    public void finalActionExecute() {
    }

    public void fireEvent(O_0009 o_0009) {
        fireEvent(o_0009, false);
    }

    public void fireEventGlobal(O_0009 o_0009) {
        fireEvent(o_0009, true);
    }

    public O_0003 getParentController() {
        return this.parentController;
    }

    @Override // org.seamless.swing.O_0003
    public List<O_0003> getSubControllers() {
        return this.subControllers;
    }

    @Override // org.seamless.swing.O_0003
    public Container getView() {
        return this.view;
    }

    public void postActionExecute() {
    }

    public void preActionExecute() {
    }

    public void registerAction(AbstractButton abstractButton, O_0006 o_0006) {
        abstractButton.removeActionListener(this);
        abstractButton.addActionListener(this);
        this.actions.put(abstractButton.getActionCommand(), o_0006);
    }

    public void registerEventListener(Class cls, O_0008 o_0008) {
        log.fine("Registering listener: " + o_0008 + " for event type: " + cls.getName());
        List<O_0008> arrayList = this.eventListeners.get(cls);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        arrayList.add(o_0008);
        this.eventListeners.put(cls, arrayList);
    }

    public void windowActivated(WindowEvent windowEvent) {
    }

    public void windowClosed(WindowEvent windowEvent) {
    }

    public void windowClosing(WindowEvent windowEvent) {
        dispose();
        if (getView() instanceof Window) {
            ((Window) getView()).dispose();
        }
    }

    public void windowDeactivated(WindowEvent windowEvent) {
    }

    public void windowDeiconified(WindowEvent windowEvent) {
    }

    public void windowIconified(WindowEvent windowEvent) {
    }

    public void windowOpened(WindowEvent windowEvent) {
    }

    @Override // org.seamless.swing.O_0003
    public void fireEvent(O_0009 o_0009, boolean z) {
        if (o_0009.alreadyFired(this)) {
            log.finest("Event already fired here, ignoring...");
        } else {
            log.finest("Event has not been fired already");
            if (this.eventListeners.get(o_0009.getClass()) != null) {
                log.finest("Have listeners for this type of event: " + this.eventListeners.get(o_0009.getClass()));
                Iterator<O_0008> it = this.eventListeners.get(o_0009.getClass()).iterator();
                if (it.hasNext()) {
                    androidx.media3.common.O_0003.O_0009(it.next());
                    StringBuilder sb = new StringBuilder("Processing event: ");
                    sb.append(o_0009.getClass().getName());
                    sb.append(" with listener: ");
                    throw null;
                }
            }
            o_0009.addFiredInController(this);
            log.fine("Passing event: " + o_0009.getClass().getName() + " DOWN in the controller hierarchy");
            Iterator<O_0003> it2 = this.subControllers.iterator();
            while (it2.hasNext()) {
                it2.next().fireEvent(o_0009, z);
            }
        }
        if (getParentController() == null || o_0009.alreadyFired(getParentController()) || !z) {
            log.finest("Event does not propagate up the tree from here");
            return;
        }
        log.fine("Passing event: " + o_0009.getClass().getName() + " UP in the controller hierarchy");
        getParentController().fireEvent(o_0009, z);
    }

    public void registerAction(AbstractButton abstractButton, String str, O_0006 o_0006) {
        abstractButton.setActionCommand(str);
        registerAction(abstractButton, o_0006);
    }

    public O_0001(Container container, O_0003 o_0003) {
        this.view = container;
        if (o_0003 != null) {
            this.parentController = o_0003;
            o_0003.getSubControllers().add(this);
        }
    }
}
