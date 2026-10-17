package com.spire.presentation.packages;


import com.spire.presentation.packages.sprheea;
import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.awt.image.Raster;
import java.awt.image.RenderedImage;
import java.io.IOException;
import javax.imageio.stream.ImageOutputStream;

public class sprgmea {
   private static final int[] spr_u2031_;

   public static int spr_u215B__u00AC__uFEFF__u2014_/* $VF was: spr⅛¬﻿— */(byte i) {
      return spr_u2031_[i & 0xFF];
   }

   public static int spr_uFE3C__u00A9__uFEFF__u2014_/* $VF was: spr︼©﻿— */(int i) {
      return spr_u250B__u00A9__uFEFF__u2014_/* $VF was: spr┋©﻿— */(i, 4);
   }

   public static void spr_u2512__u00A9__uFEFF__u2014_/* $VF was: spr┒©﻿— */(RenderedImage renderedimage, int i, int j, ImageOutputStream imageoutputstream) throws IOException {
      spr_u2158__u00AC__uFEFF__u2014_/* $VF was: spr⅘¬﻿— */((BufferedImage)renderedimage, i, j, imageoutputstream, true);
   }

   public static int spr_u2506__u00AC__uFEFF__u2014_/* $VF was: spr┆¬﻿— */(int i, int j, int k) {
      int l = 0;
      int i1;
      switch (k) {
         case 1:

            i1 = spr_uFE3C__u00AC__uFEFF__u2014_/* $VF was: spr︼¬﻿— */(i);
            break;
         case 4:
            i1 = spr_uFE3C__u00A9__uFEFF__u2014_/* $VF was: spr︼©﻿— */(i);
            break;
         case 8:
            i1 = spr_u21A1__u00AC__uFEFF__u2014_/* $VF was: spr↡¬﻿— */(i);
            break;
         case 24:
            i1 = spr_u224C__u00A9__uFEFF__u2014_/* $VF was: spr≌©﻿— */(i);
            break;
         case 32:
            l = i * 4;
         default:
            i1 = l;
      }

      return i1 * j;
   }

   public static void spr_u2505__u00AC__uFEFF__u2014_/* $VF was: spr┅¬﻿— */(IndexColorModel indexcolormodel, ImageOutputStream imageoutputstream) throws IOException {
      int i = indexcolormodel.getMapSize();

      int j;
      for (int k1 = j = 0; k1 < i; k1 = j) {
         int k;
         int l = (k = indexcolormodel.getRGB(j)) >> 16 & 0xFF;
         int i1 = k >> 8 & 0xFF;
         int j1 = k & 0xFF;
         imageoutputstream.writeByte(j1);
         j++;
         imageoutputstream.writeByte(i1);
         imageoutputstream.writeByte(l);
         imageoutputstream.writeByte(0);
      }

      imageoutputstream.flush();
   }

   static {
      int[] aint = new int[256];
      boolean flag = true;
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
      spr_u2031_ = aint;
   }

   public static void spr_u2547__u00AC__uFEFF__u2014_/* $VF was: spr╇¬﻿— */(Raster raster, ImageOutputStream imageoutputstream) throws IOException {
      int i = raster.getWidth();
      int j = raster.getHeight();
      int k = spr_u21A1__u00AC__uFEFF__u2014_/* $VF was: spr↡¬﻿— */(i);

      int l;
      for (int l1 = l = j - 1; l1 >= 0; l1 = --l) {
         int i1;
         for (int j1 = i1 = 0; j1 < i; j1 = i1) {
            imageoutputstream.writeByte(raster.getSample(i1++, l, 0));
         }

         for (int k1 = i1 = i; k1 < k; k1 = i1) {
            i1++;
            imageoutputstream.writeByte(0);
         }
      }

      imageoutputstream.flush();
   }

   public static int spr_u250B__u00A9__uFEFF__u2014_/* $VF was: spr┋©﻿— */(int i, int j) {
      int k = i * j / 32;
      int l = i * j % 32;
      return k * 4 + (l > 0 ? 4 : 0);
   }

   public static void spr_u2580__u00AC__uFEFF__u2014_/* $VF was: spr▀¬﻿— */(Raster raster, Raster raster1, ImageOutputStream imageoutputstream) throws IOException {
      int i = raster.getWidth();

      int j;
      int k;
      for (int l1 = j = raster.getHeight() - 1; l1 >= 0; l1 = --j) {
         for (int k1 = k = 0; k1 < i; k1 = k) {
            int l = raster.getSample(k, j, 0);
            int i1 = raster.getSample(k, j, 1);
            int j1 = raster.getSample(k, j, 2);
            int i2 = raster1.getSample(k, j, 0);
            imageoutputstream.writeByte(j1);
            k++;
            imageoutputstream.writeByte(i1);
            imageoutputstream.writeByte(l);
            imageoutputstream.writeByte(i2);
         }
      }

      imageoutputstream.flush();
   }

