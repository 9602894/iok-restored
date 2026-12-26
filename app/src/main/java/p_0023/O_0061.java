package p_0023;

import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes.dex */
public final class O_0061 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final SimpleDateFormat f1580O_0001 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

    public static int O_0001() {
        return new int[]{-1, 2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22}[O_0018.O_0004().O_0003()];
    }

    public static void O_0002(FilterInputStream filterInputStream) {
        try {
            try {
                try {
                    SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
                    sAXParserFactoryNewInstance.setNamespaceAware(false);
                    sAXParserFactoryNewInstance.setValidating(false);
                    XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
                    O_0083 o_0083 = new O_0083();
                    HashMap map = o_0083.f1585O_0005;
                    HashMap map2 = o_0083.f1584O_0006;
                    xMLReader.setContentHandler(o_0083);
                    InputSource inputSource = new InputSource(new BufferedInputStream(filterInputStream, 65536));
                    inputSource.setEncoding("UTF-8");
                    xMLReader.parse(inputSource);
                    O_0011.O_0016(0, "解析完成并保存" + O_0008.O_0005(App.f2953O_0001).O_0001(map2, map) + "个节目至本地");
                    LivePlayActivity.f2961O_0077.clear();
                    map2.clear();
                    map.clear();
                    filterInputStream.close();
                } catch (Throwable th) {
                    try {
                        filterInputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                }
            } catch (Exception e2) {
                O_0011.O_0016(1, "XmlTv EPG解析出错: " + e2.getMessage());
                filterInputStream.close();
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
    }
}
