package com.spire.presentation.packages;


import com.spire.presentation.packages.spramja;
import com.spire.presentation.packages.sprbmia;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprjqca;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprujo;
import com.spire.presentation.packages.spruwca;
import com.spire.presentation.packages.sprwdda;
import com.spire.presentation.packages.sprwsga;
import java.util.ArrayList;
import java.awt.image.BufferedImage;
import java.awt.image.WritableRaster;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;
import javax.imageio.stream.ImageInputStream;

public class sprpdga {
   public static final int spr_u06E9_ = 1;
   private long spr_u233A_;
   public static final int spr_u222C_ = 0;
   private int spr_u2326_;
   private int spr_u2243_;
   private static HashMap<Long, Integer> spr_u2327_ = null;
   public static final int spr_u232B_ = 4;
   public static final int spr_u2339_ = -1;
   private int spr_u21A0_ = -1;
   public static final int spr_u233B_ = 1;
   public static final int spr_u224C_ = 0;
   public static final int spr_u232D_ = 7;
   public static final int spr_u222E_ = 8;
   private static int[] spr_u232C_ = null;
   private static final int[] spr_u224B_;
   private List spr_uFE34_;
   public static final int spr_u2042_ = 5;
   private static int[] spr_u2030_;
   public static final int spr_uFE3C_ = 3;
   public static final int spr_u2023_ = 12;
   private boolean spr_u2013_;
   private int spr_uFEFF__u2014_;
   public static SortedMap<Integer, Integer> spr_u00AC_ = new TreeMap<>();
   private ImageInputStream spr_uFE3B_;
   public static final int spr_u203B_ = 2;
   private boolean spr_u00A7_;
   private int spr_u2046_;
   private int spr_u2122_;
   public static final int spr_u2021_ = 2;
   private int spr_u2022_;
   public static final int spr_u00AE_ = 11;
   public static final String[] spr_u00A9_;
   public static final int spr_u2019_ = 6;
   private int spr_u00B6_;
   public static final int spr_u201C_ = 3;
   public static final int spr_u2018_ = 9;
   public static final String[] spr_u2020_;
   public static final int spr_u2026_ = 10;
   private int spr_u203C_;
   private boolean spr_u201D_;
   private int spr_u2031_;

   public int spr_u258F__u25A5_/* $VF was: spr▏▥ */() {
      return this.spr_u203C_;
   }

   public static float[] spr_u25A8__u2020__uFEFF__u2014_/* $VF was: spr▨†﻿— */(ImageInputStream imageinputstream) {
      try {
         int i = imageinputstream.getBitOffset();
         long j = imageinputstream.getStreamPosition();
         imageinputstream.setBitOffset(0);
         imageinputstream.seek(imageinputstream.getFlushedPosition());
         sprpdga sprpdgax;
         sprpdga sprpdgax__local67_18 = sprpdgax = new sprpdga();
         sprpdgax__local67_18.spr_u2586__u2046__uFEFF__u2014_/* $VF was: spr▆⁆﻿— */(imageinputstream);
         float[] afloat;
         ImageInputStream imageinputstream1;
         if (sprpdgax__local67_18.spr_u2449__u25A5_/* $VF was: spr⑉▥ */()) {
            float[] afloat1 = new float[2];
            boolean flag = true;
            afloat1[0] = sprpdgax__local67_18.spr_u2523__u25A4_/* $VF was: spr┣▤ */();
            afloat1[1] = sprpdgax__local67_18.spr_u2120__u25A5_/* $VF was: spr℠▥ */();
            afloat = afloat1;
            imageinputstream1 = imageinputstream;
         } else {
            float[] afloat2 = new float[0];
            boolean flag1 = true;
            afloat = afloat2;
            imageinputstream1 = imageinputstream;
         }

         imageinputstream1.setBitOffset(i);
         imageinputstream.seek(j);
         return afloat;
      } catch (IOException ioexception) {
         float[] afloat3 = new float[0];
         boolean flag2 = true;
         return afloat3;
      }
   }

   public static boolean spr_u233B__u2046__uFEFF__u2014_/* $VF was: spr⌻⁆﻿— */() {
      return !spruwca.spr_u2504_
         ? false
         : !spruwca.spr_u233A_
            && !spruwca.spr_u232E_
            && !spruwca.spr_u224C_
            && !spruwca.spr_u2501_
            && !spruwca.spr_u2026_
            && !spruwca.spr_u2476_
            && !spruwca.spr_u2021_
            && !spruwca.spr_u2031_
            && !spruwca.spr_u2326_
            && !spruwca.spr_u232B_;
   }

   public static BufferedImage spr_u232C__u2046__uFEFF__u2014_/* $VF was: spr⌬⁆﻿— */(BufferedImage bufferedimage, int i, int j, int k, int l) {
      BufferedImage bufferedimage1;
      WritableRaster writableraster;
      WritableRaster writableraster1;
      (writableraster1 = (writableraster = (bufferedimage1 = bufferedimage.getSubimage(i, j, k, l)).getRaster()).createCompatibleWritableRaster())
         .setDataElements(0, 0, writableraster);
      return new BufferedImage(bufferedimage1.getColorModel(), writableraster1, bufferedimage1.getColorModel().isAlphaPremultiplied(), null);
   }

   public sprpdga() {
      this.spr_u233A_ = 0L;
      this.spr_u201D_ = true;
   }

