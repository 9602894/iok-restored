package org.fourthline.cling.support.shared;

import java.util.ArrayList;
import java.util.logging.Level;
import org.seamless.swing.logging.O_0001;
import org.seamless.swing.logging.O_0002;

/* JADX INFO: loaded from: classes2.dex */
public class CoreLogCategories extends ArrayList<O_0002> {
    public CoreLogCategories() {
        super(10);
        Level level = Level.FINE;
        O_0001 o_0001 = new O_0001("UDP communication", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001()});
        Level level2 = Level.FINER;
        add(new O_0002("Network", new O_0001[]{o_0001, new O_0001("UDP datagram processing and content", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001()}), new O_0001("TCP communication", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001()}), new O_0001("SOAP action message processing and content", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001()}), new O_0001("GENA event message processing and content", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001()}), new O_0001("HTTP header processing", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001()})}));
        add(new O_0002("UPnP Protocol", new O_0001[]{new O_0001("Discovery (Notification & Search)", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001()}), new O_0001("Description", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001()}), new O_0001("Control", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001()}), new O_0001("GENA ", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001()})}));
        add(new O_0002("Core", new O_0001[]{new O_0001("Router", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001()}), new O_0001("Registry", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001()}), new O_0001("Local service binding & invocation", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001(), new com.bumptech.glide.manager.O_0001()}), new O_0001("Control Point interaction", new com.bumptech.glide.manager.O_0001[]{new com.bumptech.glide.manager.O_0001()})}));
    }
}
