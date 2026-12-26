package org.seamless.xml;

import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.HashMap;
import java.util.logging.Logger;
import org.w3c.dom.ls.LSInput;
import org.w3c.dom.ls.LSResourceResolver;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 implements LSResourceResolver {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Logger f4536O_0002 = Logger.getLogger(O_0002.class.getName());

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final HashMap f4537O_0001;

    public O_0002(HashMap map) {
        this.f4537O_0001 = map;
    }

    @Override // org.w3c.dom.ls.LSResourceResolver
    public final LSInput resolveResource(String str, String str2, String str3, String str4, String str5) {
        String strO_0029 = p_0008.O_0001.O_0029("Trying to resolve system identifier URI in catalog: ", str4);
        Logger logger = f4536O_0002;
        logger.finest(strO_0029);
        URL url = (URL) this.f4537O_0001.get(URI.create(str4));
        if (url == null) {
            logger.info("System identifier not found in catalog, continuing with default resolution (this most likely means remote HTTP request!): " + str4);
            return null;
        }
        logger.finest("Loading catalog resource: " + url);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            O_0001 o_0001 = new O_0001();
            o_0001.f4535O_0001 = inputStreamOpenStream;
            return o_0001;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