   static {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("M\u001aB\r");
      astring[1] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("(7)");
      astring[2] = "png";
      astring[3] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bJ\u001a");
      astring[4] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("?=7");
      astring[5] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003A\f");
      astring[6] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("=?<");
      astring[7] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aE\u0007");
      astring[8] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("?9\"");
      astring[9] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001aW\u0007");
      astring[10] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("?-+");
      astring[11] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019P\f");
      spr_u2020_ = astring;
      astring = new String[12];
      flag = true;
      astring[0] = "image/jpeg";
      astring[1] = "image/gif";
      astring[2] = "image/png";
      astring[3] = "image/bmp";
      astring[4] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("&3.9*q?=7");
      astring[5] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003J\u000b@\u000f\b\u0003A\f");
      astring[6] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("&3.9*q=?<");
      astring[7] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003J\u000b@\u000f\b\u0012\n\u001aH\u0018S\u000bE\u0006BGE\u0003S\u0007F\u001a");
      astring[8] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\"?(;`&b. ,;?-2*s(,.'\"??");
      astring[9] = sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003J\u000b@\u000f\b\u0012\n\u001aH\u0018S\u000bE\u0006BGW\u0003_\u0007F\u001a");
      astring[10] = sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("&3.9*q?-+");
      astring[11] = "application/x-shockwave-flash";
      spr_u00A9_ = astring;
      int[] aint = new int[256];
      flag = true;
      aint[0] = 0;
      aint[1] = 2;
      aint[2] = 5;
      aint[3] = 7;
      aint[4] = 10;
      aint[5] = 12;
      aint[6] = 15;
      aint[7] = 17;
      aint[8] = 20;
      aint[9] = 22;
      aint[10] = 25;
      aint[11] = 27;
      aint[12] = 30;
      aint[13] = 33;
      aint[14] = 36;
      aint[15] = 39;
      aint[16] = 42;
      aint[17] = 46;
      aint[18] = 50;
      aint[19] = 53;
      aint[20] = 57;
      aint[21] = 61;
      aint[22] = 66;
      aint[23] = 70;
      aint[24] = 75;
      aint[25] = 80;
      aint[26] = 85;
      aint[27] = 90;
      aint[28] = 95;
      aint[29] = 101;
      aint[30] = 106;
      aint[31] = 112;
      aint[32] = 118;
      aint[33] = 125;
      aint[34] = 131;
      aint[35] = 138;
      aint[36] = 145;
      aint[37] = 152;
      aint[38] = 159;
      aint[39] = 166;
      aint[40] = 174;
      aint[41] = 182;
      aint[42] = 190;
      aint[43] = 198;
      aint[44] = 206;
      aint[45] = 215;
      aint[46] = 224;
      aint[47] = 233;
      aint[48] = 242;
      aint[49] = 252;
      aint[50] = 261;
      aint[51] = 271;
      aint[52] = 281;
      aint[53] = 292;
      aint[54] = 302;
      aint[55] = 313;
      aint[56] = 324;
      aint[57] = 335;
      aint[58] = 347;
      aint[59] = 358;
      aint[60] = 370;
      aint[61] = 382;
      aint[62] = 395;
      aint[63] = 407;
      aint[64] = 420;
      aint[65] = 433;
      aint[66] = 446;
      aint[67] = 460;
      aint[68] = 474;
      aint[69] = 488;
      aint[70] = 502;
      aint[71] = 516;
      aint[72] = 531;
      aint[73] = 546;
      aint[74] = 561;
      aint[75] = 576;
      aint[76] = 592;
      aint[77] = 608;
      aint[78] = 624;
      aint[79] = 641;
      aint[80] = 657;
      aint[81] = 674;
      aint[82] = 691;
      aint[83] = 709;
      aint[84] = 726;
      aint[85] = 744;
      aint[86] = 762;
      aint[87] = 781;
      aint[88] = 799;
      aint[89] = 818;
      aint[90] = 838;
      aint[91] = 857;
      aint[92] = 877;
      aint[93] = 897;
      aint[94] = 917;
      aint[95] = 937;
      aint[96] = 958;
      aint[97] = 979;
      aint[98] = 1001;
      aint[99] = 1022;
      aint[100] = 1044;
      aint[101] = 1066;
      aint[102] = 1088;
      aint[103] = 1111;
      aint[104] = 1134;
      aint[105] = 1157;
      aint[106] = 1181;
      aint[107] = 1204;
      aint[108] = 1228;
      aint[109] = 1253;
      aint[110] = 1277;
      aint[111] = 1302;
      aint[112] = 1327;
      aint[113] = 1353;
      aint[114] = 1378;
      aint[115] = 1404;
      aint[116] = 1431;
      aint[117] = 1457;
      aint[118] = 1484;
      aint[119] = 1511;
      aint[120] = 1539;
      aint[121] = 1566;
      aint[122] = 1594;
      aint[123] = 1623;
      aint[124] = 1651;
      aint[125] = 1680;
      aint[126] = 1709;
      aint[127] = 1739;
      aint[128] = 1768;
      aint[129] = 1798;
      aint[130] = 1829;
      aint[131] = 1859;
      aint[132] = 1890;
      aint[133] = 1921;
      aint[134] = 1953;
      aint[135] = 1985;
      aint[136] = 2017;
      aint[137] = 2049;
      aint[138] = 2082;
      aint[139] = 2115;
      aint[140] = 2148;
      aint[141] = 2182;
      aint[142] = 2216;
      aint[143] = 2250;
      aint[144] = 2285;
      aint[145] = 2320;
      aint[146] = 2355;
      aint[147] = 2390;
      aint[148] = 2426;
      aint[149] = 2462;
      aint[150] = 2498;
      aint[151] = 2535;
      aint[152] = 2572;
      aint[153] = 2610;
      aint[154] = 2647;
      aint[155] = 2685;
      aint[156] = 2723;
      aint[157] = 2762;
      aint[158] = 2801;
      aint[159] = 2840;
      aint[160] = 2880;
      aint[161] = 2920;
      aint[162] = 2960;
      aint[163] = 3000;
      aint[164] = 3041;
      aint[165] = 3082;
      aint[166] = 3124;
      aint[167] = 3166;
      aint[168] = 3208;
      aint[169] = 3250;
      aint[170] = 3293;
      aint[171] = 3336;
      aint[172] = 3380;
      aint[173] = 3423;
      aint[174] = 3467;
      aint[175] = 3512;
      aint[176] = 3557;
      aint[177] = 3602;
      aint[178] = 3647;
      aint[179] = 3693;
      aint[180] = 3739;
      aint[181] = 3785;
      aint[182] = 3832;
      aint[183] = 3879;
      aint[184] = 3927;
      aint[185] = 3974;
      aint[186] = 4022;
      aint[187] = 4071;
      aint[188] = 4120;
      aint[189] = 4169;
      aint[190] = 4218;
      aint[191] = 4268;
      aint[192] = 4318;
      aint[193] = 4369;
      aint[194] = 4419;
      aint[195] = 4471;
      aint[196] = 4522;
      aint[197] = 4574;
      aint[198] = 4626;
      aint[199] = 4679;
      aint[200] = 4732;
      aint[201] = 4785;
      aint[202] = 4838;
      aint[203] = 4892;
      aint[204] = 4947;
      aint[205] = 5001;
      aint[206] = 5056;
      aint[207] = 5111;
      aint[208] = 5167;
      aint[209] = 5223;
      aint[210] = 5280;
      aint[211] = 5336;
      aint[212] = 5393;
      aint[213] = 5451;
      aint[214] = 5509;
      aint[215] = 5567;
      aint[216] = 5625;
      aint[217] = 5684;
      aint[218] = 5743;
      aint[219] = 5803;
      aint[220] = 5863;
      aint[221] = 5923;
      aint[222] = 5984;
      aint[223] = 6045;
      aint[224] = 6106;
      aint[225] = 6168;
      aint[226] = 6230;
      aint[227] = 6293;
      aint[228] = 6356;
      aint[229] = 6419;
      aint[230] = 6482;
      aint[231] = 6546;
      aint[232] = 6611;
      aint[233] = 6675;
      aint[234] = 6740;
      aint[235] = 6806;
      aint[236] = 6871;
      aint[237] = 6938;
      aint[238] = 7004;
      aint[239] = 7071;
      aint[240] = 7138;
      aint[241] = 7206;
      aint[242] = 7274;
      aint[243] = 7342;
      aint[244] = 7411;
      aint[245] = 7480;
      aint[246] = 7550;
      aint[247] = 7619;
      aint[248] = 7690;
      aint[249] = 7760;
      aint[250] = 7831;
      aint[251] = 7903;
      aint[252] = 7974;
      aint[253] = 8047;
      aint[254] = 8119;
      aint[255] = 8192;
      spr_u224B_ = aint;
      spr_u00AC_.put(0, 0);
      spr_u00AC_.put(2, 1);
      spr_u00AC_.put(5, 2);
      spr_u00AC_.put(7, 3);
      spr_u00AC_.put(10, 4);
      spr_u00AC_.put(12, 5);
      spr_u00AC_.put(15, 6);
      spr_u00AC_.put(17, 7);
      spr_u00AC_.put(20, 8);
      spr_u00AC_.put(22, 9);
      spr_u00AC_.put(25, 10);
      spr_u00AC_.put(27, 11);
      spr_u00AC_.put(30, 12);
      spr_u00AC_.put(33, 13);
      spr_u00AC_.put(36, 14);
      spr_u00AC_.put(39, 15);
      spr_u00AC_.put(42, 16);
      spr_u00AC_.put(46, 17);
      spr_u00AC_.put(50, 18);
      spr_u00AC_.put(53, 19);
      spr_u00AC_.put(57, 20);
      spr_u00AC_.put(61, 21);
      spr_u00AC_.put(66, 22);
      spr_u00AC_.put(70, 23);
      spr_u00AC_.put(75, 24);
      spr_u00AC_.put(80, 25);
      spr_u00AC_.put(85, 26);
      spr_u00AC_.put(90, 27);
      spr_u00AC_.put(95, 28);
      spr_u00AC_.put(101, 29);
      spr_u00AC_.put(106, 30);
      spr_u00AC_.put(112, 31);
      spr_u00AC_.put(118, 32);
      spr_u00AC_.put(125, 33);
      spr_u00AC_.put(131, 34);
      spr_u00AC_.put(138, 35);
      spr_u00AC_.put(145, 36);
      spr_u00AC_.put(152, 37);
      spr_u00AC_.put(159, 38);
      spr_u00AC_.put(166, 39);
      spr_u00AC_.put(174, 40);
      spr_u00AC_.put(182, 41);
      spr_u00AC_.put(190, 42);
      spr_u00AC_.put(198, 43);
      spr_u00AC_.put(206, 44);
      spr_u00AC_.put(215, 45);
      spr_u00AC_.put(224, 46);
      spr_u00AC_.put(233, 47);
      spr_u00AC_.put(242, 48);
      spr_u00AC_.put(252, 49);
      spr_u00AC_.put(261, 50);
      spr_u00AC_.put(271, 51);
      spr_u00AC_.put(281, 52);
      spr_u00AC_.put(292, 53);
      spr_u00AC_.put(302, 54);
      spr_u00AC_.put(313, 55);
      spr_u00AC_.put(324, 56);
      spr_u00AC_.put(335, 57);
      spr_u00AC_.put(347, 58);
      spr_u00AC_.put(358, 59);
      spr_u00AC_.put(370, 60);
      spr_u00AC_.put(382, 61);
      spr_u00AC_.put(395, 62);
      spr_u00AC_.put(407, 63);
      spr_u00AC_.put(420, 64);
      spr_u00AC_.put(433, 65);
      spr_u00AC_.put(446, 66);
      spr_u00AC_.put(460, 67);
      spr_u00AC_.put(474, 68);
      spr_u00AC_.put(488, 69);
      spr_u00AC_.put(502, 70);
      spr_u00AC_.put(516, 71);
      spr_u00AC_.put(531, 72);
      spr_u00AC_.put(546, 73);
      spr_u00AC_.put(561, 74);
      spr_u00AC_.put(576, 75);
      spr_u00AC_.put(592, 76);
      spr_u00AC_.put(608, 77);
      spr_u00AC_.put(624, 78);
      spr_u00AC_.put(641, 79);
      spr_u00AC_.put(657, 80);
      spr_u00AC_.put(674, 81);
      spr_u00AC_.put(691, 82);
      spr_u00AC_.put(709, 83);
      spr_u00AC_.put(726, 84);
      spr_u00AC_.put(744, 85);
      spr_u00AC_.put(762, 86);
      spr_u00AC_.put(781, 87);
      spr_u00AC_.put(799, 88);
      spr_u00AC_.put(818, 89);
      spr_u00AC_.put(838, 90);
      spr_u00AC_.put(857, 91);
      spr_u00AC_.put(877, 92);
      spr_u00AC_.put(897, 93);
      spr_u00AC_.put(917, 94);
      spr_u00AC_.put(937, 95);
      spr_u00AC_.put(958, 96);
      spr_u00AC_.put(979, 97);
      spr_u00AC_.put(1001, 98);
      spr_u00AC_.put(1022, 99);
      spr_u00AC_.put(1044, 100);
      spr_u00AC_.put(1066, 101);
      spr_u00AC_.put(1088, 102);
      spr_u00AC_.put(1111, 103);
      spr_u00AC_.put(1134, 104);
      spr_u00AC_.put(1157, 105);
      spr_u00AC_.put(1181, 106);
      spr_u00AC_.put(1204, 107);
      spr_u00AC_.put(1228, 108);
      spr_u00AC_.put(1253, 109);
      spr_u00AC_.put(1277, 110);
      spr_u00AC_.put(1302, 111);
      spr_u00AC_.put(1327, 112);
      spr_u00AC_.put(1353, 113);
      spr_u00AC_.put(1378, 114);
      spr_u00AC_.put(1404, 115);
      spr_u00AC_.put(1431, 116);
      spr_u00AC_.put(1457, 117);
      spr_u00AC_.put(1484, 118);
      spr_u00AC_.put(1511, 119);
      spr_u00AC_.put(1539, 120);
      spr_u00AC_.put(1566, 121);
      spr_u00AC_.put(1594, 122);
      spr_u00AC_.put(1623, 123);
      spr_u00AC_.put(1651, 124);
      spr_u00AC_.put(1680, 125);
      spr_u00AC_.put(1709, 126);
      spr_u00AC_.put(1739, 127);
      spr_u00AC_.put(1768, 128);
      spr_u00AC_.put(1798, 129);
      spr_u00AC_.put(1829, 130);
      spr_u00AC_.put(1859, 131);
      spr_u00AC_.put(1890, 132);
      spr_u00AC_.put(1921, 133);
      spr_u00AC_.put(1953, 134);
      spr_u00AC_.put(1985, 135);
      spr_u00AC_.put(2017, 136);
      spr_u00AC_.put(2049, 137);
      spr_u00AC_.put(2082, 138);
      spr_u00AC_.put(2115, 139);
      spr_u00AC_.put(2148, 140);
      spr_u00AC_.put(2182, 141);
      spr_u00AC_.put(2216, 142);
      spr_u00AC_.put(2250, 143);
      spr_u00AC_.put(2285, 144);
      spr_u00AC_.put(2320, 145);
      spr_u00AC_.put(2355, 146);
      spr_u00AC_.put(2390, 147);
      spr_u00AC_.put(2426, 148);
      spr_u00AC_.put(2462, 149);
      spr_u00AC_.put(2498, 150);
      spr_u00AC_.put(2535, 151);
      spr_u00AC_.put(2572, 152);
      spr_u00AC_.put(2610, 153);
      spr_u00AC_.put(2647, 154);
      spr_u00AC_.put(2685, 155);
      spr_u00AC_.put(2723, 156);
      spr_u00AC_.put(2762, 157);
      spr_u00AC_.put(2801, 158);
      spr_u00AC_.put(2840, 159);
      spr_u00AC_.put(2880, 160);
      spr_u00AC_.put(2920, 161);
      spr_u00AC_.put(2960, 162);
      spr_u00AC_.put(3000, 163);
      spr_u00AC_.put(3041, 164);
      spr_u00AC_.put(3082, 165);
      spr_u00AC_.put(3124, 166);
      spr_u00AC_.put(3166, 167);
      spr_u00AC_.put(3208, 168);
      spr_u00AC_.put(3250, 169);
      spr_u00AC_.put(3293, 170);
      spr_u00AC_.put(3336, 171);
      spr_u00AC_.put(3380, 172);
      spr_u00AC_.put(3423, 173);
      spr_u00AC_.put(3467, 174);
      spr_u00AC_.put(3512, 175);
      spr_u00AC_.put(3557, 176);
      spr_u00AC_.put(3602, 177);
      spr_u00AC_.put(3647, 178);
      spr_u00AC_.put(3693, 179);
      spr_u00AC_.put(3739, 180);
      spr_u00AC_.put(3785, 181);
      spr_u00AC_.put(3832, 182);
      spr_u00AC_.put(3879, 183);
      spr_u00AC_.put(3927, 184);
      spr_u00AC_.put(3974, 185);
      spr_u00AC_.put(4022, 186);
      spr_u00AC_.put(4071, 187);
      spr_u00AC_.put(4120, 188);
      spr_u00AC_.put(4169, 189);
      spr_u00AC_.put(4218, 190);
      spr_u00AC_.put(4268, 191);
      spr_u00AC_.put(4318, 192);
      spr_u00AC_.put(4369, 193);
      spr_u00AC_.put(4419, 194);
      spr_u00AC_.put(4471, 195);
      spr_u00AC_.put(4522, 196);
      spr_u00AC_.put(4574, 197);
      spr_u00AC_.put(4626, 198);
      spr_u00AC_.put(4679, 199);
      spr_u00AC_.put(4732, 200);
      spr_u00AC_.put(4785, 201);
      spr_u00AC_.put(4838, 202);
      spr_u00AC_.put(4892, 203);
      spr_u00AC_.put(4947, 204);
      spr_u00AC_.put(5001, 205);
      spr_u00AC_.put(5056, 206);
      spr_u00AC_.put(5111, 207);
      spr_u00AC_.put(5167, 208);
      spr_u00AC_.put(5223, 209);
      spr_u00AC_.put(5280, 210);
      spr_u00AC_.put(5336, 211);
      spr_u00AC_.put(5393, 212);
      spr_u00AC_.put(5451, 213);
      spr_u00AC_.put(5509, 214);
      spr_u00AC_.put(5567, 215);
      spr_u00AC_.put(5625, 216);
      spr_u00AC_.put(5684, 217);
      spr_u00AC_.put(5743, 218);
      spr_u00AC_.put(5803, 219);
      spr_u00AC_.put(5863, 220);
      spr_u00AC_.put(5923, 221);
      spr_u00AC_.put(5984, 222);
      spr_u00AC_.put(6045, 223);
      spr_u00AC_.put(6106, 224);
      spr_u00AC_.put(6168, 225);
      spr_u00AC_.put(6230, 226);
      spr_u00AC_.put(6293, 227);
      spr_u00AC_.put(6356, 228);
      spr_u00AC_.put(6419, 229);
      spr_u00AC_.put(6482, 230);
      spr_u00AC_.put(6546, 231);
      spr_u00AC_.put(6611, 232);
      spr_u00AC_.put(6675, 233);
      spr_u00AC_.put(6740, 234);
      spr_u00AC_.put(6806, 235);
      spr_u00AC_.put(6871, 236);
      spr_u00AC_.put(6938, 237);
      spr_u00AC_.put(7004, 238);
      spr_u00AC_.put(7071, 239);
      spr_u00AC_.put(7138, 240);
      spr_u00AC_.put(7206, 241);
      spr_u00AC_.put(7274, 242);
      spr_u00AC_.put(7342, 243);
      spr_u00AC_.put(7411, 244);
      spr_u00AC_.put(7480, 245);
      spr_u00AC_.put(7550, 246);
      spr_u00AC_.put(7619, 247);
      spr_u00AC_.put(7690, 248);
      spr_u00AC_.put(7760, 249);
      spr_u00AC_.put(7831, 250);
      spr_u00AC_.put(7903, 251);
      spr_u00AC_.put(7974, 252);
      spr_u00AC_.put(8047, 253);
      spr_u00AC_.put(8119, 254);
      spr_u00AC_.put(8192, 255);
      int[] aint1 = new int[8193];
      boolean flag1 = true;
      spr_u2030_ = aint1;
      int i = 0;

