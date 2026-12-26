package com.github.tvbox.osc.ui.dialog;

import p_0037.O_0069;
import p_0037.O_0092;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.media3.datasource.cache.CacheDataSink;
import androidx.recyclerview.widget.GridLayoutManager;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomEditText;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.google.zxing.common.StringUtils;
import com.player.ku9pz.R;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0051 implements View.OnClickListener, TextWatcher {

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public static final ArrayMap f3220O_0016 = new ArrayMap(CacheDataSink.DEFAULT_BUFFER_SIZE);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f3221O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final CustomRecyclerView f3222O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final CustomRecyclerView f3223O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final CustomEditText f3224O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final LinearLayout f3225O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final LinearLayout f3226O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final O_0069 f3227O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public TextView f3228O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final TextView f3229O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final PopupWindow f3230O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final View f3231O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final Handler f3232O_0013 = new Handler();

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final p_0015.O_0001 f3233O_0004 = new p_0015.O_0001(this, 15);

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public boolean f3234O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public String f3235O_0015;

    public O_0051(LivePlayActivity livePlayActivity) {
        this.f3221O_0001 = livePlayActivity;
        View viewInflate = LayoutInflater.from(livePlayActivity).inflate(R.layout.dialog_search, (ViewGroup) null);
        this.f3231O_0014 = viewInflate;
        this.f3223O_0003 = (CustomRecyclerView) viewInflate.findViewById(R.id.search_view);
        this.f3222O_0002 = (CustomRecyclerView) this.f3231O_0014.findViewById(R.id.search_keyboardView);
        LinearLayout linearLayout = (LinearLayout) this.f3231O_0014.findViewById(R.id.search_view_icon_group);
        this.f3226O_0009 = linearLayout;
        linearLayout.setBackground(p_0023.O_0002.f1357O_0014);
        this.f3225O_0005 = (LinearLayout) this.f3231O_0014.findViewById(R.id.search_logo_group);
        ((LinearLayout) this.f3231O_0014.findViewById(R.id.search_edit_layout)).setBackground(p_0023.O_0002.f1358O_0013);
        this.f3224O_0006 = (CustomEditText) this.f3231O_0014.findViewById(R.id.search_edit);
        TextView textView = (TextView) this.f3231O_0014.findViewById(R.id.clear_button);
        this.f3229O_0007 = (TextView) this.f3231O_0014.findViewById(R.id.delete_button);
        textView.setNextFocusDownId(R.id.search_keyboardView);
        this.f3229O_0007.setNextFocusDownId(R.id.search_keyboardView);
        PopupWindow popupWindow = new PopupWindow(this.f3231O_0014, -2, -1);
        this.f3230O_0012 = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.f3230O_0012.setFocusable(true);
        this.f3230O_0012.setOutsideTouchable(true);
        this.f3230O_0012.setClippingEnabled(false);
        if (!this.f3230O_0012.isShowing()) {
            this.f3230O_0012.setAnimationStyle(R.style.Channel_Group_PopupAnimation);
        }
        this.f3224O_0006.addTextChangedListener(this);
        textView.setOnClickListener(this);
        this.f3229O_0007.setOnClickListener(this);
        this.f3229O_0007.requestFocus();
        ViewGroup.LayoutParams layoutParams = this.f3223O_0003.getLayoutParams();
        layoutParams.height = p_0023.O_0022.f1438O_0005;
        this.f3223O_0003.setLayoutParams(layoutParams);
        O_0002();
        ArrayList arrayList = new ArrayList();
        for (char c = 'A'; c <= 'Z'; c = (char) (c + 1)) {
            arrayList.add(String.valueOf(c));
        }
        for (char c2 = '0'; c2 <= '9'; c2 = (char) (c2 + 1)) {
            arrayList.add(String.valueOf(c2));
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        LivePlayActivity livePlayActivity2 = this.f3221O_0001;
        this.f3222O_0002.setLayoutManager(new GridLayoutManager(livePlayActivity2, 6));
        O_0092 o_0092 = new O_0092(livePlayActivity2, arrayList2);
        this.f3222O_0002.setAdapter(o_0092);
        O_0069 o_0069 = new O_0069(livePlayActivity2);
        this.f3227O_0008 = o_0069;
        this.f3223O_0003.setAdapter(o_0069);
        this.f3227O_0008.setOnItemClickListener(new p_0023.O_0019(this, 18));
        o_0092.setOnSelectListener(new p_0023.O_0025(this, 5, o_0092, arrayList2));
        if (this.f3227O_0008.f1274O_0003.isEmpty()) {
            this.f3223O_0003.setVisibility(8);
        }
    }

    public static int O_0001(String str, String str2) {
        if (str == null || str2 == null || str2.isEmpty()) {
            return -1;
        }
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf > -1) {
            return iIndexOf;
        }
        ArrayMap arrayMap = f3220O_0016;
        String upperCase = (String) arrayMap.get(str);
        if (upperCase == null) {
            String str3 = "";
            if (str.trim().length() != 0) {
                String string = "";
                int i = 0;
                while (i < str.length()) {
                    StringBuilder sbO_0020 = p_0008.O_0001.O_0020(string);
                    int i2 = i + 1;
                    String strSubstring = str.substring(i, i2);
                    if (strSubstring == null || strSubstring.trim().length() == 0) {
                        strSubstring = "";
                    } else {
                        try {
                            strSubstring = new String(strSubstring.getBytes(StringUtils.GB2312), "ISO8859-1");
                        } catch (UnsupportedEncodingException e) {
                            e.printStackTrace();
                        }
                        if (strSubstring.length() > 1) {
                            char cCharAt = strSubstring.charAt(0);
                            int iCharAt = strSubstring.charAt(1) - 160;
                            int i3 = ((cCharAt - 160) * 100) + iCharAt;
                            if (i3 > 1600 && i3 < 5590 && i3 % 100 < 95) {
                                for (int i4 = 0; i4 < 23; i4++) {
                                    int[] iArr = p_0075.O_0001.f877O_0001;
                                    if (i3 >= iArr[i4] && i3 < iArr[i4 + 1]) {
                                        strSubstring = p_0075.O_0001.f878O_0002[i4];
                                        break;
                                    }
                                }
                            } else if (i3 <= 5590 || i3 >= 8795 || i3 % 100 >= 95) {
                                try {
                                    strSubstring = new String(strSubstring.getBytes("ISO8859-1"), StringUtils.GB2312);
                                } catch (UnsupportedEncodingException e2) {
                                    e2.printStackTrace();
                                }
                                strSubstring = strSubstring.substring(0, 1);
                            } else {
                                int i5 = ((cCharAt - 216) * 94) + iCharAt;
                                int i6 = i5 - 1;
                                if (i6 >= 0 && i6 <= 3007) {
                                    strSubstring = "cjwgnspgcgne[z[btzzzdxzkzgt[jnnjqmbsgzsczjszz[pgkbzgz[zwjkgkljzwkpjqhz[w[dzlsgmrzpzwwcckznkzzgttnjjnzkkzztcjnmczlqlzpzqfqrpzslwbtgkjfzxjwzltbncxjjjjtxdttsqzzcdxxhgck[phffss[zbgxlppbzll[hlxs[zm[jhsojnghdzqzklgjhsgqzhxqgkezzwzscscjxzezxadzpmdssmzjzqjzzc[j[wqjbzzpxgznzcpwhkxhqkmwfbpbzdtjzzkqhzlzgxfptzjzzzpszlfchmqshgmxxsxj[[dcsbbqbefsjzhxwgzkpzlqbgldlcctnmazddkssngzcsgxlzzazbnptsdkdzlhgzmzlcxpz[jndqjwxqxfzzfjlejpzrxccqwqqsbnkzmgplbmjrqcflnzmzqmsqzrbcjthztqfrxqhxmjjcjlxqgjmshzkbswzemzltxfszdswlzcjqxsjnqbsctzhbftdczzdjwzghqfrxwckqkxebptlpxjzsrmebwhjlbjslzzsmdxlclqkxlhxjrzjmfqhxhwzwsbhtrxxglhqhfnm[zkldzxzpzlgg[mtcfpajjzzljtzanjgbjplqgdzzqzaxbkzsecjsznslzzhsxlzcghpxzhznztdsbcjkdlzazfmzdlebbgqzzkxgldndnzskjshdlzxbcghxzpkdjmmzngmmclgwzszxzjfznmlzzthcszdbdllscddnlkjzkjszcjlkwhqasdknhcsganhdaashtcplcpqzbsdmpjlpzjoqlcdhjjzsprchn[nnlhlzzqzhwzptczgwwmzffjqqqqzxaclbhkdjxdgmmzdjxzllszgxgkjrzwzwzclzmssjzldbzd[fcxzhlxchzzjq[[qagmnzxpfrkssbjlzxzszglnscmhzwwmnzjjlxxhchsz[[ttxrzczxbzhcsmxjsznpwgpxxtazbgajcxlz[dccwzocwkccsbnhcpdzznfczztzckxkzbsqkkztqqxfcwchczkelzqbsqzjqcclmthszwhmktlkjlzcxwheqqhtqh[pq[qscfzmndmgbwhwlgsllzsdlmlxpthmjhwljzzhzjxhtxjlhxrswlwzjcbxmhzqxsdzpmgfcsglsxzmjshxpjxwmzqksmzplrthbxftpmhzxlchlhlzzlxgsssstclsldclrpbhzhxzzfhb[gdmzcnqqwlqhjj[zwjzzejjdhpblqxtqkwhlchqxagtlxljxmsl[htzkzjecxjcjnmfbz[sfzwzbjzgnzsdzsqzrsljpclpwxsdwejbjcbcnaztwgmpapclzqpclzxsbnmsggfnzjjbzsfzzndxhplqkzczwalsbccjx[zzgwkzpsgxfzfcdkhjgxdlqfsgdslqwzkxtmhsbgzmjzrglzjbpmlmsxlzjqqhzzjczzdjwbmzklddpmjegxzhzlxhlqzqhkzcwcjmzzxnatjhzccxzpcqlbzwwztwbqcmlpmzrjcccxfpznzzljplxxzztzlgdldcklzrzzgqtgjhhgjljaxfgfjzslcfdqzlclgjdjcsnzlljpjqdcclcjxmzzftsxgcgsbrzxjqqctzhgzqtjqqlzxjzlzlbczamcstzlpdjbzregklzzzhlzszqlznwczcllwjqjjjkdgjzolbbzppglghtgzxzghzmzcnqszczhbhgxkamtxzxnbskzzzgjzlqjdfcjxdzgjqjjpmgwgjjjpkqsbgbmmcjssclpqpdxcdzzkz[cjddzzgzwrhjrtgznzqldkljszzgzqzjgdzkshpzmtlcpwnjafzzdjcnmwesczglbtzcgmssllzxqsxsbsjsbbsgghfjlzpmzjnlzzwdqshzxtzzwhmzzhzwdbxbtlmszzzfsxjc[dxxlhjhf[sxzqhfzmzcztqcxzxrttdjhnnzzqqmnqdmmg[zdxmjgdhcdzzbffallztdltfxmxqzdngwqdbdczjdxbzgsqqddjcmbkzffxmkdmdszzszcmljdsznsbrskmkmpcklgdbqtfzswtfgglzplljzhgj[gzpzltcsmcnbtjbqfkthbzzgkpbbzmtdssxtbnpdklezcjnzddzkzddhqhsdzsctarlltkzlgecllkjlqjaqnbdkkghpjtzqksecshalqfmmgjnlzjbbtmlzzxdcjpldlpcqdhzzcbzsczbzmsljflkrzjsnfrgjhxpdhzjzbzgdlqcsezgxlblgzxtwmabchecmwzjzzlljjzhlg[djlslzgkdzpzxjzzzlwcxszfgwzzdlzhcljscmbjhblzzlzcblzdpdqzsxqzbztdkzxjz[cnrjmpdjgklcljbctbjddbblblczqrppxjcjlzcshltoljnmdddlngkaqhqhjgzkheznmshrp[qqjchgmfprxhjgdzchghlzrzqlczqjnzsqtkqjzmszswlcfqqqxzfggzptqwlmcrnfkkfszzlqbmqammmzxctpshcptxxzzsmphpshmclmldqfzqxszzzdzjzzhqpdszglstjbckbxzqzjsgpsxqzqzrqtbdkzxzkhhgflbcsmdldgdzdblzzzcxnncszbzbfglzzxswmsccmqnjqsbdqsjtxxmbltxzclzshzcxrqjgjzlxzfjphzmzqqzdfqjjlzznzjcdgzzgctxmzzsctlkphtxhtlbjxjlxscdqxcbbtjfqzfsltjbtkqbxxjjljchczdbzjdczjdcprnpqcjpfczlclzxzdmxmphjsgzgszzqlzlwtjpfszasmcjbtzkzcwmztcsjjljcqlwzmalbxzfbpnlsfhtgjwejjxxglljstgshjqlzfkcgnnnszfdeqfhbsaqtgzlbxmmzgszldzdqmjjrgbjtkgdhgkblqkbdmbzlxwcxzttzbkmrtjzxqjbhlmhmjjzmqasldczxzqdlqcafzwzxqhz".substring(i6, i5);
                                }
                            }
                        }
                    }
                    sbO_0020.append(strSubstring);
                    string = sbO_0020.toString();
                    i = i2;
                }
                str3 = string;
            }
            upperCase = str3.toUpperCase();
            arrayMap.put(str, upperCase);
        }
        return upperCase.indexOf(str2.toUpperCase());
    }

    public final void O_0002() {
        ViewGroup.LayoutParams layoutParams = this.f3226O_0009.getLayoutParams();
        if (this.f3228O_0010 == null) {
            this.f3228O_0010 = new TextView(this.f3221O_0001);
        }
        this.f3228O_0010.setTextSize(0, p_0023.O_0022.f1435O_0002 + p_0023.O_0018.O_0004().O_0008());
        if (p_0023.O_0018.O_0004().O_0040() && !p_0023.O_0018.O_0004().O_0025()) {
            layoutParams.width = (int) this.f3228O_0010.getPaint().measureText("0001-频道节目列表的宽度测量图标");
        } else if (p_0023.O_0018.O_0004().O_0040() && p_0023.O_0018.O_0004().O_0025()) {
            layoutParams.width = (int) this.f3228O_0010.getPaint().measureText("0001-频道节目列表的宽度测量de");
        } else if (!p_0023.O_0018.O_0004().O_0040() && !p_0023.O_0018.O_0004().O_0025()) {
            layoutParams.width = (int) this.f3228O_0010.getPaint().measureText("0001-频道节目列表的宽度测量");
        } else if (!p_0023.O_0018.O_0004().O_0040() && p_0023.O_0018.O_0004().O_0025()) {
            layoutParams.width = (int) this.f3228O_0010.getPaint().measureText("0001-频道节目列表的宽度");
        }
        this.f3226O_0009.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = this.f3224O_0006.getLayoutParams();
        layoutParams2.width = (int) this.f3228O_0010.getPaint().measureText("0001-键盘宽度宽度测量测量的");
        this.f3224O_0006.setLayoutParams(layoutParams2);
    }

    public final void O_0003() {
        int iO_0007 = p_0023.O_0018.O_0004().O_0007();
        LivePlayActivity livePlayActivity = this.f3221O_0001;
        if (iO_0007 != 2) {
            livePlayActivity.O_0012(true, this.f3230O_0012.getContentView());
        }
        this.f3230O_0012.update();
        this.f3230O_0012.showAtLocation(livePlayActivity.f2970O_0003, 8388627, 0, 0);
        String string = this.f3224O_0006.getText().toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        O_0006(string);
    }

    public final void O_0006(String str) {
        if (str == null) {
            return;
        }
        if (this.f3234O_0011) {
            this.f3235O_0015 = str;
            p_0023.O_0011.O_0016(2, "正在初始化搜索数据，请稍后！");
            return;
        }
        this.f3235O_0015 = null;
        ArrayList arrayList = new ArrayList();
        Iterator it = p_0051.O_0001.O_0002().f880O_0001.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((p_0033.O_0006) it.next()).f910O_0002.iterator();
            while (it2.hasNext()) {
                for (p_0033.O_0009 o_0009 : (ArrayList<p_0033.O_0009>) ((p_0033.O_0005) it2.next()).f914O_0006) {
                    if (O_0001(o_0009.f942O_0006, str) >= 0) {
                        arrayList.add(o_0009);
                    }
                }
            }
        }
        this.f3223O_0003.post(new p_0005.O_0001(this, arrayList, 22));
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        O_0006(editable.toString());
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Editable text;
        int length;
        int id = view.getId();
        if (id == R.id.clear_button) {
            this.f3224O_0006.setText("");
        } else if (id == R.id.delete_button && (length = (text = this.f3224O_0006.getText()).length()) > 0) {
            text.delete(length - 1, length);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
