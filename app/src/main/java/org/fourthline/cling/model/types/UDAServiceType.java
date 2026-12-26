package org.fourthline.cling.model.types;

import p_0008.O_0001;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class UDAServiceType extends ServiceType {
    public static final String DEFAULT_NAMESPACE = "schemas-upnp-org";
    public static final Pattern PATTERN = Pattern.compile("urn:schemas-upnp-org:service:([a-zA-Z_0-9\\-]{1,64}):([0-9]+).*");

    public UDAServiceType(String str) {
        this(str, 1);
    }

    public static UDAServiceType valueOf(String str) {
        Matcher matcher = PATTERN.matcher(str);
        try {
            if (matcher.matches()) {
                return new UDAServiceType(matcher.group(1), Integer.valueOf(matcher.group(2)).intValue());
            }
            throw new InvalidValueException(O_0001.O_0029("Can't parse UDA service type string (namespace/type/version): ", str));
        } catch (RuntimeException e) {
            throw new InvalidValueException("Can't parse UDA service type string (namespace/type/version) '" + str + "': " + e.toString());
        }
    }

    public UDAServiceType(String str, int i) {
        super("schemas-upnp-org", str, i);
    }
}