      for (int j = i; j < spr_u2030_.length; j = ++i) {
         Integer integer;
         if ((integer = spr_u00AC_.get(i)) != null) {
            spr_u2030_[i] = integer;
         } else {
            spr_u2030_[i] = spr_u2030_[i - 1];
         }
      }
   }

   public static int[] spr_u2555__u2046__uFEFF__u2014_/* $VF was: spr╕⁆﻿— */() {
      if (spr_u232C_ == null) {
         spreen spreen;
         int[] aint = new int[(int)(
            (spreen = sprjqca.spr_u246B__u2159_/* $VF was: spr⑫⅙ */(
                     sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\u0013T\u001eB\u0007\t.U\u000bP\u0003I\r\t#J\u000b@\u0003I\r"),
                     sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */(",1!(*,;f;1yj\u001f\u001f=9-p+?;")
                  ))
                  .spr_u2031__u2013_/* $VF was: spr‱– */()
               / 2L
         )];
         short short1 = 1;
         spr_u232C_ = aint;
         sprujo sprujo = new sprujo(spreen);

         int i;
         for (int j = i = 0; j < spr_u232C_.length; j = i) {
            aint = spr_u232C_;
            int k = i;
            short1 = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
            i++;
            aint[k] = short1;
         }

         sprujo.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }

      return spr_u232C_;
   }

   public boolean spr_u2449__u25A5_/* $VF was: spr⑉▥ */() {
      this.spr_u2031_ = -1;
      this.spr_u2122_ = -1;
      this.spr_u2243_ = -1;
      this.spr_u203C_ = -1;
      this.spr_u00B6_ = 1;
      this.spr_uFEFF__u2014_ = -1;
      this.spr_u2326_ = -1;
      this.spr_uFE34_ = null;

      try {
         int i = this.spr_u00A7_/* $VF was: spr§ */() & 0xFF;
         int j = this.spr_u00A7_/* $VF was: spr§ */() & 0xFF;
         if (i == 71 && j == 73) {
            return this.spr_u2546__u25A5_/* $VF was: spr╆▥ */();
         } else if (i == 137 && j == 80) {
            return this.spr_u2505__u25A4_/* $VF was: spr┅▤ */();
         } else if (i == 255 && j == 216) {
            return this.spr_u250E__u25A5_/* $VF was: spr┎▥ */();
         } else if (i == 66 && j == 77) {
            return this.spr_u2547__u25A5_/* $VF was: spr╇▥ */();
         } else if (i == 10 && j < 6) {
            return this.spr_u21A0__u2046__uFEFF__u2014_/* $VF was: spr↠⁆﻿— */();
         } else if (i == 70 && j == 79) {
            return this.spr_u253C__u2046__uFEFF__u2014_/* $VF was: spr┼⁆﻿— */();
         } else if (i == 89 && j == 166) {
            return this.spr_u2587__u2020__uFEFF__u2014_/* $VF was: spr▇†﻿— */();
         } else if (i == 80 && j >= 49 && j <= 54) {
            return this.spr_u2592__u2046__uFEFF__u2014_/* $VF was: spr▒⁆﻿— */(j - 48);
         } else if (i == 56 && j == 66) {
            return this.spr_u224B__u2046__uFEFF__u2014_/* $VF was: spr≋⁆﻿— */();
         } else {
            return i == 70 && j == 87 ? this.spr_u322C__u20DD__u2020__uFEFF__u2014_/* $VF was: spr㈬⃝†﻿— */() : false;
         }
      } catch (IOException ioexception) {
         return false;
      }
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2122_;
   }

   public int spr_u2523__u25A4_/* $VF was: spr┣▤ */() {
      return this.spr_u2326_;
   }

   public void spr_u2586__u2046__uFEFF__u2014_/* $VF was: spr▆⁆﻿— */(ImageInputStream imageinputstream) {
      this.spr_uFE3B_ = imageinputstream;

      try {
         this.spr_u233A_ = this.spr_uFE3B_.getStreamPosition();
      } catch (IOException ioexception) {
         throw new sprwdda(sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("nEhJB\u0018U\u0005UJH\tD\u001fU\u0018B\u000e"), ioexception);
      }
   }

   public String spr_u2031__u2516_/* $VF was: spr‱┖ */() {
      if (this.spr_u2031_ < 0 || this.spr_u2031_ >= spr_u00A9_.length) {
         return null;
      } else {
         return this.spr_u2031_ == 0 && this.spr_u00A7_ ? sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003J\u000b@\u000f\b\u001aM\u001aB\r") : spr_u00A9_[this.spr_u2031_];
      }
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2243_;
   }

   public void spr_u201D__u2046__uFEFF__u2014_/* $VF was: spr”⁆﻿— */(boolean i) {
      this.spr_u2013_ = (boolean)i;
   }

   public String spr_u215E__u25A5_/* $VF was: spr⅞▥ */() {
      return this.spr_u2031_ >= 0 && this.spr_u2031_ < spr_u2020_.length ? spr_u2020_[this.spr_u2031_] : sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("p");
   }

   public static void spr_u2529__u2046__uFEFF__u2014_/* $VF was: spr┩⁆﻿— */(BufferedImage bufferedimage, BufferedImage bufferedimage1) {
      int i = bufferedimage.getWidth();
      int j = bufferedimage.getHeight();
      int[] aint = bufferedimage.getRGB(0, 0, i, j, null, 0, i);
      bufferedimage1.setRGB(0, 0, i, j, aint, 0, i);
   }

   public boolean spr_u3027__u00B6__uFEFF__u2014_/* $VF was: spr〧¶﻿— */() {
      return this.spr_u00A7_;
   }

   public static byte spr_u2019__u00A9__uFEFF__u2014_/* $VF was: spr’©﻿— */(int i) {
      if (i < 0) {
         throw new IllegalArgumentException(
            sprbmia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "D\u0005K\u0005U)H\u0007W\u0005I\u000fI\u001e\u0016\\E\u0003SJJ\u001fT\u001e\u0007\bBJI\u0005SJI\u000f@\u000bS\u0003Q\u000f"
            )
         );
      } else if (i <= 8192) {
         return (byte)spr_u2030_[i];
      } else {
         return (byte)(i <= 32767 ? -1 : 0);
      }
   }

   public float spr_u2593__u2020__uFEFF__u2014_/* $VF was: spr▓†﻿— */() {
      int i = this.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int j = this.spr_u2523__u25A4_/* $VF was: spr┣▤ */();
      return i > 0 && j > 0 ? (float)i / j : -1.0F;
   }

   public static BufferedImage spr_u2122__u2046__uFEFF__u2014_/* $VF was: spr™⁆﻿— */(BufferedImage bufferedimage) {
      WritableRaster writableraster;
      WritableRaster writableraster1 = (writableraster = bufferedimage.getRaster()).createCompatibleWritableRaster();
      BufferedImage bufferedimage1 = new BufferedImage(bufferedimage.getColorModel(), writableraster1, bufferedimage.isAlphaPremultiplied(), null);
      int i = bufferedimage.getWidth();
      int j = bufferedimage.getHeight();
      Object object = null;

      int k;
      for (int l = k = 0; l < j; l = k) {
         object = writableraster.getDataElements(0, j - k - 1, i, 1, object);
         writableraster1.setDataElements(0, k++, i, 1, object);
      }

      return bufferedimage1;
   }

   public static BufferedImage spr_u2019__u2046__uFEFF__u2014_/* $VF was: spr’⁆﻿— */(BufferedImage bufferedimage) {
      BufferedImage bufferedimage1 = new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 3);
      spr_u2529__u2046__uFEFF__u2014_/* $VF was: spr┩⁆﻿— */(bufferedimage, bufferedimage1);
      return bufferedimage1;
   }

   public int spr_u21A1__u25A5_/* $VF was: spr↡▥ */() {
      return this.spr_u00B6_;
   }

   public static BufferedImage spr_u251D__u2046__uFEFF__u2014_/* $VF was: spr┝⁆﻿— */(BufferedImage bufferedimage) {
      BufferedImage bufferedimage1 = new BufferedImage(bufferedimage.getWidth(), bufferedimage.getHeight(), 2);
      spr_u2529__u2046__uFEFF__u2014_/* $VF was: spr┩⁆﻿— */(bufferedimage, bufferedimage1);
      return bufferedimage1;
   }

   public float spr_uFEFF__u2014__u2042__uFEFF__u2014_/* $VF was: spr﻿—⁂﻿— */() {
      int i = this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int j = this.spr_u2120__u25A5_/* $VF was: spr℠▥ */();
      return i > 0 && j > 0 ? (float)i / j : -1.0F;
   }

   public static spreen spr_u2578__u2020__uFEFF__u2014_/* $VF was: spr╸†﻿— */(ImageInputStream imageinputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      byte[] abyte2 = new byte[10240];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i = 0;
      ImageInputStream imageinputstream1 = imageinputstream;

      while ((i = imageinputstream1.read(abyte)) >= 0) {
         imageinputstream1 = imageinputstream;
         bytearrayoutputstream.write(abyte, 0, i);
      }

      byte[] abyte1 = bytearrayoutputstream.toByteArray();
      bytearrayoutputstream.close();
      return new sprpdja(abyte1);
   }

   public int spr_u2120__u25A5_/* $VF was: spr℠▥ */() {
      return this.spr_uFEFF__u2014_;
   }

   public String spr_u222D__u2046__uFEFF__u2014_/* $VF was: spr∭⁆﻿— */(int i) {
      if (this.spr_uFE34_ != null && i >= 0 && i < this.spr_uFE34_.size()) {
         return (String)this.spr_uFE34_.get(i);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprwsga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00011;~.~9?#7+~,1\"3*0;~&0+;7do")).append(i).toString()
         );
      }
   }

   public int spr_u2440__u00AC_/* $VF was: spr⑀¬ */() {
      return this.spr_u2031_;
   }

   public void spr_u2517__u25A4_/* $VF was: spr┗▤ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public static int spr_u2158__u2046__uFEFF__u2014_(long arg0) {
      java.util.HashMap recoveredValue0 = com.spire.presentation.packages.sprpdga.spr_u322F__u20E0__u2020__uFEFF__u2014_();
      java.lang.Long recoveredValue1 = java.lang.Long.valueOf((long)(arg0));
      java.lang.Object recoveredValue2 = ((java.util.HashMap)(recoveredValue0)).get((java.lang.Object)(recoveredValue1));
      java.lang.Integer recoveredValue3 = (java.lang.Integer)((java.lang.Object)(recoveredValue2));
      java.lang.Integer recoveredValue4 = recoveredValue3;
      if (!(recoveredValue3 != null)) {
         java.lang.IllegalStateException recoveredValue8 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprbmia.spr_u2156__u201C_((java.lang.String)(("?I\u0001I\u0005P\u0004\u0007\\\u0013:f\u0018@\b\u0007\b^\u001eB\u0019"))))));
         throw recoveredValue8;
      }
      int recoveredValue9 = ((java.lang.Integer)(recoveredValue4)).intValue();
      return (int)(recoveredValue9);
   }

   public int spr_u253D__u2046__uFEFF__u2014_/* $VF was: spr┽⁆﻿— */() {
      return this.spr_uFE34_ == null ? 0 : this.spr_uFE34_.size();
   }

   public static BufferedImage spr_u215F__u2046__uFEFF__u2014_/* $VF was: spr⅟⁆﻿— */(BufferedImage bufferedimage) {
      return spr_u232C__u2046__uFEFF__u2014_/* $VF was: spr⌬⁆﻿— */(bufferedimage, 0, 0, bufferedimage.getWidth(), bufferedimage.getHeight());
   }

   public static int spr_u215B__u00AC__uFEFF__u2014_/* $VF was: spr⅛¬﻿— */(byte i) {
      return spr_u224B_[i & 0xFF];
   }

   private /* synthetic */ int spr_u00A7_() throws IOException {
        return this.spr_uFE3B_.readByte();
    }

   private boolean spr_u2505__u25A4_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[6];
      recoveredValue0[0] = (byte)78;
      recoveredValue0[1] = (byte)71;
      recoveredValue0[2] = (byte)13;
      recoveredValue0[3] = (byte)10;
      recoveredValue0[4] = (byte)26;
      recoveredValue0[5] = (byte)10;
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[27];
      byte[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = this.spr_u2102__u00AC_((byte[])(recoveredValue3));
      if (recoveredValue4 == 27) {
         boolean recoveredValue5 = this.spr_u2020__u25A4_((byte[])(recoveredValue3), (int)(0), (byte[])(recoveredValue1), (int)(0), (int)(6));
         if ((recoveredValue5 ? 1 : 0) != 0) {
            this.spr_u2031_ = 2;
            int recoveredValue6 = this.spr_u2243__u25A5_((byte[])(recoveredValue3), (int)(14));
            this.spr_u2122_ = recoveredValue6;
            int recoveredValue7 = this.spr_u2243__u25A5_((byte[])(recoveredValue3), (int)(18));
            this.spr_u2243_ = recoveredValue7;
            byte recoveredValue8 = recoveredValue3[22];
            int recoveredValue9 = (recoveredValue8 & 255);
            this.spr_u203C_ = recoveredValue9;
            byte recoveredValue10 = recoveredValue3[23];
            int recoveredValue11 = (recoveredValue10 & 255);
            this.spr_u21A0_ = recoveredValue11;
            int recoveredValue12 = this.spr_u21A0_;
            if (recoveredValue12 == 2) {
               int recoveredValue13 = this.spr_u203C_;
               int recoveredValue14 = (recoveredValue13 * 3);
               this.spr_u203C_ = recoveredValue14;
               byte recoveredValue15 = recoveredValue3[26];
               int recoveredValue16 = (recoveredValue15 & 255);
               if (recoveredValue16 == 0) {
                  this.spr_u00A7_ = ((0 & 1) != 0);
                  return ((1 & 1) != 0);
               } else {
                  this.spr_u00A7_ = ((1 & 1) != 0);
                  return ((1 & 1) != 0);
               }
            } else {
               int recoveredValue17 = this.spr_u21A0_;
               if (recoveredValue17 != 6) {
                  byte recoveredValue18 = recoveredValue3[26];
                  int recoveredValue19 = (recoveredValue18 & 255);
                  if (recoveredValue19 == 0) {
                     this.spr_u00A7_ = ((0 & 1) != 0);
                     return ((1 & 1) != 0);
                  } else {
                     this.spr_u00A7_ = ((1 & 1) != 0);
                     return ((1 & 1) != 0);
                  }
               } else {
                  int recoveredValue20 = this.spr_u203C_;
                  int recoveredValue21 = (recoveredValue20 * 3);
                  this.spr_u203C_ = recoveredValue21;
                  byte recoveredValue22 = recoveredValue3[26];
                  int recoveredValue23 = (recoveredValue22 & 255);
                  if (recoveredValue23 == 0) {
                     this.spr_u00A7_ = ((0 & 1) != 0);
                     return ((1 & 1) != 0);
                  } else {
                     this.spr_u00A7_ = ((1 & 1) != 0);
                     return ((1 & 1) != 0);
                  }
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u2587__u2020__uFEFF__u2014_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[14];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2102__u00AC_((byte[])(recoveredValue1));
      int recoveredValue3 = recoveredValue1.length;
      if (recoveredValue2 == recoveredValue3) {
         byte[] recoveredValue4 = new byte[2];
         recoveredValue4[0] = (byte)106;
         recoveredValue4[1] = (byte)-107;
         byte[] recoveredValue5 = recoveredValue4;
         boolean recoveredValue6 = this.spr_u2020__u25A4_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue5), (int)(0), (int)(2));
         if ((recoveredValue6 ? 1 : 0) != 0) {
            this.spr_u2031_ = 6;
            int recoveredValue7 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(2));
            this.spr_u2122_ = recoveredValue7;
            int recoveredValue8 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(6));
            this.spr_u2243_ = recoveredValue8;
            int recoveredValue9 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(10));
            this.spr_u203C_ = recoveredValue9;
            int recoveredValue10 = this.spr_u2122_;
            if (recoveredValue10 <= 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue11 = this.spr_u2243_;
               if (recoveredValue11 <= 0) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue12 = this.spr_u203C_;
                  if (recoveredValue12 <= 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue13 = this.spr_u203C_;
                     if (recoveredValue13 > 24) {
                        return ((0 & 1) != 0);
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u322C__u20DD__u2020__uFEFF__u2014_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[6];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2102__u00AC_((byte[])(recoveredValue1));
      int recoveredValue3 = recoveredValue1.length;
      if (recoveredValue2 == recoveredValue3) {
         this.spr_u2031_ = 11;
         long recoveredValue4 = this.spr_u233C__u2046__uFEFF__u2014_((int)(5));
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = recoveredValue5;
         int recoveredValue7 = this.spr_u2531__u2046__uFEFF__u2014_((int)(recoveredValue5));
         int recoveredValue8 = recoveredValue7;
         int recoveredValue9 = this.spr_u2531__u2046__uFEFF__u2014_((int)(recoveredValue6));
         int recoveredValue10 = recoveredValue9;
         int recoveredValue11 = this.spr_u2531__u2046__uFEFF__u2014_((int)(recoveredValue6));
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = this.spr_u2531__u2046__uFEFF__u2014_((int)(recoveredValue6));
         int recoveredValue14 = recoveredValue13;
         int recoveredValue15 = (recoveredValue10 / 20);
         this.spr_u2122_ = recoveredValue15;
         int recoveredValue16 = (recoveredValue14 / 20);
         this.spr_u2243_ = recoveredValue16;
         this.spr_u2580__u2020__uFEFF__u2014_((int)(72));
         this.spr_u25CD__u2046__uFEFF__u2014_((int)(72));
         int recoveredValue17 = this.spr_u2122_;
         if (recoveredValue17 <= 0) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue18 = this.spr_u2243_;
            if (recoveredValue18 <= 0) {
               return ((0 & 1) != 0);
            } else {
               return ((1 & 1) != 0);
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private boolean spr_u224B__u2046__uFEFF__u2014_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[24];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2102__u00AC_((byte[])(recoveredValue1));
      int recoveredValue3 = recoveredValue1.length;
      if (recoveredValue2 == recoveredValue3) {
         byte[] recoveredValue4 = new byte[2];
         recoveredValue4[0] = (byte)80;
         recoveredValue4[1] = (byte)83;
         byte[] recoveredValue5 = recoveredValue4;
         boolean recoveredValue6 = this.spr_u2020__u25A4_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue5), (int)(0), (int)(2));
         if ((recoveredValue6 ? 1 : 0) != 0) {
            this.spr_u2031_ = 10;
            int recoveredValue7 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(16));
            this.spr_u2122_ = recoveredValue7;
            int recoveredValue8 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(12));
            this.spr_u2243_ = recoveredValue8;
            int recoveredValue9 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(10));
            int recoveredValue10 = recoveredValue9;
            int recoveredValue11 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(20));
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (recoveredValue10 * recoveredValue12);
            this.spr_u203C_ = recoveredValue13;
            int recoveredValue14 = this.spr_u2122_;
            if (recoveredValue14 <= 0) {
               return ((0 & 1) != 0);
            } else {
               int recoveredValue15 = this.spr_u2243_;
               if (recoveredValue15 <= 0) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue16 = this.spr_u203C_;
                  if (recoveredValue16 <= 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue17 = this.spr_u203C_;
                     if (recoveredValue17 > 64) {
                        return ((0 & 1) != 0);
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               }
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private int spr_u2103__u25A5_(byte[] arg0, int arg1) {
      byte recoveredValue0 = arg0[arg1];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = (recoveredValue1 << 8);
      int recoveredValue3 = (arg1 + 1);
      byte recoveredValue4 = arg0[recoveredValue3];
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = (recoveredValue2 | recoveredValue5);
      return (int)(recoveredValue6);
   }

   private int spr_u2102__u00AC_(byte[] arg0) throws java.io.IOException {
      javax.imageio.stream.ImageInputStream recoveredValue0 = this.spr_uFE3B_;
      ((javax.imageio.stream.ImageInputStream)(recoveredValue0)).readFully((byte[])(arg0));
      int recoveredValue1 = arg0.length;
      return (int)(recoveredValue1);
   }

   private int spr_u2531__u2046__uFEFF__u2014_(int arg0) throws java.io.IOException {
      long recoveredValue0 = this.spr_u233C__u2046__uFEFF__u2014_((int)(arg0));
      long recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg0 - 1);
      long recoveredValue3 = (1L << recoveredValue2);
      long recoveredValue4 = (recoveredValue0 & recoveredValue3);
      int recoveredValue5 = (recoveredValue4 > 0L ? 1 : recoveredValue4 == 0L ? 0 : -1);
      if (recoveredValue5 == 0) {
         int recoveredValue6 = (int)(recoveredValue1);
         return (int)(recoveredValue6);
      } else {
         long recoveredValue7 = (-1L << arg0);
         long recoveredValue8 = (recoveredValue1 | recoveredValue7);
         long recoveredValue9 = recoveredValue8;
         int recoveredValue10 = (int)(recoveredValue9);
         return (int)(recoveredValue10);
      }
   }

   private int spr_u2243__u25A5_(byte[] arg0, int arg1) {
      byte recoveredValue0 = arg0[arg1];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = (recoveredValue1 << 24);
      int recoveredValue3 = (arg1 + 1);
      byte recoveredValue4 = arg0[recoveredValue3];
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = (recoveredValue5 << 16);
      int recoveredValue7 = (recoveredValue2 | recoveredValue6);
      int recoveredValue8 = (arg1 + 2);
      byte recoveredValue9 = arg0[recoveredValue8];
      int recoveredValue10 = (recoveredValue9 & 255);
      int recoveredValue11 = (recoveredValue10 << 8);
      int recoveredValue12 = (recoveredValue7 | recoveredValue11);
      int recoveredValue13 = (arg1 + 3);
      byte recoveredValue14 = arg0[recoveredValue13];
      int recoveredValue15 = (recoveredValue14 & 255);
      int recoveredValue16 = (recoveredValue12 | recoveredValue15);
      return (int)(recoveredValue16);
   }

   private void spr_u2580__u2020__uFEFF__u2014_(int arg0) {
      this.spr_uFEFF__u2014_ = arg0;
      return;
   }

   private void spr_u25CD__u2046__uFEFF__u2014_(int arg0) {
      this.spr_u2326_ = arg0;
      return;
   }

   private static java.util.HashMap<java.lang.Long, java.lang.Integer> spr_u322F__u20E0__u2020__uFEFF__u2014_() {
      java.util.HashMap recoveredValue0 = com.spire.presentation.packages.sprpdga.spr_u2327_;
      if (recoveredValue0 != null) {
         java.util.HashMap recoveredValue1 = com.spire.presentation.packages.sprpdga.spr_u2327_;
         return (java.util.HashMap<java.lang.Long, java.lang.Integer>)((java.util.HashMap)(recoveredValue1));
      } else {
         java.lang.String recoveredValue2 = "t\u0013T\u001eB\u0007\t.U\u000bP\u0003I\r\t#J\u000b@\u0003I\r";
         java.lang.String recoveredValue3 = com.spire.presentation.packages.sprbmia.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
         java.lang.String recoveredValue4 = ",1!(*,;h{\u000e\u000e,(<;1wp+?;";
         java.lang.String recoveredValue5 = com.spire.presentation.packages.sprwsga.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
         com.spire.presentation.packages.spreen recoveredValue6 = com.spire.presentation.packages.sprjqca.spr_u246B__u2159_((java.lang.String)(recoveredValue3), (java.lang.String)(recoveredValue5));
         com.spire.presentation.packages.spreen recoveredValue7 = recoveredValue6;
         long recoveredValue8 = ((com.spire.presentation.packages.spreen)(recoveredValue6)).spr_u2031__u2013_();
         long recoveredValue9 = (recoveredValue8 / 6L);
         int recoveredValue10 = (int)(recoveredValue9);
         int recoveredValue11 = recoveredValue10;
         java.util.HashMap recoveredValue13 = new java.util.HashMap((int)(recoveredValue11));
         com.spire.presentation.packages.sprpdga.spr_u2327_ = recoveredValue13;
         com.spire.presentation.packages.sprujo recoveredValue15 = new com.spire.presentation.packages.sprujo((com.spire.presentation.packages.spreen)(recoveredValue7));
         com.spire.presentation.packages.sprujo recoveredValue16 = recoveredValue15;
         int recoveredValue17 = 0;
         int recoveredValue18 = (int)(recoveredValue17);
         int recoveredValue19 = (int)(0);
         looprecoveredValue20: while (true) {
            if (recoveredValue19 >= recoveredValue11) {
               ((com.spire.presentation.packages.sprujo)(recoveredValue16)).spr_u222C__uFEFF__u2014_();
               java.util.HashMap recoveredValue21 = com.spire.presentation.packages.sprpdga.spr_u2327_;
               return (java.util.HashMap<java.lang.Long, java.lang.Integer>)((java.util.HashMap)(recoveredValue21));
            } else {
               long recoveredValue22 = ((com.spire.presentation.packages.sprujo)(recoveredValue16)).spr_u00AC__u2518_();
               long recoveredValue23 = recoveredValue22;
               int recoveredValue24 = ((com.spire.presentation.packages.sprujo)(recoveredValue16)).spr_u201C__u2514_();
               int recoveredValue25 = recoveredValue24;
               java.util.HashMap recoveredValue26 = com.spire.presentation.packages.sprpdga.spr_u2327_;
               java.lang.Long recoveredValue27 = java.lang.Long.valueOf((long)(recoveredValue23));
               int recoveredValue28 = recoveredValue18 + (1);
               java.lang.Integer recoveredValue29 = java.lang.Integer.valueOf((int)(recoveredValue25));
               java.lang.Object recoveredValue30 = ((java.util.HashMap)(recoveredValue26)).put((java.lang.Object)(recoveredValue27), (java.lang.Object)(recoveredValue29));
               int recoveredValue31 = (int)(recoveredValue28);
               int recoveredValue32 = (int)(recoveredValue28);
               recoveredValue18 = recoveredValue31;
               recoveredValue19 = recoveredValue32;
               continue looprecoveredValue20;
            }
         }
      }
   }

   private long spr_u233C__u2046__uFEFF__u2014_(int arg0) throws java.io.IOException {
      if (arg0 != 0) {
         int recoveredValue0 = arg0;
         long recoveredValue1 = 0L;
         int recoveredValue2 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
         if (recoveredValue2 != 0) {
            int recoveredValue3 = (int)(recoveredValue0);
            long recoveredValue4 = (long)(recoveredValue1);
            looprecoveredValue5: while (true) {
               int recoveredValue6 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
               int recoveredValue7 = (recoveredValue3 - recoveredValue6);
               int recoveredValue8 = recoveredValue7;
               if (recoveredValue7 <= 0) {
                  int recoveredValue9 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_;
                  int recoveredValue10 = -(recoveredValue8);
                  int recoveredValue11 = (recoveredValue9 >> recoveredValue10);
                  long recoveredValue12 = (long)(recoveredValue11);
                  long recoveredValue13 = (recoveredValue4 | recoveredValue12);
                  long recoveredValue14 = recoveredValue13;
                  int recoveredValue15 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
                  int recoveredValue16 = (recoveredValue15 - recoveredValue3);
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_ = recoveredValue16;
                  int recoveredValue17 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_;
                  int recoveredValue18 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
                  int recoveredValue19 = (8 - recoveredValue18);
                  int recoveredValue20 = (255 >> recoveredValue19);
                  int recoveredValue21 = (recoveredValue17 & recoveredValue20);
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_ = recoveredValue21;
                  return (long)(recoveredValue13);
               } else {
                  int recoveredValue22 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_;
                  int recoveredValue23 = (recoveredValue22 << recoveredValue8);
                  long recoveredValue24 = (long)(recoveredValue23);
                  long recoveredValue25 = (recoveredValue4 | recoveredValue24);
                  long recoveredValue26 = recoveredValue25;
                  int recoveredValue27 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
                  int recoveredValue28 = (recoveredValue3 - recoveredValue27);
                  int recoveredValue29 = recoveredValue28;
                  javax.imageio.stream.ImageInputStream recoveredValue30 = ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE3B_;
                  byte recoveredValue31 = ((javax.imageio.stream.ImageInputStream)(recoveredValue30)).readByte();
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_ = recoveredValue31;
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_ = 8;
                  int recoveredValue32 = (int)(recoveredValue29);
                  long recoveredValue33 = (long)(recoveredValue26);
                  recoveredValue3 = recoveredValue32;
                  recoveredValue4 = recoveredValue33;
                  continue looprecoveredValue5;
               }
            }
         } else {
            javax.imageio.stream.ImageInputStream recoveredValue34 = ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE3B_;
            byte recoveredValue35 = ((javax.imageio.stream.ImageInputStream)(recoveredValue34)).readByte();
            ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_ = recoveredValue35;
            ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_ = 8;
            int recoveredValue36 = (int)(recoveredValue0);
            long recoveredValue37 = (long)(recoveredValue1);
            looprecoveredValue38: while (true) {
               int recoveredValue39 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
               int recoveredValue40 = (recoveredValue36 - recoveredValue39);
               int recoveredValue41 = recoveredValue40;
               if (recoveredValue40 <= 0) {
                  int recoveredValue42 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_;
                  int recoveredValue43 = -(recoveredValue41);
                  int recoveredValue44 = (recoveredValue42 >> recoveredValue43);
                  long recoveredValue45 = (long)(recoveredValue44);
                  long recoveredValue46 = (recoveredValue37 | recoveredValue45);
                  long recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
                  int recoveredValue49 = (recoveredValue48 - recoveredValue36);
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_ = recoveredValue49;
                  int recoveredValue50 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_;
                  int recoveredValue51 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
                  int recoveredValue52 = (8 - recoveredValue51);
                  int recoveredValue53 = (255 >> recoveredValue52);
                  int recoveredValue54 = (recoveredValue50 & recoveredValue53);
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_ = recoveredValue54;
                  return (long)(recoveredValue46);
               } else {
                  int recoveredValue55 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_;
                  int recoveredValue56 = (recoveredValue55 << recoveredValue41);
                  long recoveredValue57 = (long)(recoveredValue56);
                  long recoveredValue58 = (recoveredValue37 | recoveredValue57);
                  long recoveredValue59 = recoveredValue58;
                  int recoveredValue60 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_;
                  int recoveredValue61 = (recoveredValue36 - recoveredValue60);
                  int recoveredValue62 = recoveredValue61;
                  javax.imageio.stream.ImageInputStream recoveredValue63 = ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE3B_;
                  byte recoveredValue64 = ((javax.imageio.stream.ImageInputStream)(recoveredValue63)).readByte();
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2022_ = recoveredValue64;
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2046_ = 8;
                  int recoveredValue65 = (int)(recoveredValue62);
                  long recoveredValue66 = (long)(recoveredValue59);
                  recoveredValue36 = recoveredValue65;
                  recoveredValue37 = recoveredValue66;
                  continue looprecoveredValue38;
               }
            }
         }
      } else {
         return (long)(0L);
      }
   }

   private boolean spr_u2020__u25A4_(byte[] arg0, int arg1, byte[] arg2, int arg3, int arg4) {
      int recoveredValue0 = (int)(arg1);
      int recoveredValue1 = (int)(arg3);
      int recoveredValue2 = (int)(arg4);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = recoveredValue2 + (-1);
         if (recoveredValue2 <= 0) {
            return ((1 & 1) != 0);
         } else {
            byte recoveredValue5 = arg0[recoveredValue0];
            int recoveredValue6 = recoveredValue1 + (1);
            int recoveredValue7 = recoveredValue0 + (1);
            byte recoveredValue8 = arg2[recoveredValue1];
            if (recoveredValue5 == recoveredValue8) {
               int recoveredValue9 = (int)(recoveredValue7);
               int recoveredValue10 = (int)(recoveredValue6);
               int recoveredValue11 = (int)(recoveredValue4);
               recoveredValue0 = recoveredValue9;
               recoveredValue1 = recoveredValue10;
               recoveredValue2 = recoveredValue11;
               continue looprecoveredValue3;
            } else {
               return ((0 & 1) != 0);
            }
         }
      }
   }

   private boolean spr_u253C__u2046__uFEFF__u2014_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[10];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(10));
      if (!(recoveredValue2 == 10)) {
         return ((0 & 1) != 0);
      }
      byte[] recoveredValue3 = new byte[2];
      recoveredValue3[0] = (byte)(82);
      recoveredValue3[1] = (byte)(77);
      byte[] recoveredValue4 = recoveredValue3;
      boolean recoveredValue5 = this.spr_u2020__u25A4_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue4), (int)(0), (int)(2));
      if (!((recoveredValue5 ? 1 : 0) != 0)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue6 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(6));
      int recoveredValue7 = recoveredValue6;
      if (recoveredValue6 == 1229734477) {
         com.spire.presentation.packages.sprpdga recoveredValue8 = (com.spire.presentation.packages.sprpdga)(this);
         looprecoveredValue9: while (true) {
            int recoveredValue10 = recoveredValue8.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(8));
            if (!(recoveredValue10 == 8)) {
               return ((0 & 1) != 0);
            }
            int recoveredValue11 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(0));
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(4));
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (recoveredValue13 & 1);
            if (recoveredValue15 != 1) {
               if (!(recoveredValue12 != 1112361028)) {
                  int recoveredValue16 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(9));
                  if (!(recoveredValue16 == 9)) {
                     return ((0 & 1) != 0);
                  }
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 5;
                  int recoveredValue17 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(0));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue17;
                  int recoveredValue18 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(2));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue18;
                  byte recoveredValue19 = recoveredValue1[8];
                  int recoveredValue20 = (recoveredValue19 & 255);
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue20;
                  int recoveredValue21 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_;
                  if (recoveredValue21 <= 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue22 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_;
                     if (recoveredValue22 <= 0) {
                        return ((0 & 1) != 0);
                     } else {
                        int recoveredValue23 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                        if (recoveredValue23 <= 0) {
                           return ((0 & 1) != 0);
                        } else {
                           int recoveredValue24 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                           if (!(recoveredValue24 >= 33)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
               this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue14));
               com.spire.presentation.packages.sprpdga recoveredValue25 = (com.spire.presentation.packages.sprpdga)(this);
               recoveredValue8 = recoveredValue25;
               continue looprecoveredValue9;
            } else {
               int recoveredValue26 = recoveredValue14 + (1);
               if (!(recoveredValue12 != 1112361028)) {
                  int recoveredValue27 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(9));
                  if (!(recoveredValue27 == 9)) {
                     return ((0 & 1) != 0);
                  }
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 5;
                  int recoveredValue28 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(0));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue28;
                  int recoveredValue29 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(2));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue29;
                  byte recoveredValue30 = recoveredValue1[8];
                  int recoveredValue31 = (recoveredValue30 & 255);
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue31;
                  int recoveredValue32 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_;
                  if (recoveredValue32 <= 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue33 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_;
                     if (recoveredValue33 <= 0) {
                        return ((0 & 1) != 0);
                     } else {
                        int recoveredValue34 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                        if (recoveredValue34 <= 0) {
                           return ((0 & 1) != 0);
                        } else {
                           int recoveredValue35 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                           if (!(recoveredValue35 >= 33)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
               this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue26));
               com.spire.presentation.packages.sprpdga recoveredValue36 = (com.spire.presentation.packages.sprpdga)(this);
               recoveredValue8 = recoveredValue36;
               continue looprecoveredValue9;
            }
         }
      } else {
         if (!(recoveredValue7 == 1346522400)) {
            return ((0 & 1) != 0);
         }
         com.spire.presentation.packages.sprpdga recoveredValue37 = (com.spire.presentation.packages.sprpdga)(this);
         looprecoveredValue38: while (true) {
            int recoveredValue39 = recoveredValue37.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(8));
            if (!(recoveredValue39 == 8)) {
               return ((0 & 1) != 0);
            }
            int recoveredValue40 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(0));
            int recoveredValue41 = recoveredValue40;
            int recoveredValue42 = this.spr_u2243__u25A5_((byte[])(recoveredValue1), (int)(4));
            int recoveredValue43 = recoveredValue42;
            int recoveredValue44 = (recoveredValue42 & 1);
            if (recoveredValue44 != 1) {
               if (!(recoveredValue41 != 1112361028)) {
                  int recoveredValue45 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(9));
                  if (!(recoveredValue45 == 9)) {
                     return ((0 & 1) != 0);
                  }
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 5;
                  int recoveredValue46 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(0));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue46;
                  int recoveredValue47 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(2));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue47;
                  byte recoveredValue48 = recoveredValue1[8];
                  int recoveredValue49 = (recoveredValue48 & 255);
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue49;
                  int recoveredValue50 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_;
                  if (recoveredValue50 <= 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue51 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_;
                     if (recoveredValue51 <= 0) {
                        return ((0 & 1) != 0);
                     } else {
                        int recoveredValue52 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                        if (recoveredValue52 <= 0) {
                           return ((0 & 1) != 0);
                        } else {
                           int recoveredValue53 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                           if (!(recoveredValue53 >= 33)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
               this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue43));
               com.spire.presentation.packages.sprpdga recoveredValue54 = (com.spire.presentation.packages.sprpdga)(this);
               recoveredValue37 = recoveredValue54;
               continue looprecoveredValue38;
            } else {
               int recoveredValue55 = recoveredValue43 + (1);
               if (!(recoveredValue41 != 1112361028)) {
                  int recoveredValue56 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(9));
                  if (!(recoveredValue56 == 9)) {
                     return ((0 & 1) != 0);
                  }
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 5;
                  int recoveredValue57 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(0));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue57;
                  int recoveredValue58 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(2));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue58;
                  byte recoveredValue59 = recoveredValue1[8];
                  int recoveredValue60 = (recoveredValue59 & 255);
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue60;
                  int recoveredValue61 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_;
                  if (recoveredValue61 <= 0) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue62 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_;
                     if (recoveredValue62 <= 0) {
                        return ((0 & 1) != 0);
                     } else {
                        int recoveredValue63 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                        if (recoveredValue63 <= 0) {
                           return ((0 & 1) != 0);
                        } else {
                           int recoveredValue64 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                           if (!(recoveredValue64 >= 33)) {
                              return ((1 & 1) != 0);
                           }
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               }
               this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue55));
               com.spire.presentation.packages.sprpdga recoveredValue65 = (com.spire.presentation.packages.sprpdga)(this);
               recoveredValue37 = recoveredValue65;
               continue looprecoveredValue38;
            }
         }
      }
   }

   private boolean spr_u2547__u25A5_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[44];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2102__u00AC_((byte[])(recoveredValue1));
      int recoveredValue3 = recoveredValue1.length;
      if (!(recoveredValue2 == recoveredValue3)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue4 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(16));
      ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue4;
      int recoveredValue5 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(20));
      ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_;
      if (recoveredValue6 < 1) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue7 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_;
         if (!(recoveredValue7 >= 1)) {
            return ((0 & 1) != 0);
         }
         int recoveredValue8 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(26));
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue8;
         int recoveredValue9 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
         if (recoveredValue9 == 1) {
            int recoveredValue10 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(36));
            double recoveredValue11 = (double)(recoveredValue10);
            double recoveredValue12 = (recoveredValue11 * 0.0254D);
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            if (recoveredValue13 <= 0) {
               int recoveredValue15 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
               double recoveredValue16 = (double)(recoveredValue15);
               double recoveredValue17 = (recoveredValue16 * 0.0254D);
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = recoveredValue18;
               if (recoveredValue18 <= 0) {
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                  return ((1 & 1) != 0);
               } else {
                  this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue19));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                  return ((1 & 1) != 0);
               }
            } else {
               this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue14));
               int recoveredValue20 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
               double recoveredValue21 = (double)(recoveredValue20);
               double recoveredValue22 = (recoveredValue21 * 0.0254D);
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = recoveredValue23;
               if (recoveredValue23 <= 0) {
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                  return ((1 & 1) != 0);
               } else {
                  this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue24));
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                  return ((1 & 1) != 0);
               }
            }
         } else {
            int recoveredValue25 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
            if (recoveredValue25 == 4) {
               int recoveredValue26 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(36));
               double recoveredValue27 = (double)(recoveredValue26);
               double recoveredValue28 = (recoveredValue27 * 0.0254D);
               int recoveredValue29 = (int)(recoveredValue28);
               int recoveredValue30 = recoveredValue29;
               if (recoveredValue29 <= 0) {
                  int recoveredValue31 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                  double recoveredValue32 = (double)(recoveredValue31);
                  double recoveredValue33 = (recoveredValue32 * 0.0254D);
                  int recoveredValue34 = (int)(recoveredValue33);
                  int recoveredValue35 = recoveredValue34;
                  if (recoveredValue34 <= 0) {
                     ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                     return ((1 & 1) != 0);
                  } else {
                     this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue35));
                     ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                     return ((1 & 1) != 0);
                  }
               } else {
                  this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue30));
                  int recoveredValue36 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                  double recoveredValue37 = (double)(recoveredValue36);
                  double recoveredValue38 = (recoveredValue37 * 0.0254D);
                  int recoveredValue39 = (int)(recoveredValue38);
                  int recoveredValue40 = recoveredValue39;
                  if (recoveredValue39 <= 0) {
                     ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                     return ((1 & 1) != 0);
                  } else {
                     this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue40));
                     ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               int recoveredValue41 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
               if (recoveredValue41 == 8) {
                  int recoveredValue42 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(36));
                  double recoveredValue43 = (double)(recoveredValue42);
                  double recoveredValue44 = (recoveredValue43 * 0.0254D);
                  int recoveredValue45 = (int)(recoveredValue44);
                  int recoveredValue46 = recoveredValue45;
                  if (recoveredValue45 <= 0) {
                     int recoveredValue47 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                     double recoveredValue48 = (double)(recoveredValue47);
                     double recoveredValue49 = (recoveredValue48 * 0.0254D);
                     int recoveredValue50 = (int)(recoveredValue49);
                     int recoveredValue51 = recoveredValue50;
                     if (recoveredValue50 <= 0) {
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                        return ((1 & 1) != 0);
                     } else {
                        this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue51));
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                        return ((1 & 1) != 0);
                     }
                  } else {
                     this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue46));
                     int recoveredValue52 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                     double recoveredValue53 = (double)(recoveredValue52);
                     double recoveredValue54 = (recoveredValue53 * 0.0254D);
                     int recoveredValue55 = (int)(recoveredValue54);
                     int recoveredValue56 = recoveredValue55;
                     if (recoveredValue55 <= 0) {
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                        return ((1 & 1) != 0);
                     } else {
                        this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue56));
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  int recoveredValue57 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                  if (recoveredValue57 == 16) {
                     int recoveredValue58 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(36));
                     double recoveredValue59 = (double)(recoveredValue58);
                     double recoveredValue60 = (recoveredValue59 * 0.0254D);
                     int recoveredValue61 = (int)(recoveredValue60);
                     int recoveredValue62 = recoveredValue61;
                     if (recoveredValue61 <= 0) {
                        int recoveredValue63 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                        double recoveredValue64 = (double)(recoveredValue63);
                        double recoveredValue65 = (recoveredValue64 * 0.0254D);
                        int recoveredValue66 = (int)(recoveredValue65);
                        int recoveredValue67 = recoveredValue66;
                        if (recoveredValue66 <= 0) {
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                           return ((1 & 1) != 0);
                        } else {
                           this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue67));
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                           return ((1 & 1) != 0);
                        }
                     } else {
                        this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue62));
                        int recoveredValue68 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                        double recoveredValue69 = (double)(recoveredValue68);
                        double recoveredValue70 = (recoveredValue69 * 0.0254D);
                        int recoveredValue71 = (int)(recoveredValue70);
                        int recoveredValue72 = recoveredValue71;
                        if (recoveredValue71 <= 0) {
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                           return ((1 & 1) != 0);
                        } else {
                           this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue72));
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                           return ((1 & 1) != 0);
                        }
                     }
                  } else {
                     int recoveredValue73 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                     if (recoveredValue73 == 24) {
                        int recoveredValue74 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(36));
                        double recoveredValue75 = (double)(recoveredValue74);
                        double recoveredValue76 = (recoveredValue75 * 0.0254D);
                        int recoveredValue77 = (int)(recoveredValue76);
                        int recoveredValue78 = recoveredValue77;
                        if (recoveredValue77 <= 0) {
                           int recoveredValue79 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                           double recoveredValue80 = (double)(recoveredValue79);
                           double recoveredValue81 = (recoveredValue80 * 0.0254D);
                           int recoveredValue82 = (int)(recoveredValue81);
                           int recoveredValue83 = recoveredValue82;
                           if (recoveredValue82 <= 0) {
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                              return ((1 & 1) != 0);
                           } else {
                              this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue83));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                              return ((1 & 1) != 0);
                           }
                        } else {
                           this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue78));
                           int recoveredValue84 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                           double recoveredValue85 = (double)(recoveredValue84);
                           double recoveredValue86 = (recoveredValue85 * 0.0254D);
                           int recoveredValue87 = (int)(recoveredValue86);
                           int recoveredValue88 = recoveredValue87;
                           if (recoveredValue87 <= 0) {
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                              return ((1 & 1) != 0);
                           } else {
                              this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue88));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                              return ((1 & 1) != 0);
                           }
                        }
                     } else {
                        int recoveredValue89 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                        if (!(recoveredValue89 == 32)) {
                           return ((0 & 1) != 0);
                        }
                        int recoveredValue90 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(36));
                        double recoveredValue91 = (double)(recoveredValue90);
                        double recoveredValue92 = (recoveredValue91 * 0.0254D);
                        int recoveredValue93 = (int)(recoveredValue92);
                        int recoveredValue94 = recoveredValue93;
                        if (recoveredValue93 <= 0) {
                           int recoveredValue95 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                           double recoveredValue96 = (double)(recoveredValue95);
                           double recoveredValue97 = (recoveredValue96 * 0.0254D);
                           int recoveredValue98 = (int)(recoveredValue97);
                           int recoveredValue99 = recoveredValue98;
                           if (recoveredValue98 <= 0) {
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                              return ((1 & 1) != 0);
                           } else {
                              this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue99));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                              return ((1 & 1) != 0);
                           }
                        } else {
                           this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue94));
                           int recoveredValue100 = this.spr_u2587__u25A5_((byte[])(recoveredValue1), (int)(40));
                           double recoveredValue101 = (double)(recoveredValue100);
                           double recoveredValue102 = (recoveredValue101 * 0.0254D);
                           int recoveredValue103 = (int)(recoveredValue102);
                           int recoveredValue104 = recoveredValue103;
                           if (recoveredValue103 <= 0) {
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                              return ((1 & 1) != 0);
                           } else {
                              this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue104));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 3;
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int spr_u2586__u00AC_(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
      javax.imageio.stream.ImageInputStream recoveredValue0 = ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE3B_;
      ((javax.imageio.stream.ImageInputStream)(recoveredValue0)).readFully((byte[])(arg0), (int)(arg1), (int)(arg2));
      return (int)(arg2);
   }

   private int spr_u2587__u25A5_(byte[] arg0, int arg1) {
      int recoveredValue0 = (arg1 + 3);
      byte recoveredValue1 = arg0[recoveredValue0];
      int recoveredValue2 = (recoveredValue1 & 255);
      int recoveredValue3 = (recoveredValue2 << 24);
      int recoveredValue4 = (arg1 + 2);
      byte recoveredValue5 = arg0[recoveredValue4];
      int recoveredValue6 = (recoveredValue5 & 255);
      int recoveredValue7 = (recoveredValue6 << 16);
      int recoveredValue8 = (recoveredValue3 | recoveredValue7);
      int recoveredValue9 = (arg1 + 1);
      byte recoveredValue10 = arg0[recoveredValue9];
      int recoveredValue11 = (recoveredValue10 & 255);
      int recoveredValue12 = (recoveredValue11 << 8);
      int recoveredValue13 = (recoveredValue8 | recoveredValue12);
      byte recoveredValue14 = arg0[arg1];
      int recoveredValue15 = (recoveredValue14 & 255);
      int recoveredValue16 = (recoveredValue13 | recoveredValue15);
      return (int)(recoveredValue16);
   }

   private int spr_u2528__u25A4_(byte[] arg0, int arg1) {
      byte recoveredValue0 = arg0[arg1];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = (arg1 + 1);
      byte recoveredValue3 = arg0[recoveredValue2];
      int recoveredValue4 = (recoveredValue3 & 255);
      int recoveredValue5 = (recoveredValue4 << 8);
      int recoveredValue6 = (recoveredValue1 | recoveredValue5);
      return (int)(recoveredValue6);
   }

   private void spr_u2579__u2046__uFEFF__u2014_(int arg0) throws java.io.IOException {
      int recoveredValue0 = (int)(arg0);
      looprecoveredValue1: while (true) {
         if (recoveredValue0 <= 0) {
            return;
         } else {
            javax.imageio.stream.ImageInputStream recoveredValue2 = ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE3B_;
            int recoveredValue3 = ((javax.imageio.stream.ImageInputStream)(recoveredValue2)).skipBytes((int)(recoveredValue0));
            long recoveredValue4 = (long)(recoveredValue3);
            long recoveredValue5 = recoveredValue4;
            int recoveredValue6 = (recoveredValue4 > 0L ? 1 : recoveredValue4 == 0L ? 0 : -1);
            if (recoveredValue6 <= 0) {
               int recoveredValue7 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue7;
               continue looprecoveredValue1;
            } else {
               long recoveredValue8 = (long)(recoveredValue0);
               long recoveredValue9 = (recoveredValue8 - recoveredValue5);
               int recoveredValue10 = (int)(recoveredValue9);
               int recoveredValue11 = recoveredValue10;
               int recoveredValue12 = (int)(recoveredValue11);
               recoveredValue0 = recoveredValue12;
               continue looprecoveredValue1;
            }
         }
      }
   }

   private boolean spr_u2592__u2046__uFEFF__u2014_(int arg0) throws java.io.IOException {
      if (arg0 < 1) {
         return ((0 & 1) != 0);
      } else {
         if (!(arg0 <= 6)) {
            return ((0 & 1) != 0);
         }
         int[] recoveredValue0 = new int[3];
         recoveredValue0[0] = 7;
         recoveredValue0[1] = 8;
         recoveredValue0[2] = 9;
         int[] recoveredValue1 = recoveredValue0;
         int recoveredValue2 = (arg0 - 1);
         int recoveredValue3 = (recoveredValue2 % 3);
         int recoveredValue4 = recoveredValue1[recoveredValue3];
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = recoveredValue4;
         int recoveredValue5 = 0;
         looprecoveredValue6: while (true) {
            int recoveredValue7 = (int)(recoveredValue5);
            com.spire.presentation.packages.sprpdga recoveredValue8 = (com.spire.presentation.packages.sprpdga)(this);
            looprecoveredValue9: while (true) {
               java.lang.String recoveredValue10 = recoveredValue8.spr_u3004__u233A_();
               java.lang.String recoveredValue11 = recoveredValue10;
               java.lang.String recoveredValue17;
               joinrecoveredValue12: {
         if (recoveredValue10 == null) {
                  recoveredValue17 = (java.lang.String)(recoveredValue11);
                  break joinrecoveredValue12;
               } else {
                  java.lang.String recoveredValue14 = ((java.lang.String)(recoveredValue11)).trim();
                  java.lang.String recoveredValue15 = recoveredValue14;
                  recoveredValue17 = (java.lang.String)(recoveredValue15);
                  break joinrecoveredValue12;
               }
               }
               if (recoveredValue17 == null) {
                  continue looprecoveredValue6;
               } else {
                  int recoveredValue18 = ((java.lang.String)(recoveredValue17)).length();
                  if (recoveredValue18 >= 1) {
                     char recoveredValue19 = ((java.lang.String)(recoveredValue17)).charAt((int)(0));
                     if (recoveredValue19 != 35) {
                        if (recoveredValue7 != 0) {
                           int recoveredValue25;
                           tryExitrecoveredValue20: {
                     try {
                              int recoveredValue21 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue17));
                              int recoveredValue22 = recoveredValue21;
                              recoveredValue25 = (int)(recoveredValue22);
                              break tryExitrecoveredValue20;
                           } catch (java.lang.NumberFormatException recoveredValue24) {
                              return ((0 & 1) != 0);
                           }
                           }
                           if (!(recoveredValue25 >= 0)) {
                              return ((0 & 1) != 0);
                           }
                           int recoveredValue26 = 0;
                           int recoveredValue27 = (int)(recoveredValue26);
                           int recoveredValue28 = (int)(0);
                           looprecoveredValue29: while (true) {
                              if (recoveredValue28 >= 25) {
                                 return ((0 & 1) != 0);
                              } else {
                                 int recoveredValue30 = (recoveredValue27 + 1);
                                 int recoveredValue31 = (1 << recoveredValue30);
                                 if (!(recoveredValue25 >= recoveredValue31)) {
                                    int recoveredValue32 = (recoveredValue27 + 1);
                                    ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue32;
                                    int recoveredValue33 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_;
                                    joinrecoveredValue34: {
                              if (recoveredValue33 != 9) {
                                       
                                       break joinrecoveredValue34;
                                    } else {
                                       int recoveredValue36 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
                                       int recoveredValue37 = (recoveredValue36 * 3);
                                       ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue37;
                                       
                                       break joinrecoveredValue34;
                                    }
                                    }
                                    return ((1 & 1) != 0);
                                 }
                                 int recoveredValue39 = recoveredValue27 + (1);
                                 int recoveredValue40 = (int)(recoveredValue39);
                                 int recoveredValue41 = (int)(recoveredValue39);
                                 recoveredValue27 = recoveredValue40;
                                 recoveredValue28 = recoveredValue41;
                                 continue looprecoveredValue29;
                              }
                           }
                        } else {
                           int recoveredValue42 = ((java.lang.String)(recoveredValue17)).indexOf((int)(32));
                           int recoveredValue43 = recoveredValue42;
                           if (!(recoveredValue42 != -1)) {
                              return ((0 & 1) != 0);
                           }
                           java.lang.String recoveredValue44 = ((java.lang.String)(recoveredValue17)).substring((int)(0), (int)(recoveredValue43));
                           java.lang.String recoveredValue45 = recoveredValue44;
                           int recoveredValue46 = ((java.lang.String)(recoveredValue17)).lastIndexOf((int)(32));
                           int recoveredValue47 = recoveredValue46;
                           if (!(recoveredValue46 != -1)) {
                              return ((0 & 1) != 0);
                           }
                           int recoveredValue48 = (recoveredValue47 + 1);
                           java.lang.String recoveredValue49 = ((java.lang.String)(recoveredValue17)).substring((int)(recoveredValue48));
                           java.lang.String recoveredValue50 = recoveredValue49;
                           tryExitrecoveredValue51: {
                     try {
                              int recoveredValue52 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue45));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue52;
                              int recoveredValue53 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue50));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue53;
                              
                              break tryExitrecoveredValue51;
                           } catch (java.lang.NumberFormatException recoveredValue55) {
                              return ((0 & 1) != 0);
                           }
                           }
                           int recoveredValue56 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_;
                           if (recoveredValue56 < 1) {
                              return ((0 & 1) != 0);
                           } else {
                              int recoveredValue57 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_;
                              if (!(recoveredValue57 >= 1)) {
                                 return ((0 & 1) != 0);
                              }
                              int recoveredValue58 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_;
                              if (!(recoveredValue58 != 7)) {
                                 ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = 1;
                                 return ((1 & 1) != 0);
                              }
                              int recoveredValue59 = 1;
                              int recoveredValue60 = (int)(recoveredValue59);
                              com.spire.presentation.packages.sprpdga recoveredValue61 = (com.spire.presentation.packages.sprpdga)(this);
                              recoveredValue7 = recoveredValue60;
                              recoveredValue8 = recoveredValue61;
                              continue looprecoveredValue9;
                           }
                        }
                     } else {
                        boolean recoveredValue62 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u201D_;
                        if ((recoveredValue62 ? 1 : 0) == 0) {
                           continue looprecoveredValue6;
                        } else {
                           int recoveredValue63 = ((java.lang.String)(recoveredValue17)).length();
                           if (recoveredValue63 <= 1) {
                              continue looprecoveredValue6;
                           } else {
                              java.lang.String recoveredValue64 = ((java.lang.String)(recoveredValue17)).substring((int)(1));
                              this.spr_u2581__u252E_((java.lang.String)(recoveredValue64));
                              int recoveredValue65 = (int)(recoveredValue7);
                              com.spire.presentation.packages.sprpdga recoveredValue66 = (com.spire.presentation.packages.sprpdga)(this);
                              recoveredValue7 = recoveredValue65;
                              recoveredValue8 = recoveredValue66;
                              continue looprecoveredValue9;
                           }
                        }
                     }
                  } else {
                     int recoveredValue67 = (int)(recoveredValue7);
                     com.spire.presentation.packages.sprpdga recoveredValue68 = (com.spire.presentation.packages.sprpdga)(this);
                     recoveredValue7 = recoveredValue67;
                     recoveredValue8 = recoveredValue68;
                     continue looprecoveredValue9;
                  }
               }
            }
         }
      }
   }

   private java.lang.String spr_u3004__u233A_() throws java.io.IOException {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = this.spr_u215A__u2046__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue1));
      return (java.lang.String)(recoveredValue2);
   }

   private void spr_u2581__u252E_(java.lang.String arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE34_;
      if (recoveredValue0 != null) {
         java.util.List recoveredValue1 = ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE34_;
         boolean recoveredValue2 = ((java.util.List)(recoveredValue1)).add((java.lang.Object)(arg0));
         return;
      } else {
         java.util.ArrayList recoveredValue4 = new java.util.ArrayList();
         ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE34_ = recoveredValue4;
         java.util.List recoveredValue5 = ((com.spire.presentation.packages.sprpdga)(this)).spr_uFE34_;
         boolean recoveredValue6 = ((java.util.List)(recoveredValue5)).add((java.lang.Object)(arg0));
         return;
      }
   }

   private java.lang.String spr_u215A__u2046__uFEFF__u2014_(java.lang.StringBuilder arg0) throws java.io.IOException {
      looprecoveredValue0: while (true) {
         int recoveredValue1 = this.spr_u00A7_();
         int recoveredValue2 = recoveredValue1;
         if (recoveredValue1 == -1) {
            int recoveredValue3 = 1;
            if (recoveredValue3 != 0) {
               if (recoveredValue3 == 0) {
                  continue looprecoveredValue0;
               } else {
                  java.lang.String recoveredValue4 = ((java.lang.StringBuilder)(arg0)).toString();
                  return (java.lang.String)(recoveredValue4);
               }
            } else {
               char recoveredValue5 = (char)(recoveredValue2);
               java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(arg0)).append((char)(recoveredValue5));
               if (recoveredValue3 == 0) {
                  continue looprecoveredValue0;
               } else {
                  java.lang.String recoveredValue7 = ((java.lang.StringBuilder)(arg0)).toString();
                  return (java.lang.String)(recoveredValue7);
               }
            }
         } else {
            if (recoveredValue2 != 10) {
               int recoveredValue8 = 0;
               if (recoveredValue8 != 0) {
                  if (recoveredValue8 == 0) {
                     continue looprecoveredValue0;
                  } else {
                     java.lang.String recoveredValue9 = ((java.lang.StringBuilder)(arg0)).toString();
                     return (java.lang.String)(recoveredValue9);
                  }
               } else {
                  char recoveredValue10 = (char)(recoveredValue2);
                  java.lang.StringBuilder recoveredValue11 = ((java.lang.StringBuilder)(arg0)).append((char)(recoveredValue10));
                  if (recoveredValue8 == 0) {
                     continue looprecoveredValue0;
                  } else {
                     java.lang.String recoveredValue12 = ((java.lang.StringBuilder)(arg0)).toString();
                     return (java.lang.String)(recoveredValue12);
                  }
               }
            } else {
               int recoveredValue13 = 1;
               if (recoveredValue13 != 0) {
                  if (recoveredValue13 == 0) {
                     continue looprecoveredValue0;
                  } else {
                     java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(arg0)).toString();
                     return (java.lang.String)(recoveredValue14);
                  }
               } else {
                  char recoveredValue15 = (char)(recoveredValue2);
                  java.lang.StringBuilder recoveredValue16 = ((java.lang.StringBuilder)(arg0)).append((char)(recoveredValue15));
                  if (recoveredValue13 == 0) {
                     continue looprecoveredValue0;
                  } else {
                     java.lang.String recoveredValue17 = ((java.lang.StringBuilder)(arg0)).toString();
                     return (java.lang.String)(recoveredValue17);
                  }
               }
            }
         }
      }
   }

   private boolean spr_u250E__u25A5_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[12];
      byte[] recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         int recoveredValue3 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(4));
         if (!(recoveredValue3 == 4)) {
            return ((0 & 1) != 0);
         }
         int recoveredValue4 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(0));
         int recoveredValue5 = recoveredValue4;
         int recoveredValue6 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(2));
         int recoveredValue7 = recoveredValue6;
         int recoveredValue8 = (recoveredValue5 & 65280);
         if (!(recoveredValue8 == 65280)) {
            return ((0 & 1) != 0);
         }
         if (recoveredValue5 != 65504) {
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u201D_;
            if ((recoveredValue9 ? 1 : 0) == 0) {
               if (recoveredValue5 < 65472) {
                  int recoveredValue10 = (recoveredValue7 - 2);
                  this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue10));
                  continue looprecoveredValue2;
               } else {
                  if (recoveredValue5 > 65487) {
                     int recoveredValue11 = (recoveredValue7 - 2);
                     this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue11));
                     continue looprecoveredValue2;
                  } else {
                     if (recoveredValue5 == 65476) {
                        int recoveredValue12 = (recoveredValue7 - 2);
                        this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue12));
                        continue looprecoveredValue2;
                     } else {
                        if (!(recoveredValue5 == 65480)) {
                           int recoveredValue13 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(6));
                           if (!(recoveredValue13 == 6)) {
                              return ((0 & 1) != 0);
                           }
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 0;
                           byte recoveredValue14 = recoveredValue1[0];
                           int recoveredValue15 = (recoveredValue14 & 255);
                           byte recoveredValue16 = recoveredValue1[5];
                           int recoveredValue17 = (recoveredValue16 & 255);
                           int recoveredValue18 = (recoveredValue15 * recoveredValue17);
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue18;
                           int recoveredValue25;
                           joinrecoveredValue19: {
                     if (recoveredValue5 == 65474) {
                              recoveredValue25 = (int)(1);
                              break joinrecoveredValue19;
                           } else {
                              if (recoveredValue5 == 65478) {
                                 recoveredValue25 = (int)(1);
                                 break joinrecoveredValue19;
                              } else {
                                 if (recoveredValue5 == 65482) {
                                    recoveredValue25 = (int)(1);
                                    break joinrecoveredValue19;
                                 } else {
                                    if (recoveredValue5 != 65486) {
                                       recoveredValue25 = (int)(0);
                                       break joinrecoveredValue19;
                                    } else {
                                       recoveredValue25 = (int)(1);
                                       break joinrecoveredValue19;
                                    }
                                 }
                              }
                           }
                           }
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u00A7_ = ((recoveredValue25 & 1) != 0);
                           int recoveredValue26 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(3));
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue26;
                           int recoveredValue27 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(1));
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue27;
                           return ((1 & 1) != 0);
                        }
                        int recoveredValue28 = (recoveredValue7 - 2);
                        this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue28));
                        continue looprecoveredValue2;
                     }
                  }
               }
            } else {
               if (recoveredValue7 <= 2) {
                  if (recoveredValue5 < 65472) {
                     int recoveredValue29 = (recoveredValue7 - 2);
                     this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue29));
                     continue looprecoveredValue2;
                  } else {
                     if (recoveredValue5 > 65487) {
                        int recoveredValue30 = (recoveredValue7 - 2);
                        this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue30));
                        continue looprecoveredValue2;
                     } else {
                        if (recoveredValue5 == 65476) {
                           int recoveredValue31 = (recoveredValue7 - 2);
                           this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue31));
                           continue looprecoveredValue2;
                        } else {
                           if (!(recoveredValue5 == 65480)) {
                              int recoveredValue32 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(6));
                              if (!(recoveredValue32 == 6)) {
                                 return ((0 & 1) != 0);
                              }
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 0;
                              byte recoveredValue33 = recoveredValue1[0];
                              int recoveredValue34 = (recoveredValue33 & 255);
                              byte recoveredValue35 = recoveredValue1[5];
                              int recoveredValue36 = (recoveredValue35 & 255);
                              int recoveredValue37 = (recoveredValue34 * recoveredValue36);
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue37;
                              int recoveredValue44;
                              joinrecoveredValue38: {
                        if (recoveredValue5 == 65474) {
                                 recoveredValue44 = (int)(1);
                                 break joinrecoveredValue38;
                              } else {
                                 if (recoveredValue5 == 65478) {
                                    recoveredValue44 = (int)(1);
                                    break joinrecoveredValue38;
                                 } else {
                                    if (recoveredValue5 == 65482) {
                                       recoveredValue44 = (int)(1);
                                       break joinrecoveredValue38;
                                    } else {
                                       if (recoveredValue5 != 65486) {
                                          recoveredValue44 = (int)(0);
                                          break joinrecoveredValue38;
                                       } else {
                                          recoveredValue44 = (int)(1);
                                          break joinrecoveredValue38;
                                       }
                                    }
                                 }
                              }
                              }
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u00A7_ = ((recoveredValue44 & 1) != 0);
                              int recoveredValue45 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(3));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue45;
                              int recoveredValue46 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(1));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue46;
                              return ((1 & 1) != 0);
                           }
                           int recoveredValue47 = (recoveredValue7 - 2);
                           this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue47));
                           continue looprecoveredValue2;
                        }
                     }
                  }
               } else {
                  if (recoveredValue5 != 65534) {
                     if (recoveredValue5 < 65472) {
                        int recoveredValue48 = (recoveredValue7 - 2);
                        this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue48));
                        continue looprecoveredValue2;
                     } else {
                        if (recoveredValue5 > 65487) {
                           int recoveredValue49 = (recoveredValue7 - 2);
                           this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue49));
                           continue looprecoveredValue2;
                        } else {
                           if (recoveredValue5 == 65476) {
                              int recoveredValue50 = (recoveredValue7 - 2);
                              this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue50));
                              continue looprecoveredValue2;
                           } else {
                              if (!(recoveredValue5 == 65480)) {
                                 int recoveredValue51 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(6));
                                 if (!(recoveredValue51 == 6)) {
                                    return ((0 & 1) != 0);
                                 }
                                 ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 0;
                                 byte recoveredValue52 = recoveredValue1[0];
                                 int recoveredValue53 = (recoveredValue52 & 255);
                                 byte recoveredValue54 = recoveredValue1[5];
                                 int recoveredValue55 = (recoveredValue54 & 255);
                                 int recoveredValue56 = (recoveredValue53 * recoveredValue55);
                                 ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue56;
                                 int recoveredValue63;
                                 joinrecoveredValue57: {
                           if (recoveredValue5 == 65474) {
                                    recoveredValue63 = (int)(1);
                                    break joinrecoveredValue57;
                                 } else {
                                    if (recoveredValue5 == 65478) {
                                       recoveredValue63 = (int)(1);
                                       break joinrecoveredValue57;
                                    } else {
                                       if (recoveredValue5 == 65482) {
                                          recoveredValue63 = (int)(1);
                                          break joinrecoveredValue57;
                                       } else {
                                          if (recoveredValue5 != 65486) {
                                             recoveredValue63 = (int)(0);
                                             break joinrecoveredValue57;
                                          } else {
                                             recoveredValue63 = (int)(1);
                                             break joinrecoveredValue57;
                                          }
                                       }
                                    }
                                 }
                                 }
                                 ((com.spire.presentation.packages.sprpdga)(this)).spr_u00A7_ = ((recoveredValue63 & 1) != 0);
                                 int recoveredValue64 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(3));
                                 ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue64;
                                 int recoveredValue65 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(1));
                                 ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue65;
                                 return ((1 & 1) != 0);
                              }
                              int recoveredValue66 = (recoveredValue7 - 2);
                              this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue66));
                              continue looprecoveredValue2;
                           }
                        }
                     }
                  } else {
                     int recoveredValue67 = recoveredValue7 + (-2);
                     byte[] recoveredValue68 = new byte[recoveredValue67];
                     byte[] recoveredValue69 = recoveredValue68;
                     int recoveredValue70 = this.spr_u2586__u00AC_((byte[])(recoveredValue69), (int)(0), (int)(recoveredValue67));
                     if (!(recoveredValue70 == recoveredValue67)) {
                        return ((0 & 1) != 0);
                     }
                     java.lang.String recoveredValue74 = new java.lang.String((byte[])(recoveredValue69), (java.lang.String)((com.spire.presentation.packages.sprbmia.spr_u2156__u201C_((java.lang.String)(("N\u0019HG\u001fR\u0012S\n["))))));
                     java.lang.String recoveredValue75 = recoveredValue74;
                     java.lang.String recoveredValue76 = ((java.lang.String)(recoveredValue74)).trim();
                     java.lang.String recoveredValue77 = recoveredValue76;
                     this.spr_u2581__u252E_((java.lang.String)(recoveredValue77));
                     continue looprecoveredValue2;
                  }
               }
            }
         } else {
            if (!(recoveredValue7 >= 14)) {
               return ((0 & 1) != 0);
            }
            int recoveredValue78 = this.spr_u2586__u00AC_((byte[])(recoveredValue1), (int)(0), (int)(12));
            if (!(recoveredValue78 == 12)) {
               return ((0 & 1) != 0);
            }
            byte[] recoveredValue79 = new byte[5];
            recoveredValue79[0] = (byte)(74);
            recoveredValue79[1] = (byte)(70);
            recoveredValue79[2] = (byte)(73);
            recoveredValue79[3] = (byte)(70);
            recoveredValue79[4] = (byte)(0);
            byte[] recoveredValue80 = recoveredValue79;
            boolean recoveredValue81 = this.spr_u2020__u25A4_((byte[])(recoveredValue80), (int)(0), (byte[])(recoveredValue1), (int)(0), (int)(5));
            joinrecoveredValue82: {
      if ((recoveredValue81 ? 1 : 0) == 0) {
               
               break joinrecoveredValue82;
            } else {
               byte recoveredValue84 = recoveredValue1[7];
               if (recoveredValue84 != 1) {
                  byte recoveredValue85 = recoveredValue1[7];
                  joinrecoveredValue86: {
            if (recoveredValue85 != 2) {
                     
                     break joinrecoveredValue86;
                  } else {
                     int recoveredValue88 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(8));
                     int recoveredValue89 = recoveredValue88;
                     int recoveredValue90 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(10));
                     int recoveredValue91 = recoveredValue90;
                     float recoveredValue92 = (float)(recoveredValue89);
                     float recoveredValue93 = (recoveredValue92 * 2.5399999618530273F);
                     int recoveredValue94 = (int)(recoveredValue93);
                     this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue94));
                     float recoveredValue95 = (float)(recoveredValue91);
                     float recoveredValue96 = (recoveredValue95 * 2.5399999618530273F);
                     int recoveredValue97 = (int)(recoveredValue96);
                     this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue97));
                     
                     break joinrecoveredValue86;
                  }
                  }
                  
                  break joinrecoveredValue82;
               } else {
                  int recoveredValue100 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(8));
                  this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue100));
                  int recoveredValue101 = this.spr_u2103__u25A5_((byte[])(recoveredValue1), (int)(10));
                  this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue101));
                  
                  break joinrecoveredValue82;
               }
            }
            }
            int recoveredValue103 = (recoveredValue7 - 14);
            this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue103));
            continue looprecoveredValue2;
         }
      }
   }

   private boolean spr_u2546__u25A5_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[4];
      recoveredValue0[0] = (byte)(70);
      recoveredValue0[1] = (byte)(56);
      recoveredValue0[2] = (byte)(55);
      recoveredValue0[3] = (byte)(97);
      byte[] recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = new byte[4];
      recoveredValue2[0] = (byte)(70);
      recoveredValue2[1] = (byte)(56);
      recoveredValue2[2] = (byte)(57);
      recoveredValue2[3] = (byte)(97);
      byte[] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = new byte[11];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = this.spr_u2102__u00AC_((byte[])(recoveredValue5));
      if (!(recoveredValue6 == 11)) {
         return ((0 & 1) != 0);
      }
      boolean recoveredValue7 = this.spr_u2020__u25A4_((byte[])(recoveredValue5), (int)(0), (byte[])(recoveredValue3), (int)(0), (int)(4));
      if ((recoveredValue7 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 1;
         int recoveredValue8 = this.spr_u2528__u25A4_((byte[])(recoveredValue5), (int)(4));
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue8;
         int recoveredValue9 = this.spr_u2528__u25A4_((byte[])(recoveredValue5), (int)(6));
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue9;
         byte recoveredValue10 = recoveredValue5[8];
         int recoveredValue11 = (recoveredValue10 & 255);
         int recoveredValue12 = recoveredValue11;
         int recoveredValue13 = (recoveredValue11 >> 4);
         int recoveredValue14 = (recoveredValue13 & 7);
         int recoveredValue15 = (recoveredValue14 + 1);
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue15;
         int recoveredValue16 = (recoveredValue12 & 2);
         int recoveredValue20;
         joinrecoveredValue17: {
   if (recoveredValue16 == 0) {
            recoveredValue20 = (int)(0);
            break joinrecoveredValue17;
         } else {
            recoveredValue20 = (int)(1);
            break joinrecoveredValue17;
         }
         }
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u00A7_ = ((recoveredValue20 & 1) != 0);
         boolean recoveredValue21 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2013_;
         if (!((recoveredValue21 ? 1 : 0) != 0)) {
            return ((1 & 1) != 0);
         }
         int recoveredValue22 = (recoveredValue12 & 128);
         joinrecoveredValue23: {
   if (recoveredValue22 == 0) {
            
            break joinrecoveredValue23;
         } else {
            int recoveredValue25 = (recoveredValue12 & 7);
            int recoveredValue26 = (recoveredValue25 + 1);
            int recoveredValue27 = (1 << recoveredValue26);
            int recoveredValue28 = (recoveredValue27 * 3);
            int recoveredValue29 = recoveredValue28;
            this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue29));
            
            break joinrecoveredValue23;
         }
         }
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_ = 0;
         int recoveredValue31 = (int)(recoveredValue12);
         looprecoveredValue32: while (true) {
            int recoveredValue33 = this.spr_u00A7_();
            int recoveredValue34 = recoveredValue33;
            switch (recoveredValue33) {
               case 33: {
               com.spire.presentation.packages.sprpdga recoveredValue35 = (com.spire.presentation.packages.sprpdga)(this);
               looprecoveredValue36: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprpdga recoveredValue37 = (com.spire.presentation.packages.sprpdga)(recoveredValue35);
                     recoveredValue35 = recoveredValue37;
                     continue looprecoveredValue36;
                  } else {
                     int recoveredValue38 = recoveredValue35.spr_u00A7_();
                     int recoveredValue39 = recoveredValue38;
                     boolean recoveredValue40 = ((com.spire.presentation.packages.sprpdga)(recoveredValue35)).spr_u201D_;
                     if ((recoveredValue40 ? 1 : 0) == 0) {
                        looprecoveredValue41: while (true) {
                           int recoveredValue42 = this.spr_u00A7_();
                           int recoveredValue43 = recoveredValue42;
                           if (recoveredValue42 <= 0) {
                              if (!(recoveredValue43 != -1)) {
                                 return ((0 & 1) != 0);
                              }
                              if (recoveredValue43 > 0) {
                                 continue looprecoveredValue41;
                              } else {
                                 if (recoveredValue34 != 59) {
                                    int recoveredValue44 = (int)(recoveredValue31);
                                    recoveredValue31 = recoveredValue44;
                                    continue looprecoveredValue32;
                                 } else {
                                    return ((1 & 1) != 0);
                                 }
                              }
                           } else {
                              this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue43));
                              if (recoveredValue43 > 0) {
                                 continue looprecoveredValue41;
                              } else {
                                 if (recoveredValue34 != 59) {
                                    int recoveredValue45 = (int)(recoveredValue31);
                                    recoveredValue31 = recoveredValue45;
                                    continue looprecoveredValue32;
                                 } else {
                                    return ((1 & 1) != 0);
                                 }
                              }
                           }
                        }
                     } else {
                        if (recoveredValue39 != 254) {
                           looprecoveredValue46: while (true) {
                              int recoveredValue47 = this.spr_u00A7_();
                              int recoveredValue48 = recoveredValue47;
                              if (recoveredValue47 <= 0) {
                                 if (!(recoveredValue48 != -1)) {
                                    return ((0 & 1) != 0);
                                 }
                                 if (recoveredValue48 > 0) {
                                    continue looprecoveredValue46;
                                 } else {
                                    if (recoveredValue34 != 59) {
                                       int recoveredValue49 = (int)(recoveredValue31);
                                       recoveredValue31 = recoveredValue49;
                                       continue looprecoveredValue32;
                                    } else {
                                       return ((1 & 1) != 0);
                                    }
                                 }
                              } else {
                                 this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue48));
                                 if (recoveredValue48 > 0) {
                                    continue looprecoveredValue46;
                                 } else {
                                    if (recoveredValue34 != 59) {
                                       int recoveredValue50 = (int)(recoveredValue31);
                                       recoveredValue31 = recoveredValue50;
                                       continue looprecoveredValue32;
                                    } else {
                                       return ((1 & 1) != 0);
                                    }
                                 }
                              }
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue52 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue53 = recoveredValue52;
                           looprecoveredValue54: while (true) {
                              int recoveredValue55 = this.spr_u00A7_();
                              int recoveredValue56 = recoveredValue55;
                              if (!(recoveredValue55 != -1)) {
                                 return ((0 & 1) != 0);
                              }
                              if (recoveredValue56 <= 0) {
                                 if (recoveredValue56 > 0) {
                                    continue looprecoveredValue54;
                                 } else {
                                    if (recoveredValue34 != 59) {
                                       int recoveredValue57 = (int)(recoveredValue31);
                                       recoveredValue31 = recoveredValue57;
                                       continue looprecoveredValue32;
                                    } else {
                                       return ((1 & 1) != 0);
                                    }
                                 }
                              } else {
                                 int recoveredValue58 = 0;
                                 int recoveredValue59 = (int)(recoveredValue58);
                                 int recoveredValue60 = (int)(0);
                                 looprecoveredValue61: while (true) {
                                    if (recoveredValue60 >= recoveredValue56) {
                                       if (recoveredValue56 > 0) {
                                          continue looprecoveredValue54;
                                       } else {
                                          if (recoveredValue34 != 59) {
                                             int recoveredValue62 = (int)(recoveredValue31);
                                             recoveredValue31 = recoveredValue62;
                                             continue looprecoveredValue32;
                                          } else {
                                             return ((1 & 1) != 0);
                                          }
                                       }
                                    } else {
                                       int recoveredValue63 = this.spr_u00A7_();
                                       int recoveredValue64 = recoveredValue63;
                                       if (!(recoveredValue63 != -1)) {
                                          return ((0 & 1) != 0);
                                       }
                                       int recoveredValue65 = recoveredValue59 + (1);
                                       char recoveredValue66 = (char)(recoveredValue64);
                                       java.lang.StringBuilder recoveredValue67 = ((java.lang.StringBuilder)(recoveredValue53)).append((char)(recoveredValue66));
                                       int recoveredValue68 = (int)(recoveredValue65);
                                       int recoveredValue69 = (int)(recoveredValue65);
                                       recoveredValue59 = recoveredValue68;
                                       recoveredValue60 = recoveredValue69;
                                       continue looprecoveredValue61;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
               }
               case 44: {
               int recoveredValue70 = this.spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(0), (int)(9));
               if (!(recoveredValue70 == 9)) {
                  return ((0 & 1) != 0);
               }
               byte recoveredValue71 = recoveredValue5[8];
               int recoveredValue72 = (recoveredValue71 & 255);
               int recoveredValue73 = recoveredValue72;
               int recoveredValue74 = (recoveredValue72 & 7);
               int recoveredValue75 = (recoveredValue74 + 1);
               int recoveredValue76 = recoveredValue75;
               int recoveredValue77 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
               joinrecoveredValue78: {
         if (recoveredValue75 <= recoveredValue77) {
                  
                  break joinrecoveredValue78;
               } else {
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue76;
                  
                  break joinrecoveredValue78;
               }
               }
               int recoveredValue81 = (recoveredValue73 & 128);
               joinrecoveredValue82: {
         if (recoveredValue81 == 0) {
                  
                  break joinrecoveredValue82;
               } else {
                  int recoveredValue84 = (1 << recoveredValue76);
                  int recoveredValue85 = (recoveredValue84 * 3);
                  this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue85));
                  
                  break joinrecoveredValue82;
               }
               }
               this.spr_u2579__u2046__uFEFF__u2014_((int)(1));
               looprecoveredValue87: while (true) {
                  int recoveredValue88 = this.spr_u00A7_();
                  int recoveredValue89 = recoveredValue88;
                  if (recoveredValue88 <= 0) {
                     if (!(recoveredValue89 != -1)) {
                        return ((0 & 1) != 0);
                     }
                     if (recoveredValue89 > 0) {
                        continue looprecoveredValue87;
                     } else {
                        int recoveredValue90 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_;
                        int recoveredValue91 = (recoveredValue90 + 1);
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_ = recoveredValue91;
                        if (recoveredValue34 != 59) {
                           int recoveredValue92 = (int)(recoveredValue73);
                           recoveredValue31 = recoveredValue92;
                           continue looprecoveredValue32;
                        } else {
                           return ((1 & 1) != 0);
                        }
                     }
                  } else {
                     this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue89));
                     if (recoveredValue89 > 0) {
                        continue looprecoveredValue87;
                     } else {
                        int recoveredValue93 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_;
                        int recoveredValue94 = (recoveredValue93 + 1);
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_ = recoveredValue94;
                        if (recoveredValue34 != 59) {
                           int recoveredValue95 = (int)(recoveredValue73);
                           recoveredValue31 = recoveredValue95;
                           continue looprecoveredValue32;
                        } else {
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               }
               }
               case 59: {
               if (recoveredValue34 != 59) {
                  int recoveredValue96 = (int)(recoveredValue31);
                  recoveredValue31 = recoveredValue96;
                  continue looprecoveredValue32;
               } else {
                  return ((1 & 1) != 0);
               }
               }
               default: {
               return ((0 & 1) != 0);
               }
            }
         }
      } else {
         boolean recoveredValue97 = this.spr_u2020__u25A4_((byte[])(recoveredValue5), (int)(0), (byte[])(recoveredValue1), (int)(0), (int)(4));
         if (!((recoveredValue97 ? 1 : 0) != 0)) {
            return ((0 & 1) != 0);
         }
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 1;
         int recoveredValue98 = this.spr_u2528__u25A4_((byte[])(recoveredValue5), (int)(4));
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue98;
         int recoveredValue99 = this.spr_u2528__u25A4_((byte[])(recoveredValue5), (int)(6));
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue99;
         byte recoveredValue100 = recoveredValue5[8];
         int recoveredValue101 = (recoveredValue100 & 255);
         int recoveredValue102 = recoveredValue101;
         int recoveredValue103 = (recoveredValue101 >> 4);
         int recoveredValue104 = (recoveredValue103 & 7);
         int recoveredValue105 = (recoveredValue104 + 1);
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue105;
         int recoveredValue106 = (recoveredValue102 & 2);
         int recoveredValue110;
         joinrecoveredValue107: {
   if (recoveredValue106 == 0) {
            recoveredValue110 = (int)(0);
            break joinrecoveredValue107;
         } else {
            recoveredValue110 = (int)(1);
            break joinrecoveredValue107;
         }
         }
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u00A7_ = ((recoveredValue110 & 1) != 0);
         boolean recoveredValue111 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u2013_;
         if (!((recoveredValue111 ? 1 : 0) != 0)) {
            return ((1 & 1) != 0);
         }
         int recoveredValue112 = (recoveredValue102 & 128);
         joinrecoveredValue113: {
   if (recoveredValue112 == 0) {
            
            break joinrecoveredValue113;
         } else {
            int recoveredValue115 = (recoveredValue102 & 7);
            int recoveredValue116 = (recoveredValue115 + 1);
            int recoveredValue117 = (1 << recoveredValue116);
            int recoveredValue118 = (recoveredValue117 * 3);
            int recoveredValue119 = recoveredValue118;
            this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue119));
            
            break joinrecoveredValue113;
         }
         }
         ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_ = 0;
         int recoveredValue121 = (int)(recoveredValue102);
         looprecoveredValue122: while (true) {
            int recoveredValue123 = this.spr_u00A7_();
            int recoveredValue124 = recoveredValue123;
            switch (recoveredValue123) {
               case 33: {
               com.spire.presentation.packages.sprpdga recoveredValue125 = (com.spire.presentation.packages.sprpdga)(this);
               looprecoveredValue126: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprpdga recoveredValue127 = (com.spire.presentation.packages.sprpdga)(recoveredValue125);
                     recoveredValue125 = recoveredValue127;
                     continue looprecoveredValue126;
                  } else {
                     int recoveredValue128 = recoveredValue125.spr_u00A7_();
                     int recoveredValue129 = recoveredValue128;
                     boolean recoveredValue130 = ((com.spire.presentation.packages.sprpdga)(recoveredValue125)).spr_u201D_;
                     if ((recoveredValue130 ? 1 : 0) == 0) {
                        looprecoveredValue131: while (true) {
                           int recoveredValue132 = this.spr_u00A7_();
                           int recoveredValue133 = recoveredValue132;
                           if (recoveredValue132 <= 0) {
                              if (!(recoveredValue133 != -1)) {
                                 return ((0 & 1) != 0);
                              }
                              if (recoveredValue133 > 0) {
                                 continue looprecoveredValue131;
                              } else {
                                 if (recoveredValue124 != 59) {
                                    int recoveredValue134 = (int)(recoveredValue121);
                                    recoveredValue121 = recoveredValue134;
                                    continue looprecoveredValue122;
                                 } else {
                                    return ((1 & 1) != 0);
                                 }
                              }
                           } else {
                              this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue133));
                              if (recoveredValue133 > 0) {
                                 continue looprecoveredValue131;
                              } else {
                                 if (recoveredValue124 != 59) {
                                    int recoveredValue135 = (int)(recoveredValue121);
                                    recoveredValue121 = recoveredValue135;
                                    continue looprecoveredValue122;
                                 } else {
                                    return ((1 & 1) != 0);
                                 }
                              }
                           }
                        }
                     } else {
                        if (recoveredValue129 != 254) {
                           looprecoveredValue136: while (true) {
                              int recoveredValue137 = this.spr_u00A7_();
                              int recoveredValue138 = recoveredValue137;
                              if (recoveredValue137 <= 0) {
                                 if (!(recoveredValue138 != -1)) {
                                    return ((0 & 1) != 0);
                                 }
                                 if (recoveredValue138 > 0) {
                                    continue looprecoveredValue136;
                                 } else {
                                    if (recoveredValue124 != 59) {
                                       int recoveredValue139 = (int)(recoveredValue121);
                                       recoveredValue121 = recoveredValue139;
                                       continue looprecoveredValue122;
                                    } else {
                                       return ((1 & 1) != 0);
                                    }
                                 }
                              } else {
                                 this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue138));
                                 if (recoveredValue138 > 0) {
                                    continue looprecoveredValue136;
                                 } else {
                                    if (recoveredValue124 != 59) {
                                       int recoveredValue140 = (int)(recoveredValue121);
                                       recoveredValue121 = recoveredValue140;
                                       continue looprecoveredValue122;
                                    } else {
                                       return ((1 & 1) != 0);
                                    }
                                 }
                              }
                           }
                        } else {
                           java.lang.StringBuilder recoveredValue142 = new java.lang.StringBuilder();
                           java.lang.StringBuilder recoveredValue143 = recoveredValue142;
                           looprecoveredValue144: while (true) {
                              int recoveredValue145 = this.spr_u00A7_();
                              int recoveredValue146 = recoveredValue145;
                              if (!(recoveredValue145 != -1)) {
                                 return ((0 & 1) != 0);
                              }
                              if (recoveredValue146 <= 0) {
                                 if (recoveredValue146 > 0) {
                                    continue looprecoveredValue144;
                                 } else {
                                    if (recoveredValue124 != 59) {
                                       int recoveredValue147 = (int)(recoveredValue121);
                                       recoveredValue121 = recoveredValue147;
                                       continue looprecoveredValue122;
                                    } else {
                                       return ((1 & 1) != 0);
                                    }
                                 }
                              } else {
                                 int recoveredValue148 = 0;
                                 int recoveredValue149 = (int)(recoveredValue148);
                                 int recoveredValue150 = (int)(0);
                                 looprecoveredValue151: while (true) {
                                    if (recoveredValue150 >= recoveredValue146) {
                                       if (recoveredValue146 > 0) {
                                          continue looprecoveredValue144;
                                       } else {
                                          if (recoveredValue124 != 59) {
                                             int recoveredValue152 = (int)(recoveredValue121);
                                             recoveredValue121 = recoveredValue152;
                                             continue looprecoveredValue122;
                                          } else {
                                             return ((1 & 1) != 0);
                                          }
                                       }
                                    } else {
                                       int recoveredValue153 = this.spr_u00A7_();
                                       int recoveredValue154 = recoveredValue153;
                                       if (!(recoveredValue153 != -1)) {
                                          return ((0 & 1) != 0);
                                       }
                                       int recoveredValue155 = recoveredValue149 + (1);
                                       char recoveredValue156 = (char)(recoveredValue154);
                                       java.lang.StringBuilder recoveredValue157 = ((java.lang.StringBuilder)(recoveredValue143)).append((char)(recoveredValue156));
                                       int recoveredValue158 = (int)(recoveredValue155);
                                       int recoveredValue159 = (int)(recoveredValue155);
                                       recoveredValue149 = recoveredValue158;
                                       recoveredValue150 = recoveredValue159;
                                       continue looprecoveredValue151;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
               }
               case 44: {
               int recoveredValue160 = this.spr_u2586__u00AC_((byte[])(recoveredValue5), (int)(0), (int)(9));
               if (!(recoveredValue160 == 9)) {
                  return ((0 & 1) != 0);
               }
               byte recoveredValue161 = recoveredValue5[8];
               int recoveredValue162 = (recoveredValue161 & 255);
               int recoveredValue163 = recoveredValue162;
               int recoveredValue164 = (recoveredValue162 & 7);
               int recoveredValue165 = (recoveredValue164 + 1);
               int recoveredValue166 = recoveredValue165;
               int recoveredValue167 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_;
               joinrecoveredValue168: {
         if (recoveredValue165 <= recoveredValue167) {
                  
                  break joinrecoveredValue168;
               } else {
                  ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue166;
                  
                  break joinrecoveredValue168;
               }
               }
               int recoveredValue171 = (recoveredValue163 & 128);
               joinrecoveredValue172: {
         if (recoveredValue171 == 0) {
                  
                  break joinrecoveredValue172;
               } else {
                  int recoveredValue174 = (1 << recoveredValue166);
                  int recoveredValue175 = (recoveredValue174 * 3);
                  this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue175));
                  
                  break joinrecoveredValue172;
               }
               }
               this.spr_u2579__u2046__uFEFF__u2014_((int)(1));
               looprecoveredValue177: while (true) {
                  int recoveredValue178 = this.spr_u00A7_();
                  int recoveredValue179 = recoveredValue178;
                  if (recoveredValue178 <= 0) {
                     if (!(recoveredValue179 != -1)) {
                        return ((0 & 1) != 0);
                     }
                     if (recoveredValue179 > 0) {
                        continue looprecoveredValue177;
                     } else {
                        int recoveredValue180 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_;
                        int recoveredValue181 = (recoveredValue180 + 1);
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_ = recoveredValue181;
                        if (recoveredValue124 != 59) {
                           int recoveredValue182 = (int)(recoveredValue163);
                           recoveredValue121 = recoveredValue182;
                           continue looprecoveredValue122;
                        } else {
                           return ((1 & 1) != 0);
                        }
                     }
                  } else {
                     this.spr_u2579__u2046__uFEFF__u2014_((int)(recoveredValue179));
                     if (recoveredValue179 > 0) {
                        continue looprecoveredValue177;
                     } else {
                        int recoveredValue183 = ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_;
                        int recoveredValue184 = (recoveredValue183 + 1);
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u00B6_ = recoveredValue184;
                        if (recoveredValue124 != 59) {
                           int recoveredValue185 = (int)(recoveredValue163);
                           recoveredValue121 = recoveredValue185;
                           continue looprecoveredValue122;
                        } else {
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               }
               }
               case 59: {
               if (recoveredValue124 != 59) {
                  int recoveredValue186 = (int)(recoveredValue121);
                  recoveredValue121 = recoveredValue186;
                  continue looprecoveredValue122;
               } else {
                  return ((1 & 1) != 0);
               }
               }
               default: {
               return ((0 & 1) != 0);
               }
            }
         }
      }
   }

   private boolean spr_u21A0__u2046__uFEFF__u2014_() throws java.io.IOException {
      byte[] recoveredValue0 = new byte[64];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = this.spr_u2102__u00AC_((byte[])(recoveredValue1));
      int recoveredValue3 = recoveredValue1.length;
      if (!(recoveredValue2 == recoveredValue3)) {
         return ((0 & 1) != 0);
      }
      byte recoveredValue4 = recoveredValue1[0];
      if (!(recoveredValue4 == 1)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue5 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(2));
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(4));
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(6));
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(8));
      int recoveredValue12 = recoveredValue11;
      if (recoveredValue6 < 0) {
         return ((0 & 1) != 0);
      } else {
         if (recoveredValue10 < recoveredValue6) {
            return ((0 & 1) != 0);
         } else {
            if (recoveredValue8 < 0) {
               return ((0 & 1) != 0);
            } else {
               if (!(recoveredValue12 >= recoveredValue8)) {
                  return ((0 & 1) != 0);
               }
               int recoveredValue13 = (recoveredValue10 - recoveredValue6);
               int recoveredValue14 = (recoveredValue13 + 1);
               ((com.spire.presentation.packages.sprpdga)(this)).spr_u2122_ = recoveredValue14;
               int recoveredValue15 = (recoveredValue12 - recoveredValue8);
               int recoveredValue16 = (recoveredValue15 + 1);
               ((com.spire.presentation.packages.sprpdga)(this)).spr_u2243_ = recoveredValue16;
               byte recoveredValue17 = recoveredValue1[1];
               byte recoveredValue18 = recoveredValue17;
               byte recoveredValue19 = recoveredValue1[63];
               byte recoveredValue20 = recoveredValue19;
               if (recoveredValue19 != 1) {
                  if (recoveredValue20 != 3) {
                     return ((0 & 1) != 0);
                  } else {
                     if (recoveredValue18 != 8) {
                        return ((0 & 1) != 0);
                     } else {
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = 24;
                        int recoveredValue21 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                        this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue21));
                        int recoveredValue22 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                        this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue22));
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 4;
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  if (recoveredValue18 == 1) {
                     ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue18;
                     int recoveredValue23 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                     this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue23));
                     int recoveredValue24 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                     this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue24));
                     ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 4;
                     return ((1 & 1) != 0);
                  } else {
                     if (recoveredValue18 == 2) {
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue18;
                        int recoveredValue25 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                        this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue25));
                        int recoveredValue26 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                        this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue26));
                        ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 4;
                        return ((1 & 1) != 0);
                     } else {
                        if (recoveredValue18 == 4) {
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue18;
                           int recoveredValue27 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                           this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue27));
                           int recoveredValue28 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                           this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue28));
                           ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 4;
                           return ((1 & 1) != 0);
                        } else {
                           if (recoveredValue18 != 8) {
                              if (recoveredValue20 != 3) {
                                 return ((0 & 1) != 0);
                              } else {
                                 if (recoveredValue18 != 8) {
                                    return ((0 & 1) != 0);
                                 } else {
                                    ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = 24;
                                    int recoveredValue29 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                                    this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue29));
                                    int recoveredValue30 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                                    this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue30));
                                    ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 4;
                                    return ((1 & 1) != 0);
                                 }
                              }
                           } else {
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u203C_ = recoveredValue18;
                              int recoveredValue31 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                              this.spr_u2580__u2020__uFEFF__u2014_((int)(recoveredValue31));
                              int recoveredValue32 = this.spr_u2528__u25A4_((byte[])(recoveredValue1), (int)(10));
                              this.spr_u25CD__u2046__uFEFF__u2014_((int)(recoveredValue32));
                              ((com.spire.presentation.packages.sprpdga)(this)).spr_u2031_ = 4;
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