   public static void spr_u2026__u00A9__uFEFF__u2014_/* $VF was: spr…©﻿— */(Raster raster, ImageOutputStream imageoutputstream) throws IOException {
      int i = raster.getWidth();
      int j = raster.getHeight();
      int k;
      byte[] abyte1 = new byte[k = spr_uFE3C__u00A9__uFEFF__u2014_/* $VF was: spr︼©﻿— */(i)];
      byte b0 = 1;
      byte[] abyte = abyte1;

      int l;
      for (int i2 = l = j - 1; i2 >= 0; i2 = l) {
         int i1;
         for (int j2 = i1 = 0; j2 < k; j2 = i1) {
            abyte[i1++] = 0;
         }

         for (int k2 = i1 = 0; k2 < i; k2 = i1) {
            int j1 = i1 / 2;
            int k1 = i1 % 2;
            int l1 = raster.getSample(i1, l, 0);
            b0 = (byte)(abyte[j1] | l1 << (1 - k1) * 4);
            i1++;
            abyte[j1] = b0;
         }

         l--;
         imageoutputstream.write(abyte);
      }

      imageoutputstream.flush();
   }

   public static void spr_u2527__u00AC__uFEFF__u2014_/* $VF was: spr┧¬﻿— */(Raster raster, ImageOutputStream imageoutputstream) throws IOException {
      int i = raster.getWidth();
      int j = raster.getHeight();
      int k = spr_u224C__u00A9__uFEFF__u2014_/* $VF was: spr≌©﻿— */(i);

      int l;
      for (int k2 = l = j - 1; k2 >= 0; k2 = --l) {
         int i1;
         for (int i2 = i1 = 0; i2 < i; i2 = i1) {
            int j1 = raster.getSample(i1, l, 0);
            int k1 = raster.getSample(i1, l, 1);
            int l1 = raster.getSample(i1, l, 2);
            i1++;
            imageoutputstream.writeByte(l1);
            imageoutputstream.writeByte(k1);
            imageoutputstream.writeByte(j1);
         }

         for (int j2 = i1 = i * 3; j2 < k; j2 = i1) {
            i1++;
            imageoutputstream.writeByte(0);
         }
      }

      imageoutputstream.flush();
   }

   public static sprheea spr_u2582__u00AC__uFEFF__u2014_/* $VF was: spr▂¬﻿— */(BufferedImage bufferedimage, int i, int j) {
      return spr_u2592__u00AC__uFEFF__u2014_/* $VF was: spr▒¬﻿— */(bufferedimage, i, j, false);
   }

   public static void spr_u322E__u20DE__u00AC__uFEFF__u2014_/* $VF was: spr㈮⃞¬﻿— */(int i, int j, ImageOutputStream imageoutputstream) throws IOException {
      imageoutputstream.writeByte(66);
      imageoutputstream.writeByte(77);
      imageoutputstream.writeInt(i);
      imageoutputstream.writeInt(0);
      imageoutputstream.writeInt(j);
   }

   public static void spr_u232D__u00AC__uFEFF__u2014_/* $VF was: spr⌭¬﻿— */(Raster raster, ImageOutputStream imageoutputstream) throws IOException {
      int i;
      byte[] abyte1 = new byte[i = spr_uFE3C__u00AC__uFEFF__u2014_/* $VF was: spr︼¬﻿— */(raster.getWidth())];
      boolean flag = true;
      byte[] abyte = abyte1;

      int j;
      for (int l1 = j = raster.getHeight() - 1; l1 >= 0; l1 = j) {
         int k;
         for (int j1 = k = 0; j1 < i; j1 = k) {
            abyte[k++] = 0;
         }

         for (int k1 = k = 0; k1 < raster.getWidth(); k1 = ++k) {
            int l = k / 8;
            int i1 = k % 8;
            if (raster.getSample(k, j, 0) == 0) {
               abyte[l] = (byte)(abyte[l] & ~(1 << 7 - i1));
            } else {
               abyte[l] = (byte)(abyte[l] | 1 << 7 - i1);
            }
         }

         j--;
         imageoutputstream.write(abyte);
      }

      imageoutputstream.flush();
   }

   public static int spr_u224C__u00A9__uFEFF__u2014_/* $VF was: spr≌©﻿— */(int i) {
      return spr_u250B__u00A9__uFEFF__u2014_/* $VF was: spr┋©﻿— */(i, 24);
   }

