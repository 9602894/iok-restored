package p_0065;

import java.io.Serializable;
import java.util.Enumeration;
import java.util.ResourceBundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0005 implements O_0009, O_0008, Serializable {
    private static final String LSTRING_FILE = "javax.servlet.LocalStrings";
    private static ResourceBundle lStrings = ResourceBundle.getBundle(LSTRING_FILE);
    private transient O_0008 config;

    @Override // p_0065.O_0008
    public String getInitParameter(String str) {
        O_0008 servletConfig = getServletConfig();
        if (servletConfig != null) {
            return servletConfig.getInitParameter(str);
        }
        throw new IllegalStateException(lStrings.getString("err.servlet_config_not_initialized"));
    }

    @Override // p_0065.O_0008
    public Enumeration<String> getInitParameterNames() {
        O_0008 servletConfig = getServletConfig();
        if (servletConfig != null) {
            return servletConfig.getInitParameterNames();
        }
        throw new IllegalStateException(lStrings.getString("err.servlet_config_not_initialized"));
    }

    public O_0008 getServletConfig() {
        return this.config;
    }

    @Override // p_0065.O_0008
    public O_0010 getServletContext() {
        O_0008 servletConfig = getServletConfig();
        if (servletConfig != null) {
            return servletConfig.getServletContext();
        }
        throw new IllegalStateException(lStrings.getString("err.servlet_config_not_initialized"));
    }

    public String getServletInfo() {
        return "";
    }

    @Override // p_0065.O_0008
    public String getServletName() {
        O_0008 servletConfig = getServletConfig();
        if (servletConfig != null) {
            return servletConfig.getServletName();
        }
        throw new IllegalStateException(lStrings.getString("err.servlet_config_not_initialized"));
    }

    @Override // p_0065.O_0009
    public void init(O_0008 o_0008) {
        this.config = o_0008;
        init();
    }

    public void log(String str) {
        O_0010 servletContext = getServletContext();
        ((p_0034.O_0005) ((org.eclipse.jetty.servlet.O_0008) servletContext).f4418O_0001.f1972O_0016).O_0013(getServletName() + ": " + str, new Object[0]);
    }

    @Override // p_0065.O_0009
    public abstract void service(O_0014 o_0014, O_0004 o_0004);

    public void init() {
    }

    public void log(String str, Throwable th) {
        ((p_0034.O_0005) ((org.eclipse.jetty.servlet.O_0008) getServletContext()).f4418O_0001.f1972O_0016).O_0011(getServletName() + ": " + str, th);
    }

    @Override // p_0065.O_0009
    public void destroy() {
    }
}
