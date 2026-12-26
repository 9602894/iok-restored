package org.fourthline.cling.model.action;

import org.fourthline.cling.model.VariableValue;
import org.fourthline.cling.model.meta.ActionArgument;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.Datatype;

/* JADX INFO: loaded from: classes2.dex */
public class ActionArgumentValue<S extends Service> extends VariableValue {
    private final ActionArgument<S> argument;

    public ActionArgumentValue(ActionArgument<S> actionArgument, Object obj) {
        super(actionArgument.getDatatype(),
                obj != null && obj.getClass().isEnum() ? obj.toString() : obj);
        this.argument = actionArgument;
    }

    public ActionArgument<S> getArgument() {
        return this.argument;
    }
}
