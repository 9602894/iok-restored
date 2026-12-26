package org.fourthline.cling.support.shared;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.seamless.swing.O_0003;

/* JADX INFO: loaded from: classes2.dex */
public class PlatformApple {

    public static class AppListenerProxy implements InvocationHandler {
        private O_0003 appController;
        private Object object;

        private AppListenerProxy(Object obj, O_0003 o_0003) {
            this.object = obj;
            this.appController = o_0003;
        }

        public static Object newInstance(Object obj, O_0003 o_0003) {
            return Proxy.newProxyInstance(obj.getClass().getClassLoader(), obj.getClass().getInterfaces(), new AppListenerProxy(obj, o_0003));
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object objInvoke = null;
            try {
                if ("handleQuit".equals(method.getName())) {
                    O_0003 o_0003 = this.appController;
                    if (o_0003 != null) {
                        o_0003.dispose();
                        if (this.appController.getView() instanceof java.awt.Window) {
                            ((java.awt.Window) this.appController.getView()).dispose();
                        }
                    }
                } else {
                    objInvoke = method.invoke(this.object, objArr);
                }
            } catch (Exception unused) {
            }
            return objInvoke;
        }
    }

    public static void setup(O_0003 o_0003, String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
        System.setProperty("apple.laf.useScreenMenuBar", "true");
        System.setProperty("com.apple.mrj.application.apple.menu.about.name", str);
        System.setProperty("apple.awt.showGrowBox", "true");
        Class<?> cls = Class.forName("com.apple.eawt.Application");
        try { cls.getDeclaredMethod("addApplicationListener", Class.forName("com.apple.eawt.ApplicationListener")).invoke(cls.newInstance(), AppListenerProxy.newInstance(Class.forName("com.apple.eawt.ApplicationAdapter").newInstance(), o_0003)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }
}