   public static void spr_u250E__u00A9__uFEFF__u2014_/* $VF was: spr┎©﻿— */(Raster raster, Raster raster1, ImageOutputStream imageoutputstream) throws IOException {
      int i = raster.getWidth();

      int j;
      int k;
      for (int i3 = j = raster.getHeight() - 1; i3 >= 0; i3 = --j) {
         for (int l2 = k = 0; l2 < i; l2 = k) {
            int l = raster.getSample(k, j, 0);
            int i1 = raster.getSample(k, j, 1);
            int j1 = raster.getSample(k, j, 2);
            int k1 = raster1.getSample(k, j, 0);
            int l1 = spr_u215B__u00AC__uFEFF__u2014_/* $VF was: spr⅛¬﻿— */((byte)j1);
            int i2 = spr_u215B__u00AC__uFEFF__u2014_/* $VF was: spr⅛¬﻿— */((byte)i1);
            int j2 = spr_u215B__u00AC__uFEFF__u2014_/* $VF was: spr⅛¬﻿— */((byte)l);
            int k2;
            int j3 = k2 = spr_u215B__u00AC__uFEFF__u2014_/* $VF was: spr⅛¬﻿— */((byte)k1);
            imageoutputstream.writeByte(l1 & 0xFF);
            imageoutputstream.writeByte(l1 >> 8 & 0xFF);
            imageoutputstream.writeByte(i2 & 0xFF);
            imageoutputstream.writeByte(i2 >> 8 & 0xFF);
            imageoutputstream.writeByte(j2 & 0xFF);
            imageoutputstream.writeByte(j2 >> 8 & 0xFF);
            imageoutputstream.writeByte(k2 & 0xFF);
            j3 >>= 8;
            k++;
            imageoutputstream.writeByte(j3 & 0xFF);
         }
      }
   }

   public static int spr_u21A1__u00AC__uFEFF__u2014_/* $VF was: spr↡¬﻿— */(int i) {
      return spr_u250B__u00A9__uFEFF__u2014_/* $VF was: spr┋©﻿— */(i, 8);
   }

   public static sprheea spr_u2592__u00AC__uFEFF__u2014_/* $VF was: spr▒¬﻿— */(BufferedImage bufferedimage, int i, int j, boolean k) {
      sprheea sprheea = new sprheea();
      sprheea.spr_u201D_ = sprheea.spr_u2019_ = 0;
      sprheea.spr_u2026_ = 0;
      sprheea.spr_u2020_ = bufferedimage.getHeight();
      sprheea.spr_u201C_ = bufferedimage.getWidth();
      sprheea.spr_u2022_ = k ? 64 : (short)bufferedimage.getColorModel().getPixelSize();
      sprheea.spr_u203C_ = 1 << (sprheea.spr_u2022_ >= 32 ? 24 : sprheea.spr_u2022_);
      sprheea.spr_u2031_ = 0;
      if (i != 0 && j != 0) {
         sprheea.spr_u00B6_ = Math.round(i / 25.4F * 1000.0F);
         sprheea.spr_u2018_ = Math.round(j / 25.4F * 1000.0F);
      }

      return sprheea;
   }

   public static int spr_uFE3C__u00AC__uFEFF__u2014_/* $VF was: spr︼¬﻿— */(int i) {
      return spr_u250B__u00A9__uFEFF__u2014_/* $VF was: spr┋©﻿— */(i, 1);
   }

   public static void spr_u233A__u00AC__uFEFF__u2014_/* $VF was: spr⌺¬﻿— */(RenderedImage renderedimage, int i, int j, ImageOutputStream imageoutputstream) throws IOException {
      spr_u2158__u00AC__uFEFF__u2014_/* $VF was: spr⅘¬﻿— */((BufferedImage)renderedimage, i, j, imageoutputstream, false);
   }

   private static /* synthetic */ void spr_u2158__u00AC__uFEFF__u2014_(BufferedImage arg0, int arg1, int arg2, ImageOutputStream arg3, boolean arg4) throws IOException {
        sprheea sprheea2 = sprgmea.spr_u2592__u00AC__uFEFF__u2014_(arg0, arg1, arg2, arg4);
        int n = 14 + sprheea2.spr_u00A9_;
        sprheea sprheea3 = sprheea2;
        int n2 = sprheea3.spr_u201C_ * 4;
        sprgmea.spr_u322E__u20DE__u00AC__uFEFF__u2014_(n + n2 * sprheea2.spr_u2020_, n, arg3);
        sprheea3.spr_u2543__u2013__uFEFF__u2014_(arg3);
        if (!arg4) {
            sprgmea.spr_u2580__u00AC__uFEFF__u2014_(arg0.getRaster(), arg0.getAlphaRaster(), arg3);
            return;
        }
        sprgmea.spr_u250E__u00A9__uFEFF__u2014_(arg0.getRaster(), arg0.getAlphaRaster(), arg3);
    }
}
