package org.fourthline.cling.support.model.dlna.message.header;

import p_0008.O_0001;
import java.util.EnumMap;
import org.fourthline.cling.support.model.dlna.DLNAAttribute;

/* JADX INFO: loaded from: classes2.dex */
public class ContentFeaturesHeader extends DLNAHeader<EnumMap<DLNAAttribute.Type, DLNAAttribute>> {
    public ContentFeaturesHeader() {
        setValue(new EnumMap(DLNAAttribute.Type.class));
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String getString() {
        String string = "";
        for (DLNAAttribute.Type type : DLNAAttribute.Type.values()) {
            String string2 = getValue().containsKey(type) ? getValue().get(type).getString() : null;
            if (string2 != null && string2.length() != 0) {
                StringBuilder sbO_0020 = O_0001.O_0020(string);
                sbO_0020.append(string.length() == 0 ? "" : ";");
                sbO_0020.append(type.getAttributeName());
                sbO_0020.append("=");
                sbO_0020.append(string2);
                string = sbO_0020.toString();
            }
        }
        return string;
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public void setString(String str) {
        DLNAAttribute.Type typeValueOfAttributeName;
        if (str.length() != 0) {
            for (String str2 : str.split(";")) {
                String[] strArrSplit = str2.split("=");
                if (strArrSplit.length == 2 && (typeValueOfAttributeName = DLNAAttribute.Type.valueOfAttributeName(strArrSplit[0])) != null) {
                    getValue().put(typeValueOfAttributeName, DLNAAttribute.newInstance(typeValueOfAttributeName, strArrSplit[1], ""));
                }
            }
        }
    }
}
