package org.fourthline.cling.support.lastchange;

import p_0008.O_0001;
import com.bumptech.glide.O_0003;
import java.net.URI;
import java.util.Map;
import java.util.logging.Logger;
import org.fourthline.cling.model.types.Datatype;
import org.fourthline.cling.model.types.InvalidValueException;

/* JADX INFO: loaded from: classes2.dex */
public class EventedValueURI extends EventedValue<URI> {
    private static final Logger log = Logger.getLogger(EventedValueURI.class.getName());

    public EventedValueURI(URI uri) {
        super(uri);
    }

    @Override // org.fourthline.cling.support.lastchange.EventedValue
    public Datatype getDatatype() {
        return Datatype.Builtin.URI.getDatatype();
    }

    public EventedValueURI(Map.Entry<String, String>[] entryArr) {
        super(entryArr);
    }

    @Override // org.fourthline.cling.support.lastchange.EventedValue
    public URI valueOf(String str) {
        try {
            return (URI) super.valueOf(str);
        } catch (InvalidValueException e) {
            Logger logger = log;
            StringBuilder sbO_0031 = O_0001.O_0031("Ignoring invalid URI in evented value '", str, "': ");
            sbO_0031.append(O_0003.O_0018(e));
            logger.info(sbO_0031.toString());
            return null;
        }
    }
}
