package org.eclipse.jetty.http;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 {

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public static final p_0034.O_0006 f4340O_0020;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0047.O_0001 f4341O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0024.O_0003 f4342O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0024.O_0016 f4343O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public p_0024.O_0008 f4344O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public p_0024.O_0008 f4345O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public p_0024.O_0008 f4346O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public p_0024.O_0010 f4347O_0008;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public String f4350O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public int f4351O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public boolean f4352O_0013;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public byte f4355O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public int f4356O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public long f4357O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public long f4358O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public int f4359O_0018;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public int f4360O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public boolean f4361O_0019;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final p_0024.O_0025 f4353O_0004 = new p_0024.O_0025();

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public int f4354O_0011 = -14;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final p_0024.O_0020 f4348O_0010 = new p_0024.O_0020();

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final p_0024.O_0020 f4349O_0007 = new p_0024.O_0020();

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4340O_0020 = p_0034.O_0003.O_0001(O_0015.class.getName());
    }

    public O_0015(p_0024.O_0003 o_0003, p_0024.O_0016 o_0016, p_0047.O_0001 o_0001) {
        this.f4342O_0002 = o_0003;
        this.f4343O_0003 = o_0016;
        this.f4341O_0001 = o_0001;
    }

    public final int O_0001() throws IOException {
        p_0024.O_0008 o_0008;
        if (this.f4346O_0009 == null) {
            this.f4346O_0009 = O_0002();
        }
        if (this.f4354O_0011 > 0) {
            p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f4346O_0009;
            p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f4344O_0006;
            if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 && o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 != null && !((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002).O_0021() && (o_0008 = this.f4345O_0005) != null && ((p_0024.O_0001) o_0008).O_0021()) {
                p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = this.f4345O_0005;
                this.f4346O_0009 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
                return ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003).O_0020();
            }
        }
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = this.f4346O_0009;
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005 = this.f4344O_0006;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005 && this.f4354O_0011 > 0 && ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005).O_0020() == 0 && this.f4357O_0017 - this.f4358O_0022 > this.f4344O_0006.O_0001()) {
            p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo006 = this.f4345O_0005;
            p_0024.O_0003 o_0003 = this.f4342O_0002;
            if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo006 != null || o_0003 != null) {
                if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo006 == null) {
                    this.f4345O_0005 = o_0003.O_0001();
                }
                this.f4346O_0009 = this.f4345O_0005;
            }
        }
        p_0024.O_0016 o_0016 = this.f4343O_0003;
        if (o_0016 == null) {
            return -1;
        }
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo007 = this.f4346O_0009;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo007 == this.f4345O_0005 || this.f4354O_0011 > 0) {
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo007.O_0015();
        }
        int iO_0016 = this.f4346O_0009.O_0016();
        p_0034.O_0006 o_0006 = f4340O_0020;
        if (iO_0016 == 0) {
            ((p_0034.O_0005) o_0006).O_0015("HttpParser Full for {} ", o_0016);
            this.f4346O_0009.clear();
            throw new O_0005(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX, "Request Entity Too Large: ".concat(this.f4346O_0009 == this.f4345O_0005 ? TtmlNode.TAG_BODY : TtmlNode.TAG_HEAD));
        }
        try {
            return o_0016.O_0002(this.f4346O_0009);
        } catch (IOException e) {
            ((p_0034.O_0005) o_0006).O_0005(e);
            if (e instanceof p_0024.O_0017) {
                throw e;
            }
            throw new p_0024.O_0017(e);
        }
    }

    public final p_0024.O_0008 O_0002() {
        if (this.f4344O_0006 == null) {
            p_0024.O_0008 o_0008O_0003 = this.f4342O_0002.O_0003();
            this.f4344O_0006 = o_0008O_0003;
            this.f4348O_0010.O_0053(o_0008O_0003);
            this.f4349O_0007.O_0053(this.f4344O_0006);
        }
        return this.f4344O_0006;
    }

    public final boolean O_0003() {
        if (this.f4351O_0014 > 0) {
            return O_0005(0) || O_0005(7);
        }
        return O_0005(0);
    }

    public final boolean O_0006() {
        return O_0005(-14);
    }

    public final boolean O_0005(int i) {
        return this.f4354O_0011 == i;
    }

    public final boolean O_0009() {
        p_0024.O_0008 o_0008;
        boolean z = O_0008() > 0;
        while (!O_0003() && (o_0008 = this.f4346O_0009) != null && ((p_0024.O_0001) o_0008).O_0020() > 0 && !this.f4353O_0004.O_0021()) {
            z |= O_0008() > 0;
        }
        return z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:103:0x0166  */
    /* JADX WARN: Code duplicated, block: B:178:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:359:0x0521 A[Catch: O_0005 -> 0x0018, TRY_ENTER, TryCatch #10 {O_0005 -> 0x0018, blocks: (B:3:0x0008, B:6:0x000d, B:8:0x0011, B:11:0x001d, B:14:0x0023, B:16:0x002b, B:18:0x0031, B:73:0x00f2, B:77:0x00fc, B:78:0x0104, B:80:0x010c, B:83:0x0114, B:84:0x0116, B:87:0x0124, B:89:0x012d, B:90:0x0132, B:91:0x0133, B:102:0x015f, B:104:0x0168, B:106:0x016c, B:108:0x0172, B:110:0x017a, B:112:0x0182, B:113:0x0189, B:115:0x018d, B:116:0x0193, B:118:0x019b, B:120:0x01a3, B:121:0x01c3, B:122:0x01ca, B:130:0x01dc, B:132:0x01e1, B:134:0x01e8, B:136:0x01f0, B:139:0x01f9, B:140:0x0200, B:142:0x0204, B:144:0x020a, B:146:0x0212, B:148:0x021a, B:149:0x0221, B:151:0x0225, B:152:0x022b, B:154:0x0233, B:156:0x023b, B:157:0x025b, B:167:0x0274, B:168:0x027f, B:170:0x0283, B:172:0x0287, B:174:0x028f, B:176:0x0297, B:177:0x029d, B:179:0x02a7, B:181:0x02ab, B:183:0x02b3, B:185:0x02bb, B:186:0x02c1, B:187:0x02c8, B:197:0x02de, B:199:0x02e6, B:201:0x02ed, B:203:0x02f5, B:206:0x02fe, B:207:0x0305, B:209:0x0309, B:211:0x030d, B:213:0x0315, B:215:0x031d, B:216:0x0323, B:217:0x032b, B:219:0x032f, B:221:0x0337, B:223:0x033f, B:224:0x0345, B:230:0x0356, B:232:0x035a, B:234:0x0360, B:236:0x0366, B:305:0x0473, B:313:0x0486, B:316:0x0490, B:318:0x0494, B:320:0x049e, B:322:0x04a6, B:324:0x04b5, B:327:0x04bd, B:332:0x04ce, B:338:0x04de, B:350:0x0501, B:352:0x0509, B:355:0x0513, B:359:0x0521, B:362:0x052d, B:371:0x0544, B:373:0x054c, B:375:0x0550, B:382:0x055e, B:384:0x0568, B:385:0x056f, B:366:0x053b, B:340:0x04e5, B:348:0x04fa, B:349:0x04ff, B:240:0x0375, B:244:0x0382, B:248:0x0391, B:304:0x045f, B:257:0x03ab, B:260:0x03b3, B:263:0x03bf, B:268:0x03c9, B:269:0x03d0, B:270:0x03d1, B:272:0x03de, B:276:0x03ec, B:278:0x03f2, B:279:0x03f7, B:282:0x0400, B:283:0x0408, B:284:0x0409, B:291:0x041e, B:292:0x0421, B:293:0x0425, B:295:0x0433, B:302:0x0453, B:300:0x044b, B:301:0x044f, B:247:0x038a, B:243:0x037b, B:387:0x0577, B:392:0x0594, B:394:0x0598, B:396:0x05a8, B:400:0x05c4, B:404:0x05d3, B:397:0x05ac, B:399:0x05bc, B:410:0x05fb, B:412:0x05ff, B:413:0x0623, B:415:0x063b, B:418:0x0643, B:421:0x0652, B:423:0x065a, B:426:0x0664, B:430:0x0673, B:433:0x0682, B:437:0x069e, B:439:0x06a6, B:442:0x06b0, B:447:0x06c1, B:451:0x06d4, B:452:0x06f8, B:459:0x0714, B:460:0x071b, B:461:0x071c, B:463:0x0723, B:465:0x0727, B:466:0x0733, B:469:0x0745, B:471:0x074d, B:474:0x0757, B:479:0x076b, B:487:0x0786, B:488:0x078d, B:489:0x078e, B:492:0x07a3, B:495:0x07ac, B:496:0x07af, B:498:0x07b3, B:500:0x07b7, B:509:0x07c7, B:510:0x07cc, B:512:0x07d4, B:513:0x07d6, B:517:0x07de, B:518:0x07e1, B:520:0x07e7, B:524:0x07f5, B:530:0x080b, B:531:0x0810, B:650:0x09e0, B:537:0x0822, B:542:0x0830, B:549:0x0858, B:543:0x0836, B:546:0x0840, B:548:0x084c, B:550:0x0862, B:552:0x086a, B:556:0x0875, B:558:0x0883, B:561:0x088d, B:565:0x08a3, B:569:0x08b3, B:572:0x08bb, B:575:0x08c5, B:579:0x08d3, B:582:0x08df, B:586:0x08e6, B:588:0x08ed, B:589:0x08f1, B:602:0x091d, B:608:0x0931, B:613:0x0943, B:614:0x094d, B:615:0x0963, B:616:0x0964, B:618:0x096a, B:622:0x0974, B:625:0x097e, B:629:0x098c, B:632:0x0998, B:636:0x099f, B:638:0x09a6, B:639:0x09a9, B:647:0x09c9, B:648:0x09cf, B:649:0x09d8, B:655:0x09ed, B:657:0x09f8, B:661:0x09ff, B:663:0x0a06, B:665:0x0a0b, B:666:0x0a0c, B:668:0x0a1a, B:671:0x0a24, B:673:0x0a34, B:677:0x0a3b, B:682:0x0a45, B:685:0x0a5a, B:688:0x0a64, B:34:0x007a, B:36:0x0080, B:39:0x008a, B:41:0x008e, B:44:0x00a3, B:47:0x00ad, B:52:0x00bc, B:56:0x00c4, B:58:0x00ca, B:59:0x00cd, B:63:0x00db, B:65:0x00e1, B:68:0x00e9, B:69:0x00ee, B:71:0x00f0, B:60:0x00d1, B:61:0x00d7, B:29:0x0069), top: B:715:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:364:0x0536  */
    /* JADX WARN: Code duplicated, block: B:366:0x053b A[Catch: O_0005 -> 0x0018, TryCatch #10 {O_0005 -> 0x0018, blocks: (B:3:0x0008, B:6:0x000d, B:8:0x0011, B:11:0x001d, B:14:0x0023, B:16:0x002b, B:18:0x0031, B:73:0x00f2, B:77:0x00fc, B:78:0x0104, B:80:0x010c, B:83:0x0114, B:84:0x0116, B:87:0x0124, B:89:0x012d, B:90:0x0132, B:91:0x0133, B:102:0x015f, B:104:0x0168, B:106:0x016c, B:108:0x0172, B:110:0x017a, B:112:0x0182, B:113:0x0189, B:115:0x018d, B:116:0x0193, B:118:0x019b, B:120:0x01a3, B:121:0x01c3, B:122:0x01ca, B:130:0x01dc, B:132:0x01e1, B:134:0x01e8, B:136:0x01f0, B:139:0x01f9, B:140:0x0200, B:142:0x0204, B:144:0x020a, B:146:0x0212, B:148:0x021a, B:149:0x0221, B:151:0x0225, B:152:0x022b, B:154:0x0233, B:156:0x023b, B:157:0x025b, B:167:0x0274, B:168:0x027f, B:170:0x0283, B:172:0x0287, B:174:0x028f, B:176:0x0297, B:177:0x029d, B:179:0x02a7, B:181:0x02ab, B:183:0x02b3, B:185:0x02bb, B:186:0x02c1, B:187:0x02c8, B:197:0x02de, B:199:0x02e6, B:201:0x02ed, B:203:0x02f5, B:206:0x02fe, B:207:0x0305, B:209:0x0309, B:211:0x030d, B:213:0x0315, B:215:0x031d, B:216:0x0323, B:217:0x032b, B:219:0x032f, B:221:0x0337, B:223:0x033f, B:224:0x0345, B:230:0x0356, B:232:0x035a, B:234:0x0360, B:236:0x0366, B:305:0x0473, B:313:0x0486, B:316:0x0490, B:318:0x0494, B:320:0x049e, B:322:0x04a6, B:324:0x04b5, B:327:0x04bd, B:332:0x04ce, B:338:0x04de, B:350:0x0501, B:352:0x0509, B:355:0x0513, B:359:0x0521, B:362:0x052d, B:371:0x0544, B:373:0x054c, B:375:0x0550, B:382:0x055e, B:384:0x0568, B:385:0x056f, B:366:0x053b, B:340:0x04e5, B:348:0x04fa, B:349:0x04ff, B:240:0x0375, B:244:0x0382, B:248:0x0391, B:304:0x045f, B:257:0x03ab, B:260:0x03b3, B:263:0x03bf, B:268:0x03c9, B:269:0x03d0, B:270:0x03d1, B:272:0x03de, B:276:0x03ec, B:278:0x03f2, B:279:0x03f7, B:282:0x0400, B:283:0x0408, B:284:0x0409, B:291:0x041e, B:292:0x0421, B:293:0x0425, B:295:0x0433, B:302:0x0453, B:300:0x044b, B:301:0x044f, B:247:0x038a, B:243:0x037b, B:387:0x0577, B:392:0x0594, B:394:0x0598, B:396:0x05a8, B:400:0x05c4, B:404:0x05d3, B:397:0x05ac, B:399:0x05bc, B:410:0x05fb, B:412:0x05ff, B:413:0x0623, B:415:0x063b, B:418:0x0643, B:421:0x0652, B:423:0x065a, B:426:0x0664, B:430:0x0673, B:433:0x0682, B:437:0x069e, B:439:0x06a6, B:442:0x06b0, B:447:0x06c1, B:451:0x06d4, B:452:0x06f8, B:459:0x0714, B:460:0x071b, B:461:0x071c, B:463:0x0723, B:465:0x0727, B:466:0x0733, B:469:0x0745, B:471:0x074d, B:474:0x0757, B:479:0x076b, B:487:0x0786, B:488:0x078d, B:489:0x078e, B:492:0x07a3, B:495:0x07ac, B:496:0x07af, B:498:0x07b3, B:500:0x07b7, B:509:0x07c7, B:510:0x07cc, B:512:0x07d4, B:513:0x07d6, B:517:0x07de, B:518:0x07e1, B:520:0x07e7, B:524:0x07f5, B:530:0x080b, B:531:0x0810, B:650:0x09e0, B:537:0x0822, B:542:0x0830, B:549:0x0858, B:543:0x0836, B:546:0x0840, B:548:0x084c, B:550:0x0862, B:552:0x086a, B:556:0x0875, B:558:0x0883, B:561:0x088d, B:565:0x08a3, B:569:0x08b3, B:572:0x08bb, B:575:0x08c5, B:579:0x08d3, B:582:0x08df, B:586:0x08e6, B:588:0x08ed, B:589:0x08f1, B:602:0x091d, B:608:0x0931, B:613:0x0943, B:614:0x094d, B:615:0x0963, B:616:0x0964, B:618:0x096a, B:622:0x0974, B:625:0x097e, B:629:0x098c, B:632:0x0998, B:636:0x099f, B:638:0x09a6, B:639:0x09a9, B:647:0x09c9, B:648:0x09cf, B:649:0x09d8, B:655:0x09ed, B:657:0x09f8, B:661:0x09ff, B:663:0x0a06, B:665:0x0a0b, B:666:0x0a0c, B:668:0x0a1a, B:671:0x0a24, B:673:0x0a34, B:677:0x0a3b, B:682:0x0a45, B:685:0x0a5a, B:688:0x0a64, B:34:0x007a, B:36:0x0080, B:39:0x008a, B:41:0x008e, B:44:0x00a3, B:47:0x00ad, B:52:0x00bc, B:56:0x00c4, B:58:0x00ca, B:59:0x00cd, B:63:0x00db, B:65:0x00e1, B:68:0x00e9, B:69:0x00ee, B:71:0x00f0, B:60:0x00d1, B:61:0x00d7, B:29:0x0069), top: B:715:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:368:0x053f  */
    /* JADX WARN: Code duplicated, block: B:370:0x0542 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:371:0x0544 A[Catch: O_0005 -> 0x0018, TryCatch #10 {O_0005 -> 0x0018, blocks: (B:3:0x0008, B:6:0x000d, B:8:0x0011, B:11:0x001d, B:14:0x0023, B:16:0x002b, B:18:0x0031, B:73:0x00f2, B:77:0x00fc, B:78:0x0104, B:80:0x010c, B:83:0x0114, B:84:0x0116, B:87:0x0124, B:89:0x012d, B:90:0x0132, B:91:0x0133, B:102:0x015f, B:104:0x0168, B:106:0x016c, B:108:0x0172, B:110:0x017a, B:112:0x0182, B:113:0x0189, B:115:0x018d, B:116:0x0193, B:118:0x019b, B:120:0x01a3, B:121:0x01c3, B:122:0x01ca, B:130:0x01dc, B:132:0x01e1, B:134:0x01e8, B:136:0x01f0, B:139:0x01f9, B:140:0x0200, B:142:0x0204, B:144:0x020a, B:146:0x0212, B:148:0x021a, B:149:0x0221, B:151:0x0225, B:152:0x022b, B:154:0x0233, B:156:0x023b, B:157:0x025b, B:167:0x0274, B:168:0x027f, B:170:0x0283, B:172:0x0287, B:174:0x028f, B:176:0x0297, B:177:0x029d, B:179:0x02a7, B:181:0x02ab, B:183:0x02b3, B:185:0x02bb, B:186:0x02c1, B:187:0x02c8, B:197:0x02de, B:199:0x02e6, B:201:0x02ed, B:203:0x02f5, B:206:0x02fe, B:207:0x0305, B:209:0x0309, B:211:0x030d, B:213:0x0315, B:215:0x031d, B:216:0x0323, B:217:0x032b, B:219:0x032f, B:221:0x0337, B:223:0x033f, B:224:0x0345, B:230:0x0356, B:232:0x035a, B:234:0x0360, B:236:0x0366, B:305:0x0473, B:313:0x0486, B:316:0x0490, B:318:0x0494, B:320:0x049e, B:322:0x04a6, B:324:0x04b5, B:327:0x04bd, B:332:0x04ce, B:338:0x04de, B:350:0x0501, B:352:0x0509, B:355:0x0513, B:359:0x0521, B:362:0x052d, B:371:0x0544, B:373:0x054c, B:375:0x0550, B:382:0x055e, B:384:0x0568, B:385:0x056f, B:366:0x053b, B:340:0x04e5, B:348:0x04fa, B:349:0x04ff, B:240:0x0375, B:244:0x0382, B:248:0x0391, B:304:0x045f, B:257:0x03ab, B:260:0x03b3, B:263:0x03bf, B:268:0x03c9, B:269:0x03d0, B:270:0x03d1, B:272:0x03de, B:276:0x03ec, B:278:0x03f2, B:279:0x03f7, B:282:0x0400, B:283:0x0408, B:284:0x0409, B:291:0x041e, B:292:0x0421, B:293:0x0425, B:295:0x0433, B:302:0x0453, B:300:0x044b, B:301:0x044f, B:247:0x038a, B:243:0x037b, B:387:0x0577, B:392:0x0594, B:394:0x0598, B:396:0x05a8, B:400:0x05c4, B:404:0x05d3, B:397:0x05ac, B:399:0x05bc, B:410:0x05fb, B:412:0x05ff, B:413:0x0623, B:415:0x063b, B:418:0x0643, B:421:0x0652, B:423:0x065a, B:426:0x0664, B:430:0x0673, B:433:0x0682, B:437:0x069e, B:439:0x06a6, B:442:0x06b0, B:447:0x06c1, B:451:0x06d4, B:452:0x06f8, B:459:0x0714, B:460:0x071b, B:461:0x071c, B:463:0x0723, B:465:0x0727, B:466:0x0733, B:469:0x0745, B:471:0x074d, B:474:0x0757, B:479:0x076b, B:487:0x0786, B:488:0x078d, B:489:0x078e, B:492:0x07a3, B:495:0x07ac, B:496:0x07af, B:498:0x07b3, B:500:0x07b7, B:509:0x07c7, B:510:0x07cc, B:512:0x07d4, B:513:0x07d6, B:517:0x07de, B:518:0x07e1, B:520:0x07e7, B:524:0x07f5, B:530:0x080b, B:531:0x0810, B:650:0x09e0, B:537:0x0822, B:542:0x0830, B:549:0x0858, B:543:0x0836, B:546:0x0840, B:548:0x084c, B:550:0x0862, B:552:0x086a, B:556:0x0875, B:558:0x0883, B:561:0x088d, B:565:0x08a3, B:569:0x08b3, B:572:0x08bb, B:575:0x08c5, B:579:0x08d3, B:582:0x08df, B:586:0x08e6, B:588:0x08ed, B:589:0x08f1, B:602:0x091d, B:608:0x0931, B:613:0x0943, B:614:0x094d, B:615:0x0963, B:616:0x0964, B:618:0x096a, B:622:0x0974, B:625:0x097e, B:629:0x098c, B:632:0x0998, B:636:0x099f, B:638:0x09a6, B:639:0x09a9, B:647:0x09c9, B:648:0x09cf, B:649:0x09d8, B:655:0x09ed, B:657:0x09f8, B:661:0x09ff, B:663:0x0a06, B:665:0x0a0b, B:666:0x0a0c, B:668:0x0a1a, B:671:0x0a24, B:673:0x0a34, B:677:0x0a3b, B:682:0x0a45, B:685:0x0a5a, B:688:0x0a64, B:34:0x007a, B:36:0x0080, B:39:0x008a, B:41:0x008e, B:44:0x00a3, B:47:0x00ad, B:52:0x00bc, B:56:0x00c4, B:58:0x00ca, B:59:0x00cd, B:63:0x00db, B:65:0x00e1, B:68:0x00e9, B:69:0x00ee, B:71:0x00f0, B:60:0x00d1, B:61:0x00d7, B:29:0x0069), top: B:715:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:373:0x054c A[Catch: O_0005 -> 0x0018, TryCatch #10 {O_0005 -> 0x0018, blocks: (B:3:0x0008, B:6:0x000d, B:8:0x0011, B:11:0x001d, B:14:0x0023, B:16:0x002b, B:18:0x0031, B:73:0x00f2, B:77:0x00fc, B:78:0x0104, B:80:0x010c, B:83:0x0114, B:84:0x0116, B:87:0x0124, B:89:0x012d, B:90:0x0132, B:91:0x0133, B:102:0x015f, B:104:0x0168, B:106:0x016c, B:108:0x0172, B:110:0x017a, B:112:0x0182, B:113:0x0189, B:115:0x018d, B:116:0x0193, B:118:0x019b, B:120:0x01a3, B:121:0x01c3, B:122:0x01ca, B:130:0x01dc, B:132:0x01e1, B:134:0x01e8, B:136:0x01f0, B:139:0x01f9, B:140:0x0200, B:142:0x0204, B:144:0x020a, B:146:0x0212, B:148:0x021a, B:149:0x0221, B:151:0x0225, B:152:0x022b, B:154:0x0233, B:156:0x023b, B:157:0x025b, B:167:0x0274, B:168:0x027f, B:170:0x0283, B:172:0x0287, B:174:0x028f, B:176:0x0297, B:177:0x029d, B:179:0x02a7, B:181:0x02ab, B:183:0x02b3, B:185:0x02bb, B:186:0x02c1, B:187:0x02c8, B:197:0x02de, B:199:0x02e6, B:201:0x02ed, B:203:0x02f5, B:206:0x02fe, B:207:0x0305, B:209:0x0309, B:211:0x030d, B:213:0x0315, B:215:0x031d, B:216:0x0323, B:217:0x032b, B:219:0x032f, B:221:0x0337, B:223:0x033f, B:224:0x0345, B:230:0x0356, B:232:0x035a, B:234:0x0360, B:236:0x0366, B:305:0x0473, B:313:0x0486, B:316:0x0490, B:318:0x0494, B:320:0x049e, B:322:0x04a6, B:324:0x04b5, B:327:0x04bd, B:332:0x04ce, B:338:0x04de, B:350:0x0501, B:352:0x0509, B:355:0x0513, B:359:0x0521, B:362:0x052d, B:371:0x0544, B:373:0x054c, B:375:0x0550, B:382:0x055e, B:384:0x0568, B:385:0x056f, B:366:0x053b, B:340:0x04e5, B:348:0x04fa, B:349:0x04ff, B:240:0x0375, B:244:0x0382, B:248:0x0391, B:304:0x045f, B:257:0x03ab, B:260:0x03b3, B:263:0x03bf, B:268:0x03c9, B:269:0x03d0, B:270:0x03d1, B:272:0x03de, B:276:0x03ec, B:278:0x03f2, B:279:0x03f7, B:282:0x0400, B:283:0x0408, B:284:0x0409, B:291:0x041e, B:292:0x0421, B:293:0x0425, B:295:0x0433, B:302:0x0453, B:300:0x044b, B:301:0x044f, B:247:0x038a, B:243:0x037b, B:387:0x0577, B:392:0x0594, B:394:0x0598, B:396:0x05a8, B:400:0x05c4, B:404:0x05d3, B:397:0x05ac, B:399:0x05bc, B:410:0x05fb, B:412:0x05ff, B:413:0x0623, B:415:0x063b, B:418:0x0643, B:421:0x0652, B:423:0x065a, B:426:0x0664, B:430:0x0673, B:433:0x0682, B:437:0x069e, B:439:0x06a6, B:442:0x06b0, B:447:0x06c1, B:451:0x06d4, B:452:0x06f8, B:459:0x0714, B:460:0x071b, B:461:0x071c, B:463:0x0723, B:465:0x0727, B:466:0x0733, B:469:0x0745, B:471:0x074d, B:474:0x0757, B:479:0x076b, B:487:0x0786, B:488:0x078d, B:489:0x078e, B:492:0x07a3, B:495:0x07ac, B:496:0x07af, B:498:0x07b3, B:500:0x07b7, B:509:0x07c7, B:510:0x07cc, B:512:0x07d4, B:513:0x07d6, B:517:0x07de, B:518:0x07e1, B:520:0x07e7, B:524:0x07f5, B:530:0x080b, B:531:0x0810, B:650:0x09e0, B:537:0x0822, B:542:0x0830, B:549:0x0858, B:543:0x0836, B:546:0x0840, B:548:0x084c, B:550:0x0862, B:552:0x086a, B:556:0x0875, B:558:0x0883, B:561:0x088d, B:565:0x08a3, B:569:0x08b3, B:572:0x08bb, B:575:0x08c5, B:579:0x08d3, B:582:0x08df, B:586:0x08e6, B:588:0x08ed, B:589:0x08f1, B:602:0x091d, B:608:0x0931, B:613:0x0943, B:614:0x094d, B:615:0x0963, B:616:0x0964, B:618:0x096a, B:622:0x0974, B:625:0x097e, B:629:0x098c, B:632:0x0998, B:636:0x099f, B:638:0x09a6, B:639:0x09a9, B:647:0x09c9, B:648:0x09cf, B:649:0x09d8, B:655:0x09ed, B:657:0x09f8, B:661:0x09ff, B:663:0x0a06, B:665:0x0a0b, B:666:0x0a0c, B:668:0x0a1a, B:671:0x0a24, B:673:0x0a34, B:677:0x0a3b, B:682:0x0a45, B:685:0x0a5a, B:688:0x0a64, B:34:0x007a, B:36:0x0080, B:39:0x008a, B:41:0x008e, B:44:0x00a3, B:47:0x00ad, B:52:0x00bc, B:56:0x00c4, B:58:0x00ca, B:59:0x00cd, B:63:0x00db, B:65:0x00e1, B:68:0x00e9, B:69:0x00ee, B:71:0x00f0, B:60:0x00d1, B:61:0x00d7, B:29:0x0069), top: B:715:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:381:0x055d  */
    /* JADX WARN: Code duplicated, block: B:384:0x0568 A[Catch: O_0005 -> 0x0018, TryCatch #10 {O_0005 -> 0x0018, blocks: (B:3:0x0008, B:6:0x000d, B:8:0x0011, B:11:0x001d, B:14:0x0023, B:16:0x002b, B:18:0x0031, B:73:0x00f2, B:77:0x00fc, B:78:0x0104, B:80:0x010c, B:83:0x0114, B:84:0x0116, B:87:0x0124, B:89:0x012d, B:90:0x0132, B:91:0x0133, B:102:0x015f, B:104:0x0168, B:106:0x016c, B:108:0x0172, B:110:0x017a, B:112:0x0182, B:113:0x0189, B:115:0x018d, B:116:0x0193, B:118:0x019b, B:120:0x01a3, B:121:0x01c3, B:122:0x01ca, B:130:0x01dc, B:132:0x01e1, B:134:0x01e8, B:136:0x01f0, B:139:0x01f9, B:140:0x0200, B:142:0x0204, B:144:0x020a, B:146:0x0212, B:148:0x021a, B:149:0x0221, B:151:0x0225, B:152:0x022b, B:154:0x0233, B:156:0x023b, B:157:0x025b, B:167:0x0274, B:168:0x027f, B:170:0x0283, B:172:0x0287, B:174:0x028f, B:176:0x0297, B:177:0x029d, B:179:0x02a7, B:181:0x02ab, B:183:0x02b3, B:185:0x02bb, B:186:0x02c1, B:187:0x02c8, B:197:0x02de, B:199:0x02e6, B:201:0x02ed, B:203:0x02f5, B:206:0x02fe, B:207:0x0305, B:209:0x0309, B:211:0x030d, B:213:0x0315, B:215:0x031d, B:216:0x0323, B:217:0x032b, B:219:0x032f, B:221:0x0337, B:223:0x033f, B:224:0x0345, B:230:0x0356, B:232:0x035a, B:234:0x0360, B:236:0x0366, B:305:0x0473, B:313:0x0486, B:316:0x0490, B:318:0x0494, B:320:0x049e, B:322:0x04a6, B:324:0x04b5, B:327:0x04bd, B:332:0x04ce, B:338:0x04de, B:350:0x0501, B:352:0x0509, B:355:0x0513, B:359:0x0521, B:362:0x052d, B:371:0x0544, B:373:0x054c, B:375:0x0550, B:382:0x055e, B:384:0x0568, B:385:0x056f, B:366:0x053b, B:340:0x04e5, B:348:0x04fa, B:349:0x04ff, B:240:0x0375, B:244:0x0382, B:248:0x0391, B:304:0x045f, B:257:0x03ab, B:260:0x03b3, B:263:0x03bf, B:268:0x03c9, B:269:0x03d0, B:270:0x03d1, B:272:0x03de, B:276:0x03ec, B:278:0x03f2, B:279:0x03f7, B:282:0x0400, B:283:0x0408, B:284:0x0409, B:291:0x041e, B:292:0x0421, B:293:0x0425, B:295:0x0433, B:302:0x0453, B:300:0x044b, B:301:0x044f, B:247:0x038a, B:243:0x037b, B:387:0x0577, B:392:0x0594, B:394:0x0598, B:396:0x05a8, B:400:0x05c4, B:404:0x05d3, B:397:0x05ac, B:399:0x05bc, B:410:0x05fb, B:412:0x05ff, B:413:0x0623, B:415:0x063b, B:418:0x0643, B:421:0x0652, B:423:0x065a, B:426:0x0664, B:430:0x0673, B:433:0x0682, B:437:0x069e, B:439:0x06a6, B:442:0x06b0, B:447:0x06c1, B:451:0x06d4, B:452:0x06f8, B:459:0x0714, B:460:0x071b, B:461:0x071c, B:463:0x0723, B:465:0x0727, B:466:0x0733, B:469:0x0745, B:471:0x074d, B:474:0x0757, B:479:0x076b, B:487:0x0786, B:488:0x078d, B:489:0x078e, B:492:0x07a3, B:495:0x07ac, B:496:0x07af, B:498:0x07b3, B:500:0x07b7, B:509:0x07c7, B:510:0x07cc, B:512:0x07d4, B:513:0x07d6, B:517:0x07de, B:518:0x07e1, B:520:0x07e7, B:524:0x07f5, B:530:0x080b, B:531:0x0810, B:650:0x09e0, B:537:0x0822, B:542:0x0830, B:549:0x0858, B:543:0x0836, B:546:0x0840, B:548:0x084c, B:550:0x0862, B:552:0x086a, B:556:0x0875, B:558:0x0883, B:561:0x088d, B:565:0x08a3, B:569:0x08b3, B:572:0x08bb, B:575:0x08c5, B:579:0x08d3, B:582:0x08df, B:586:0x08e6, B:588:0x08ed, B:589:0x08f1, B:602:0x091d, B:608:0x0931, B:613:0x0943, B:614:0x094d, B:615:0x0963, B:616:0x0964, B:618:0x096a, B:622:0x0974, B:625:0x097e, B:629:0x098c, B:632:0x0998, B:636:0x099f, B:638:0x09a6, B:639:0x09a9, B:647:0x09c9, B:648:0x09cf, B:649:0x09d8, B:655:0x09ed, B:657:0x09f8, B:661:0x09ff, B:663:0x0a06, B:665:0x0a0b, B:666:0x0a0c, B:668:0x0a1a, B:671:0x0a24, B:673:0x0a34, B:677:0x0a3b, B:682:0x0a45, B:685:0x0a5a, B:688:0x0a64, B:34:0x007a, B:36:0x0080, B:39:0x008a, B:41:0x008e, B:44:0x00a3, B:47:0x00ad, B:52:0x00bc, B:56:0x00c4, B:58:0x00ca, B:59:0x00cd, B:63:0x00db, B:65:0x00e1, B:68:0x00e9, B:69:0x00ee, B:71:0x00f0, B:60:0x00d1, B:61:0x00d7, B:29:0x0069), top: B:715:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:385:0x056f A[Catch: O_0005 -> 0x0018, TryCatch #10 {O_0005 -> 0x0018, blocks: (B:3:0x0008, B:6:0x000d, B:8:0x0011, B:11:0x001d, B:14:0x0023, B:16:0x002b, B:18:0x0031, B:73:0x00f2, B:77:0x00fc, B:78:0x0104, B:80:0x010c, B:83:0x0114, B:84:0x0116, B:87:0x0124, B:89:0x012d, B:90:0x0132, B:91:0x0133, B:102:0x015f, B:104:0x0168, B:106:0x016c, B:108:0x0172, B:110:0x017a, B:112:0x0182, B:113:0x0189, B:115:0x018d, B:116:0x0193, B:118:0x019b, B:120:0x01a3, B:121:0x01c3, B:122:0x01ca, B:130:0x01dc, B:132:0x01e1, B:134:0x01e8, B:136:0x01f0, B:139:0x01f9, B:140:0x0200, B:142:0x0204, B:144:0x020a, B:146:0x0212, B:148:0x021a, B:149:0x0221, B:151:0x0225, B:152:0x022b, B:154:0x0233, B:156:0x023b, B:157:0x025b, B:167:0x0274, B:168:0x027f, B:170:0x0283, B:172:0x0287, B:174:0x028f, B:176:0x0297, B:177:0x029d, B:179:0x02a7, B:181:0x02ab, B:183:0x02b3, B:185:0x02bb, B:186:0x02c1, B:187:0x02c8, B:197:0x02de, B:199:0x02e6, B:201:0x02ed, B:203:0x02f5, B:206:0x02fe, B:207:0x0305, B:209:0x0309, B:211:0x030d, B:213:0x0315, B:215:0x031d, B:216:0x0323, B:217:0x032b, B:219:0x032f, B:221:0x0337, B:223:0x033f, B:224:0x0345, B:230:0x0356, B:232:0x035a, B:234:0x0360, B:236:0x0366, B:305:0x0473, B:313:0x0486, B:316:0x0490, B:318:0x0494, B:320:0x049e, B:322:0x04a6, B:324:0x04b5, B:327:0x04bd, B:332:0x04ce, B:338:0x04de, B:350:0x0501, B:352:0x0509, B:355:0x0513, B:359:0x0521, B:362:0x052d, B:371:0x0544, B:373:0x054c, B:375:0x0550, B:382:0x055e, B:384:0x0568, B:385:0x056f, B:366:0x053b, B:340:0x04e5, B:348:0x04fa, B:349:0x04ff, B:240:0x0375, B:244:0x0382, B:248:0x0391, B:304:0x045f, B:257:0x03ab, B:260:0x03b3, B:263:0x03bf, B:268:0x03c9, B:269:0x03d0, B:270:0x03d1, B:272:0x03de, B:276:0x03ec, B:278:0x03f2, B:279:0x03f7, B:282:0x0400, B:283:0x0408, B:284:0x0409, B:291:0x041e, B:292:0x0421, B:293:0x0425, B:295:0x0433, B:302:0x0453, B:300:0x044b, B:301:0x044f, B:247:0x038a, B:243:0x037b, B:387:0x0577, B:392:0x0594, B:394:0x0598, B:396:0x05a8, B:400:0x05c4, B:404:0x05d3, B:397:0x05ac, B:399:0x05bc, B:410:0x05fb, B:412:0x05ff, B:413:0x0623, B:415:0x063b, B:418:0x0643, B:421:0x0652, B:423:0x065a, B:426:0x0664, B:430:0x0673, B:433:0x0682, B:437:0x069e, B:439:0x06a6, B:442:0x06b0, B:447:0x06c1, B:451:0x06d4, B:452:0x06f8, B:459:0x0714, B:460:0x071b, B:461:0x071c, B:463:0x0723, B:465:0x0727, B:466:0x0733, B:469:0x0745, B:471:0x074d, B:474:0x0757, B:479:0x076b, B:487:0x0786, B:488:0x078d, B:489:0x078e, B:492:0x07a3, B:495:0x07ac, B:496:0x07af, B:498:0x07b3, B:500:0x07b7, B:509:0x07c7, B:510:0x07cc, B:512:0x07d4, B:513:0x07d6, B:517:0x07de, B:518:0x07e1, B:520:0x07e7, B:524:0x07f5, B:530:0x080b, B:531:0x0810, B:650:0x09e0, B:537:0x0822, B:542:0x0830, B:549:0x0858, B:543:0x0836, B:546:0x0840, B:548:0x084c, B:550:0x0862, B:552:0x086a, B:556:0x0875, B:558:0x0883, B:561:0x088d, B:565:0x08a3, B:569:0x08b3, B:572:0x08bb, B:575:0x08c5, B:579:0x08d3, B:582:0x08df, B:586:0x08e6, B:588:0x08ed, B:589:0x08f1, B:602:0x091d, B:608:0x0931, B:613:0x0943, B:614:0x094d, B:615:0x0963, B:616:0x0964, B:618:0x096a, B:622:0x0974, B:625:0x097e, B:629:0x098c, B:632:0x0998, B:636:0x099f, B:638:0x09a6, B:639:0x09a9, B:647:0x09c9, B:648:0x09cf, B:649:0x09d8, B:655:0x09ed, B:657:0x09f8, B:661:0x09ff, B:663:0x0a06, B:665:0x0a0b, B:666:0x0a0c, B:668:0x0a1a, B:671:0x0a24, B:673:0x0a34, B:677:0x0a3b, B:682:0x0a45, B:685:0x0a5a, B:688:0x0a64, B:34:0x007a, B:36:0x0080, B:39:0x008a, B:41:0x008e, B:44:0x00a3, B:47:0x00ad, B:52:0x00bc, B:56:0x00c4, B:58:0x00ca, B:59:0x00cd, B:63:0x00db, B:65:0x00e1, B:68:0x00e9, B:69:0x00ee, B:71:0x00f0, B:60:0x00d1, B:61:0x00d7, B:29:0x0069), top: B:715:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d7 A[Catch: O_0005 -> 0x0018, TryCatch #10 {O_0005 -> 0x0018, blocks: (B:3:0x0008, B:6:0x000d, B:8:0x0011, B:11:0x001d, B:14:0x0023, B:16:0x002b, B:18:0x0031, B:73:0x00f2, B:77:0x00fc, B:78:0x0104, B:80:0x010c, B:83:0x0114, B:84:0x0116, B:87:0x0124, B:89:0x012d, B:90:0x0132, B:91:0x0133, B:102:0x015f, B:104:0x0168, B:106:0x016c, B:108:0x0172, B:110:0x017a, B:112:0x0182, B:113:0x0189, B:115:0x018d, B:116:0x0193, B:118:0x019b, B:120:0x01a3, B:121:0x01c3, B:122:0x01ca, B:130:0x01dc, B:132:0x01e1, B:134:0x01e8, B:136:0x01f0, B:139:0x01f9, B:140:0x0200, B:142:0x0204, B:144:0x020a, B:146:0x0212, B:148:0x021a, B:149:0x0221, B:151:0x0225, B:152:0x022b, B:154:0x0233, B:156:0x023b, B:157:0x025b, B:167:0x0274, B:168:0x027f, B:170:0x0283, B:172:0x0287, B:174:0x028f, B:176:0x0297, B:177:0x029d, B:179:0x02a7, B:181:0x02ab, B:183:0x02b3, B:185:0x02bb, B:186:0x02c1, B:187:0x02c8, B:197:0x02de, B:199:0x02e6, B:201:0x02ed, B:203:0x02f5, B:206:0x02fe, B:207:0x0305, B:209:0x0309, B:211:0x030d, B:213:0x0315, B:215:0x031d, B:216:0x0323, B:217:0x032b, B:219:0x032f, B:221:0x0337, B:223:0x033f, B:224:0x0345, B:230:0x0356, B:232:0x035a, B:234:0x0360, B:236:0x0366, B:305:0x0473, B:313:0x0486, B:316:0x0490, B:318:0x0494, B:320:0x049e, B:322:0x04a6, B:324:0x04b5, B:327:0x04bd, B:332:0x04ce, B:338:0x04de, B:350:0x0501, B:352:0x0509, B:355:0x0513, B:359:0x0521, B:362:0x052d, B:371:0x0544, B:373:0x054c, B:375:0x0550, B:382:0x055e, B:384:0x0568, B:385:0x056f, B:366:0x053b, B:340:0x04e5, B:348:0x04fa, B:349:0x04ff, B:240:0x0375, B:244:0x0382, B:248:0x0391, B:304:0x045f, B:257:0x03ab, B:260:0x03b3, B:263:0x03bf, B:268:0x03c9, B:269:0x03d0, B:270:0x03d1, B:272:0x03de, B:276:0x03ec, B:278:0x03f2, B:279:0x03f7, B:282:0x0400, B:283:0x0408, B:284:0x0409, B:291:0x041e, B:292:0x0421, B:293:0x0425, B:295:0x0433, B:302:0x0453, B:300:0x044b, B:301:0x044f, B:247:0x038a, B:243:0x037b, B:387:0x0577, B:392:0x0594, B:394:0x0598, B:396:0x05a8, B:400:0x05c4, B:404:0x05d3, B:397:0x05ac, B:399:0x05bc, B:410:0x05fb, B:412:0x05ff, B:413:0x0623, B:415:0x063b, B:418:0x0643, B:421:0x0652, B:423:0x065a, B:426:0x0664, B:430:0x0673, B:433:0x0682, B:437:0x069e, B:439:0x06a6, B:442:0x06b0, B:447:0x06c1, B:451:0x06d4, B:452:0x06f8, B:459:0x0714, B:460:0x071b, B:461:0x071c, B:463:0x0723, B:465:0x0727, B:466:0x0733, B:469:0x0745, B:471:0x074d, B:474:0x0757, B:479:0x076b, B:487:0x0786, B:488:0x078d, B:489:0x078e, B:492:0x07a3, B:495:0x07ac, B:496:0x07af, B:498:0x07b3, B:500:0x07b7, B:509:0x07c7, B:510:0x07cc, B:512:0x07d4, B:513:0x07d6, B:517:0x07de, B:518:0x07e1, B:520:0x07e7, B:524:0x07f5, B:530:0x080b, B:531:0x0810, B:650:0x09e0, B:537:0x0822, B:542:0x0830, B:549:0x0858, B:543:0x0836, B:546:0x0840, B:548:0x084c, B:550:0x0862, B:552:0x086a, B:556:0x0875, B:558:0x0883, B:561:0x088d, B:565:0x08a3, B:569:0x08b3, B:572:0x08bb, B:575:0x08c5, B:579:0x08d3, B:582:0x08df, B:586:0x08e6, B:588:0x08ed, B:589:0x08f1, B:602:0x091d, B:608:0x0931, B:613:0x0943, B:614:0x094d, B:615:0x0963, B:616:0x0964, B:618:0x096a, B:622:0x0974, B:625:0x097e, B:629:0x098c, B:632:0x0998, B:636:0x099f, B:638:0x09a6, B:639:0x09a9, B:647:0x09c9, B:648:0x09cf, B:649:0x09d8, B:655:0x09ed, B:657:0x09f8, B:661:0x09ff, B:663:0x0a06, B:665:0x0a0b, B:666:0x0a0c, B:668:0x0a1a, B:671:0x0a24, B:673:0x0a34, B:677:0x0a3b, B:682:0x0a45, B:685:0x0a5a, B:688:0x0a64, B:34:0x007a, B:36:0x0080, B:39:0x008a, B:41:0x008e, B:44:0x00a3, B:47:0x00ad, B:52:0x00bc, B:56:0x00c4, B:58:0x00ca, B:59:0x00cd, B:63:0x00db, B:65:0x00e1, B:68:0x00e9, B:69:0x00ee, B:71:0x00f0, B:60:0x00d1, B:61:0x00d7, B:29:0x0069), top: B:715:0x0008 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [p_0047.O_0001] */
    /* JADX WARN: Type inference failed for: r6v64, types: [p_0015.O_0008, org.eclipse.jetty.http.O_0013] */
    /* JADX WARN: Type inference failed for: r7v29, types: [p_0015.O_0008, org.eclipse.jetty.http.O_0013] */
    /* JADX WARN: Type inference failed for: r8v28, types: [p_0024.O_0001, p_0024.O_0008] */
    /* JADX WARN: Type inference failed for: r8v29, types: [p_0024.O_0008] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31, types: [p_0024.O_0008] */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v47 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final int O_0008() throws IOException {
        IOException iOException;
        int iO_0001;
        int i;
        int i2;
        p_0024.O_0008 o_0008O_0018;
        byte b;
        Object r8 = null;
        int i3;
        int i4;
        long j;
        long j2;
        int i5;
        int i6;
        int i7;
        p_0024.O_0001 o_0001;
        int i8 = 1;
        String str = "chunked";
        try {
            if (this.f4354O_0011 == 0) {
                return 0;
            }
            if (this.f4346O_0009 == null) {
                this.f4346O_0009 = O_0002();
            }
            int i9 = this.f4354O_0011;
            var r10 = this.f4341O_0001;
            if (i9 == 2 && this.f4358O_0022 == this.f4357O_0017) {
                this.f4354O_0011 = 0;
                r10.O_0021();
                return 1;
            }
            try {
                int iO_0020 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                p_0024.O_0025 o_0025 = this.f4353O_0004;
                p_0034.O_0006 o_0006 = f4340O_0020;
                if (iO_0020 == 0) {
                    try {
                        iO_0001 = O_0001();
                        try {
                            ((p_0034.O_0005) o_0006).O_0006("filled {}/{}", Integer.valueOf(iO_0001), Integer.valueOf(((p_0024.O_0001) this.f4346O_0009).O_0020()));
                            iOException = null;
                        } catch (IOException e) {
                            iOException = e;
                            ((p_0034.O_0005) o_0006).O_0003(toString(), iOException);
                        }
                    } catch (IOException e2) {
                        iOException = e2;
                        iO_0001 = -1;
                    }
                    if (iO_0001 <= 0) {
                        if (iO_0001 < 0) {
                            this.f4352O_0013 = false;
                            if (this.f4354O_0011 > 0 && ((p_0024.O_0001) this.f4346O_0009).O_0020() > 0 && !this.f4361O_0019) {
                                p_0024.O_0008 o_0008 = this.f4346O_0009;
                                int iO_00202 = ((p_0024.O_0001) o_0008).O_0020();
                                try {
                                    p_0024.O_0001 o_00012 = (p_0024.O_0001) o_0008;
                                    int i10 = o_00012.f1710O_0003;
                                    p_0024.O_0008 o_0008O_0005 = o_00012.O_0005(i10, iO_00202);
                                    o_00012.O_0029(i10 + iO_00202);
                                    p_0024.O_0001 o_00013 = (p_0024.O_0001) o_0008O_0005;
                                    this.f4358O_0022 += (long) o_00013.O_0020();
                                    o_0025.O_0053(o_00013);
                                    r10.O_0002(o_00013);
                                } catch (O_0005 e3) {
                                    e = e3;
                                }
                            }
                            int i11 = this.f4354O_0011;
                            if (i11 == 0) {
                                this.f4354O_0011 = 0;
                            } else if (i11 == 1) {
                                this.f4354O_0011 = 0;
                                r10.O_0021();
                            } else if (i11 != 7) {
                                this.f4354O_0011 = 0;
                                if (!this.f4361O_0019) {
                                    r10.O_0008();
                                }
                                r10.O_0021();
                            } else {
                                this.f4354O_0011 = 0;
                            }
                            if (iOException != null) {
                                throw iOException;
                            }
                            if (O_0003() || O_0006()) {
                                return -1;
                            }
                            throw new p_0024.O_0017();
                        }
                        i = 0;
                        O_0005 o_0005 = e;
                        this.f4352O_0013 = false;
                        this.f4354O_0011 = 7;
                        throw o_0005;
                    }
                    i = 1;
                    iO_0020 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                } else {
                    i = 0;
                }
                byte[] bArrO_0010 = this.f4346O_0009.O_0010();
                int i12 = this.f4354O_0011;
                while (true) {
                    int i13 = this.f4354O_0011;
                    if (i13 < 0) {
                        int i14 = iO_0020 - 1;
                        if (iO_0020 > 0) {
                            if (i12 != i13) {
                                i += i8;
                                i12 = i13;
                            }
                            byte b2 = this.f4346O_0009.get();
                            if (this.f4355O_0015 != 13) {
                                this.f4355O_0015 = (byte) 0;
                                int i15 = this.f4354O_0011;
                                String str2 = str;
                                p_0024.O_0020 o_0020 = this.f4348O_0010;
                                p_0024.O_0020 o_00202 = this.f4349O_0007;
                                switch (i15) {
                                    case -14:
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        this.f4357O_0017 = -3L;
                                        this.f4347O_0008 = null;
                                        if (b2 > 32 || b2 < 0) {
                                            ((p_0024.O_0001) this.f4346O_0009).O_0025();
                                            this.f4354O_0011 = -13;
                                        }
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -13:
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        if (b2 == 32) {
                                            o_0020.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0018() - 1);
                                            try {
                                                this.f4351O_0014 = ((p_0024.O_0010) ((HashMap) O_0019.f4381O_0001.f232O_0002).get(o_0020)) == null ? -1 : 0;
                                                this.f4354O_0011 = -12;
                                            } catch (O_0005 e4) {
                                                e = e4;
                                            }
                                        } else if (b2 < 32 && b2 >= 0) {
                                            throw new O_0005(TbsListener.ErrorCode.INFO_CODE_BASE);
                                        }
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -12:
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        if (b2 > 32 || b2 < 0) {
                                            ((p_0024.O_0001) this.f4346O_0009).O_0025();
                                            if (this.f4351O_0014 >= 0) {
                                                this.f4354O_0011 = -11;
                                                this.f4351O_0014 = b2 - 48;
                                            } else {
                                                this.f4354O_0011 = -10;
                                            }
                                        } else if (b2 < 32) {
                                            throw new O_0005(TbsListener.ErrorCode.INFO_CODE_BASE);
                                        }
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -11:
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        if (b2 == 32) {
                                            o_00202.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0018() - 1);
                                            this.f4354O_0011 = -9;
                                        } else if (b2 >= 48 && b2 <= 57) {
                                            this.f4351O_0014 = (b2 - 48) + (this.f4351O_0014 * 10);
                                        } else if (b2 < 32 && b2 >= 0) {
                                            r10.O_0026(O_0011.f4338O_0001.O_0018(o_0020), this.f4351O_0014, null);
                                            this.f4355O_0015 = b2;
                                            this.f4354O_0011 = -5;
                                            o_0020.O_0038(o_0020.O_0018());
                                            o_00202.O_0038(o_00202.O_0018());
                                            this.f4350O_0012 = null;
                                        } else {
                                            this.f4354O_0011 = -10;
                                            this.f4351O_0014 = -1;
                                            iO_0020 = i14;
                                            i12 = i2;
                                            i = i;
                                            i8 = 1;
                                        }
                                        break;
                                    case -10:
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        if (b2 != 32) {
                                            if (b2 < 32 && b2 >= 0) {
                                                r10.O_0040(O_0011.f4338O_0001.O_0018(o_0020), ((p_0024.O_0001) this.f4346O_0009).O_0055(), null);
                                                this.f4352O_0013 = false;
                                                this.f4354O_0011 = 7;
                                                r10.O_0015();
                                                r10.O_0021();
                                                return 1;
                                            }
                                            iO_0020 = i14;
                                            i12 = i2;
                                            i = i;
                                            i8 = 1;
                                        } else {
                                            o_00202.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0018() - 1);
                                            this.f4354O_0011 = -9;
                                        }
                                        break;
                                    case -9:
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        if (b2 > 32 || b2 < 0) {
                                            ((p_0024.O_0001) this.f4346O_0009).O_0025();
                                            this.f4354O_0011 = -6;
                                        } else if (b2 < 32) {
                                            if (this.f4351O_0014 <= 0) {
                                                r10.O_0040(O_0011.f4338O_0001.O_0018(o_0020), o_00202, null);
                                                this.f4352O_0013 = false;
                                                this.f4354O_0011 = 7;
                                                r10.O_0015();
                                                r10.O_0021();
                                                return 1;
                                            }
                                            r10.O_0026(O_0011.f4338O_0001.O_0018(o_0020), this.f4351O_0014, null);
                                            this.f4355O_0015 = b2;
                                            this.f4354O_0011 = -5;
                                            o_0020.O_0038(o_0020.O_0018());
                                            o_00202.O_0038(o_00202.O_0018());
                                            this.f4350O_0012 = null;
                                        }
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -8:
                                    case -7:
                                    default:
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -6:
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        if (b2 == 13 || b2 == 10) {
                                            if (this.f4351O_0014 > 0) {
                                                o_0008O_0018 = O_0019.f4381O_0001.O_0018(o_0020);
                                                r10.O_0026(o_0008O_0018, this.f4351O_0014, ((p_0024.O_0001) this.f4346O_0009).O_0055());
                                            } else {
                                                p_0024.O_0008 o_0008O_00182 = O_0011.f4338O_0001.O_0018(o_0020);
                                                p_0024.O_0008 o_0008O_00183 = O_0019.f4381O_0001.O_0018(((p_0024.O_0001) this.f4346O_0009).O_0055());
                                                r10.O_0040(o_0008O_00182, o_00202, o_0008O_00183);
                                                o_0008O_0018 = o_0008O_00183;
                                            }
                                            this.f4355O_0015 = b2;
                                            this.f4352O_0013 = O_0019.f4381O_0001.O_0017(o_0008O_0018) >= 11;
                                            this.f4354O_0011 = -5;
                                            o_0020.O_0038(o_0020.O_0018());
                                            o_00202.O_0038(o_00202.O_0018());
                                            this.f4350O_0012 = null;
                                        }
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -5:
                                        if (b2 == 9 || b2 == 32 || b2 == 58) {
                                            i = i;
                                            str = str2;
                                            i2 = i12;
                                            this.f4356O_0016 = -1;
                                            this.f4354O_0011 = -2;
                                        } else {
                                            if (this.f4347O_0008 != null || o_0020.O_0020() > 0 || o_00202.O_0020() > 0 || this.f4350O_0012 != null) {
                                                p_0024.O_0008 o_0008O_00184 = this.f4347O_0008;
                                                if (o_0008O_00184 == null) {
                                                    o_0008O_00184 = O_0004.f4332O_0005.O_0018(o_0020);
                                                }
                                                this.f4347O_0008 = null;
                                                var o_0004 = this.f4350O_0012 == null ? o_00202 : new p_0024.O_0004(this.f4350O_0012);
                                                int iO_0017 = O_0004.f4332O_0005.O_0017(o_0008O_00184);
                                                if (iO_0017 >= 0) {
                                                    if (iO_0017 != 1) {
                                                        i3 = i12;
                                                        b = b2;
                                                        if (iO_0017 == 5) {
                                                            var r7 = O_0013.f4329O_0005;
                                                            o_0004 = r7.O_0018(o_0004);
                                                            if (2 == r7.O_0017(o_0004)) {
                                                                this.f4357O_0017 = -2L;
                                                                o_0004 = o_0004;
                                                            } else {
                                                                String strO_0032 = ((p_0024.O_0001) o_0004).O_0032("ISO-8859-1");
                                                                str = str2;
                                                                if (strO_0032.endsWith(str)) {
                                                                    this.f4357O_0017 = -2L;
                                                                } else if (strO_0032.indexOf(str) >= 0) {
                                                                    throw new O_0005(TbsListener.ErrorCode.INFO_CODE_BASE, null);
                                                                }
                                                            }
                                                        } else if (iO_0017 == 12) {
                                                            o_0004 = o_0004;
                                                            o_0004 = o_0004;
                                                            if (this.f4357O_0017 != -2) {
                                                                try {
                                                                    long jO_0005 = p_0024.O_0012.O_0005(o_0004);
                                                                    this.f4357O_0017 = jO_0005;
                                                                    o_0004 = o_0004;
                                                                    if (jO_0005 <= 0) {
                                                                        this.f4357O_0017 = 0L;
                                                                        o_0004 = o_0004;
                                                                    }
                                                                } catch (NumberFormatException e5) {
                                                                    ((p_0034.O_0005) o_0006).O_0014(e5);
                                                                    throw new O_0005(TbsListener.ErrorCode.INFO_CODE_BASE);
                                                                }
                                                            }
                                                        }
                                                        o_0004 = o_0004;
                                                        str = str2;
                                                    } else {
                                                        i3 = i12;
                                                        b = b2;
                                                        str = str2;
                                                        int iO_00172 = O_0013.f4329O_0005.O_0017(o_0004);
                                                        if (iO_00172 == -1) {
                                                            String[] strArrSplit = o_0004.toString().split(",");
                                                            int length = strArrSplit.length;
                                                            int i16 = 0;
                                                            while (i16 < length) {
                                                                int i17 = i3;
                                                                String[] strArr = strArrSplit;
                                                                int iO_0022 = O_0013.f4329O_0005.O_0022(strArrSplit[i16].trim());
                                                                if (iO_0022 == 1) {
                                                                    i4 = 1;
                                                                    this.f4352O_0013 = false;
                                                                } else if (iO_0022 != 5) {
                                                                    i4 = 1;
                                                                } else {
                                                                    i4 = 1;
                                                                    this.f4352O_0013 = true;
                                                                }
                                                                i16 += i4;
                                                                strArrSplit = strArr;
                                                                i3 = i17;
                                                            }
                                                        } else if (iO_00172 == 1) {
                                                            this.f4352O_0013 = false;
                                                        } else if (iO_00172 == 5) {
                                                            this.f4352O_0013 = true;
                                                        }
                                                    }
                                                    i2 = i3;
                                                    r8 = o_0004;
                                                } else {
                                                    b = b2;
                                                    str = str2;
                                                    i2 = i12;
                                                    r8 = o_0004;
                                                }
                                                r10.O_0020(o_0008O_00184, r8);
                                                o_0020.O_0038(o_0020.O_0018());
                                                o_00202.O_0038(o_00202.O_0018());
                                                this.f4350O_0012 = null;
                                            } else {
                                                b = b2;
                                                str = str2;
                                                i2 = i12;
                                            }
                                            ((p_0024.O_0001) this.f4346O_0009).O_0030();
                                            byte b3 = b;
                                            if (b3 == 13 || b3 == 10) {
                                                int i18 = this.f4351O_0014;
                                                if (i18 <= 0 || !(i18 == 304 || i18 == 204 || i18 < 200)) {
                                                    if (this.f4357O_0017 == -3) {
                                                        if (i18 == 0 || i18 == 304 || i18 == 204 || i18 < 200) {
                                                            j = 0;
                                                            this.f4357O_0017 = 0L;
                                                        } else {
                                                            this.f4357O_0017 = -1L;
                                                        }
                                                    }
                                                    this.f4358O_0022 = j;
                                                    this.f4355O_0015 = b3;
                                                    if (b3 == 13 && ((p_0024.O_0001) this.f4346O_0009).O_0021()) {
                                                        try {
                                                            o_0001 = (p_0024.O_0001) this.f4346O_0009;
                                                            if (o_0001.O_0008(o_0001.f1710O_0003) == 10) {
                                                                this.f4355O_0015 = this.f4346O_0009.get();
                                                            }
                                                        } catch (O_0005 e6) {
                                                            e = e6;
                                                        }
                                                        break;
                                                    }
                                                    j2 = this.f4357O_0017;
                                                    if (j2 > 2147483647L) {
                                                        i5 = Integer.MAX_VALUE;
                                                    } else {
                                                        i5 = (int) j2;
                                                    }
                                                    if (i5 != -2) {
                                                        this.f4354O_0011 = 3;
                                                        r10.O_0015();
                                                    } else if (i5 != -1) {
                                                        this.f4354O_0011 = 1;
                                                        r10.O_0015();
                                                    } else {
                                                        if (i5 != 0) {
                                                            if (!this.f4352O_0013 || ((i7 = this.f4351O_0014) >= 100 && i7 < 200)) {
                                                                i6 = 0;
                                                            } else {
                                                                i6 = 7;
                                                            }
                                                            this.f4354O_0011 = i6;
                                                            r10.O_0015();
                                                            r10.O_0021();
                                                            return 1;
                                                        }
                                                        this.f4354O_0011 = 2;
                                                        r10.O_0015();
                                                    }
                                                    return 1;
                                                }
                                                this.f4357O_0017 = 0L;
                                                j = 0;
                                                this.f4358O_0022 = j;
                                                this.f4355O_0015 = b3;
                                                if (b3 == 13) {
                                                    o_0001 = (p_0024.O_0001) this.f4346O_0009;
                                                    if (o_0001.O_0008(o_0001.f1710O_0003) == 10) {
                                                        this.f4355O_0015 = this.f4346O_0009.get();
                                                    }
                                                }
                                                j2 = this.f4357O_0017;
                                                if (j2 > 2147483647L) {
                                                    i5 = Integer.MAX_VALUE;
                                                } else {
                                                    i5 = (int) j2;
                                                }
                                                if (i5 != -2) {
                                                    this.f4354O_0011 = 3;
                                                    r10.O_0015();
                                                } else if (i5 != -1) {
                                                    this.f4354O_0011 = 1;
                                                    r10.O_0015();
                                                } else {
                                                    if (i5 != 0) {
                                                        if (this.f4352O_0013) {
                                                            i6 = 0;
                                                        } else {
                                                            i6 = 0;
                                                        }
                                                        this.f4354O_0011 = i6;
                                                        r10.O_0015();
                                                        r10.O_0021();
                                                        return 1;
                                                    }
                                                    this.f4354O_0011 = 2;
                                                    r10.O_0015();
                                                }
                                                return 1;
                                            }
                                            this.f4356O_0016 = 1;
                                            ((p_0024.O_0001) this.f4346O_0009).O_0025();
                                            this.f4354O_0011 = -4;
                                            if (bArrO_0010 != null) {
                                                p_0024.O_0010 o_0010O_0015 = O_0004.f4332O_0005.O_0015(bArrO_0010, ((p_0024.O_0001) this.f4346O_0009).O_0031(), iO_0020);
                                                this.f4347O_0008 = o_0010O_0015;
                                                if (o_0010O_0015 != null) {
                                                    this.f4356O_0016 = o_0010O_0015.O_0020();
                                                    p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f4346O_0009;
                                                    ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0029(((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0031() + this.f4356O_0016);
                                                    iO_0020 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                                }
                                                i12 = i2;
                                                i = i;
                                                i8 = 1;
                                            }
                                        }
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -4:
                                        if (b2 != 9) {
                                            if (b2 == 10 || b2 == 13) {
                                                if (this.f4356O_0016 > 0) {
                                                    o_0020.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0031() + this.f4356O_0016);
                                                }
                                                this.f4355O_0015 = b2;
                                                this.f4354O_0011 = -5;
                                            } else if (b2 != 32) {
                                                if (b2 != 58) {
                                                    this.f4347O_0008 = null;
                                                    if (this.f4356O_0016 == -1) {
                                                        ((p_0024.O_0001) this.f4346O_0009).O_0025();
                                                    }
                                                    this.f4356O_0016 = ((p_0024.O_0001) this.f4346O_0009).O_0018() - ((p_0024.O_0001) this.f4346O_0009).O_0031();
                                                    this.f4354O_0011 = -3;
                                                } else {
                                                    if (this.f4356O_0016 > 0 && this.f4347O_0008 == null) {
                                                        o_0020.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0031() + this.f4356O_0016);
                                                    }
                                                    this.f4356O_0016 = -1;
                                                    this.f4354O_0011 = -2;
                                                }
                                            }
                                        }
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -3:
                                        if (b2 == 9) {
                                            this.f4354O_0011 = -4;
                                        } else if (b2 == 10 || b2 == 13) {
                                            if (this.f4356O_0016 > 0) {
                                                o_0020.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0031() + this.f4356O_0016);
                                            }
                                            this.f4355O_0015 = b2;
                                            this.f4354O_0011 = -5;
                                        } else if (b2 == 32) {
                                            this.f4354O_0011 = -4;
                                        } else if (b2 != 58) {
                                            this.f4347O_0008 = null;
                                            this.f4356O_0016++;
                                        } else {
                                            if (this.f4356O_0016 > 0 && this.f4347O_0008 == null) {
                                                o_0020.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0031() + this.f4356O_0016);
                                            }
                                            this.f4356O_0016 = -1;
                                            this.f4354O_0011 = -2;
                                        }
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -2:
                                        if (b2 != 9) {
                                            if (b2 == 10 || b2 == 13) {
                                                if (this.f4356O_0016 > 0) {
                                                    if (o_00202.O_0020() == 0) {
                                                        o_00202.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0031() + this.f4356O_0016);
                                                    } else {
                                                        if (this.f4350O_0012 == null) {
                                                            this.f4350O_0012 = o_00202.O_0032("ISO-8859-1");
                                                        }
                                                        o_00202.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0031() + this.f4356O_0016);
                                                        this.f4350O_0012 += " " + o_00202.O_0032("ISO-8859-1");
                                                    }
                                                }
                                                this.f4355O_0015 = b2;
                                                this.f4354O_0011 = -5;
                                            } else if (b2 != 32) {
                                                if (this.f4356O_0016 == -1) {
                                                    ((p_0024.O_0001) this.f4346O_0009).O_0025();
                                                }
                                                this.f4356O_0016 = ((p_0024.O_0001) this.f4346O_0009).O_0018() - ((p_0024.O_0001) this.f4346O_0009).O_0031();
                                                this.f4354O_0011 = -1;
                                            }
                                        }
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                    case -1:
                                        if (b2 == 9) {
                                            this.f4354O_0011 = -2;
                                        } else if (b2 == 10 || b2 == 13) {
                                            if (this.f4356O_0016 > 0) {
                                                if (o_00202.O_0020() == 0) {
                                                    o_00202.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0031() + this.f4356O_0016);
                                                } else {
                                                    if (this.f4350O_0012 == null) {
                                                        this.f4350O_0012 = o_00202.O_0032("ISO-8859-1");
                                                    }
                                                    o_00202.O_0035(((p_0024.O_0001) this.f4346O_0009).O_0031(), ((p_0024.O_0001) this.f4346O_0009).O_0031() + this.f4356O_0016);
                                                    this.f4350O_0012 += " " + o_00202.O_0032("ISO-8859-1");
                                                }
                                            }
                                            this.f4355O_0015 = b2;
                                            this.f4354O_0011 = -5;
                                        } else if (b2 != 32) {
                                            this.f4356O_0016++;
                                        } else {
                                            this.f4354O_0011 = -2;
                                        }
                                        i = i;
                                        str = str2;
                                        i2 = i12;
                                        iO_0020 = i14;
                                        i12 = i2;
                                        i = i;
                                        i8 = 1;
                                        break;
                                }
                            } else {
                                if (b2 != 10) {
                                    throw new O_0005(TbsListener.ErrorCode.INFO_CODE_BASE);
                                }
                                this.f4355O_0015 = (byte) 10;
                                i = i;
                                i2 = i12;
                            }
                            iO_0020 = i14;
                            i12 = i2;
                            i = i;
                            i8 = 1;
                        }
                        O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = e;
                        this.f4352O_0013 = false;
                        this.f4354O_0011 = 7;
                        throw o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                    }
                }
                int i19 = this.f4351O_0014;
                if (i19 > 0 && this.f4361O_0019) {
                    this.f4354O_0011 = (this.f4352O_0013 || (i19 >= 100 && i19 < 200)) ? 0 : 7;
                    r10.O_0021();
                }
                int iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                int i20 = this.f4354O_0011;
                while (true) {
                    int i21 = this.f4354O_0011;
                    if (i21 > 0 && iO_00203 > 0) {
                        if (i20 != i21) {
                            i++;
                            i20 = i21;
                        }
                        if (this.f4355O_0015 == 13) {
                            try {
                                p_0024.O_0001 o_00014 = (p_0024.O_0001) this.f4346O_0009;
                                if (o_00014.O_0008(o_00014.f1710O_0003) == 10) {
                                    this.f4355O_0015 = this.f4346O_0009.get();
                                    iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                }
                            } catch (O_0005 e7) {
                                e = e7;
                            }
                        }
                        this.f4355O_0015 = (byte) 0;
                        switch (this.f4354O_0011) {
                            case 1:
                                p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f4346O_0009;
                                int iO_00204 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002).O_0020();
                                try {
                                    p_0024.O_0001 o_00015 = (p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
                                    int i22 = o_00015.f1710O_0003;
                                    p_0024.O_0008 o_0008O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_00015.O_0005(i22, iO_00204);
                                    o_00015.O_0029(i22 + iO_00204);
                                    p_0024.O_0001 o_00016 = (p_0024.O_0001) o_0008O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                                    this.f4358O_0022 += (long) o_00016.O_0020();
                                    o_0025.O_0053(o_00016);
                                    r10.O_0002(o_00016);
                                    return 1;
                                } catch (O_0005 e8) {
                                    e = e8;
                                }
                                break;
                            case 2:
                                long j3 = this.f4357O_0017 - this.f4358O_0022;
                                if (j3 == 0) {
                                    this.f4354O_0011 = this.f4352O_0013 ? 0 : 7;
                                    r10.O_0021();
                                    return 1;
                                }
                                if (iO_00203 > j3) {
                                    iO_00203 = (int) j3;
                                }
                                try {
                                    p_0024.O_0001 o_00017 = (p_0024.O_0001) this.f4346O_0009;
                                    int i23 = o_00017.f1710O_0003;
                                    p_0024.O_0008 o_0008O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = o_00017.O_0005(i23, iO_00203);
                                    o_00017.O_0029(i23 + iO_00203);
                                    p_0024.O_0001 o_00018 = (p_0024.O_0001) o_0008O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                                    this.f4358O_0022 += (long) o_00018.O_0020();
                                    o_0025.O_0053(o_00018);
                                    r10.O_0002(o_00018);
                                    if (this.f4358O_0022 != this.f4357O_0017) {
                                        return 1;
                                    }
                                    this.f4354O_0011 = this.f4352O_0013 ? 0 : 7;
                                    r10.O_0021();
                                    return 1;
                                } catch (O_0005 e9) {
                                    e = e9;
                                }
                                break;
                            case 3:
                                try {
                                    p_0024.O_0001 o_00019 = (p_0024.O_0001) this.f4346O_0009;
                                    byte bO_0008 = o_00019.O_0008(o_00019.f1710O_0003);
                                    if (bO_0008 == 13 || bO_0008 == 10) {
                                        this.f4355O_0015 = this.f4346O_0009.get();
                                    } else if (bO_0008 <= 32) {
                                        this.f4346O_0009.get();
                                    } else {
                                        this.f4359O_0018 = 0;
                                        this.f4360O_0021 = 0;
                                        this.f4354O_0011 = 4;
                                    }
                                    iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                } catch (O_0005 e10) {
                                    e = e10;
                                }
                                break;
                            case 4:
                                byte b4 = this.f4346O_0009.get();
                                if (b4 == 13 || b4 == 10) {
                                    this.f4355O_0015 = b4;
                                    if (this.f4359O_0018 == 0) {
                                        if (b4 == 13 && ((p_0024.O_0001) this.f4346O_0009).O_0021()) {
                                            try {
                                                p_0024.O_0001 o_000110 = (p_0024.O_0001) this.f4346O_0009;
                                                if (o_000110.O_0008(o_000110.f1710O_0003) == 10) {
                                                    this.f4355O_0015 = this.f4346O_0009.get();
                                                }
                                            } catch (O_0005 e11) {
                                                e = e11;
                                            }
                                            break;
                                        }
                                        this.f4354O_0011 = this.f4352O_0013 ? 0 : 7;
                                        r10.O_0021();
                                        return 1;
                                    }
                                    this.f4354O_0011 = 6;
                                } else if (b4 > 32 && b4 != 59) {
                                    if (b4 >= 48 && b4 <= 57) {
                                        this.f4359O_0018 = (b4 - 48) + (this.f4359O_0018 * 16);
                                    } else if (b4 >= 97 && b4 <= 102) {
                                        this.f4359O_0018 = (b4 - 87) + (this.f4359O_0018 * 16);
                                    } else {
                                        if (b4 < 65 || b4 > 70) {
                                            throw new IOException("bad chunk char: " + ((int) b4));
                                        }
                                        this.f4359O_0018 = (b4 - 55) + (this.f4359O_0018 * 16);
                                    }
                                    iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                } else {
                                    this.f4354O_0011 = 5;
                                }
                                iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                break;
                            case 5:
                                byte b5 = this.f4346O_0009.get();
                                if (b5 == 13 || b5 == 10) {
                                    this.f4355O_0015 = b5;
                                    if (this.f4359O_0018 == 0) {
                                        if (b5 == 13 && ((p_0024.O_0001) this.f4346O_0009).O_0021()) {
                                            try {
                                                p_0024.O_0001 o_000111 = (p_0024.O_0001) this.f4346O_0009;
                                                if (o_000111.O_0008(o_000111.f1710O_0003) == 10) {
                                                    this.f4355O_0015 = this.f4346O_0009.get();
                                                }
                                            } catch (O_0005 e12) {
                                                e = e12;
                                            }
                                            break;
                                        }
                                        this.f4354O_0011 = this.f4352O_0013 ? 0 : 7;
                                        r10.O_0021();
                                        return 1;
                                    }
                                    this.f4354O_0011 = 6;
                                }
                                iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                break;
                            case 6:
                                int i24 = this.f4359O_0018 - this.f4360O_0021;
                                if (i24 != 0) {
                                    if (iO_00203 > i24) {
                                        iO_00203 = i24;
                                    }
                                    try {
                                        p_0024.O_0001 o_000112 = (p_0024.O_0001) this.f4346O_0009;
                                        int i25 = o_000112.f1710O_0003;
                                        p_0024.O_0008 o_0008O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3 = o_000112.O_0005(i25, iO_00203);
                                        o_000112.O_0029(i25 + iO_00203);
                                        p_0024.O_0001 o_000113 = (p_0024.O_0001) o_0008O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3;
                                        this.f4358O_0022 += (long) o_000113.O_0020();
                                        this.f4360O_0021 += o_000113.O_0020();
                                        o_0025.O_0053(o_000113);
                                        r10.O_0002(o_000113);
                                        return 1;
                                    } catch (O_0005 e13) {
                                        e = e13;
                                    }
                                } else {
                                    this.f4354O_0011 = 3;
                                    iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                }
                                break;
                            case 7:
                                int iO_00205 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                p_0024.O_0016 o_0016 = this.f4343O_0003;
                                if (iO_00205 > 2) {
                                    this.f4354O_0011 = 0;
                                    o_0016.close();
                                } else {
                                    while (((p_0024.O_0001) this.f4346O_0009).O_0020() > 0) {
                                        if (!Character.isWhitespace(this.f4346O_0009.get())) {
                                            this.f4354O_0011 = 0;
                                            o_0016.close();
                                            this.f4346O_0009.clear();
                                        }
                                    }
                                }
                                this.f4346O_0009.clear();
                                iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                break;
                            default:
                                iO_00203 = ((p_0024.O_0001) this.f4346O_0009).O_0020();
                                break;
                        }
                    }
                }
                return i;
            } catch (O_0005 e14) {
                e = e14;
            }
        } catch (O_0005 e15) {
            e = e15;
        }
    }

    public final void O_0010() {
        int i;
        p_0024.O_0008 o_0008;
        p_0024.O_0025 o_0025 = this.f4353O_0004;
        o_0025.O_0029(o_0025.f1711O_0006);
        if (this.f4352O_0013) {
            i = -14;
        } else {
            i = this.f4343O_0003.O_0012() ? 0 : 7;
        }
        this.f4354O_0011 = i;
        this.f4357O_0017 = -3L;
        this.f4358O_0022 = 0L;
        this.f4356O_0016 = 0;
        this.f4351O_0014 = 0;
        if (this.f4355O_0015 == 13 && (o_0008 = this.f4346O_0009) != null && ((p_0024.O_0001) o_0008).O_0021()) {
            p_0024.O_0001 o_0001 = (p_0024.O_0001) this.f4346O_0009;
            if (o_0001.O_0008(o_0001.f1710O_0003) == 10) {
                this.f4355O_0015 = this.f4346O_0009.get();
            }
        }
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f4345O_0005;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null && ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).O_0021()) {
            p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f4344O_0006;
            if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 == null) {
                O_0002();
            } else {
                ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002).f1715O_0010 = -1;
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.O_0015();
            }
            int iO_0016 = this.f4344O_0006.O_0016();
            if (iO_0016 > ((p_0024.O_0001) this.f4345O_0005).O_0020()) {
                iO_0016 = ((p_0024.O_0001) this.f4345O_0005).O_0020();
            }
            p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = this.f4345O_0005;
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.O_0005(((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003).f1710O_0003, iO_0016);
            p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004 = this.f4345O_0005;
            ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004).O_0041(((p_0024.O_0001) this.f4344O_0006).O_0040(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004.O_0005(((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo004).f1710O_0003, iO_0016)));
        }
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005 = this.f4344O_0006;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005 != null) {
            ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005).f1715O_0010 = -1;
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo005.O_0015();
        }
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo006 = this.f4345O_0005;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo006 != null) {
            ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo006).f1715O_0010 = -1;
        }
        this.f4346O_0009 = this.f4344O_0006;
        O_0007();
    }

    public final void O_0007() {
        p_0024.O_0008 o_0008 = this.f4345O_0005;
        p_0024.O_0003 o_0003 = this.f4342O_0002;
        if (o_0008 != null && !((p_0024.O_0001) o_0008).O_0021()) {
            p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f4345O_0005;
            if (((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).f1715O_0010 == -1 && o_0003 != null) {
                if (this.f4346O_0009 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
                    this.f4346O_0009 = this.f4344O_0006;
                }
                o_0003.O_0007(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
                this.f4345O_0005 = null;
            }
        }
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f4344O_0006;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 == null || ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002).O_0021()) {
            return;
        }
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = this.f4344O_0006;
        if (((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003).f1715O_0010 != -1 || o_0003 == null) {
            return;
        }
        if (this.f4346O_0009 == o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003) {
            this.f4346O_0009 = null;
        }
        o_0003.O_0007(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003);
        this.f4344O_0006 = null;
    }

    public final String toString() {
        return String.format("%s{s=%d,l=%d,c=%d}", O_0015.class.getSimpleName(), Integer.valueOf(this.f4354O_0011), Integer.valueOf(this.f4356O_0016), Long.valueOf(this.f4357O_0017));
    }
}
