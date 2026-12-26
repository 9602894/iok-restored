package org.fourthline.cling.support.model.dlna.message.header;

import p_0008.O_0001;
import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.model.message.header.InvalidHeaderException;
import org.fourthline.cling.model.types.PragmaType;

/* JADX INFO: loaded from: classes2.dex */
public class PragmaHeader extends DLNAHeader<List<PragmaType>> {
    public PragmaHeader() {
        setValue(new ArrayList());
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public String getString() {
        String string = "";
        for (PragmaType pragmaType : getValue()) {
            StringBuilder sbO_0020 = O_0001.O_0020(string);
            sbO_0020.append(string.length() == 0 ? "" : ",");
            sbO_0020.append(pragmaType.getString());
            string = sbO_0020.toString();
        }
        return string;
    }

    @Override // org.fourthline.cling.model.message.header.UpnpHeader
    public void setString(String str) {
        if (str.length() == 0) {
            throw new InvalidHeaderException("Invalid Pragma header value: ".concat(str));
        }
        if (str.endsWith(";")) {
            str = O_0001.O_0006(1, 0, str);
        }
        String[] strArrSplit = str.split("\\s*;\\s*");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            arrayList.add(PragmaType.valueOf(str2));
        }
    }
}
