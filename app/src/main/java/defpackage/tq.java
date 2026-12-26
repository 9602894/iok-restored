package defpackage;

import p_0074.O_0008;
import android.R;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class tq {
    public static String c = "#1F1F23";
    public static String a = "#FFFFFF";
    public static String b = "#E8E8ED";

    public static void show(Context context) {
        initWeatherColorConfig(context);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setMessage("正在获取天气...").setCancelable(false).create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener(alertDialogCreate) { // from class: tq.100000000
            private final AlertDialog val$loadingDialog;

            {
                this.val$loadingDialog = alertDialogCreate;
            }

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                this.val$loadingDialog.getWindow().getDecorView().setBackgroundColor(Color.parseColor(tq.c));
                TextView textView = (TextView) this.val$loadingDialog.findViewById(R.id.message);
                if (textView != null) {
                    textView.setTextColor(Color.parseColor(tq.b));
                }
            }
        });
        alertDialogCreate.show();
        new Thread(new Runnable(context, alertDialogCreate) { // from class: tq.100000002
            private final Context val$c;
            private final AlertDialog val$loadingDialog;

            {
                this.val$c = context;
                this.val$loadingDialog = alertDialogCreate;
            }

            @Override // java.lang.Runnable
            public void run() {
                String fullWeather;
                String weatherApiUrl = tq.readWeatherApiUrl(this.val$c);
                if (weatherApiUrl.isEmpty()) {
                    fullWeather = new StringBuffer().append(new StringBuffer().append("接口地址为空\n请在 /").append(this.val$c.getApplicationInfo().loadLabel(this.val$c.getPackageManager()).toString()).toString()).append("/配置/天气预报接口.txt 中填写天气接口").toString();
                } else {
                    fullWeather = tq.getFullWeather(tq.getCityByIP(), weatherApiUrl);
                }
                new Handler(Looper.getMainLooper()).post(new Runnable(this, this.val$loadingDialog, this.val$c, fullWeather) { // from class: tq.100000002.100000001
                    private final AnonymousClass100000002 this$0;
                    private final Context val$c;
                    private final AlertDialog val$loadingDialog;
                    private final String val$weatherInfo;

                    {
                        this.this$0 = this;
                        this.val$loadingDialog = alertDialog;
                        this.val$c = context;
                        this.val$weatherInfo = fullWeather;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (this.val$loadingDialog.isShowing()) {
                            this.val$loadingDialog.dismiss();
                        }
                        tq.showWeatherDialog(this.val$c, this.val$weatherInfo);
                    }
                });
            }
        }).start();
    }

    private static String getCurrentDateTime() {
        return new SimpleDateFormat("yyyy年MM月dd日  E  HH:mm", Locale.CHINA).format(new Date());
    }

    private static String getConfigPath(Context context) {
        return new StringBuffer().append(new StringBuffer().append("/storage/emulated/0/").append(context.getApplicationInfo().loadLabel(context.getPackageManager()).toString()).toString()).append("/配置/").toString();
    }

    private static void initWeatherColorConfig(Context context) {
        File file = new File(getConfigPath(context));
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "天气预报颜色.txt");
        if (!file2.exists()) {
            FileOutputStream fileOutputStream = (FileOutputStream) null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    fileOutputStream.write("界面背景=#1F1F23\n按钮文字=#FFFFFF\n文字颜色=#E8E8ED".getBytes("UTF-8"));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception e2) {
                    }
                }
            } catch (Throwable th) {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (Exception e3) {
                    }
                }
                throw th;
            }
        }
        BufferedReader bufferedReader = (BufferedReader) null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file2));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    String strTrim = line.trim();
                    if (strTrim.startsWith("界面背景=")) {
                        c = strTrim.split("=")[1];
                    } else if (strTrim.startsWith("按钮文字=")) {
                        a = strTrim.split("=")[1];
                    } else if (strTrim.startsWith("文字颜色=")) {
                        b = strTrim.split("=")[1];
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e5) {
                }
            }
        } catch (Throwable th2) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e6) {
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String readWeatherApiUrl(Context context) {
        File file = new File(getConfigPath(context));
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "天气预报接口.txt");
        if (!file2.exists()) {
            try {
                new FileOutputStream(file2).close();
            } catch (Exception e) {
                return "";
            }
        }
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader = (BufferedReader) null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file2));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                return sb.toString().trim();
            } catch (Exception e2) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e3) {
                    }
                }
                return "";
            }
        } finally {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e4) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getCityByIP() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) null;
        BufferedReader bufferedReader = (BufferedReader) null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL("http://ip-api.com/json/?lang=zh-CN").openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0");
                bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                String string = new JSONObject(sb.toString()).getString("city");
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e) {
                    }
                }
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception e2) {
                    }
                }
                return string;
            } catch (Exception e3) {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e4) {
                    }
                }
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception e5) {
                    }
                }
                return "北京";
            }
        } catch (Throwable th) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e6) {
                }
            }
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e7) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getFullWeather(String str, String str2) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) null;
        BufferedReader bufferedReader = (BufferedReader) null;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(str2.replace("{city}", str)).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(15000);
                httpURLConnection.setRequestProperty("User-Agent", "curl/7.68.0");
                bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                String fullWeather = parseFullWeather(sb.toString(), str);
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e) {
                    }
                }
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception e2) {
                    }
                }
                return fullWeather;
            } catch (Exception e3) {
                String string = new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("获取天气失败：").append(e3.getMessage()).toString()).append("\n城市：").toString()).append(str).toString();
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e4) {
                    }
                }
                if (httpURLConnection != null) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception e5) {
                    }
                }
                return string;
            }
        } catch (Throwable th) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception e6) {
                }
            }
            if (httpURLConnection != null) {
                try {
                    httpURLConnection.disconnect();
                } catch (Exception e7) {
                }
            }
            throw th;
        }
    }

    private static String translateWeather(String str) {
        if (str == null) {
            return "未知";
        }
        String strTrim = str.trim();
        if (!strTrim.equalsIgnoreCase("Clear") && !strTrim.equalsIgnoreCase("Sunny")) {
            if (!strTrim.equalsIgnoreCase("Partly Cloudy") && !strTrim.equalsIgnoreCase("Broken clouds")) {
                if (strTrim.equalsIgnoreCase("Scattered clouds")) {
                    return "少云";
                }
                if (strTrim.equalsIgnoreCase("Few clouds")) {
                    return "晴间多云";
                }
                if (strTrim.equalsIgnoreCase("Cloudy")) {
                    return "阴";
                }
                if (!strTrim.equalsIgnoreCase("Overcast") && !strTrim.equalsIgnoreCase("Overcast clouds")) {
                    if (strTrim.equalsIgnoreCase("Rain")) {
                        return "雨";
                    }
                    if (strTrim.equalsIgnoreCase("Light rain")) {
                        return "小雨";
                    }
                    if (strTrim.equalsIgnoreCase("Patchy light rain")) {
                        return "局部小雨";
                    }
                    if (strTrim.equalsIgnoreCase("Moderate rain")) {
                        return "中雨";
                    }
                    if (strTrim.equalsIgnoreCase("Heavy rain")) {
                        return "大雨";
                    }
                    if (strTrim.equalsIgnoreCase("Patchy rain nearby")) {
                        return "局部小雨";
                    }
                    if (strTrim.equalsIgnoreCase("Light drizzle")) {
                        return "毛毛雨";
                    }
                    if (strTrim.equalsIgnoreCase("Thunderstorm")) {
                        return "雷阵雨";
                    }
                    if (strTrim.equalsIgnoreCase("Snow")) {
                        return "雪";
                    }
                    if (strTrim.equalsIgnoreCase("Fog")) {
                        return "雾";
                    }
                    return strTrim.equalsIgnoreCase("Mist") ? "薄雾" : str;
                }
                return "阴天";
            }
            return "多云";
        }
        return "晴";
    }

    private static String parseFullWeather(String str, String str2) {
        String strValueOf;
        String strValueOf2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("current_condition");
            JSONObject jSONObjectOptJSONObject = (JSONObject) null;
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
            }
            if (jSONObjectOptJSONObject == null) {
                return new StringBuffer().append(str2).append(" 暂无实时天气数据").toString();
            }
            if (jSONObjectOptJSONObject.has("tempC")) {
                strValueOf = jSONObjectOptJSONObject.getString("tempC");
            } else if (jSONObjectOptJSONObject.has("temp_F")) {
                strValueOf = String.valueOf((int) (((Double.parseDouble(jSONObjectOptJSONObject.getString("temp_F")) - ((double) 32)) * ((double) 5)) / ((double) 9)));
            } else {
                strValueOf = "N/A";
            }
            if (jSONObjectOptJSONObject.has("FeelsLikeC")) {
                strValueOf2 = jSONObjectOptJSONObject.getString("FeelsLikeC");
            } else if (jSONObjectOptJSONObject.has("FeelsLikeF")) {
                strValueOf2 = String.valueOf((int) (((Double.parseDouble(jSONObjectOptJSONObject.getString("FeelsLikeF")) - ((double) 32)) * ((double) 5)) / ((double) 9)));
            } else {
                strValueOf2 = "N/A";
            }
            String strOptString = jSONObjectOptJSONObject.optString("humidity", "未知");
            String strOptString2 = jSONObjectOptJSONObject.optString("windspeedKmph", "未知");
            String strTranslateWeather = "未知";
            if (jSONObjectOptJSONObject.has("weatherDesc")) {
                JSONArray jSONArray = jSONObjectOptJSONObject.getJSONArray("weatherDesc");
                if (jSONArray.length() > 0) {
                    strTranslateWeather = translateWeather(jSONArray.getJSONObject(0).getString("value"));
                }
            }
            JSONArray jSONArray2 = jSONObject.getJSONArray("weather");
            JSONObject jSONObject2 = jSONArray2.getJSONObject(1);
            JSONObject jSONObject3 = jSONArray2.getJSONObject(2);
            String strOptString3 = jSONObject2.optString(O_0008.DATE, "未知");
            String strTranslateWeather2 = "未知";
            if (jSONObject2.has("hourly")) {
                JSONObject jSONObject4 = jSONObject2.getJSONArray("hourly").getJSONObject(4);
                if (jSONObject4.has("weatherDesc")) {
                    JSONArray jSONArray3 = jSONObject4.getJSONArray("weatherDesc");
                    if (jSONArray3.length() > 0) {
                        strTranslateWeather2 = translateWeather(jSONArray3.getJSONObject(0).getString("value"));
                    }
                }
            }
            String strOptString4 = jSONObject2.optString("maxtempC", "未知");
            String strOptString5 = jSONObject2.optString("mintempC", "未知");
            String strOptString6 = jSONObject3.optString(O_0008.DATE, "未知");
            String strTranslateWeather3 = "未知";
            if (jSONObject3.has("hourly")) {
                JSONObject jSONObject5 = jSONObject3.getJSONArray("hourly").getJSONObject(4);
                if (jSONObject5.has("weatherDesc")) {
                    JSONArray jSONArray4 = jSONObject5.getJSONArray("weatherDesc");
                    if (jSONArray4.length() > 0) {
                        strTranslateWeather3 = translateWeather(jSONArray4.getJSONObject(0).getString("value"));
                    }
                }
            }
            String strOptString7 = jSONObject3.optString("maxtempC", "未知");
            String strOptString8 = jSONObject3.optString("mintempC", "未知");
            StringBuilder sb = new StringBuilder();
            sb.append("🕒 北京时间：").append(getCurrentDateTime()).append("\n\n");
            sb.append("📍 城市: ").append(str2).append("\n");
            sb.append("\n☀️ 今日天气\n");
            sb.append("天气: ").append(strTranslateWeather).append("\n");
            sb.append("温度: ").append(strValueOf).append("℃ (体感").append(strValueOf2).append("℃)\n");
            sb.append("湿度: ").append(strOptString).append("%\n");
            sb.append("风速: ").append(strOptString2).append(" km/h\n");
            sb.append("\n🗓️ 未来天气预报\n");
            sb.append(strOptString3).append(": ").append(strTranslateWeather2).append(", ").append(strOptString5).append("~").append(strOptString4).append("℃\n");
            sb.append(strOptString6).append(": ").append(strTranslateWeather3).append(", ").append(strOptString8).append("~").append(strOptString7).append("℃");
            return sb.toString();
        } catch (Exception e) {
            return new StringBuffer().append(new StringBuffer().append(new StringBuffer().append("解析天气失败：").append(e.getMessage()).toString()).append("\n城市：").toString()).append(str2).toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showWeatherDialog(Context context, String str) {
        TextView textView = new TextView(context);
        textView.setText(str);
        textView.setTextSize(14);
        textView.setPadding(50, 30, 50, 30);
        textView.setGravity(3);
        textView.setTextColor(Color.parseColor(b));
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("今日天气").setView(textView).setPositiveButton("关闭", (DialogInterface.OnClickListener) null).setCancelable(true);
        AlertDialog alertDialogCreate = builder.create();
        alertDialogCreate.setOnShowListener(new DialogInterface.OnShowListener(alertDialogCreate) { // from class: tq.100000003
            private final AlertDialog val$dialog;

            {
                this.val$dialog = alertDialogCreate;
            }

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                this.val$dialog.getWindow().getDecorView().setBackgroundColor(Color.parseColor(tq.c));
                this.val$dialog.getButton(-1).setTextColor(Color.parseColor(tq.a));
                TextView textView2 = (TextView) this.val$dialog.findViewById(this.val$dialog.getContext().getResources().getIdentifier("alertTitle", TtmlNode.ATTR_ID, "android"));
                if (textView2 != null) {
                    textView2.setTextColor(Color.parseColor(tq.b));
                }
            }
        });
        alertDialogCreate.show();
    }
}
