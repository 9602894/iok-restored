package p_0042;

import p_0004.O_0007;
import p_0033.O_0010;
import p_0023.O_0015;
import p_0023.O_0018;
import p_0056.O_0008;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0075;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import fi.iki.elonen.O_0012;
import fi.iki.elonen.O_0014;
import fi.iki.elonen.O_0004;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import org.fourthline.cling.model.ServiceReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends O_0004 {
    public O_0005(int arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public static int f1062O_0017 = 9978;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public App f1063O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public boolean f1064O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public O_0007 f1065O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public ArrayList f1066O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public ArrayList f1067O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public String f1068O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public boolean f1069O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public O_0015 f1070O_0016;

    public static String O_0008(String str, String str2) {
        File file = new File(p_0008.O_0001.O_0030(str, ServiceReference.DELIMITER, str2));
        File[] fileArrListFiles = file.listFiles();
        JsonObject jsonObject = new JsonObject();
        StringBuilder sb = new StringBuilder();
        sb.append("http://127.0.0.1:" + f1062O_0017 + ServiceReference.DELIMITER);
        sb.append("file/");
        jsonObject.addProperty("remote", sb.toString());
        jsonObject.addProperty("del", (Number) 0);
        if (str2.isEmpty()) {
            jsonObject.addProperty("parent", ".");
        } else {
            jsonObject.addProperty("parent", file.getParentFile().getAbsolutePath().replace(str + ServiceReference.DELIMITER, "").replace(str, ""));
        }
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            jsonObject.add("files", new JsonArray());
            return jsonObject.toString();
        }
        Arrays.sort(fileArrListFiles, new O_0006(0));
        JsonArray jsonArray = new JsonArray();
        for (File file2 : fileArrListFiles) {
            if (!file2.getName().startsWith(".")) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("name", file2.getName());
                jsonObject2.addProperty("path", file2.getAbsolutePath().replace(str + ServiceReference.DELIMITER, ""));
                long jLastModified = file2.lastModified();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(jLastModified);
                jsonObject2.addProperty("time", new SimpleDateFormat("yyyy/MM/dd aHH:mm:ss").format(calendar.getTime()));
                jsonObject2.addProperty("dir", Integer.valueOf(file2.isDirectory() ? 1 : 0));
                jsonArray.add(jsonObject2);
            } else if (file2.getName().equals(".tvbox_folder")) {
                jsonObject.addProperty("del", (Number) 1);
            }
        }
        jsonObject.add("files", jsonArray);
        return jsonObject.toString();
    }

    public static JSONObject O_0010() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (O_0010 o_0010 : (Iterable<O_0010>) (Iterable) (p_0023.O_0001.f1339O_0015)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("groupName", o_0010.f960O_0001);
            jSONObject2.put("groupNamePath", o_0010.f961O_0002);
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("categories", jSONArray);
        return jSONObject;
    }

    public static String O_0007(Context context) {
        int ipAddress = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress();
        if (ipAddress != 0) {
            return String.format("%d.%d.%d.%d", Integer.valueOf(ipAddress & 255), Integer.valueOf((ipAddress >> 8) & 255), Integer.valueOf((ipAddress >> 16) & 255), Integer.valueOf((ipAddress >> 24) & 255));
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
                String displayName = networkInterfaceNextElement.getDisplayName();
                if (displayName.equals("eth0") || displayName.equals("wlan0")) {
                    Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        InetAddress inetAddressNextElement = inetAddresses.nextElement();
                        if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                            return inetAddressNextElement.getHostAddress();
                        }
                    }
                }
            }
            return "0.0.0.0";
        } catch (SocketException e) {
            e.printStackTrace();
            return "0.0.0.0";
        }
    }

    public static void O_0013(File file, String str) throws IOException {
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        ZipFile zipFile = new ZipFile(file);
        Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
            InputStream inputStream = zipFile.getInputStream(zipEntryNextElement);
            StringBuilder sbO_0020 = p_0008.O_0001.O_0020(str);
            sbO_0020.append(File.separator);
            sbO_0020.append(zipEntryNextElement.getName());
            String string = sbO_0020.toString();
            if (zipEntryNextElement.isDirectory()) {
                File file3 = new File(string);
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                File file4 = new File(file3 + "/.tvbox_folder");
                if (!file4.exists()) {
                    file4.createNewFile();
                }
            } else {
                File file5 = new File(string);
                if (file5.exists()) {
                    file5.delete();
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(string));
                byte[] bArr = new byte[2048];
                for (int i = inputStream.read(bArr); i > 0; i = inputStream.read(bArr)) {
                    bufferedOutputStream.write(bArr, 0, i);
                }
                bufferedOutputStream.close();
            }
        }
    }


    /* Restored NanoHTTPD IHTTPSession.getParms(): flattened parameters. */
    private static HashMap O_0020(fi.iki.elonen.O_0005 o_0005) {
        HashMap hashMap = new HashMap();
        if (o_0005.f3972O_0010 != null) {
            for (Object obj : o_0005.f3972O_0010.entrySet()) {
                java.util.Map.Entry entry = (java.util.Map.Entry) obj;
                Object value = entry.getValue();
                if (value instanceof java.util.List) {
                    java.util.List list = (java.util.List) value;
                    hashMap.put(entry.getKey(), list.isEmpty() ? null : list.get(0));
                } else {
                    hashMap.put(entry.getKey(), value);
                }
            }
        }
        return hashMap;
    }

    /* Restored NanoHTTPD IHTTPSession.parseBody(files). */
    private static void O_0021(fi.iki.elonen.O_0005 o_0005, HashMap hashMap) throws O_0014 {
        try {
            String str = (String) o_0005.f3973O_0007.get("content-length");
            long j = 0;
            if (str != null) {
                try {
                    j = Long.parseLong(str.trim());
                } catch (NumberFormatException unused) {
                }
            }
            if (j <= 0) {
                return;
            }
            if (j > 104857600L) {
                throw new O_0014(fi.iki.elonen.O_0007.INTERNAL_ERROR, "SERVER INTERNAL ERROR: request body too large");
            }
            byte[] bArr = new byte[(int) j];
            int i = 0;
            while (i < bArr.length) {
                int i2 = o_0005.f3967O_0003.read(bArr, i, bArr.length - i);
                if (i2 == -1) {
                    break;
                }
                i += i2;
            }
            fi.iki.elonen.O_0002 o_0002 = new fi.iki.elonen.O_0002((String) o_0005.f3973O_0007.get("content-type"));
            if ("multipart/form-data".equalsIgnoreCase(o_0002.f3958O_0002)) {
                o_0005.O_0002(o_0002, java.nio.ByteBuffer.wrap(bArr, 0, i), o_0005.f3972O_0010, hashMap);
            } else if ("application/x-www-form-urlencoded".equalsIgnoreCase(o_0002.f3958O_0002)) {
                o_0005.O_0003(new String(bArr, 0, i, o_0002.O_0001()), o_0005.f3972O_0010);
            } else if (i > 0) {
                hashMap.put("postData", new String(bArr, 0, i, o_0002.O_0001()));
            }
        } catch (O_0014 e) {
            throw e;
        } catch (Throwable th) {
            throw new O_0014(fi.iki.elonen.O_0007.INTERNAL_ERROR, "SERVER INTERNAL ERROR: " + th.getMessage(), th instanceof Exception ? (Exception) th : null);
        }
    }

    public final O_0012 O_0012(fi.iki.elonen.O_0005 o_0005) {
        String str;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        String str2;
        String str3;
        p_0033.O_0009 o_0009;
        p_0033.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
        byte[] bArrLookupHttpsForwardSync;
        String string = null;
        String str4;
        String strConcat = "";
        p_0080.O_0006.O_0002().O_0009(new O_0007(19));
        boolean zIsEmpty = o_0005.f3970O_0009.isEmpty();
        ArrayList<O_0009> arrayList = this.f1066O_0013;
        if (zIsEmpty) {
            str = "";
        } else {
            String strTrim = o_0005.f3970O_0009.trim();
            if (strTrim.indexOf(63) >= 0) {
                strTrim = strTrim.substring(0, strTrim.indexOf(63));
            }
            fi.iki.elonen.O_0009 o_00092 = o_0005.f3971O_0008;
            if (o_00092 == fi.iki.elonen.O_0009.GET) {
                for (O_0009 o_00093 : arrayList) {
                    if (o_00093.O_0002(o_0005, strTrim)) {
                        return o_00093.O_0001(strTrim, O_0020(o_0005));
                    }
                }
                if (strTrim.equals("/proxy")) {
                    HashMap mapO_0008 = O_0020(o_0005);
                    mapO_0008.putAll(o_0005.f3973O_0007);
                    mapO_0008.put("request-headers", new Gson().toJson(o_0005.f3973O_0007));
                    if (mapO_0008.containsKey("do")) {
                        Object[] objArrProxyInvoke = p_0051.O_0001.O_0002().f884O_0005.proxyInvoke(mapO_0008);
                        int iIntValue = ((Integer) objArrProxyInvoke[0]).intValue();
                        String str5 = (String) objArrProxyInvoke[1];
                        Object obj = objArrProxyInvoke[2];
                        O_0012 o_0012 = new O_0012(fi.iki.elonen.O_0007.lookup(iIntValue), str5, obj != null ? (InputStream) obj : null, -1L);
                        if (objArrProxyInvoke.length > 3) {
                            try {
                                HashMap map = (HashMap) objArrProxyInvoke[3];
                                for (String str6 : (Iterable<String>) (Iterable) (map.keySet())) {
                                    o_0012.f3985O_0005.put(str6, (String) map.get(str6));
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                        return o_0012;
                    }
                } else {
                    HashMap map2 = O_0015.f1424O_0006;
                    if (strTrim.contains("/ku9/ts-js/")) {
                        try {
                            if (!this.f1069O_0015 || (str4 = this.f1068O_0011) == null) {
                                String strO_0003 = this.f1070O_0016.O_0003(LivePlayActivity.f2958O_0069.f3097O_0043.O_0002());
                                LivePlayActivity.f2969O_0105 = false;
                                if (strO_0003 != null) {
                                    O_0075.f3217O_0003.put("JsReturn", strO_0003);
                                    JSONObject jSONObject = new JSONObject(strO_0003);
                                    if (!jSONObject.has("m3u8")) {
                                        throw new Exception("m3u8 is not exist");
                                    }
                                    string = jSONObject.getString("m3u8");
                                } else {
                                    string = null;
                                }
                            } else {
                                this.f1069O_0015 = false;
                                string = str4;
                            }
                        } catch (Exception e) {
                            p_0008.O_0001.O_0026(e, new StringBuilder("m3u8切片获取失败 "), 1);
                        }
                        return string != null ? O_0004.O_0003(fi.iki.elonen.O_0007.OK, "application/vnd.apple.mpegurl", string) : O_0004.O_0003(fi.iki.elonen.O_0007.NOT_FOUND, "text/plain", "Not Found");
                    }
                    if (strTrim.startsWith("/file/")) {
                        try {
                            String strSubstring = strTrim.substring(6);
                            String str7 = p_0023.O_0001.f1327O_0003;
                            String str8 = str7 + ServiceReference.DELIMITER + strSubstring;
                            File file = new File(str8);
                            if (file.exists()) {
                                return file.isFile() ? new O_0012(fi.iki.elonen.O_0007.OK, "application/octet-stream", new FileInputStream(file), -1L) : O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", O_0008(str7, strSubstring));
                            }
                            return O_0004.O_0003(fi.iki.elonen.O_0007.INTERNAL_ERROR, "text/plain", "File " + str8 + " not found!");
                        } catch (Throwable th2) {
                            return O_0004.O_0003(fi.iki.elonen.O_0007.INTERNAL_ERROR, "text/plain", th2.getMessage());
                        }
                    }
                    if (strTrim.equals("/dns-query")) {
                        try {
                            bArrLookupHttpsForwardSync = O_0008.f1602O_0001.lookupHttpsForwardSync((String) O_0020(o_0005).get("name"));
                        } catch (Throwable unused) {
                            bArrLookupHttpsForwardSync = new byte[0];
                        }
                        return new O_0012(fi.iki.elonen.O_0007.OK, "application/dns-message", new ByteArrayInputStream(bArrLookupHttpsForwardSync), bArrLookupHttpsForwardSync.length);
                    }
                    if (strTrim.equals("/host-query")) {
                        return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "application/host-message", O_0008.f1602O_0001.lookupHost((String) O_0020(o_0005).get("name")));
                    }
                    if (strTrim.equals("/m3u8")) {
                        return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", null);
                    }
                    if (strTrim.startsWith("/ku9/js/")) {
                        String str9 = o_0005.f3975O_0014;
                        return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "application/json", O_0015.O_0002("http:/" + strTrim + "?" + (str9 != null ? str9 : ""), null));
                    }
                    com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = LivePlayActivity.f2958O_0069;
                    if (o_0015 == null || (o_0009 = o_0015.f3097O_0043) == null || (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0009.f954O_0016) == null) {
                        str3 = null;
                    } else {
                        String str10 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f936O_0028;
                        str3 = str10 != null ? str10 : o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f924O_0011;
                    }
                    if (!TextUtils.isEmpty(str3) || O_0018.O_0004().O_0002() > 0) {
                        try {
                            String str11 = o_0005.f3970O_0009;
                            String str12 = o_0005.f3975O_0014;
                            StringBuilder sb = new StringBuilder();
                            sb.append(str11);
                            if (str12 != null && !str12.isEmpty()) {
                                strConcat = "?".concat(str12);
                            }
                            sb.append(strConcat);
                            Response responseExecute = new OkHttpClient.Builder().connectionSpecs(Util.immutableList(ConnectionSpec.RESTRICTED_TLS, ConnectionSpec.MODERN_TLS, ConnectionSpec.COMPATIBLE_TLS, ConnectionSpec.CLEARTEXT)).dns(O_0008.f1602O_0001).build().newCall(new Request.Builder().url(sb.toString()).build()).execute();
                            fi.iki.elonen.O_0007 o_0007Lookup = fi.iki.elonen.O_0007.lookup(responseExecute.code());
                            if (o_0007Lookup == null) {
                                o_0007Lookup = fi.iki.elonen.O_0007.OK;
                            }
                            return new O_0012(o_0007Lookup, responseExecute.header("Content-Type", "application/octet-stream"), responseExecute.body().byteStream(), responseExecute.body().contentLength());
                        } catch (Throwable th3) {
                            return O_0004.O_0003(fi.iki.elonen.O_0007.INTERNAL_ERROR, "text/plain", "请求失败: " + th3.getMessage());
                        }
                    }
                }
            } else if (o_00092 == fi.iki.elonen.O_0009.POST) {
                HashMap map3 = new HashMap();
                try {
                    if (!o_0005.f3973O_0007.containsKey("content-type") || (str2 = (String) o_0005.f3973O_0007.get("content-type")) == null) {
                        str = "";
                    } else {
                        str = "";
                        if (str2.toLowerCase().contains("multipart/form-data") && !str2.toLowerCase().contains("charset=")) {
                            Matcher matcher = Pattern.compile("[ |\t]*(boundary[ |\t]*=[ |\t]*['|\"]?[^\"^'^;^,]*['|\"]?)", 2).matcher(str2);
                            String strGroup = matcher.find() ? matcher.group(1) : null;
                            if (strGroup != null) {
                                o_0005.f3973O_0007.put("content-type", "multipart/form-data; charset=utf-8; ".concat(strGroup));
                            }
                        }
                    }
                    O_0021(o_0005, map3);
                    for (O_0009 o_00094 : (Iterable<O_0009>) (Iterable) (this.f1067O_0004)) {
                        if (o_00094.O_0002(o_0005, strTrim)) {
                            return o_00094.O_0001(strTrim, O_0020(o_0005));
                        }
                    }
                    try {
                        HashMap mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0020(o_0005);
                        if (strTrim.equals("/upload")) {
                            String str13 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("path");
                            for (String str14 : (Iterable<String>) (Iterable) (map3.keySet())) {
                                if (str14.startsWith("files-")) {
                                    String str15 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get(str14);
                                    File file2 = new File((String) map3.get(str14));
                                    String str16 = p_0023.O_0001.f1327O_0003;
                                    File file3 = new File(str16 + ServiceReference.DELIMITER + str13 + ServiceReference.DELIMITER + str15);
                                    if (file3.exists()) {
                                        file3.delete();
                                    }
                                    if (file2.exists()) {
                                        if (str15.toLowerCase().endsWith(".zip")) {
                                            O_0013(file2, str16 + ServiceReference.DELIMITER + str13);
                                        } else {
                                            int i = p_0089.O_0001.f1608O_0001;
                                            try {
                                                FileInputStream fileInputStream2 = new FileInputStream(file2);
                                                try {
                                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                                    try {
                                                        byte[] bArr = new byte[1024];
                                                        while (true) {
                                                            int i2 = fileInputStream2.read(bArr);
                                                            if (i2 <= 0) {
                                                                break;
                                                            }
                                                            fileOutputStream2.write(bArr, 0, i2);
                                                        }
                                                        fileInputStream2.close();
                                                        fileOutputStream2.close();
                                                    } catch (Throwable th4) {
                                                        fileInputStream = fileInputStream2;
                                                        fileOutputStream = fileOutputStream2;
                                                        fileInputStream.close();
                                                        fileOutputStream.close();
                                                        throw th4;
                                                    }
                                                } catch (Throwable th5) {
                                                    fileInputStream = fileInputStream2;
                                                    fileOutputStream = null;
                                                    fileInputStream.close();
                                                    fileOutputStream.close();
                                                    throw th5;
                                                }
                                            } catch (Throwable th6) {
                                                fileInputStream = null;
                                            }
                                        }
                                    }
                                    if (file2.exists()) {
                                        file2.delete();
                                    }
                                }
                            }
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", "upload OK");
                        }
                        if (strTrim.equals("/newFolder")) {
                            String str17 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("path");
                            String str18 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("name");
                            String str19 = p_0023.O_0001.f1327O_0003;
                            File file4 = new File(str19 + ServiceReference.DELIMITER + str17 + ServiceReference.DELIMITER + str18);
                            if (!file4.exists()) {
                                file4.mkdirs();
                                File file5 = new File(str19 + ServiceReference.DELIMITER + str17 + ServiceReference.DELIMITER + str18 + "/.tvbox_folder");
                                if (!file5.exists()) {
                                    file5.createNewFile();
                                }
                            }
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", "newFolder OK");
                        }
                        if (strTrim.equals("/delFolder")) {
                            String str20 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("path");
                            File file6 = new File(p_0023.O_0001.f1327O_0003 + ServiceReference.DELIMITER + str20);
                            if (file6.exists()) {
                                p_0089.O_0001.O_0001(file6);
                            }
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", "delFolder OK");
                        }
                        if (strTrim.equals("/delFile")) {
                            String str21 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("path");
                            File file7 = new File(p_0023.O_0001.f1327O_0003 + ServiceReference.DELIMITER + str21);
                            if (file7.exists()) {
                                file7.delete();
                            }
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", "delFile OK");
                        }
                        if (strTrim.equals("/getChannelGroup")) {
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "application/json", O_0010().toString());
                        }
                        if (strTrim.equals("/processGroupPath")) {
                            File file8 = new File((String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("path"));
                            return file8.exists() ? O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", p_0075.O_0001.O_0002(file8.toString())) : O_0004.O_0003(fi.iki.elonen.O_0007.NOT_FOUND, "text/plain", "File not found");
                        }
                        if (strTrim.equals("/saveGroupPath")) {
                            String strO_0006 = p_0075.O_0001.O_0006((String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("path"), (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("content"), (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("groupName"));
                            LivePlayActivity.O_0082.f3279O_0001.O_0053(1);
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", strO_0006);
                        }
                        if (strTrim.equals("/addGroupData")) {
                            String str22 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("groupName");
                            String str23 = str22 + ",#genre#\n";
                            String str24 = p_0023.O_0001.f1326O_0002 + ServiceReference.DELIMITER + str22 + ".txt";
                            p_0047.O_0001.O_0009(str23, str24);
                            LivePlayActivity.O_0082.f3279O_0001.O_0053(1);
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", str24);
                        }
                        if (strTrim.equals("/delGroup")) {
                            File file9 = new File((String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("path"));
                            if (!file9.exists()) {
                                return O_0004.O_0003(fi.iki.elonen.O_0007.NOT_FOUND, "text/plain", "File not found");
                            }
                            file9.delete();
                            LivePlayActivity.O_0082.f3279O_0001.O_0053(1);
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", "delGroup OK");
                        }
                        if (strTrim.equals("/renameFile")) {
                            String str25 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("path");
                            String str26 = (String) mapO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.get("name");
                            String str27 = p_0023.O_0001.f1327O_0003;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(str27);
                            sb2.append(ServiceReference.DELIMITER);
                            sb2.append(str25);
                            return p_0075.O_0001.O_0003(sb2.toString(), str26) ? O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", "renameFile OK") : O_0004.O_0003(fi.iki.elonen.O_0007.NOT_FOUND, "text/plain", "renameFile eror");
                        }
                        if (strTrim.equals("/getStoragePath")) {
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", p_0023.O_0001.f1327O_0003);
                        }
                        if (strTrim.equals("/ku9/js/debug")) {
                            String str28 = (String) map3.get("postData");
                            String str29 = o_0005.f3975O_0014;
                            return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "application/json", O_0015.O_0002("http:/" + strTrim + "?" + (str29 != null ? str29 : str), str28));
                        }
                    } catch (Throwable th7) {
                        return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", "catch error " + th7.getMessage());
                    }
                } catch (Exception e2) {
                    return O_0004.O_0003(((O_0014) e2).getStatus(), "text/plain", e2.getMessage());
                }
            }
            str = "";
        }
        return ((O_0009) arrayList.get(0)).O_0001(str, null);
    }

    public final void O_0014() {
        try {
            O_0004.O_0006(this.f3999O_0002);
            fi.iki.elonen.O_0003 o_0003 = this.f4001O_0006;
            o_0003.getClass();
            for (fi.iki.elonen.O_0001 o_0001 : (Iterable<fi.iki.elonen.O_0001>) (Iterable) (new ArrayList(o_0003.f3962O_0002))) {
                O_0004.O_0006(o_0001.f3951O_0001);
                O_0004.O_0006(o_0001.f3952O_0002);
            }
            Thread thread = this.f4000O_0003;
            if (thread != null) {
                thread.join();
            }
        } catch (Exception e) {
            O_0004.f3997O_0010.log(Level.SEVERE, "Could not stop all connections", (Throwable) e);
        }
        this.f1064O_0012 = false;
    }
}
