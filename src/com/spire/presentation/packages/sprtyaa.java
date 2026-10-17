package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprtyaa {
   private static sprosaa[] spr_u232D_;
   public static final char spr_u222E_ = '\u202d';
   private static char[] spr_u232C_;
   public static final char spr_u224B_ = '\u202e';
   private static final int spr_uFE34_ = 8;
   private static char[] spr_u2042_;
   public static final char spr_u2030_ = ' ';
   private static char[] spr_uFE3C_;
   private static sprjtaa[] spr_u2023_;
   private static int[] spr_u2013_;
   private static final byte spr_uFEFF__u2014_ = -128;
   private static sprvrx spr_u00AC_ = new sprvrx();
   private static final byte spr_uFE3B_ = 32;
   private static int[] spr_u203B_;
   private static int[] spr_u00A7_;
   private static final int spr_u2046_ = 2048;
   private static char[] spr_u2122_;
   private static final byte spr_u2021_ = 64;
   private static char[] spr_u2022_;
   public static final char spr_u00AE_ = '\u202c';
   private static final byte spr_u00A9_ = 31;
   private static char[] spr_u2019_;
   private static char[] spr_u00B6_;
   private static char[] spr_u201C_;
   private static short[] spr_u2018_;
   private static short[] spr_u2020_;
   private static Map<Character, String> spr_u2026_ = new HashMap<>();
   public static final char spr_u203C_ = '\u200d';
   private static sprvrx spr_u201D_ = new sprvrx();
   private static final int spr_u2031_ = 1024;

   public static void spr_u21A0__u25A5_/* $VF was: spr↠▥ */() {
      int i = spr_u2022_.length / 5;

      int a;
      for (int i3 = a = 0; i3 < 256; i3 = a) {
         spr_u2023_[a++] = null;
      }

      int ax;
      for (int k1 = a = 0; k1 < i; k1 = ++a) {
         for (int l1 = ax = 0; l1 < 5; l1 = ++ax) {
            char axx;
            if ((axx = spr_u2022_[a * 5 + ax]) != 0) {
               int k = (byte)(axx >> '\b' & 0xFF);
               if (spr_u2023_[k & 0xFF] == null) {
                  spr_u2023_[k & 0xFF] = new sprjtaa();
               }

               spr_u2023_[k & 0xFF].spr_u2031_[axx & 0xFF] = a;
            }
         }
      }

      i = spr_u201C_.length;

      for (int i2 = a = 0; i2 < i; i2 = a) {
         char c1;
         int i1 = (byte)((c1 = spr_u201C_[a]) >> '\b' & 0xFF);
         if (spr_u2023_[i1 & 0xFF] == null) {
            spr_u2023_[i1 & 0xFF] = new sprjtaa();
         }

         int k2 = c1 & 255;
         a++;
         spr_u2023_[i1 & 0xFF].spr_u203C_[k2] = true;
      }

      i = spr_u2042_.length;

      for (int j2 = a = 0; j2 < i; j2 = a) {
         char c2;
         int j1 = (byte)((c2 = spr_u2042_[a]) >> '\b' & 0xFF);
         if (spr_u2023_[j1 & 0xFF] == null) {
            spr_u2023_[j1 & 0xFF] = new sprjtaa();
         }

         int l2 = c2 & 255;
         a++;
         spr_u2023_[j1 & 0xFF].spr_u201D_[l2] = true;
      }
   }

   public static String spr_u2502__u25A5_/* $VF was: spr│▥ */(char[] achar, int i, byte[] abyte, int j) {
      int k = (abyte[j] & 255 & 1) != 0 ? 1 : 0;
      StringBuilder stringbuilder = new StringBuilder();
      int l = 0;
      int i1 = 0;

      while (l < i) {
         byte a;
         if (((a = abyte[j + l]) & 255 & 48) != 0) {
            byte b1;
            label116: {
               if (l - i1 > 0) {
                  if (k != 0) {
                     b1 = a;
                     sprjgga.spr_u2500__u2042__uFEFF__u2014_/* $VF was: spr─⁂﻿— */(achar, i1, l - i1);
                     stringbuilder.insert(0, achar, i1, l - i1);
                     break label116;
                  }

                  stringbuilder.append(achar, i1, l - i1);
               }

               b1 = a;
            }

            if ((b1 & 255 & 48) != 16) {
               l++;
            } else {
               i1 = l;
               int i2 = (a & 255 & 4) == 0 ? 1 : 0;

               while (((a = abyte[j + ++l]) & 255 & 16) != 0) {
               }

               String s = "";
               l++;
               int j1 = 1;
               if (achar[i1] == 1604) {
                  int k1 = i2 != 0 ? 1 : 0;
                  if (achar[i1 + 1] == 1570) {
                     s = new StringBuilder().insert(0, "").append((char)(65269 + k1)).toString();
                  }

                  if (achar[i1 + 1] == 1571) {
                     s = new StringBuilder().insert(0, "").append((char)(65271 + k1)).toString();
                  }

                  if (achar[i1 + 1] == 1573) {
                     s = new StringBuilder().insert(0, "").append((char)(65273 + k1)).toString();
                  }

                  if (achar[i1 + 1] == 1575) {
                     s = new StringBuilder().insert(0, "").append((char)(65275 + k1)).toString();
                  }

                  j1 = 2;
               }

               if (l - i1 - j1 > 1) {
                  s = new StringBuilder().insert(0, sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */(' ', l - i1 - j1 - 1)).append(s).toString();
               }

               StringBuilder stringbuilder1 = new StringBuilder();
               String s1;
               if (i2 != 0) {
                  stringbuilder1 = new StringBuilder();
                  s1 = s = stringbuilder1.insert(0, sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("―⁄"))
                     .append(s)
                     .append(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u2073"))
                     .toString();
               } else {
                  stringbuilder1 = new StringBuilder();
                  s1 = s = stringbuilder1.insert(0, sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u2067"))
                     .append(s)
                     .append(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u2073"))
                     .toString();
               }

               if (s1.length() > 0) {
                  if (k != 0) {
                     stringbuilder.insert(0, s);
                  } else {
                     sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, s);
                  }
               }
            }

            i1 = l;
         } else {
            char[] achar2 = new char[1];
            boolean flag = true;
            achar2[0] = achar[l];
            char[] ax = achar2;
            spr_u215D__u25A5_/* $VF was: spr⅝▥ */(ax, (byte)((a & 255) >> 2 & 3));
            achar[l] = ax[0];
            if (k != 0) {
               achar[l] = spr_u250B__u25A4_/* $VF was: spr┋▤ */(achar[l]);
            }

            l++;
         }
      }

      int j2;
      label104: {
         if (l - i1 > 0) {
            if (k != 0) {
               j2 = k;
               sprjgga.spr_u2500__u2042__uFEFF__u2014_/* $VF was: spr─⁂﻿— */(achar, i1, l - i1);
               stringbuilder.insert(0, achar, i1, l - i1);
               break label104;
            }

            stringbuilder.append(achar, i1, l - i1);
         }

         j2 = k;
      }

      int l1;
      if (j2 != 0 && stringbuilder.length() > 1) {
         for (int k2 = l1 = 0; k2 < stringbuilder.length(); k2 = ++l1) {
            if (spr_u250A__u25A4_/* $VF was: spr┊▤ */(stringbuilder.charAt(l1)) == sprosaa.spr_u201D_) {
               stringbuilder.insert(0, sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u2064"));
               sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u2073"));
               return stringbuilder.toString();
            }
         }
      }

      return stringbuilder.toString();
   }

   public static sprosaa spr_u252A__u25A5_/* $VF was: spr┪▥ */(sprnqaa sprnqaa) {
      return spr_u232D_[sprnqaa.spr_u2540_/* $VF was: spr╀ */()];
   }

   public static boolean spr_u250C__u25A5_/* $VF was: spr┌▥ */(char i) {
      return (spr_u203B_[i & 65535] & 65535 & 64) == 64;
   }

   public static boolean spr_u2511__u25A4_/* $VF was: spr┑▤ */(char i) {
      return spr_u00AC_.contains(Character.valueOf((char)i));
   }

   static {
      sprjtaa[] asprjtaa = new sprjtaa[256];
      int j5 = 1;
      spr_u2023_ = asprjtaa;
      int[] aint = new int[65536];
      j5 = 1;
      spr_u203B_ = aint;
      char[] achar = new char[65536];
      j5 = 1;
      spr_u2019_ = achar;
      spr_u2026_.put('\ud870', sprrgq.spr_u2156__u201C_/* $VF was: spr⅖“ */("爐"));
      spr_u2026_.put('\udf17', sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("呗"));
      sprosaa[] asprosaa = new sprosaa[19];
      j5 = 1;
      asprosaa[0] = sprosaa.spr_u2031_;
      asprosaa[1] = sprosaa.spr_u2031_;
      asprosaa[2] = sprosaa.spr_u2031_;
      asprosaa[3] = sprosaa.spr_u201D_;
      asprosaa[4] = sprosaa.spr_u201D_;
      asprosaa[5] = sprosaa.spr_u201D_;
      asprosaa[6] = sprosaa.spr_u201D_;
      asprosaa[7] = sprosaa.spr_u2020_;
      asprosaa[8] = sprosaa.spr_u2031_;
      asprosaa[9] = sprosaa.spr_u2020_;
      asprosaa[10] = sprosaa.spr_u2020_;
      asprosaa[11] = sprosaa.spr_u2031_;
      asprosaa[12] = sprosaa.spr_u2020_;
      asprosaa[13] = sprosaa.spr_u2020_;
      asprosaa[14] = sprosaa.spr_u2020_;
      asprosaa[15] = sprosaa.spr_u2020_;
      asprosaa[16] = sprosaa.spr_u2020_;
      asprosaa[17] = sprosaa.spr_u2020_;
      asprosaa[18] = sprosaa.spr_u2020_;
      spr_u232D_ = asprosaa;
      short[] ashort = new short[17];
      j5 = 1;
      ashort[0] = 1037;
      ashort[1] = 5121;
      ashort[2] = 15361;
      ashort[3] = 3073;
      ashort[4] = 9217;
      ashort[5] = 11265;
      ashort[6] = 2049;
      ashort[7] = 16385;
      ashort[8] = 13313;
      ashort[9] = 12289;
      ashort[10] = 4097;
      ashort[11] = 6145;
      ashort[12] = 14337;
      ashort[13] = 8193;
      ashort[14] = 1025;
      ashort[15] = 10241;
      ashort[16] = 7169;
      spr_u2018_ = ashort;
      short[] ashort1 = new short[7];
      j5 = 1;
      ashort1[0] = 2052;
      ashort1[1] = 4100;
      ashort1[2] = 1028;
      ashort1[3] = 3076;
      ashort1[4] = 5124;
      ashort1[5] = 1041;
      ashort1[6] = 1042;
      spr_u2020_ = ashort1;
      char[] achar1 = new char[8];
      j5 = 1;
      achar1[0] = 1569;
      achar1[1] = 1573;
      achar1[2] = 1575;
      achar1[3] = 1583;
      achar1[4] = 1584;
      achar1[5] = 1585;
      achar1[6] = 1586;
      achar1[7] = 1608;
      spr_u201C_ = achar1;
      char[] achar2 = new char[3];
      j5 = 1;
      achar2[0] = 1548;
      achar2[1] = 1563;
      achar2[2] = 1567;
      spr_u2042_ = achar2;
      char[] achar3 = new char[175];
      j5 = 1;
      achar3[0] = 1569;
      achar3[1] = 'ﺀ';
      achar3[2] = 'ﺀ';
      achar3[3] = 'ﺀ';
      achar3[4] = 'ﺀ';
      achar3[5] = 1571;
      achar3[6] = 'ﺃ';
      achar3[7] = 'ﺄ';
      achar3[8] = 'ﺃ';
      achar3[9] = 'ﺄ';
      achar3[10] = 1572;
      achar3[11] = 'ﺅ';
      achar3[12] = 'ﺆ';
      achar3[13] = 'ﺅ';
      achar3[14] = 'ﺆ';
      achar3[15] = 1573;
      achar3[16] = 'ﺇ';
      achar3[17] = 'ﺈ';
      achar3[18] = 'ﺇ';
      achar3[19] = 'ﺈ';
      achar3[20] = 1574;
      achar3[21] = 'ﺉ';
      achar3[22] = 'ﺊ';
      achar3[23] = 'ﺋ';
      achar3[24] = 'ﺌ';
      achar3[25] = 1575;
      achar3[26] = 'ﺍ';
      achar3[27] = 'ﺎ';
      achar3[28] = 'ﺍ';
      achar3[29] = 'ﺎ';
      achar3[30] = 1576;
      achar3[31] = 'ﺏ';
      achar3[32] = 'ﺐ';
      achar3[33] = 'ﺑ';
      achar3[34] = 'ﺒ';
      achar3[35] = 1577;
      achar3[36] = 'ﺓ';
      achar3[37] = 'ﺔ';
      achar3[38] = 0;
      achar3[39] = 0;
      achar3[40] = 1578;
      achar3[41] = 'ﺕ';
      achar3[42] = 'ﺖ';
      achar3[43] = 'ﺗ';
      achar3[44] = 'ﺘ';
      achar3[45] = 1579;
      achar3[46] = 'ﺙ';
      achar3[47] = 'ﺚ';
      achar3[48] = 'ﺛ';
      achar3[49] = 'ﺜ';
      achar3[50] = 1580;
      achar3[51] = 'ﺝ';
      achar3[52] = 'ﺞ';
      achar3[53] = 'ﺟ';
      achar3[54] = 'ﺠ';
      achar3[55] = 1581;
      achar3[56] = 'ﺡ';
      achar3[57] = 'ﺢ';
      achar3[58] = 'ﺣ';
      achar3[59] = 'ﺤ';
      achar3[60] = 1582;
      achar3[61] = 'ﺥ';
      achar3[62] = 'ﺦ';
      achar3[63] = 'ﺧ';
      achar3[64] = 'ﺨ';
      achar3[65] = 1583;
      achar3[66] = 'ﺩ';
      achar3[67] = 'ﺪ';
      achar3[68] = 'ﺩ';
      achar3[69] = 'ﺪ';
      achar3[70] = 1584;
      achar3[71] = 'ﺫ';
      achar3[72] = 'ﺬ';
      achar3[73] = 'ﺫ';
      achar3[74] = 'ﺬ';
      achar3[75] = 1585;
      achar3[76] = 'ﺭ';
      achar3[77] = 'ﺮ';
      achar3[78] = 'ﺭ';
      achar3[79] = 'ﺮ';
      achar3[80] = 1586;
      achar3[81] = 'ﺯ';
      achar3[82] = 'ﺰ';
      achar3[83] = 'ﺯ';
      achar3[84] = 'ﺰ';
      achar3[85] = 1587;
      achar3[86] = 'ﺱ';
      achar3[87] = 'ﺲ';
      achar3[88] = 'ﺳ';
      achar3[89] = 'ﺴ';
      achar3[90] = 1588;
      achar3[91] = 'ﺵ';
      achar3[92] = 'ﺶ';
      achar3[93] = 'ﺷ';
      achar3[94] = 'ﺸ';
      achar3[95] = 1589;
      achar3[96] = 'ﺹ';
      achar3[97] = 'ﺺ';
      achar3[98] = 'ﺻ';
      achar3[99] = 'ﺼ';
      achar3[100] = 1590;
      achar3[101] = 'ﺽ';
      achar3[102] = 'ﺾ';
      achar3[103] = 'ﺿ';
      achar3[104] = 'ﻀ';
      achar3[105] = 1591;
      achar3[106] = 'ﻁ';
      achar3[107] = 'ﻂ';
      achar3[108] = 'ﻃ';
      achar3[109] = 'ﻄ';
      achar3[110] = 1592;
      achar3[111] = 'ﻅ';
      achar3[112] = 'ﻆ';
      achar3[113] = 'ﻇ';
      achar3[114] = 'ﻈ';
      achar3[115] = 1593;
      achar3[116] = 'ﻉ';
      achar3[117] = 'ﻊ';
      achar3[118] = 'ﻋ';
      achar3[119] = 'ﻌ';
      achar3[120] = 1594;
      achar3[121] = 'ﻍ';
      achar3[122] = 'ﻎ';
      achar3[123] = 'ﻏ';
      achar3[124] = 'ﻐ';
      achar3[125] = 1601;
      achar3[126] = 'ﻑ';
      achar3[127] = 'ﻒ';
      achar3[128] = 'ﻓ';
      achar3[129] = 'ﻔ';
      achar3[130] = 1602;
      achar3[131] = 'ﻕ';
      achar3[132] = 'ﻖ';
      achar3[133] = 'ﻗ';
      achar3[134] = 'ﻘ';
      achar3[135] = 1603;
      achar3[136] = 'ﻙ';
      achar3[137] = 'ﻚ';
      achar3[138] = 'ﻛ';
      achar3[139] = 'ﻜ';
      achar3[140] = 1604;
      achar3[141] = 'ﻝ';
      achar3[142] = 'ﻞ';
      achar3[143] = 'ﻟ';
      achar3[144] = 'ﻠ';
      achar3[145] = 1605;
      achar3[146] = 'ﻡ';
      achar3[147] = 'ﻢ';
      achar3[148] = 'ﻣ';
      achar3[149] = 'ﻤ';
      achar3[150] = 1606;
      achar3[151] = 'ﻥ';
      achar3[152] = 'ﻦ';
      achar3[153] = 'ﻧ';
      achar3[154] = 'ﻨ';
      achar3[155] = 1607;
      achar3[156] = 'ﻩ';
      achar3[157] = 'ﻪ';
      achar3[158] = 'ﻫ';
      achar3[159] = 'ﻬ';
      achar3[160] = 1608;
      achar3[161] = 'ﻭ';
      achar3[162] = 'ﻮ';
      achar3[163] = 'ﻭ';
      achar3[164] = 'ﻮ';
      achar3[165] = 1609;
      achar3[166] = 'ﻯ';
      achar3[167] = 'ﻰ';
      achar3[168] = 0;
      achar3[169] = 0;
      achar3[170] = 1610;
      achar3[171] = 'ﻱ';
      achar3[172] = 'ﻲ';
      achar3[173] = 'ﻳ';
      achar3[174] = 'ﻴ';
      spr_u2022_ = achar3;
      int[] aint1 = new int[1725];
      j5 = 1;
      aint1[0] = 0;
      aint1[1] = 8;
      aint1[2] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[3] = 9;
      aint1[4] = 9;
      aint1[5] = sprnqaa.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
      aint1[6] = 10;
      aint1[7] = 10;
      aint1[8] = sprnqaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
      aint1[9] = 11;
      aint1[10] = 11;
      aint1[11] = sprnqaa.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
      aint1[12] = 12;
      aint1[13] = 12;
      aint1[14] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[15] = 13;
      aint1[16] = 13;
      aint1[17] = sprnqaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
      aint1[18] = 14;
      aint1[19] = 27;
      aint1[20] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[21] = 28;
      aint1[22] = 30;
      aint1[23] = sprnqaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
      aint1[24] = 31;
      aint1[25] = 31;
      aint1[26] = sprnqaa.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
      aint1[27] = 32;
      aint1[28] = 32;
      aint1[29] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[30] = 33;
      aint1[31] = 34;
      aint1[32] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[33] = 35;
      aint1[34] = 37;
      aint1[35] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[36] = 38;
      aint1[37] = 42;
      aint1[38] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[39] = 43;
      aint1[40] = 43;
      aint1[41] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[42] = 44;
      aint1[43] = 44;
      aint1[44] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[45] = 45;
      aint1[46] = 45;
      aint1[47] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[48] = 46;
      aint1[49] = 46;
      aint1[50] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[51] = 47;
      aint1[52] = 47;
      aint1[53] = sprnqaa.spr_uFE3B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[54] = 48;
      aint1[55] = 57;
      aint1[56] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[57] = 58;
      aint1[58] = 58;
      aint1[59] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[60] = 59;
      aint1[61] = 64;
      aint1[62] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[63] = 65;
      aint1[64] = 90;
      aint1[65] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[66] = 91;
      aint1[67] = 96;
      aint1[68] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[69] = 97;
      aint1[70] = 122;
      aint1[71] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[72] = 123;
      aint1[73] = 126;
      aint1[74] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[75] = 127;
      aint1[76] = 132;
      aint1[77] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[78] = 133;
      aint1[79] = 133;
      aint1[80] = sprnqaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
      aint1[81] = 134;
      aint1[82] = 159;
      aint1[83] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[84] = 160;
      aint1[85] = 160;
      aint1[86] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[87] = 161;
      aint1[88] = 161;
      aint1[89] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[90] = 162;
      aint1[91] = 165;
      aint1[92] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[93] = 166;
      aint1[94] = 169;
      aint1[95] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[96] = 170;
      aint1[97] = 170;
      aint1[98] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[99] = 171;
      aint1[100] = 175;
      aint1[101] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[102] = 176;
      aint1[103] = 177;
      aint1[104] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[105] = 178;
      aint1[106] = 179;
      aint1[107] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[108] = 180;
      aint1[109] = 180;
      aint1[110] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[111] = 181;
      aint1[112] = 181;
      aint1[113] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[114] = 182;
      aint1[115] = 184;
      aint1[116] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[117] = 185;
      aint1[118] = 185;
      aint1[119] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[120] = 186;
      aint1[121] = 186;
      aint1[122] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[123] = 187;
      aint1[124] = 191;
      aint1[125] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[126] = 192;
      aint1[127] = 214;
      aint1[128] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[129] = 215;
      aint1[130] = 215;
      aint1[131] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[132] = 216;
      aint1[133] = 246;
      aint1[134] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[135] = 247;
      aint1[136] = 247;
      aint1[137] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[138] = 248;
      aint1[139] = 696;
      aint1[140] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[141] = 697;
      aint1[142] = 698;
      aint1[143] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[144] = 699;
      aint1[145] = 705;
      aint1[146] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[147] = 706;
      aint1[148] = 719;
      aint1[149] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[150] = 720;
      aint1[151] = 721;
      aint1[152] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[153] = 722;
      aint1[154] = 735;
      aint1[155] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[156] = 736;
      aint1[157] = 740;
      aint1[158] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[159] = 741;
      aint1[160] = 749;
      aint1[161] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[162] = 750;
      aint1[163] = 750;
      aint1[164] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[165] = 751;
      aint1[166] = 767;
      aint1[167] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[168] = 768;
      aint1[169] = 855;
      aint1[170] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[171] = 856;
      aint1[172] = 860;
      aint1[173] = 32 | sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[174] = 861;
      aint1[175] = 879;
      aint1[176] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[177] = 880;
      aint1[178] = 883;
      aint1[179] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[180] = 884;
      aint1[181] = 885;
      aint1[182] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[183] = 886;
      aint1[184] = 893;
      aint1[185] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[186] = 894;
      aint1[187] = 894;
      aint1[188] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[189] = 895;
      aint1[190] = 899;
      aint1[191] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[192] = 900;
      aint1[193] = 901;
      aint1[194] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[195] = 902;
      aint1[196] = 902;
      aint1[197] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[198] = 903;
      aint1[199] = 903;
      aint1[200] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[201] = 904;
      aint1[202] = 1013;
      aint1[203] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[204] = 1014;
      aint1[205] = 1014;
      aint1[206] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[207] = 1015;
      aint1[208] = 1154;
      aint1[209] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[210] = 1155;
      aint1[211] = 1158;
      aint1[212] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[213] = 1159;
      aint1[214] = 1159;
      aint1[215] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[216] = 1160;
      aint1[217] = 1161;
      aint1[218] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[219] = 1162;
      aint1[220] = 1417;
      aint1[221] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[222] = 1418;
      aint1[223] = 1418;
      aint1[224] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[225] = 1419;
      aint1[226] = 1424;
      aint1[227] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[228] = 1425;
      aint1[229] = 1441;
      aint1[230] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[231] = 1442;
      aint1[232] = 1442;
      aint1[233] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[234] = 1443;
      aint1[235] = 1465;
      aint1[236] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[237] = 1466;
      aint1[238] = 1466;
      aint1[239] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[240] = 1467;
      aint1[241] = 1469;
      aint1[242] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[243] = 1470;
      aint1[244] = 1470;
      aint1[245] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[246] = 1471;
      aint1[247] = 1471;
      aint1[248] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[249] = 1472;
      aint1[250] = 1472;
      aint1[251] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[252] = 1473;
      aint1[253] = 1474;
      aint1[254] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[255] = 1475;
      aint1[256] = 1475;
      aint1[257] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[258] = 1476;
      aint1[259] = 1476;
      aint1[260] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[261] = 1477;
      aint1[262] = 1487;
      aint1[263] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[264] = 1488;
      aint1[265] = 1514;
      aint1[266] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[267] = 1515;
      aint1[268] = 1519;
      aint1[269] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[270] = 1520;
      aint1[271] = 1524;
      aint1[272] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[273] = 1525;
      aint1[274] = 1535;
      aint1[275] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[276] = 1536;
      aint1[277] = 1539;
      aint1[278] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[279] = 1540;
      aint1[280] = 1547;
      aint1[281] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[282] = 1548;
      aint1[283] = 1548;
      aint1[284] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[285] = 1549;
      aint1[286] = 1549;
      aint1[287] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[288] = 1550;
      aint1[289] = 1551;
      aint1[290] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[291] = 1552;
      aint1[292] = 1557;
      aint1[293] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[294] = 1558;
      aint1[295] = 1562;
      aint1[296] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[297] = 1563;
      aint1[298] = 1563;
      aint1[299] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[300] = 1564;
      aint1[301] = 1566;
      aint1[302] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[303] = 1567;
      aint1[304] = 1567;
      aint1[305] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[306] = 1568;
      aint1[307] = 1568;
      aint1[308] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[309] = 1569;
      aint1[310] = 1594;
      aint1[311] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[312] = 1595;
      aint1[313] = 1599;
      aint1[314] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[315] = 1600;
      aint1[316] = 1610;
      aint1[317] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[318] = 1611;
      aint1[319] = 1624;
      aint1[320] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[321] = 1625;
      aint1[322] = 1631;
      aint1[323] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[324] = 1632;
      aint1[325] = 1641;
      aint1[326] = sprnqaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint1[327] = 1642;
      aint1[328] = 1642;
      aint1[329] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[330] = 1643;
      aint1[331] = 1644;
      aint1[332] = sprnqaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint1[333] = 1645;
      aint1[334] = 1647;
      aint1[335] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[336] = 1648;
      aint1[337] = 1648;
      aint1[338] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[339] = 1649;
      aint1[340] = 1749;
      aint1[341] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[342] = 1750;
      aint1[343] = 1756;
      aint1[344] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[345] = 1757;
      aint1[346] = 1757;
      aint1[347] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[348] = 1758;
      aint1[349] = 1764;
      aint1[350] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[351] = 1765;
      aint1[352] = 1766;
      aint1[353] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[354] = 1767;
      aint1[355] = 1768;
      aint1[356] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[357] = 1769;
      aint1[358] = 1769;
      aint1[359] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[360] = 1770;
      aint1[361] = 1773;
      aint1[362] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[363] = 1774;
      aint1[364] = 1775;
      aint1[365] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[366] = 1776;
      aint1[367] = 1785;
      aint1[368] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[369] = 1786;
      aint1[370] = 1805;
      aint1[371] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[372] = 1806;
      aint1[373] = 1806;
      aint1[374] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[375] = 1807;
      aint1[376] = 1807;
      aint1[377] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[378] = 1808;
      aint1[379] = 1808;
      aint1[380] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[381] = 1809;
      aint1[382] = 1809;
      aint1[383] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[384] = 1810;
      aint1[385] = 1839;
      aint1[386] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[387] = 1840;
      aint1[388] = 1866;
      aint1[389] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[390] = 1867;
      aint1[391] = 1868;
      aint1[392] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[393] = 1869;
      aint1[394] = 1871;
      aint1[395] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[396] = 1872;
      aint1[397] = 1919;
      aint1[398] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[399] = 1920;
      aint1[400] = 1957;
      aint1[401] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[402] = 1958;
      aint1[403] = 1968;
      aint1[404] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[405] = 1969;
      aint1[406] = 1969;
      aint1[407] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[408] = 1970;
      aint1[409] = 2304;
      aint1[410] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[411] = 2305;
      aint1[412] = 2306;
      aint1[413] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[414] = 2307;
      aint1[415] = 2363;
      aint1[416] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[417] = 2364;
      aint1[418] = 2364;
      aint1[419] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[420] = 2365;
      aint1[421] = 2368;
      aint1[422] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[423] = 2369;
      aint1[424] = 2376;
      aint1[425] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[426] = 2377;
      aint1[427] = 2380;
      aint1[428] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[429] = 2381;
      aint1[430] = 2381;
      aint1[431] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[432] = 2382;
      aint1[433] = 2384;
      aint1[434] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[435] = 2385;
      aint1[436] = 2388;
      aint1[437] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[438] = 2389;
      aint1[439] = 2401;
      aint1[440] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[441] = 2402;
      aint1[442] = 2403;
      aint1[443] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[444] = 2404;
      aint1[445] = 2432;
      aint1[446] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[447] = 2433;
      aint1[448] = 2433;
      aint1[449] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[450] = 2434;
      aint1[451] = 2491;
      aint1[452] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[453] = 2492;
      aint1[454] = 2492;
      aint1[455] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[456] = 2493;
      aint1[457] = 2496;
      aint1[458] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[459] = 2497;
      aint1[460] = 2500;
      aint1[461] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[462] = 2501;
      aint1[463] = 2508;
      aint1[464] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[465] = 2509;
      aint1[466] = 2509;
      aint1[467] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[468] = 2510;
      aint1[469] = 2529;
      aint1[470] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[471] = 2530;
      aint1[472] = 2531;
      aint1[473] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[474] = 2532;
      aint1[475] = 2545;
      aint1[476] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[477] = 2546;
      aint1[478] = 2547;
      aint1[479] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[480] = 2548;
      aint1[481] = 2560;
      aint1[482] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[483] = 2561;
      aint1[484] = 2562;
      aint1[485] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[486] = 2563;
      aint1[487] = 2619;
      aint1[488] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[489] = 2620;
      aint1[490] = 2620;
      aint1[491] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[492] = 2621;
      aint1[493] = 2624;
      aint1[494] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[495] = 2625;
      aint1[496] = 2626;
      aint1[497] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[498] = 2627;
      aint1[499] = 2630;
      aint1[500] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[501] = 2631;
      aint1[502] = 2632;
      aint1[503] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[504] = 2633;
      aint1[505] = 2634;
      aint1[506] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[507] = 2635;
      aint1[508] = 2637;
      aint1[509] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[510] = 2638;
      aint1[511] = 2671;
      aint1[512] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[513] = 2672;
      aint1[514] = 2673;
      aint1[515] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[516] = 2674;
      aint1[517] = 2688;
      aint1[518] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[519] = 2689;
      aint1[520] = 2690;
      aint1[521] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[522] = 2691;
      aint1[523] = 2747;
      aint1[524] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[525] = 2748;
      aint1[526] = 2748;
      aint1[527] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[528] = 2749;
      aint1[529] = 2752;
      aint1[530] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[531] = 2753;
      aint1[532] = 2757;
      aint1[533] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[534] = 2758;
      aint1[535] = 2758;
      aint1[536] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[537] = 2759;
      aint1[538] = 2760;
      aint1[539] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[540] = 2761;
      aint1[541] = 2764;
      aint1[542] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[543] = 2765;
      aint1[544] = 2765;
      aint1[545] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[546] = 2766;
      aint1[547] = 2785;
      aint1[548] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[549] = 2786;
      aint1[550] = 2787;
      aint1[551] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[552] = 2788;
      aint1[553] = 2800;
      aint1[554] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[555] = 2801;
      aint1[556] = 2801;
      aint1[557] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[558] = 2802;
      aint1[559] = 2816;
      aint1[560] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[561] = 2817;
      aint1[562] = 2817;
      aint1[563] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[564] = 2818;
      aint1[565] = 2875;
      aint1[566] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[567] = 2876;
      aint1[568] = 2876;
      aint1[569] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[570] = 2877;
      aint1[571] = 2878;
      aint1[572] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[573] = 2879;
      aint1[574] = 2879;
      aint1[575] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[576] = 2880;
      aint1[577] = 2880;
      aint1[578] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[579] = 2881;
      aint1[580] = 2883;
      aint1[581] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[582] = 2884;
      aint1[583] = 2892;
      aint1[584] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[585] = 2893;
      aint1[586] = 2893;
      aint1[587] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[588] = 2894;
      aint1[589] = 2901;
      aint1[590] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[591] = 2902;
      aint1[592] = 2902;
      aint1[593] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[594] = 2903;
      aint1[595] = 2945;
      aint1[596] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[597] = 2946;
      aint1[598] = 2946;
      aint1[599] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[600] = 2947;
      aint1[601] = 3007;
      aint1[602] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[603] = 3008;
      aint1[604] = 3008;
      aint1[605] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[606] = 3009;
      aint1[607] = 3020;
      aint1[608] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[609] = 3021;
      aint1[610] = 3021;
      aint1[611] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[612] = 3022;
      aint1[613] = 3058;
      aint1[614] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[615] = 3059;
      aint1[616] = 3064;
      aint1[617] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[618] = 3065;
      aint1[619] = 3065;
      aint1[620] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[621] = 3066;
      aint1[622] = 3066;
      aint1[623] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[624] = 3067;
      aint1[625] = 3133;
      aint1[626] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[627] = 3134;
      aint1[628] = 3136;
      aint1[629] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[630] = 3137;
      aint1[631] = 3141;
      aint1[632] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[633] = 3142;
      aint1[634] = 3144;
      aint1[635] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[636] = 3145;
      aint1[637] = 3145;
      aint1[638] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[639] = 3146;
      aint1[640] = 3149;
      aint1[641] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[642] = 3150;
      aint1[643] = 3156;
      aint1[644] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[645] = 3157;
      aint1[646] = 3158;
      aint1[647] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[648] = 3159;
      aint1[649] = 3259;
      aint1[650] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[651] = 3260;
      aint1[652] = 3260;
      aint1[653] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[654] = 3261;
      aint1[655] = 3275;
      aint1[656] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[657] = 3276;
      aint1[658] = 3277;
      aint1[659] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[660] = 3278;
      aint1[661] = 3392;
      aint1[662] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[663] = 3393;
      aint1[664] = 3395;
      aint1[665] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[666] = 3396;
      aint1[667] = 3404;
      aint1[668] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[669] = 3405;
      aint1[670] = 3405;
      aint1[671] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[672] = 3406;
      aint1[673] = 3529;
      aint1[674] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[675] = 3530;
      aint1[676] = 3530;
      aint1[677] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[678] = 3531;
      aint1[679] = 3537;
      aint1[680] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[681] = 3538;
      aint1[682] = 3540;
      aint1[683] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[684] = 3541;
      aint1[685] = 3541;
      aint1[686] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[687] = 3542;
      aint1[688] = 3542;
      aint1[689] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[690] = 3543;
      aint1[691] = 3632;
      aint1[692] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[693] = 3633;
      aint1[694] = 3633;
      aint1[695] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[696] = 3634;
      aint1[697] = 3635;
      aint1[698] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[699] = 3636;
      aint1[700] = 3642;
      aint1[701] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[702] = 3643;
      aint1[703] = 3646;
      aint1[704] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[705] = 3647;
      aint1[706] = 3647;
      aint1[707] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[708] = 3648;
      aint1[709] = 3654;
      aint1[710] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[711] = 3655;
      aint1[712] = 3662;
      aint1[713] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[714] = 3663;
      aint1[715] = 3760;
      aint1[716] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[717] = 3761;
      aint1[718] = 3761;
      aint1[719] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[720] = 3762;
      aint1[721] = 3763;
      aint1[722] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[723] = 3764;
      aint1[724] = 3769;
      aint1[725] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[726] = 3770;
      aint1[727] = 3770;
      aint1[728] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[729] = 3771;
      aint1[730] = 3772;
      aint1[731] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[732] = 3773;
      aint1[733] = 3783;
      aint1[734] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[735] = 3784;
      aint1[736] = 3789;
      aint1[737] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[738] = 3790;
      aint1[739] = 3863;
      aint1[740] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[741] = 3864;
      aint1[742] = 3865;
      aint1[743] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[744] = 3866;
      aint1[745] = 3892;
      aint1[746] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[747] = 3893;
      aint1[748] = 3893;
      aint1[749] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[750] = 3894;
      aint1[751] = 3894;
      aint1[752] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[753] = 3895;
      aint1[754] = 3895;
      aint1[755] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[756] = 3896;
      aint1[757] = 3896;
      aint1[758] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[759] = 3897;
      aint1[760] = 3897;
      aint1[761] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[762] = 3898;
      aint1[763] = 3901;
      aint1[764] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[765] = 3902;
      aint1[766] = 3952;
      aint1[767] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[768] = 3953;
      aint1[769] = 3966;
      aint1[770] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[771] = 3967;
      aint1[772] = 3967;
      aint1[773] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[774] = 3968;
      aint1[775] = 3972;
      aint1[776] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[777] = 3973;
      aint1[778] = 3973;
      aint1[779] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[780] = 3974;
      aint1[781] = 3975;
      aint1[782] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[783] = 3976;
      aint1[784] = 3983;
      aint1[785] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[786] = 3984;
      aint1[787] = 3991;
      aint1[788] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[789] = 3992;
      aint1[790] = 3992;
      aint1[791] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[792] = 3993;
      aint1[793] = 4028;
      aint1[794] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[795] = 4029;
      aint1[796] = 4037;
      aint1[797] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[798] = 4038;
      aint1[799] = 4038;
      aint1[800] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[801] = 4039;
      aint1[802] = 4140;
      aint1[803] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[804] = 4141;
      aint1[805] = 4144;
      aint1[806] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[807] = 4145;
      aint1[808] = 4145;
      aint1[809] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[810] = 4146;
      aint1[811] = 4146;
      aint1[812] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[813] = 4147;
      aint1[814] = 4149;
      aint1[815] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[816] = 4150;
      aint1[817] = 4151;
      aint1[818] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[819] = 4152;
      aint1[820] = 4152;
      aint1[821] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[822] = 4153;
      aint1[823] = 4153;
      aint1[824] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[825] = 4154;
      aint1[826] = 4183;
      aint1[827] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[828] = 4184;
      aint1[829] = 4185;
      aint1[830] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[831] = 4186;
      aint1[832] = 5759;
      aint1[833] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[834] = 5760;
      aint1[835] = 5760;
      aint1[836] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[837] = 5761;
      aint1[838] = 5786;
      aint1[839] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[840] = 5787;
      aint1[841] = 5788;
      aint1[842] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[843] = 5789;
      aint1[844] = 5905;
      aint1[845] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[846] = 5906;
      aint1[847] = 5908;
      aint1[848] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[849] = 5909;
      aint1[850] = 5937;
      aint1[851] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[852] = 5938;
      aint1[853] = 5940;
      aint1[854] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[855] = 5941;
      aint1[856] = 5969;
      aint1[857] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[858] = 5970;
      aint1[859] = 5971;
      aint1[860] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[861] = 5972;
      aint1[862] = 6001;
      aint1[863] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[864] = 6002;
      aint1[865] = 6003;
      aint1[866] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[867] = 6004;
      aint1[868] = 6070;
      aint1[869] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[870] = 6071;
      aint1[871] = 6077;
      aint1[872] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[873] = 6078;
      aint1[874] = 6085;
      aint1[875] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[876] = 6086;
      aint1[877] = 6086;
      aint1[878] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[879] = 6087;
      aint1[880] = 6088;
      aint1[881] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[882] = 6089;
      aint1[883] = 6099;
      aint1[884] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[885] = 6100;
      aint1[886] = 6106;
      aint1[887] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[888] = 6107;
      aint1[889] = 6107;
      aint1[890] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[891] = 6108;
      aint1[892] = 6108;
      aint1[893] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[894] = 6109;
      aint1[895] = 6109;
      aint1[896] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[897] = 6110;
      aint1[898] = 6127;
      aint1[899] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[900] = 6128;
      aint1[901] = 6137;
      aint1[902] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[903] = 6138;
      aint1[904] = 6143;
      aint1[905] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[906] = 6144;
      aint1[907] = 6154;
      aint1[908] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[909] = 6155;
      aint1[910] = 6157;
      aint1[911] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[912] = 6158;
      aint1[913] = 6158;
      aint1[914] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[915] = 6159;
      aint1[916] = 6312;
      aint1[917] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[918] = 6313;
      aint1[919] = 6313;
      aint1[920] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[921] = 6314;
      aint1[922] = 6431;
      aint1[923] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[924] = 6432;
      aint1[925] = 6434;
      aint1[926] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[927] = 6435;
      aint1[928] = 6438;
      aint1[929] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[930] = 6439;
      aint1[931] = 6443;
      aint1[932] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[933] = 6444;
      aint1[934] = 6449;
      aint1[935] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[936] = 6450;
      aint1[937] = 6450;
      aint1[938] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[939] = 6451;
      aint1[940] = 6456;
      aint1[941] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[942] = 6457;
      aint1[943] = 6459;
      aint1[944] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[945] = 6460;
      aint1[946] = 6463;
      aint1[947] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[948] = 6464;
      aint1[949] = 6464;
      aint1[950] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[951] = 6465;
      aint1[952] = 6467;
      aint1[953] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[954] = 6468;
      aint1[955] = 6469;
      aint1[956] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[957] = 6470;
      aint1[958] = 6623;
      aint1[959] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[960] = 6624;
      aint1[961] = 6655;
      aint1[962] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[963] = 6656;
      aint1[964] = 8124;
      aint1[965] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[966] = 8125;
      aint1[967] = 8125;
      aint1[968] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[969] = 8126;
      aint1[970] = 8126;
      aint1[971] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[972] = 8127;
      aint1[973] = 8129;
      aint1[974] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[975] = 8130;
      aint1[976] = 8140;
      aint1[977] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[978] = 8141;
      aint1[979] = 8143;
      aint1[980] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[981] = 8144;
      aint1[982] = 8156;
      aint1[983] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[984] = 8157;
      aint1[985] = 8159;
      aint1[986] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[987] = 8160;
      aint1[988] = 8172;
      aint1[989] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[990] = 8173;
      aint1[991] = 8175;
      aint1[992] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[993] = 8176;
      aint1[994] = 8188;
      aint1[995] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[996] = 8189;
      aint1[997] = 8190;
      aint1[998] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[999] = 8191;
      aint1[1000] = 8191;
      aint1[1001] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1002] = 8192;
      aint1[1003] = 8202;
      aint1[1004] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1005] = 8203;
      aint1[1006] = 8205;
      aint1[1007] = 32 | sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[1008] = 8206;
      aint1[1009] = 8206;
      aint1[1010] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1011] = 8207;
      aint1[1012] = 8207;
      aint1[1013] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1014] = 8208;
      aint1[1015] = 8231;
      aint1[1016] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1017] = 8232;
      aint1[1018] = 8232;
      aint1[1019] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1020] = 8233;
      aint1[1021] = 8233;
      aint1[1022] = sprnqaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1023] = 8234;
      aint1[1024] = 8234;
      aint1[1025] = sprnqaa.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1026] = 8235;
      aint1[1027] = 8235;
      aint1[1028] = sprnqaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1029] = 8236;
      aint1[1030] = 8236;
      aint1[1031] = sprnqaa.spr_u2022_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1032] = 8237;
      aint1[1033] = 8237;
      aint1[1034] = sprnqaa.spr_u00AC_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1035] = 8238;
      aint1[1036] = 8238;
      aint1[1037] = sprnqaa.spr_u2019_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1038] = 8239;
      aint1[1039] = 8239;
      aint1[1040] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1041] = 8240;
      aint1[1042] = 8244;
      aint1[1043] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1044] = 8245;
      aint1[1045] = 8276;
      aint1[1046] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1047] = 8277;
      aint1[1048] = 8278;
      aint1[1049] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1050] = 8279;
      aint1[1051] = 8279;
      aint1[1052] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1053] = 8280;
      aint1[1054] = 8286;
      aint1[1055] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1056] = 8287;
      aint1[1057] = 8287;
      aint1[1058] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1059] = 8288;
      aint1[1060] = 8291;
      aint1[1061] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1062] = 8292;
      aint1[1063] = 8297;
      aint1[1064] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1065] = 8298;
      aint1[1066] = 8303;
      aint1[1067] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1068] = 8304;
      aint1[1069] = 8304;
      aint1[1070] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1071] = 8305;
      aint1[1072] = 8307;
      aint1[1073] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1074] = 8308;
      aint1[1075] = 8313;
      aint1[1076] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1077] = 8314;
      aint1[1078] = 8315;
      aint1[1079] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1080] = 8316;
      aint1[1081] = 8318;
      aint1[1082] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1083] = 8319;
      aint1[1084] = 8319;
      aint1[1085] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1086] = 8320;
      aint1[1087] = 8329;
      aint1[1088] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1089] = 8330;
      aint1[1090] = 8331;
      aint1[1091] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1092] = 8332;
      aint1[1093] = 8334;
      aint1[1094] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1095] = 8335;
      aint1[1096] = 8351;
      aint1[1097] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1098] = 8352;
      aint1[1099] = 8369;
      aint1[1100] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1101] = 8370;
      aint1[1102] = 8399;
      aint1[1103] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1104] = 8400;
      aint1[1105] = 8426;
      aint1[1106] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[1107] = 8427;
      aint1[1108] = 8447;
      aint1[1109] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1110] = 8448;
      aint1[1111] = 8449;
      aint1[1112] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1113] = 8450;
      aint1[1114] = 8450;
      aint1[1115] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1116] = 8451;
      aint1[1117] = 8454;
      aint1[1118] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1119] = 8455;
      aint1[1120] = 8455;
      aint1[1121] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1122] = 8456;
      aint1[1123] = 8457;
      aint1[1124] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1125] = 8458;
      aint1[1126] = 8467;
      aint1[1127] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1128] = 8468;
      aint1[1129] = 8468;
      aint1[1130] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1131] = 8469;
      aint1[1132] = 8469;
      aint1[1133] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1134] = 8470;
      aint1[1135] = 8472;
      aint1[1136] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1137] = 8473;
      aint1[1138] = 8477;
      aint1[1139] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1140] = 8478;
      aint1[1141] = 8483;
      aint1[1142] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1143] = 8484;
      aint1[1144] = 8484;
      aint1[1145] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1146] = 8485;
      aint1[1147] = 8485;
      aint1[1148] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1149] = 8486;
      aint1[1150] = 8486;
      aint1[1151] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1152] = 8487;
      aint1[1153] = 8487;
      aint1[1154] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1155] = 8488;
      aint1[1156] = 8488;
      aint1[1157] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1158] = 8489;
      aint1[1159] = 8489;
      aint1[1160] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1161] = 8490;
      aint1[1162] = 8493;
      aint1[1163] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1164] = 8494;
      aint1[1165] = 8494;
      aint1[1166] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1167] = 8495;
      aint1[1168] = 8497;
      aint1[1169] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1170] = 8498;
      aint1[1171] = 8498;
      aint1[1172] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1173] = 8499;
      aint1[1174] = 8505;
      aint1[1175] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1176] = 8506;
      aint1[1177] = 8507;
      aint1[1178] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1179] = 8508;
      aint1[1180] = 8511;
      aint1[1181] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1182] = 8512;
      aint1[1183] = 8516;
      aint1[1184] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1185] = 8517;
      aint1[1186] = 8521;
      aint1[1187] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1188] = 8522;
      aint1[1189] = 8523;
      aint1[1190] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1191] = 8524;
      aint1[1192] = 8530;
      aint1[1193] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1194] = 8531;
      aint1[1195] = 8543;
      aint1[1196] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1197] = 8544;
      aint1[1198] = 8591;
      aint1[1199] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1200] = 8592;
      aint1[1201] = 8721;
      aint1[1202] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1203] = 8722;
      aint1[1204] = 8723;
      aint1[1205] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1206] = 8724;
      aint1[1207] = 9013;
      aint1[1208] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1209] = 9014;
      aint1[1210] = 9082;
      aint1[1211] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1212] = 9083;
      aint1[1213] = 9108;
      aint1[1214] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1215] = 9109;
      aint1[1216] = 9109;
      aint1[1217] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1218] = 9110;
      aint1[1219] = 9168;
      aint1[1220] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1221] = 9169;
      aint1[1222] = 9215;
      aint1[1223] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1224] = 9216;
      aint1[1225] = 9254;
      aint1[1226] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1227] = 9255;
      aint1[1228] = 9279;
      aint1[1229] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1230] = 9280;
      aint1[1231] = 9290;
      aint1[1232] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1233] = 9291;
      aint1[1234] = 9311;
      aint1[1235] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1236] = 9312;
      aint1[1237] = 9371;
      aint1[1238] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1239] = 9372;
      aint1[1240] = 9449;
      aint1[1241] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1242] = 9450;
      aint1[1243] = 9450;
      aint1[1244] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1245] = 9451;
      aint1[1246] = 9751;
      aint1[1247] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1248] = 9752;
      aint1[1249] = 9752;
      aint1[1250] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1251] = 9753;
      aint1[1252] = 9853;
      aint1[1253] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1254] = 9854;
      aint1[1255] = 9855;
      aint1[1256] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1257] = 9856;
      aint1[1258] = 9873;
      aint1[1259] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1260] = 9874;
      aint1[1261] = 9887;
      aint1[1262] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1263] = 9888;
      aint1[1264] = 9889;
      aint1[1265] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1266] = 9890;
      aint1[1267] = 9984;
      aint1[1268] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1269] = 9985;
      aint1[1270] = 9988;
      aint1[1271] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1272] = 9989;
      aint1[1273] = 9989;
      aint1[1274] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1275] = 9990;
      aint1[1276] = 9993;
      aint1[1277] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1278] = 9994;
      aint1[1279] = 9995;
      aint1[1280] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1281] = 9996;
      aint1[1282] = 10023;
      aint1[1283] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1284] = 10024;
      aint1[1285] = 10024;
      aint1[1286] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1287] = 10025;
      aint1[1288] = 10059;
      aint1[1289] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1290] = 10060;
      aint1[1291] = 10060;
      aint1[1292] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1293] = 10061;
      aint1[1294] = 10061;
      aint1[1295] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1296] = 10062;
      aint1[1297] = 10062;
      aint1[1298] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1299] = 10063;
      aint1[1300] = 10066;
      aint1[1301] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1302] = 10067;
      aint1[1303] = 10069;
      aint1[1304] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1305] = 10070;
      aint1[1306] = 10070;
      aint1[1307] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1308] = 10071;
      aint1[1309] = 10071;
      aint1[1310] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1311] = 10072;
      aint1[1312] = 10078;
      aint1[1313] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1314] = 10079;
      aint1[1315] = 10080;
      aint1[1316] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1317] = 10081;
      aint1[1318] = 10132;
      aint1[1319] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1320] = 10133;
      aint1[1321] = 10135;
      aint1[1322] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1323] = 10136;
      aint1[1324] = 10159;
      aint1[1325] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1326] = 10160;
      aint1[1327] = 10160;
      aint1[1328] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1329] = 10161;
      aint1[1330] = 10174;
      aint1[1331] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1332] = 10175;
      aint1[1333] = 10191;
      aint1[1334] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1335] = 10192;
      aint1[1336] = 10219;
      aint1[1337] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1338] = 10220;
      aint1[1339] = 10223;
      aint1[1340] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1341] = 10224;
      aint1[1342] = 11021;
      aint1[1343] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1344] = 11022;
      aint1[1345] = 11903;
      aint1[1346] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1347] = 11904;
      aint1[1348] = 11929;
      aint1[1349] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1350] = 11930;
      aint1[1351] = 11930;
      aint1[1352] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1353] = 11931;
      aint1[1354] = 12019;
      aint1[1355] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1356] = 12020;
      aint1[1357] = 12031;
      aint1[1358] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1359] = 12032;
      aint1[1360] = 12245;
      aint1[1361] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1362] = 12246;
      aint1[1363] = 12271;
      aint1[1364] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1365] = 12272;
      aint1[1366] = 12283;
      aint1[1367] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1368] = 12284;
      aint1[1369] = 12287;
      aint1[1370] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1371] = 12288;
      aint1[1372] = 12288;
      aint1[1373] = sprnqaa.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1374] = 12289;
      aint1[1375] = 12292;
      aint1[1376] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1377] = 12293;
      aint1[1378] = 12295;
      aint1[1379] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1380] = 12296;
      aint1[1381] = 12320;
      aint1[1382] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1383] = 12321;
      aint1[1384] = 12329;
      aint1[1385] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1386] = 12330;
      aint1[1387] = 12335;
      aint1[1388] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[1389] = 12336;
      aint1[1390] = 12336;
      aint1[1391] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1392] = 12337;
      aint1[1393] = 12341;
      aint1[1394] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1395] = 12342;
      aint1[1396] = 12343;
      aint1[1397] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1398] = 12344;
      aint1[1399] = 12348;
      aint1[1400] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1401] = 12349;
      aint1[1402] = 12351;
      aint1[1403] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1404] = 12352;
      aint1[1405] = 12440;
      aint1[1406] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1407] = 12441;
      aint1[1408] = 12442;
      aint1[1409] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[1410] = 12443;
      aint1[1411] = 12444;
      aint1[1412] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1413] = 12445;
      aint1[1414] = 12447;
      aint1[1415] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1416] = 12448;
      aint1[1417] = 12448;
      aint1[1418] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1419] = 12449;
      aint1[1420] = 12538;
      aint1[1421] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1422] = 12539;
      aint1[1423] = 12539;
      aint1[1424] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1425] = 12540;
      aint1[1426] = 12828;
      aint1[1427] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1428] = 12829;
      aint1[1429] = 12830;
      aint1[1430] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1431] = 12831;
      aint1[1432] = 12879;
      aint1[1433] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1434] = 12880;
      aint1[1435] = 12895;
      aint1[1436] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1437] = 12896;
      aint1[1438] = 12923;
      aint1[1439] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1440] = 12924;
      aint1[1441] = 12925;
      aint1[1442] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1443] = 12926;
      aint1[1444] = 12976;
      aint1[1445] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1446] = 12977;
      aint1[1447] = 12991;
      aint1[1448] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1449] = 12992;
      aint1[1450] = 13003;
      aint1[1451] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1452] = 13004;
      aint1[1453] = 13007;
      aint1[1454] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1455] = 13008;
      aint1[1456] = 13174;
      aint1[1457] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1458] = 13175;
      aint1[1459] = 13178;
      aint1[1460] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1461] = 13179;
      aint1[1462] = 13277;
      aint1[1463] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1464] = 13278;
      aint1[1465] = 13279;
      aint1[1466] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1467] = 13280;
      aint1[1468] = 13310;
      aint1[1469] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1470] = 13311;
      aint1[1471] = 13311;
      aint1[1472] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1473] = 13312;
      aint1[1474] = 19903;
      aint1[1475] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1476] = 19904;
      aint1[1477] = 19967;
      aint1[1478] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1479] = 19968;
      aint1[1480] = 42127;
      aint1[1481] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1482] = 42128;
      aint1[1483] = 42182;
      aint1[1484] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1485] = 42183;
      aint1[1486] = 64284;
      aint1[1487] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1488] = 64285;
      aint1[1489] = 64285;
      aint1[1490] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1491] = 64286;
      aint1[1492] = 64286;
      aint1[1493] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[1494] = 64287;
      aint1[1495] = 64296;
      aint1[1496] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1497] = 64297;
      aint1[1498] = 64297;
      aint1[1499] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1500] = 64298;
      aint1[1501] = 64310;
      aint1[1502] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1503] = 64311;
      aint1[1504] = 64311;
      aint1[1505] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1506] = 64312;
      aint1[1507] = 64316;
      aint1[1508] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1509] = 64317;
      aint1[1510] = 64317;
      aint1[1511] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1512] = 64318;
      aint1[1513] = 64318;
      aint1[1514] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1515] = 64319;
      aint1[1516] = 64319;
      aint1[1517] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1518] = 64320;
      aint1[1519] = 64321;
      aint1[1520] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1521] = 64322;
      aint1[1522] = 64322;
      aint1[1523] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1524] = 64323;
      aint1[1525] = 64324;
      aint1[1526] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1527] = 64325;
      aint1[1528] = 64325;
      aint1[1529] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1530] = 64326;
      aint1[1531] = 64335;
      aint1[1532] = sprnqaa.spr_u2013_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1533] = 64336;
      aint1[1534] = 64433;
      aint1[1535] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1536] = 64434;
      aint1[1537] = 64466;
      aint1[1538] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1539] = 64467;
      aint1[1540] = 64829;
      aint1[1541] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1542] = 64830;
      aint1[1543] = 64831;
      aint1[1544] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1545] = 64832;
      aint1[1546] = 64847;
      aint1[1547] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1548] = 64848;
      aint1[1549] = 64911;
      aint1[1550] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1551] = 64912;
      aint1[1552] = 64913;
      aint1[1553] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1554] = 64914;
      aint1[1555] = 64967;
      aint1[1556] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1557] = 64968;
      aint1[1558] = 65007;
      aint1[1559] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1560] = 65008;
      aint1[1561] = 65020;
      aint1[1562] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1563] = 65021;
      aint1[1564] = 65021;
      aint1[1565] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1566] = 65022;
      aint1[1567] = 65023;
      aint1[1568] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1569] = 65024;
      aint1[1570] = 65039;
      aint1[1571] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[1572] = 65040;
      aint1[1573] = 65055;
      aint1[1574] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1575] = 65056;
      aint1[1576] = 65059;
      aint1[1577] = 32 | sprnqaa.spr_u2122_.spr_u2540_/* $VF was: spr╀ */() & 255;
      aint1[1578] = 65060;
      aint1[1579] = 65071;
      aint1[1580] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1581] = 65072;
      aint1[1582] = 65103;
      aint1[1583] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1584] = 65104;
      aint1[1585] = 65104;
      aint1[1586] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1587] = 65105;
      aint1[1588] = 65105;
      aint1[1589] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1590] = 65106;
      aint1[1591] = 65106;
      aint1[1592] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1593] = 65107;
      aint1[1594] = 65107;
      aint1[1595] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1596] = 65108;
      aint1[1597] = 65108;
      aint1[1598] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1599] = 65109;
      aint1[1600] = 65109;
      aint1[1601] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1602] = 65110;
      aint1[1603] = 65118;
      aint1[1604] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1605] = 65119;
      aint1[1606] = 65119;
      aint1[1607] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1608] = 65120;
      aint1[1609] = 65121;
      aint1[1610] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1611] = 65122;
      aint1[1612] = 65123;
      aint1[1613] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1614] = 65124;
      aint1[1615] = 65126;
      aint1[1616] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1617] = 65127;
      aint1[1618] = 65127;
      aint1[1619] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1620] = 65128;
      aint1[1621] = 65128;
      aint1[1622] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1623] = 65129;
      aint1[1624] = 65130;
      aint1[1625] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1626] = 65131;
      aint1[1627] = 65131;
      aint1[1628] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1629] = 65132;
      aint1[1630] = 65135;
      aint1[1631] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1632] = 65136;
      aint1[1633] = 65140;
      aint1[1634] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1635] = 65141;
      aint1[1636] = 65141;
      aint1[1637] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1638] = 65142;
      aint1[1639] = 65276;
      aint1[1640] = sprnqaa.spr_u2023_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1641] = 65277;
      aint1[1642] = 65278;
      aint1[1643] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1644] = 65279;
      aint1[1645] = 65279;
      aint1[1646] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1647] = 65280;
      aint1[1648] = 65280;
      aint1[1649] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1650] = 65281;
      aint1[1651] = 65282;
      aint1[1652] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1653] = 65283;
      aint1[1654] = 65285;
      aint1[1655] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1656] = 65286;
      aint1[1657] = 65290;
      aint1[1658] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1659] = 65291;
      aint1[1660] = 65291;
      aint1[1661] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1662] = 65292;
      aint1[1663] = 65292;
      aint1[1664] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1665] = 65293;
      aint1[1666] = 65293;
      aint1[1667] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1668] = 65294;
      aint1[1669] = 65294;
      aint1[1670] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1671] = 65295;
      aint1[1672] = 65295;
      aint1[1673] = sprnqaa.spr_uFE3B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1674] = 65296;
      aint1[1675] = 65305;
      aint1[1676] = sprnqaa.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1677] = 65306;
      aint1[1678] = 65306;
      aint1[1679] = sprnqaa.spr_u2046_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1680] = 65307;
      aint1[1681] = 65312;
      aint1[1682] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1683] = 65313;
      aint1[1684] = 65338;
      aint1[1685] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1686] = 65339;
      aint1[1687] = 65344;
      aint1[1688] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1689] = 65345;
      aint1[1690] = 65370;
      aint1[1691] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1692] = 65371;
      aint1[1693] = 65381;
      aint1[1694] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1695] = 65382;
      aint1[1696] = 65503;
      aint1[1697] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1698] = 65504;
      aint1[1699] = 65505;
      aint1[1700] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1701] = 65506;
      aint1[1702] = 65508;
      aint1[1703] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1704] = 65509;
      aint1[1705] = 65510;
      aint1[1706] = sprnqaa.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1707] = 65511;
      aint1[1708] = 65511;
      aint1[1709] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1710] = 65512;
      aint1[1711] = 65518;
      aint1[1712] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1713] = 65519;
      aint1[1714] = 65528;
      aint1[1715] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1716] = 65529;
      aint1[1717] = 65531;
      aint1[1718] = sprnqaa.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1719] = 65532;
      aint1[1720] = 65533;
      aint1[1721] = sprnqaa.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
      aint1[1722] = 65534;
      aint1[1723] = 65535;
      aint1[1724] = sprnqaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */();
      spr_u2013_ = aint1;
      int[] aint2 = new int[93];
      j5 = 1;
      aint2[0] = 61440;
      aint2[1] = 61695;
      aint2[2] = sprdyaa.spr_u203C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[3] = 11904;
      aint2[4] = 12031;
      aint2[5] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[6] = 12288;
      aint2[7] = 12351;
      aint2[8] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[9] = 12352;
      aint2[10] = 12447;
      aint2[11] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[12] = 12448;
      aint2[13] = 12543;
      aint2[14] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[15] = 12544;
      aint2[16] = 12591;
      aint2[17] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[18] = 12592;
      aint2[19] = 12687;
      aint2[20] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[21] = 12736;
      aint2[22] = 12783;
      aint2[23] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[24] = 12784;
      aint2[25] = 12799;
      aint2[26] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[27] = 12800;
      aint2[28] = 13055;
      aint2[29] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[30] = 13056;
      aint2[31] = 13311;
      aint2[32] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[33] = 13312;
      aint2[34] = 19903;
      aint2[35] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[36] = 19968;
      aint2[37] = 40959;
      aint2[38] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[39] = 44032;
      aint2[40] = 55215;
      aint2[41] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[42] = 63744;
      aint2[43] = 64255;
      aint2[44] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[45] = 65072;
      aint2[46] = 65103;
      aint2[47] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[48] = 65281;
      aint2[49] = 65535;
      aint2[50] = sprdyaa.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      aint2[51] = 1424;
      aint2[52] = 1535;
      aint2[53] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[54] = 1536;
      aint2[55] = 1791;
      aint2[56] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[57] = 1872;
      aint2[58] = 1919;
      aint2[59] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[60] = 2304;
      aint2[61] = 2431;
      aint2[62] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[63] = 2432;
      aint2[64] = 2559;
      aint2[65] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[66] = 2560;
      aint2[67] = 2687;
      aint2[68] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[69] = 2688;
      aint2[70] = 2815;
      aint2[71] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[72] = 2816;
      aint2[73] = 2943;
      aint2[74] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[75] = 2944;
      aint2[76] = 3071;
      aint2[77] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[78] = 3072;
      aint2[79] = 3199;
      aint2[80] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[81] = 3200;
      aint2[82] = 3327;
      aint2[83] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[84] = 3328;
      aint2[85] = 3455;
      aint2[86] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[87] = 3456;
      aint2[88] = 3583;
      aint2[89] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      aint2[90] = 3584;
      aint2[91] = 3711;
      aint2[92] = sprdyaa.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
      spr_u00A7_ = aint2;
      char[] achar4 = new char[4];
      j5 = 1;
      achar4[0] = ',';
      achar4[1] = '.';
      achar4[2] = 12289;
      achar4[3] = 12290;
      spr_uFE3C_ = achar4;
      char[] achar5 = new char[636];
      j5 = 1;
      achar5[0] = '(';
      achar5[1] = ')';
      achar5[2] = ')';
      achar5[3] = '(';
      achar5[4] = '<';
      achar5[5] = '>';
      achar5[6] = '>';
      achar5[7] = '<';
      achar5[8] = '[';
      achar5[9] = ']';
      achar5[10] = ']';
      achar5[11] = '[';
      achar5[12] = '{';
      achar5[13] = '}';
      achar5[14] = '}';
      achar5[15] = '{';
      achar5[16] = 171;
      achar5[17] = 187;
      achar5[18] = 187;
      achar5[19] = 171;
      achar5[20] = 8249;
      achar5[21] = 8250;
      achar5[22] = 8250;
      achar5[23] = 8249;
      achar5[24] = 8261;
      achar5[25] = 8262;
      achar5[26] = 8262;
      achar5[27] = 8261;
      achar5[28] = 8317;
      achar5[29] = 8318;
      achar5[30] = 8318;
      achar5[31] = 8317;
      achar5[32] = 8333;
      achar5[33] = 8334;
      achar5[34] = 8334;
      achar5[35] = 8333;
      achar5[36] = 8712;
      achar5[37] = 8715;
      achar5[38] = 8713;
      achar5[39] = 8716;
      achar5[40] = 8714;
      achar5[41] = 8717;
      achar5[42] = 8715;
      achar5[43] = 8712;
      achar5[44] = 8716;
      achar5[45] = 8713;
      achar5[46] = 8717;
      achar5[47] = 8714;
      achar5[48] = 8725;
      achar5[49] = 10741;
      achar5[50] = 8764;
      achar5[51] = 8765;
      achar5[52] = 8765;
      achar5[53] = 8764;
      achar5[54] = 8771;
      achar5[55] = 8909;
      achar5[56] = 8786;
      achar5[57] = 8787;
      achar5[58] = 8787;
      achar5[59] = 8786;
      achar5[60] = 8788;
      achar5[61] = 8789;
      achar5[62] = 8789;
      achar5[63] = 8788;
      achar5[64] = 8804;
      achar5[65] = 8805;
      achar5[66] = 8805;
      achar5[67] = 8804;
      achar5[68] = 8806;
      achar5[69] = 8807;
      achar5[70] = 8807;
      achar5[71] = 8806;
      achar5[72] = 8808;
      achar5[73] = 8809;
      achar5[74] = 8809;
      achar5[75] = 8808;
      achar5[76] = 8810;
      achar5[77] = 8811;
      achar5[78] = 8811;
      achar5[79] = 8810;
      achar5[80] = 8814;
      achar5[81] = 8815;
      achar5[82] = 8815;
      achar5[83] = 8814;
      achar5[84] = 8816;
      achar5[85] = 8817;
      achar5[86] = 8817;
      achar5[87] = 8816;
      achar5[88] = 8818;
      achar5[89] = 8819;
      achar5[90] = 8819;
      achar5[91] = 8818;
      achar5[92] = 8820;
      achar5[93] = 8821;
      achar5[94] = 8821;
      achar5[95] = 8820;
      achar5[96] = 8822;
      achar5[97] = 8823;
      achar5[98] = 8823;
      achar5[99] = 8822;
      achar5[100] = 8824;
      achar5[101] = 8825;
      achar5[102] = 8825;
      achar5[103] = 8824;
      achar5[104] = 8826;
      achar5[105] = 8827;
      achar5[106] = 8827;
      achar5[107] = 8826;
      achar5[108] = 8828;
      achar5[109] = 8829;
      achar5[110] = 8829;
      achar5[111] = 8828;
      achar5[112] = 8830;
      achar5[113] = 8831;
      achar5[114] = 8831;
      achar5[115] = 8830;
      achar5[116] = 8832;
      achar5[117] = 8833;
      achar5[118] = 8833;
      achar5[119] = 8832;
      achar5[120] = 8834;
      achar5[121] = 8835;
      achar5[122] = 8835;
      achar5[123] = 8834;
      achar5[124] = 8836;
      achar5[125] = 8837;
      achar5[126] = 8837;
      achar5[127] = 8836;
      achar5[128] = 8838;
      achar5[129] = 8839;
      achar5[130] = 8839;
      achar5[131] = 8838;
      achar5[132] = 8840;
      achar5[133] = 8841;
      achar5[134] = 8841;
      achar5[135] = 8840;
      achar5[136] = 8842;
      achar5[137] = 8843;
      achar5[138] = 8843;
      achar5[139] = 8842;
      achar5[140] = 8847;
      achar5[141] = 8848;
      achar5[142] = 8848;
      achar5[143] = 8847;
      achar5[144] = 8849;
      achar5[145] = 8850;
      achar5[146] = 8850;
      achar5[147] = 8849;
      achar5[148] = 8856;
      achar5[149] = 10680;
      achar5[150] = 8866;
      achar5[151] = 8867;
      achar5[152] = 8867;
      achar5[153] = 8866;
      achar5[154] = 8870;
      achar5[155] = 10974;
      achar5[156] = 8872;
      achar5[157] = 10980;
      achar5[158] = 8873;
      achar5[159] = 10979;
      achar5[160] = 8875;
      achar5[161] = 10981;
      achar5[162] = 8880;
      achar5[163] = 8881;
      achar5[164] = 8881;
      achar5[165] = 8880;
      achar5[166] = 8882;
      achar5[167] = 8883;
      achar5[168] = 8883;
      achar5[169] = 8882;
      achar5[170] = 8884;
      achar5[171] = 8885;
      achar5[172] = 8885;
      achar5[173] = 8884;
      achar5[174] = 8886;
      achar5[175] = 8887;
      achar5[176] = 8887;
      achar5[177] = 8886;
      achar5[178] = 8905;
      achar5[179] = 8906;
      achar5[180] = 8906;
      achar5[181] = 8905;
      achar5[182] = 8907;
      achar5[183] = 8908;
      achar5[184] = 8908;
      achar5[185] = 8907;
      achar5[186] = 8909;
      achar5[187] = 8771;
      achar5[188] = 8912;
      achar5[189] = 8913;
      achar5[190] = 8913;
      achar5[191] = 8912;
      achar5[192] = 8918;
      achar5[193] = 8919;
      achar5[194] = 8919;
      achar5[195] = 8918;
      achar5[196] = 8920;
      achar5[197] = 8921;
      achar5[198] = 8921;
      achar5[199] = 8920;
      achar5[200] = 8922;
      achar5[201] = 8923;
      achar5[202] = 8923;
      achar5[203] = 8922;
      achar5[204] = 8924;
      achar5[205] = 8925;
      achar5[206] = 8925;
      achar5[207] = 8924;
      achar5[208] = 8926;
      achar5[209] = 8927;
      achar5[210] = 8927;
      achar5[211] = 8926;
      achar5[212] = 8928;
      achar5[213] = 8929;
      achar5[214] = 8929;
      achar5[215] = 8928;
      achar5[216] = 8930;
      achar5[217] = 8931;
      achar5[218] = 8931;
      achar5[219] = 8930;
      achar5[220] = 8932;
      achar5[221] = 8933;
      achar5[222] = 8933;
      achar5[223] = 8932;
      achar5[224] = 8934;
      achar5[225] = 8935;
      achar5[226] = 8935;
      achar5[227] = 8934;
      achar5[228] = 8936;
      achar5[229] = 8937;
      achar5[230] = 8937;
      achar5[231] = 8936;
      achar5[232] = 8938;
      achar5[233] = 8939;
      achar5[234] = 8939;
      achar5[235] = 8938;
      achar5[236] = 8940;
      achar5[237] = 8941;
      achar5[238] = 8941;
      achar5[239] = 8940;
      achar5[240] = 8944;
      achar5[241] = 8945;
      achar5[242] = 8945;
      achar5[243] = 8944;
      achar5[244] = 8946;
      achar5[245] = 8954;
      achar5[246] = 8947;
      achar5[247] = 8955;
      achar5[248] = 8948;
      achar5[249] = 8956;
      achar5[250] = 8950;
      achar5[251] = 8957;
      achar5[252] = 8951;
      achar5[253] = 8958;
      achar5[254] = 8954;
      achar5[255] = 8946;
      achar5[256] = 8955;
      achar5[257] = 8947;
      achar5[258] = 8956;
      achar5[259] = 8948;
      achar5[260] = 8957;
      achar5[261] = 8950;
      achar5[262] = 8958;
      achar5[263] = 8951;
      achar5[264] = 8968;
      achar5[265] = 8969;
      achar5[266] = 8969;
      achar5[267] = 8968;
      achar5[268] = 8970;
      achar5[269] = 8971;
      achar5[270] = 8971;
      achar5[271] = 8970;
      achar5[272] = 9001;
      achar5[273] = 9002;
      achar5[274] = 9002;
      achar5[275] = 9001;
      achar5[276] = 10088;
      achar5[277] = 10089;
      achar5[278] = 10089;
      achar5[279] = 10088;
      achar5[280] = 10090;
      achar5[281] = 10091;
      achar5[282] = 10091;
      achar5[283] = 10090;
      achar5[284] = 10092;
      achar5[285] = 10093;
      achar5[286] = 10093;
      achar5[287] = 10092;
      achar5[288] = 10094;
      achar5[289] = 10095;
      achar5[290] = 10095;
      achar5[291] = 10094;
      achar5[292] = 10096;
      achar5[293] = 10097;
      achar5[294] = 10097;
      achar5[295] = 10096;
      achar5[296] = 10098;
      achar5[297] = 10099;
      achar5[298] = 10099;
      achar5[299] = 10098;
      achar5[300] = 10100;
      achar5[301] = 10101;
      achar5[302] = 10101;
      achar5[303] = 10100;
      achar5[304] = 10197;
      achar5[305] = 10198;
      achar5[306] = 10198;
      achar5[307] = 10197;
      achar5[308] = 10205;
      achar5[309] = 10206;
      achar5[310] = 10206;
      achar5[311] = 10205;
      achar5[312] = 10210;
      achar5[313] = 10211;
      achar5[314] = 10211;
      achar5[315] = 10210;
      achar5[316] = 10212;
      achar5[317] = 10213;
      achar5[318] = 10213;
      achar5[319] = 10212;
      achar5[320] = 10214;
      achar5[321] = 10215;
      achar5[322] = 10215;
      achar5[323] = 10214;
      achar5[324] = 10216;
      achar5[325] = 10217;
      achar5[326] = 10217;
      achar5[327] = 10216;
      achar5[328] = 10218;
      achar5[329] = 10219;
      achar5[330] = 10219;
      achar5[331] = 10218;
      achar5[332] = 10627;
      achar5[333] = 10628;
      achar5[334] = 10628;
      achar5[335] = 10627;
      achar5[336] = 10629;
      achar5[337] = 10630;
      achar5[338] = 10630;
      achar5[339] = 10629;
      achar5[340] = 10631;
      achar5[341] = 10632;
      achar5[342] = 10632;
      achar5[343] = 10631;
      achar5[344] = 10633;
      achar5[345] = 10634;
      achar5[346] = 10634;
      achar5[347] = 10633;
      achar5[348] = 10635;
      achar5[349] = 10636;
      achar5[350] = 10636;
      achar5[351] = 10635;
      achar5[352] = 10637;
      achar5[353] = 10640;
      achar5[354] = 10638;
      achar5[355] = 10639;
      achar5[356] = 10639;
      achar5[357] = 10638;
      achar5[358] = 10640;
      achar5[359] = 10637;
      achar5[360] = 10641;
      achar5[361] = 10642;
      achar5[362] = 10642;
      achar5[363] = 10641;
      achar5[364] = 10643;
      achar5[365] = 10644;
      achar5[366] = 10644;
      achar5[367] = 10643;
      achar5[368] = 10645;
      achar5[369] = 10646;
      achar5[370] = 10646;
      achar5[371] = 10645;
      achar5[372] = 10647;
      achar5[373] = 10648;
      achar5[374] = 10648;
      achar5[375] = 10647;
      achar5[376] = 10680;
      achar5[377] = 8856;
      achar5[378] = 10688;
      achar5[379] = 10689;
      achar5[380] = 10689;
      achar5[381] = 10688;
      achar5[382] = 10692;
      achar5[383] = 10693;
      achar5[384] = 10693;
      achar5[385] = 10692;
      achar5[386] = 10703;
      achar5[387] = 10704;
      achar5[388] = 10704;
      achar5[389] = 10703;
      achar5[390] = 10705;
      achar5[391] = 10706;
      achar5[392] = 10706;
      achar5[393] = 10705;
      achar5[394] = 10708;
      achar5[395] = 10709;
      achar5[396] = 10709;
      achar5[397] = 10708;
      achar5[398] = 10712;
      achar5[399] = 10713;
      achar5[400] = 10713;
      achar5[401] = 10712;
      achar5[402] = 10714;
      achar5[403] = 10715;
      achar5[404] = 10715;
      achar5[405] = 10714;
      achar5[406] = 10741;
      achar5[407] = 8725;
      achar5[408] = 10744;
      achar5[409] = 10745;
      achar5[410] = 10745;
      achar5[411] = 10744;
      achar5[412] = 10748;
      achar5[413] = 10749;
      achar5[414] = 10749;
      achar5[415] = 10748;
      achar5[416] = 10795;
      achar5[417] = 10796;
      achar5[418] = 10796;
      achar5[419] = 10795;
      achar5[420] = 10797;
      achar5[421] = 10796;
      achar5[422] = 10798;
      achar5[423] = 10797;
      achar5[424] = 10804;
      achar5[425] = 10805;
      achar5[426] = 10805;
      achar5[427] = 10804;
      achar5[428] = 10812;
      achar5[429] = 10813;
      achar5[430] = 10813;
      achar5[431] = 10812;
      achar5[432] = 10852;
      achar5[433] = 10853;
      achar5[434] = 10853;
      achar5[435] = 10852;
      achar5[436] = 10873;
      achar5[437] = 10874;
      achar5[438] = 10874;
      achar5[439] = 10873;
      achar5[440] = 10877;
      achar5[441] = 10878;
      achar5[442] = 10878;
      achar5[443] = 10877;
      achar5[444] = 10879;
      achar5[445] = 10880;
      achar5[446] = 10880;
      achar5[447] = 10879;
      achar5[448] = 10881;
      achar5[449] = 10882;
      achar5[450] = 10882;
      achar5[451] = 10881;
      achar5[452] = 10883;
      achar5[453] = 10884;
      achar5[454] = 10884;
      achar5[455] = 10883;
      achar5[456] = 10891;
      achar5[457] = 10892;
      achar5[458] = 10892;
      achar5[459] = 10891;
      achar5[460] = 10897;
      achar5[461] = 10898;
      achar5[462] = 10898;
      achar5[463] = 10897;
      achar5[464] = 10899;
      achar5[465] = 10900;
      achar5[466] = 10900;
      achar5[467] = 10899;
      achar5[468] = 10901;
      achar5[469] = 10902;
      achar5[470] = 10902;
      achar5[471] = 10901;
      achar5[472] = 10903;
      achar5[473] = 10904;
      achar5[474] = 10904;
      achar5[475] = 10903;
      achar5[476] = 10905;
      achar5[477] = 10906;
      achar5[478] = 10906;
      achar5[479] = 10905;
      achar5[480] = 10907;
      achar5[481] = 10908;
      achar5[482] = 10908;
      achar5[483] = 10907;
      achar5[484] = 10913;
      achar5[485] = 10914;
      achar5[486] = 10914;
      achar5[487] = 10913;
      achar5[488] = 10918;
      achar5[489] = 10919;
      achar5[490] = 10919;
      achar5[491] = 10918;
      achar5[492] = 10920;
      achar5[493] = 10921;
      achar5[494] = 10921;
      achar5[495] = 10920;
      achar5[496] = 10922;
      achar5[497] = 10923;
      achar5[498] = 10923;
      achar5[499] = 10922;
      achar5[500] = 10924;
      achar5[501] = 10925;
      achar5[502] = 10925;
      achar5[503] = 10924;
      achar5[504] = 10927;
      achar5[505] = 10928;
      achar5[506] = 10928;
      achar5[507] = 10927;
      achar5[508] = 10931;
      achar5[509] = 10932;
      achar5[510] = 10932;
      achar5[511] = 10931;
      achar5[512] = 10939;
      achar5[513] = 10940;
      achar5[514] = 10940;
      achar5[515] = 10939;
      achar5[516] = 10941;
      achar5[517] = 10942;
      achar5[518] = 10942;
      achar5[519] = 10941;
      achar5[520] = 10943;
      achar5[521] = 10944;
      achar5[522] = 10944;
      achar5[523] = 10943;
      achar5[524] = 10945;
      achar5[525] = 10946;
      achar5[526] = 10946;
      achar5[527] = 10945;
      achar5[528] = 10947;
      achar5[529] = 10948;
      achar5[530] = 10948;
      achar5[531] = 10947;
      achar5[532] = 10949;
      achar5[533] = 10950;
      achar5[534] = 10950;
      achar5[535] = 10949;
      achar5[536] = 10957;
      achar5[537] = 10958;
      achar5[538] = 10958;
      achar5[539] = 10957;
      achar5[540] = 10959;
      achar5[541] = 10960;
      achar5[542] = 10960;
      achar5[543] = 10959;
      achar5[544] = 10961;
      achar5[545] = 10962;
      achar5[546] = 10962;
      achar5[547] = 10961;
      achar5[548] = 10963;
      achar5[549] = 10964;
      achar5[550] = 10964;
      achar5[551] = 10963;
      achar5[552] = 10965;
      achar5[553] = 10966;
      achar5[554] = 10966;
      achar5[555] = 10965;
      achar5[556] = 10974;
      achar5[557] = 8870;
      achar5[558] = 10979;
      achar5[559] = 8873;
      achar5[560] = 10980;
      achar5[561] = 8872;
      achar5[562] = 10981;
      achar5[563] = 8875;
      achar5[564] = 10988;
      achar5[565] = 10989;
      achar5[566] = 10989;
      achar5[567] = 10988;
      achar5[568] = 10999;
      achar5[569] = 11000;
      achar5[570] = 11000;
      achar5[571] = 10999;
      achar5[572] = 11001;
      achar5[573] = 11002;
      achar5[574] = 11002;
      achar5[575] = 11001;
      achar5[576] = 12296;
      achar5[577] = 12297;
      achar5[578] = 12297;
      achar5[579] = 12296;
      achar5[580] = 12298;
      achar5[581] = 12299;
      achar5[582] = 12299;
      achar5[583] = 12298;
      achar5[584] = 12300;
      achar5[585] = 12301;
      achar5[586] = 12301;
      achar5[587] = 12300;
      achar5[588] = 12302;
      achar5[589] = 12303;
      achar5[590] = 12303;
      achar5[591] = 12302;
      achar5[592] = 12304;
      achar5[593] = 12305;
      achar5[594] = 12305;
      achar5[595] = 12304;
      achar5[596] = 12308;
      achar5[597] = 12309;
      achar5[598] = 12309;
      achar5[599] = 12308;
      achar5[600] = 12310;
      achar5[601] = 12311;
      achar5[602] = 12311;
      achar5[603] = 12310;
      achar5[604] = 12312;
      achar5[605] = 12313;
      achar5[606] = 12313;
      achar5[607] = 12312;
      achar5[608] = 12314;
      achar5[609] = 12315;
      achar5[610] = 12315;
      achar5[611] = 12314;
      achar5[612] = '（';
      achar5[613] = '）';
      achar5[614] = '）';
      achar5[615] = '（';
      achar5[616] = '＜';
      achar5[617] = '＞';
      achar5[618] = '＞';
      achar5[619] = '＜';
      achar5[620] = '［';
      achar5[621] = '］';
      achar5[622] = '］';
      achar5[623] = '［';
      achar5[624] = '｛';
      achar5[625] = '｝';
      achar5[626] = '｝';
      achar5[627] = '｛';
      achar5[628] = '｟';
      achar5[629] = '｠';
      achar5[630] = '｠';
      achar5[631] = '｟';
      achar5[632] = '｢';
      achar5[633] = '｣';
      achar5[634] = '｣';
      achar5[635] = '｢';
      spr_u00B6_ = achar5;
      char[] achar6 = new char[4];
      j5 = 1;
      achar6[0] = ' ';
      achar6[1] = 8194;
      achar6[2] = 8195;
      achar6[3] = 12288;
      spr_u2122_ = achar6;
      char[] achar7 = new char[15];
      j5 = 1;
      achar7[0] = 160;
      achar7[1] = 6158;
      achar7[2] = 8192;
      achar7[3] = 8193;
      achar7[4] = 8196;
      achar7[5] = 8197;
      achar7[6] = 8198;
      achar7[7] = 8199;
      achar7[8] = 8200;
      achar7[9] = 8201;
      achar7[10] = 8202;
      achar7[11] = 8203;
      achar7[12] = 8287;
      achar7[13] = 8239;
      achar7[14] = '\ufeff';
      spr_u232C_ = achar7;

      int a;
      for (int b3 = a = 0; b3 < spr_u2013_.length; b3 = a) {
         int i = spr_u2013_[a] & 65535;
         int j = spr_u2013_[a + 1] & 65535;
         int k = (byte)(spr_u2013_[a + 2] & 65535);

         for (int k1 = i; k1 <= j; k1 = i) {
            int i5 = i;
            j5 = k & 0xFF;
            i++;
            spr_u203B_[i5] = j5;
         }

         a += 3;
      }

      for (int l1 = a = 0; l1 < spr_uFE3C_.length; l1 = a) {
         char c0 = spr_uFE3C_[a];
         j5 = spr_u203B_[spr_uFE3C_[a]] | 64;
         a++;
         spr_u203B_[c0] = j5;
      }

      for (int i2 = a = 19968; i2 <= 40959; i2 = a) {
         int l3 = a;
         j5 = spr_u203B_[a] | 128;
         a++;
         spr_u203B_[l3] = j5;
      }

      for (int j2 = a = 13312; j2 <= 19903; j2 = a) {
         int i4 = a;
         j5 = spr_u203B_[a] | 128;
         a++;
         spr_u203B_[i4] = j5;
      }

      for (int k2 = a = 63744; k2 <= 64255; k2 = a) {
         int j4 = a;
         j5 = spr_u203B_[a] | 128;
         a++;
         spr_u203B_[j4] = j5;
      }

      for (int b4 = 0; b4 < spr_u00A7_.length; b4 = b4) {
         int l = spr_u00A7_[b4 + 1] & 65535;
         int i1 = (spr_u00A7_[b4 + 2] & 65535) << 8;

         int j1;
         for (int l2 = j1 = spr_u00A7_[b4] & 65535; l2 <= l; l2 = j1) {
            int k4 = j1;
            j5 = spr_u203B_[j1] | i1;
            j1++;
            spr_u203B_[k4] = j5;
         }

         b4 += 3;
      }

      for (int i3 = a = 0; i3 < spr_u2122_.length; i3 = a) {
         char c1 = spr_u2122_[a];
         j5 = spr_u203B_[spr_u2122_[a]] | 1024;
         a++;
         spr_u203B_[c1] = j5;
      }

      for (int j3 = a = 0; j3 < spr_u232C_.length; j3 = a) {
         char c2 = spr_u232C_[a];
         j5 = spr_u203B_[spr_u232C_[a]] | 2048;
         a++;
         spr_u203B_[c2] = j5;
      }

      for (int k3 = a = 0; k3 < spr_u2019_.length; k3 = a) {
         int l4 = a;
         char c4 = (char)a;
         a++;
         spr_u2019_[l4] = c4;
      }

      for (int b5 = 0; b5 < spr_u00B6_.length; b5 = b5) {
         char c3 = spr_u00B6_[b5];
         char c5 = spr_u00B6_[b5 + 1];
         b5 += 2;
         spr_u2019_[c3] = c5;
      }

      spr_u21A0__u25A5_/* $VF was: spr↠▥ */();
   }

   public static void spr_u2519__u25A5_(com.spire.presentation.packages.sprnqaa[] arg0, byte[][] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      byte[] recoveredValue3 = arg1[0];
      byte recoveredValue4 = recoveredValue3[recoveredValue2];
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = (recoveredValue5 & 1);
      com.spire.presentation.packages.sprnqaa recoveredValue12;
      joinrecoveredValue7: {
if (recoveredValue6 == 0) {
         com.spire.presentation.packages.sprnqaa recoveredValue8 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
         recoveredValue12 = (com.spire.presentation.packages.sprnqaa)(recoveredValue8);
         break joinrecoveredValue7;
      } else {
         com.spire.presentation.packages.sprnqaa recoveredValue10 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
         recoveredValue12 = (com.spire.presentation.packages.sprnqaa)(recoveredValue10);
         break joinrecoveredValue7;
      }
      }
      com.spire.presentation.packages.sprnqaa recoveredValue13 = recoveredValue12;
      int recoveredValue15 = (int)(recoveredValue2);
      com.spire.presentation.packages.sprnqaa recoveredValue16 = (com.spire.presentation.packages.sprnqaa)(recoveredValue13);
      int recoveredValue17 = (int)(recoveredValue2);
      int recoveredValue1013;
      com.spire.presentation.packages.sprnqaa recoveredValue1014;
      loopExitrecoveredValue14: {
looprecoveredValue18: while (true) {
         if (recoveredValue17 >= recoveredValue1) {
            recoveredValue1013 = (int)(recoveredValue15);
recoveredValue1014 = (com.spire.presentation.packages.sprnqaa)(recoveredValue16);
            break loopExitrecoveredValue14;
         } else {
            int recoveredValue20 = recoveredValue15;
            byte[] recoveredValue21 = arg1[0];
            byte recoveredValue22 = recoveredValue21[recoveredValue15];
            int recoveredValue23 = (recoveredValue22 & 255);
            int recoveredValue24 = (recoveredValue23 & 1);
            int recoveredValue28;
            joinrecoveredValue25: {
      if (recoveredValue24 == 0) {
               recoveredValue28 = (int)(0);
               break joinrecoveredValue25;
            } else {
               recoveredValue28 = (int)(1);
               break joinrecoveredValue25;
            }
            }
            int recoveredValue29 = recoveredValue28;
            int recoveredValue31 = (int)(recoveredValue20);
            int recoveredValue32 = (int)(recoveredValue20);
            int recoveredValue47;
            loopExitrecoveredValue30: {
      looprecoveredValue33: while (true) {
               if (recoveredValue32 >= recoveredValue1) {
                  recoveredValue47 = (int)(recoveredValue31);
                  break loopExitrecoveredValue30;
               } else {
                  byte[] recoveredValue35 = arg1[0];
                  byte recoveredValue36 = recoveredValue35[recoveredValue31];
                  int recoveredValue37 = (recoveredValue36 & 255);
                  int recoveredValue38 = (recoveredValue37 & 1);
                  int recoveredValue42;
                  joinrecoveredValue39: {
            if (recoveredValue38 == 0) {
                     recoveredValue42 = (int)(0);
                     break joinrecoveredValue39;
                  } else {
                     recoveredValue42 = (int)(1);
                     break joinrecoveredValue39;
                  }
                  }
                  if (recoveredValue42 != recoveredValue29) {
                     recoveredValue47 = (int)(recoveredValue31);
                     break loopExitrecoveredValue30;
                  } else {
                     int recoveredValue44 = recoveredValue31 + (1);
                     int recoveredValue45 = (int)(recoveredValue44);
                     int recoveredValue46 = (int)(recoveredValue44);
                     recoveredValue31 = recoveredValue45;
                     recoveredValue32 = recoveredValue46;
                     continue looprecoveredValue33;
                  }
               }
            }
            }
            int recoveredValue51;
            joinrecoveredValue48: {
      if (recoveredValue47 >= recoveredValue1) {
               recoveredValue51 = (int)(0);
               break joinrecoveredValue48;
            } else {
               recoveredValue51 = (int)(1);
               break joinrecoveredValue48;
            }
            }
            int recoveredValue52 = (recoveredValue29 ^ recoveredValue51);
            int recoveredValue53 = recoveredValue52;
            com.spire.presentation.packages.sprnqaa recoveredValue59;
            joinrecoveredValue54: {
      if (recoveredValue29 == 0) {
               com.spire.presentation.packages.sprnqaa recoveredValue55 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
               recoveredValue59 = (com.spire.presentation.packages.sprnqaa)(recoveredValue55);
               break joinrecoveredValue54;
            } else {
               com.spire.presentation.packages.sprnqaa recoveredValue57 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
               recoveredValue59 = (com.spire.presentation.packages.sprnqaa)(recoveredValue57);
               break joinrecoveredValue54;
            }
            }
            com.spire.presentation.packages.sprnqaa recoveredValue60 = recoveredValue59;
            com.spire.presentation.packages.sprnqaa recoveredValue61 = recoveredValue16;
            int recoveredValue62 = recoveredValue15;
            com.spire.presentation.packages.sprnqaa recoveredValue64 = (com.spire.presentation.packages.sprnqaa)(recoveredValue16);
            com.spire.presentation.packages.sprnqaa recoveredValue65 = (com.spire.presentation.packages.sprnqaa)(recoveredValue61);
            int recoveredValue66 = (int)(recoveredValue62);
            int recoveredValue67 = (int)(recoveredValue15);
            com.spire.presentation.packages.sprnqaa recoveredValue102;
            com.spire.presentation.packages.sprnqaa recoveredValue103;
            int recoveredValue104;
            loopExitrecoveredValue63: {
      looprecoveredValue68: while (true) {
               if (recoveredValue67 >= recoveredValue47) {
                  recoveredValue102 = (com.spire.presentation.packages.sprnqaa)(recoveredValue64);
      recoveredValue103 = (com.spire.presentation.packages.sprnqaa)(recoveredValue65);
      recoveredValue104 = (int)(recoveredValue66);
                  break loopExitrecoveredValue63;
               } else {
                  com.spire.presentation.packages.sprnqaa recoveredValue70 = arg0[recoveredValue66];
                  com.spire.presentation.packages.sprnqaa recoveredValue71 = com.spire.presentation.packages.sprnqaa.spr_u2122_;
                  joinrecoveredValue72: {
            if (((java.lang.Object)(recoveredValue70)) != ((java.lang.Object)(recoveredValue71))) {
                     com.spire.presentation.packages.sprnqaa recoveredValue73 = arg0[recoveredValue66];
                     com.spire.presentation.packages.sprnqaa recoveredValue74 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                     joinrecoveredValue75: {
               if (((java.lang.Object)(recoveredValue73)) != ((java.lang.Object)(recoveredValue74))) {
                        
                        break joinrecoveredValue75;
                     } else {
                        com.spire.presentation.packages.sprnqaa recoveredValue77 = com.spire.presentation.packages.sprnqaa.spr_u2023_;
                        if (((java.lang.Object)(recoveredValue65)) != ((java.lang.Object)(recoveredValue77))) {
                           
                           break joinrecoveredValue75;
                        } else {
                           com.spire.presentation.packages.sprnqaa recoveredValue79 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                           ((java.lang.Object[])(arg0))[recoveredValue66] = recoveredValue79;
                           
                           break joinrecoveredValue75;
                        }
                     }
                     }
                     
                     break joinrecoveredValue72;
                  } else {
                     ((java.lang.Object[])(arg0))[recoveredValue66] = recoveredValue64;
                     
                     break joinrecoveredValue72;
                  }
                  }
                  com.spire.presentation.packages.sprnqaa recoveredValue83 = arg0[recoveredValue66];
                  com.spire.presentation.packages.sprnqaa recoveredValue84 = recoveredValue83;
                  com.spire.presentation.packages.sprnqaa recoveredValue85 = arg0[recoveredValue66];
                  com.spire.presentation.packages.sprnqaa recoveredValue86 = com.spire.presentation.packages.sprnqaa.spr_u2023_;
                  joinrecoveredValue87: {
            if (((java.lang.Object)(recoveredValue85)) != ((java.lang.Object)(recoveredValue86))) {
                     
                     break joinrecoveredValue87;
                  } else {
                     com.spire.presentation.packages.sprnqaa recoveredValue89 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                     ((java.lang.Object[])(arg0))[recoveredValue66] = recoveredValue89;
                     
                     break joinrecoveredValue87;
                  }
                  }
                  boolean recoveredValue91 = com.spire.presentation.packages.sprtyaa.spr_u2527__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue84));
                  com.spire.presentation.packages.sprnqaa recoveredValue96;
                  joinrecoveredValue92: {
            if ((recoveredValue91 ? 1 : 0) == 0) {
                     recoveredValue96 = (com.spire.presentation.packages.sprnqaa)(recoveredValue65);
                     break joinrecoveredValue92;
                  } else {
                     com.spire.presentation.packages.sprnqaa recoveredValue94 = recoveredValue84;
                     recoveredValue96 = (com.spire.presentation.packages.sprnqaa)(recoveredValue94);
                     break joinrecoveredValue92;
                  }
                  }
                  int recoveredValue97 = recoveredValue66 + (1);
                  com.spire.presentation.packages.sprnqaa recoveredValue98 = (com.spire.presentation.packages.sprnqaa)(recoveredValue84);
                  com.spire.presentation.packages.sprnqaa recoveredValue99 = (com.spire.presentation.packages.sprnqaa)(recoveredValue96);
                  int recoveredValue100 = (int)(recoveredValue97);
                  int recoveredValue101 = (int)(recoveredValue97);
                  recoveredValue64 = recoveredValue98;
                  recoveredValue65 = recoveredValue99;
                  recoveredValue66 = recoveredValue100;
                  recoveredValue67 = recoveredValue101;
                  continue looprecoveredValue68;
               }
            }
            }
            int recoveredValue105 = (recoveredValue15 + 1);
            int recoveredValue106 = recoveredValue105;
            int recoveredValue108 = (int)(recoveredValue106);
            int recoveredValue109 = (int)(recoveredValue105);
            int recoveredValue150;
            loopExitrecoveredValue107: {
      looprecoveredValue110: while (true) {
               int recoveredValue111 = (recoveredValue47 - 1);
               if (recoveredValue109 >= recoveredValue111) {
                  recoveredValue150 = (int)(recoveredValue108);
                  break loopExitrecoveredValue107;
               } else {
                  com.spire.presentation.packages.sprnqaa recoveredValue113 = arg0[recoveredValue108];
                  com.spire.presentation.packages.sprnqaa recoveredValue114 = com.spire.presentation.packages.sprnqaa.spr_uFE3B_;
                  joinrecoveredValue115: {
            if (((java.lang.Object)(recoveredValue113)) != ((java.lang.Object)(recoveredValue114))) {
                     com.spire.presentation.packages.sprnqaa recoveredValue116 = arg0[recoveredValue108];
                     com.spire.presentation.packages.sprnqaa recoveredValue117 = com.spire.presentation.packages.sprnqaa.spr_u2046_;
                     if (((java.lang.Object)(recoveredValue116)) != ((java.lang.Object)(recoveredValue117))) {
                        
                        break joinrecoveredValue115;
                     } else {
                        int recoveredValue119 = (recoveredValue108 - 1);
                        com.spire.presentation.packages.sprnqaa recoveredValue120 = arg0[recoveredValue119];
                        int recoveredValue121 = (recoveredValue108 + 1);
                        com.spire.presentation.packages.sprnqaa recoveredValue122 = arg0[recoveredValue121];
                        if (((java.lang.Object)(recoveredValue120)) != ((java.lang.Object)(recoveredValue122))) {
                           
                           break joinrecoveredValue115;
                        } else {
                           int recoveredValue124 = (recoveredValue108 - 1);
                           com.spire.presentation.packages.sprnqaa recoveredValue125 = arg0[recoveredValue124];
                           com.spire.presentation.packages.sprnqaa recoveredValue126 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                           if (((java.lang.Object)(recoveredValue125)) == ((java.lang.Object)(recoveredValue126))) {
                              int recoveredValue127 = (recoveredValue108 - 1);
                              com.spire.presentation.packages.sprnqaa recoveredValue128 = arg0[recoveredValue127];
                              ((java.lang.Object[])(arg0))[recoveredValue108] = recoveredValue128;
                              
                              break joinrecoveredValue115;
                           } else {
                              int recoveredValue130 = (recoveredValue108 - 1);
                              com.spire.presentation.packages.sprnqaa recoveredValue131 = arg0[recoveredValue130];
                              com.spire.presentation.packages.sprnqaa recoveredValue132 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                              if (((java.lang.Object)(recoveredValue131)) != ((java.lang.Object)(recoveredValue132))) {
                                 
                                 break joinrecoveredValue115;
                              } else {
                                 int recoveredValue134 = (recoveredValue108 - 1);
                                 com.spire.presentation.packages.sprnqaa recoveredValue135 = arg0[recoveredValue134];
                                 ((java.lang.Object[])(arg0))[recoveredValue108] = recoveredValue135;
                                 
                                 break joinrecoveredValue115;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue137 = (recoveredValue108 - 1);
                     com.spire.presentation.packages.sprnqaa recoveredValue138 = arg0[recoveredValue137];
                     com.spire.presentation.packages.sprnqaa recoveredValue139 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                     if (((java.lang.Object)(recoveredValue138)) != ((java.lang.Object)(recoveredValue139))) {
                        
                        break joinrecoveredValue115;
                     } else {
                        int recoveredValue141 = (recoveredValue108 + 1);
                        com.spire.presentation.packages.sprnqaa recoveredValue142 = arg0[recoveredValue141];
                        com.spire.presentation.packages.sprnqaa recoveredValue143 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                        if (((java.lang.Object)(recoveredValue142)) != ((java.lang.Object)(recoveredValue143))) {
                           
                           break joinrecoveredValue115;
                        } else {
                           com.spire.presentation.packages.sprnqaa recoveredValue145 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                           ((java.lang.Object[])(arg0))[recoveredValue108] = recoveredValue145;
                           
                           break joinrecoveredValue115;
                        }
                     }
                  }
                  }
                  int recoveredValue147 = recoveredValue108 + (1);
                  int recoveredValue148 = (int)(recoveredValue147);
                  int recoveredValue149 = (int)(recoveredValue147);
                  recoveredValue108 = recoveredValue148;
                  recoveredValue109 = recoveredValue149;
                  continue looprecoveredValue110;
               }
            }
            }
            com.spire.presentation.packages.sprnqaa recoveredValue151 = arg0[recoveredValue15];
            com.spire.presentation.packages.sprnqaa recoveredValue152 = com.spire.presentation.packages.sprnqaa.spr_uFE3B_;
            joinrecoveredValue153: {
      if (((java.lang.Object)(recoveredValue151)) == ((java.lang.Object)(recoveredValue152))) {
               com.spire.presentation.packages.sprnqaa recoveredValue154 = com.spire.presentation.packages.sprnqaa.spr_u2021_;
               ((java.lang.Object[])(arg0))[recoveredValue15] = recoveredValue154;
               
               break joinrecoveredValue153;
            } else {
               com.spire.presentation.packages.sprnqaa recoveredValue156 = arg0[recoveredValue15];
               com.spire.presentation.packages.sprnqaa recoveredValue157 = com.spire.presentation.packages.sprnqaa.spr_u2046_;
               if (((java.lang.Object)(recoveredValue156)) != ((java.lang.Object)(recoveredValue157))) {
                  
                  break joinrecoveredValue153;
               } else {
                  com.spire.presentation.packages.sprnqaa recoveredValue159 = com.spire.presentation.packages.sprnqaa.spr_u2021_;
                  ((java.lang.Object[])(arg0))[recoveredValue15] = recoveredValue159;
                  
                  break joinrecoveredValue153;
               }
            }
            }
            int recoveredValue161 = (recoveredValue47 - 1);
            com.spire.presentation.packages.sprnqaa recoveredValue162 = arg0[recoveredValue161];
            com.spire.presentation.packages.sprnqaa recoveredValue163 = com.spire.presentation.packages.sprnqaa.spr_uFE3B_;
            joinrecoveredValue164: {
      if (((java.lang.Object)(recoveredValue162)) == ((java.lang.Object)(recoveredValue163))) {
               int recoveredValue165 = (recoveredValue47 - 1);
               com.spire.presentation.packages.sprnqaa recoveredValue166 = com.spire.presentation.packages.sprnqaa.spr_u2021_;
               ((java.lang.Object[])(arg0))[recoveredValue165] = recoveredValue166;
               
               break joinrecoveredValue164;
            } else {
               int recoveredValue168 = (recoveredValue47 - 1);
               com.spire.presentation.packages.sprnqaa recoveredValue169 = arg0[recoveredValue168];
               com.spire.presentation.packages.sprnqaa recoveredValue170 = com.spire.presentation.packages.sprnqaa.spr_u2046_;
               if (((java.lang.Object)(recoveredValue169)) != ((java.lang.Object)(recoveredValue170))) {
                  
                  break joinrecoveredValue164;
               } else {
                  int recoveredValue172 = (recoveredValue47 - 1);
                  com.spire.presentation.packages.sprnqaa recoveredValue173 = com.spire.presentation.packages.sprnqaa.spr_u2021_;
                  ((java.lang.Object[])(arg0))[recoveredValue172] = recoveredValue173;
                  
                  break joinrecoveredValue164;
               }
            }
            }
            com.spire.presentation.packages.sprnqaa recoveredValue175 = recoveredValue60;
            int recoveredValue176 = (recoveredValue15 + 1);
            int recoveredValue177 = recoveredValue176;
            com.spire.presentation.packages.sprnqaa recoveredValue179 = (com.spire.presentation.packages.sprnqaa)(recoveredValue175);
            int recoveredValue180 = (int)(recoveredValue177);
            int recoveredValue181 = (int)(recoveredValue176);
            com.spire.presentation.packages.sprnqaa recoveredValue198;
            int recoveredValue199;
            loopExitrecoveredValue178: {
      looprecoveredValue182: while (true) {
               if (recoveredValue181 >= recoveredValue47) {
                  recoveredValue198 = (com.spire.presentation.packages.sprnqaa)(recoveredValue179);
      recoveredValue199 = (int)(recoveredValue180);
                  break loopExitrecoveredValue178;
               } else {
                  com.spire.presentation.packages.sprnqaa recoveredValue184 = arg0[recoveredValue180];
                  com.spire.presentation.packages.sprnqaa recoveredValue185 = com.spire.presentation.packages.sprnqaa.spr_u2018_;
                  joinrecoveredValue186: {
            if (((java.lang.Object)(recoveredValue184)) != ((java.lang.Object)(recoveredValue185))) {
                     
                     break joinrecoveredValue186;
                  } else {
                     com.spire.presentation.packages.sprnqaa recoveredValue188 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                     if (((java.lang.Object)(recoveredValue179)) != ((java.lang.Object)(recoveredValue188))) {
                        
                        break joinrecoveredValue186;
                     } else {
                        com.spire.presentation.packages.sprnqaa recoveredValue190 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                        ((java.lang.Object[])(arg0))[recoveredValue180] = recoveredValue190;
                        
                        break joinrecoveredValue186;
                     }
                  }
                  }
                  int recoveredValue192 = recoveredValue180 + (1);
                  com.spire.presentation.packages.sprnqaa recoveredValue193 = arg0[recoveredValue180];
                  com.spire.presentation.packages.sprnqaa recoveredValue194 = recoveredValue193;
                  com.spire.presentation.packages.sprnqaa recoveredValue195 = (com.spire.presentation.packages.sprnqaa)(recoveredValue194);
                  int recoveredValue196 = (int)(recoveredValue192);
                  int recoveredValue197 = (int)(recoveredValue192);
                  recoveredValue179 = recoveredValue195;
                  recoveredValue180 = recoveredValue196;
                  recoveredValue181 = recoveredValue197;
                  continue looprecoveredValue182;
               }
            }
            }
            com.spire.presentation.packages.sprnqaa recoveredValue205;
            joinrecoveredValue200: {
      if (recoveredValue53 == 0) {
               com.spire.presentation.packages.sprnqaa recoveredValue201 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
               recoveredValue205 = (com.spire.presentation.packages.sprnqaa)(recoveredValue201);
               break joinrecoveredValue200;
            } else {
               com.spire.presentation.packages.sprnqaa recoveredValue203 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
               recoveredValue205 = (com.spire.presentation.packages.sprnqaa)(recoveredValue203);
               break joinrecoveredValue200;
            }
            }
            com.spire.presentation.packages.sprnqaa recoveredValue206 = recoveredValue205;
            int recoveredValue207 = (recoveredValue47 - 1);
            int recoveredValue208 = recoveredValue207;
            com.spire.presentation.packages.sprnqaa recoveredValue210 = (com.spire.presentation.packages.sprnqaa)(recoveredValue206);
            int recoveredValue211 = (int)(recoveredValue208);
            int recoveredValue212 = (int)(recoveredValue207);
            com.spire.presentation.packages.sprnqaa recoveredValue229;
            int recoveredValue230;
            loopExitrecoveredValue209: {
      looprecoveredValue213: while (true) {
               if (recoveredValue212 < recoveredValue15) {
                  recoveredValue229 = (com.spire.presentation.packages.sprnqaa)(recoveredValue210);
      recoveredValue230 = (int)(recoveredValue211);
                  break loopExitrecoveredValue209;
               } else {
                  com.spire.presentation.packages.sprnqaa recoveredValue215 = arg0[recoveredValue211];
                  com.spire.presentation.packages.sprnqaa recoveredValue216 = com.spire.presentation.packages.sprnqaa.spr_u2018_;
                  joinrecoveredValue217: {
            if (((java.lang.Object)(recoveredValue215)) != ((java.lang.Object)(recoveredValue216))) {
                     
                     break joinrecoveredValue217;
                  } else {
                     com.spire.presentation.packages.sprnqaa recoveredValue219 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                     if (((java.lang.Object)(recoveredValue210)) != ((java.lang.Object)(recoveredValue219))) {
                        
                        break joinrecoveredValue217;
                     } else {
                        com.spire.presentation.packages.sprnqaa recoveredValue221 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                        ((java.lang.Object[])(arg0))[recoveredValue211] = recoveredValue221;
                        
                        break joinrecoveredValue217;
                     }
                  }
                  }
                  int recoveredValue223 = recoveredValue211 + (-1);
                  com.spire.presentation.packages.sprnqaa recoveredValue224 = arg0[recoveredValue211];
                  com.spire.presentation.packages.sprnqaa recoveredValue225 = recoveredValue224;
                  com.spire.presentation.packages.sprnqaa recoveredValue226 = (com.spire.presentation.packages.sprnqaa)(recoveredValue225);
                  int recoveredValue227 = (int)(recoveredValue223);
                  int recoveredValue228 = (int)(recoveredValue223);
                  recoveredValue210 = recoveredValue226;
                  recoveredValue211 = recoveredValue227;
                  recoveredValue212 = recoveredValue228;
                  continue looprecoveredValue213;
               }
            }
            }
            com.spire.presentation.packages.sprnqaa recoveredValue231 = recoveredValue60;
            int recoveredValue232 = recoveredValue15;
            com.spire.presentation.packages.sprnqaa recoveredValue234 = (com.spire.presentation.packages.sprnqaa)(recoveredValue231);
            int recoveredValue235 = (int)(recoveredValue232);
            int recoveredValue236 = (int)(recoveredValue15);
            com.spire.presentation.packages.sprnqaa recoveredValue257;
            int recoveredValue258;
            loopExitrecoveredValue233: {
      looprecoveredValue237: while (true) {
               if (recoveredValue236 >= recoveredValue47) {
                  recoveredValue257 = (com.spire.presentation.packages.sprnqaa)(recoveredValue234);
      recoveredValue258 = (int)(recoveredValue235);
                  break loopExitrecoveredValue233;
               } else {
                  com.spire.presentation.packages.sprnqaa recoveredValue239 = arg0[recoveredValue235];
                  com.spire.presentation.packages.sprnqaa recoveredValue240 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                  com.spire.presentation.packages.sprnqaa recoveredValue252;
                  joinrecoveredValue241: {
            if (((java.lang.Object)(recoveredValue239)) != ((java.lang.Object)(recoveredValue240))) {
                     com.spire.presentation.packages.sprnqaa recoveredValue242 = arg0[recoveredValue235];
                     boolean recoveredValue243 = com.spire.presentation.packages.sprtyaa.spr_u2527__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue242));
                     if ((recoveredValue243 ? 1 : 0) == 0) {
                        recoveredValue252 = (com.spire.presentation.packages.sprnqaa)(recoveredValue234);
                        break joinrecoveredValue241;
                     } else {
                        com.spire.presentation.packages.sprnqaa recoveredValue245 = arg0[recoveredValue235];
                        com.spire.presentation.packages.sprnqaa recoveredValue246 = recoveredValue245;
                        recoveredValue252 = (com.spire.presentation.packages.sprnqaa)(recoveredValue246);
                        break joinrecoveredValue241;
                     }
                  } else {
                     com.spire.presentation.packages.sprnqaa recoveredValue248 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                     if (((java.lang.Object)(recoveredValue234)) != ((java.lang.Object)(recoveredValue248))) {
                        recoveredValue252 = (com.spire.presentation.packages.sprnqaa)(recoveredValue234);
                        break joinrecoveredValue241;
                     } else {
                        com.spire.presentation.packages.sprnqaa recoveredValue250 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                        ((java.lang.Object[])(arg0))[recoveredValue235] = recoveredValue250;
                        recoveredValue252 = (com.spire.presentation.packages.sprnqaa)(recoveredValue234);
                        break joinrecoveredValue241;
                     }
                  }
                  }
                  int recoveredValue253 = recoveredValue235 + (1);
                  com.spire.presentation.packages.sprnqaa recoveredValue254 = (com.spire.presentation.packages.sprnqaa)(recoveredValue252);
                  int recoveredValue255 = (int)(recoveredValue253);
                  int recoveredValue256 = (int)(recoveredValue253);
                  recoveredValue234 = recoveredValue254;
                  recoveredValue235 = recoveredValue255;
                  recoveredValue236 = recoveredValue256;
                  continue looprecoveredValue237;
               }
            }
            }
            com.spire.presentation.packages.sprnqaa recoveredValue259 = recoveredValue60;
            int recoveredValue260 = recoveredValue15;
            int recoveredValue261 = (int)(recoveredValue260);
            looprecoveredValue262: while (true) {
               com.spire.presentation.packages.sprnqaa recoveredValue263 = (com.spire.presentation.packages.sprnqaa)(recoveredValue259);
               int recoveredValue264 = (int)(recoveredValue261);
               int recoveredValue265 = (int)(recoveredValue261);
               looprecoveredValue266: while (true) {
                  if (recoveredValue265 >= recoveredValue47) {
                     com.spire.presentation.packages.sprnqaa recoveredValue267 = recoveredValue60;
                     int recoveredValue268 = recoveredValue15;
                     com.spire.presentation.packages.sprnqaa recoveredValue269 = (com.spire.presentation.packages.sprnqaa)(recoveredValue267);
                     int recoveredValue270 = (int)(recoveredValue268);
                     int recoveredValue271 = (int)(recoveredValue15);
                     looprecoveredValue272: while (true) {
                        if (recoveredValue271 >= recoveredValue47) {
                           int recoveredValue273 = recoveredValue47;
                           int recoveredValue274 = (int)(recoveredValue273);
                           com.spire.presentation.packages.sprnqaa recoveredValue275 = (com.spire.presentation.packages.sprnqaa)(recoveredValue269);
                           int recoveredValue276 = (int)(recoveredValue47);
                           recoveredValue15 = recoveredValue274;
                           recoveredValue16 = recoveredValue275;
                           recoveredValue17 = recoveredValue276;
                           continue looprecoveredValue18;
                        } else {
                           com.spire.presentation.packages.sprnqaa recoveredValue277 = arg0[recoveredValue270];
                           boolean recoveredValue278 = com.spire.presentation.packages.sprtyaa.spr_u250D__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue277));
                           if ((recoveredValue278 ? 1 : 0) == 0) {
                              int recoveredValue279 = recoveredValue270 + (1);
                              int recoveredValue280 = (recoveredValue279 - 1);
                              com.spire.presentation.packages.sprnqaa recoveredValue281 = arg0[recoveredValue280];
                              com.spire.presentation.packages.sprnqaa recoveredValue282 = recoveredValue281;
                              com.spire.presentation.packages.sprnqaa recoveredValue283 = (com.spire.presentation.packages.sprnqaa)(recoveredValue282);
                              int recoveredValue284 = (int)(recoveredValue279);
                              int recoveredValue285 = (int)(recoveredValue279);
                              recoveredValue269 = recoveredValue283;
                              recoveredValue270 = recoveredValue284;
                              recoveredValue271 = recoveredValue285;
                              continue looprecoveredValue272;
                           } else {
                              boolean recoveredValue286 = com.spire.presentation.packages.sprtyaa.spr_u2527__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue269));
                              if ((recoveredValue286 ? 1 : 0) != 0) {
                                 int recoveredValue287 = (recoveredValue270 + 1);
                                 int recoveredValue288 = recoveredValue287;
                                 int recoveredValue289 = (int)(recoveredValue288);
                                 int recoveredValue290 = (int)(recoveredValue287);
                                 looprecoveredValue291: while (true) {
                                    if (recoveredValue290 >= recoveredValue47) {
                                       com.spire.presentation.packages.sprnqaa recoveredValue304;
                                       joinrecoveredValue292: {
                                 if (recoveredValue289 >= recoveredValue47) {
                                          com.spire.presentation.packages.sprnqaa recoveredValue298;
                                          joinrecoveredValue293: {
                                    if (recoveredValue53 == 0) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue294 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                             recoveredValue298 = (com.spire.presentation.packages.sprnqaa)(recoveredValue294);
                                             break joinrecoveredValue293;
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue296 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                             recoveredValue298 = (com.spire.presentation.packages.sprnqaa)(recoveredValue296);
                                             break joinrecoveredValue293;
                                          }
                                          }
                                          com.spire.presentation.packages.sprnqaa recoveredValue299 = recoveredValue298;
                                          recoveredValue304 = (com.spire.presentation.packages.sprnqaa)(recoveredValue299);
                                          break joinrecoveredValue292;
                                       } else {
                                          com.spire.presentation.packages.sprnqaa recoveredValue301 = arg0[recoveredValue289];
                                          com.spire.presentation.packages.sprnqaa recoveredValue302 = recoveredValue301;
                                          recoveredValue304 = (com.spire.presentation.packages.sprnqaa)(recoveredValue302);
                                          break joinrecoveredValue292;
                                       }
                                       }
                                       com.spire.presentation.packages.sprnqaa recoveredValue305 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                       com.spire.presentation.packages.sprnqaa recoveredValue381;
                                       joinrecoveredValue306: {
                                 if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue305))) {
                                          com.spire.presentation.packages.sprnqaa recoveredValue307 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                          if (((java.lang.Object)(recoveredValue304)) == ((java.lang.Object)(recoveredValue307))) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue308 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                             com.spire.presentation.packages.sprnqaa recoveredValue309 = recoveredValue308;
                                             recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue309);
                                             break joinrecoveredValue306;
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue311 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                             if (((java.lang.Object)(recoveredValue304)) == ((java.lang.Object)(recoveredValue311))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue312 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                com.spire.presentation.packages.sprnqaa recoveredValue313 = recoveredValue312;
                                                recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue313);
                                                break joinrecoveredValue306;
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue315 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                if (((java.lang.Object)(recoveredValue304)) != ((java.lang.Object)(recoveredValue315))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue316 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                   if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue316))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue317 = recoveredValue60;
                                                      recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue317);
                                                      break joinrecoveredValue306;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue319 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      if (((java.lang.Object)(recoveredValue304)) != ((java.lang.Object)(recoveredValue319))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue320 = recoveredValue60;
                                                         recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue320);
                                                         break joinrecoveredValue306;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue322 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue323 = recoveredValue322;
                                                         recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue323);
                                                         break joinrecoveredValue306;
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue325 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue326 = recoveredValue325;
                                                   recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue326);
                                                   break joinrecoveredValue306;
                                                }
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprnqaa recoveredValue328 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                          if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue328))) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue329 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                             if (((java.lang.Object)(recoveredValue304)) == ((java.lang.Object)(recoveredValue329))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue330 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                com.spire.presentation.packages.sprnqaa recoveredValue331 = recoveredValue330;
                                                recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue331);
                                                break joinrecoveredValue306;
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue333 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                if (((java.lang.Object)(recoveredValue304)) == ((java.lang.Object)(recoveredValue333))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue334 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue335 = recoveredValue334;
                                                   recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue335);
                                                   break joinrecoveredValue306;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue337 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                   if (((java.lang.Object)(recoveredValue304)) != ((java.lang.Object)(recoveredValue337))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue338 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue338))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue339 = recoveredValue60;
                                                         recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue339);
                                                         break joinrecoveredValue306;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue341 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue304)) != ((java.lang.Object)(recoveredValue341))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue342 = recoveredValue60;
                                                            recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue342);
                                                            break joinrecoveredValue306;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue344 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue345 = recoveredValue344;
                                                            recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue345);
                                                            break joinrecoveredValue306;
                                                         }
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue347 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue348 = recoveredValue347;
                                                      recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue348);
                                                      break joinrecoveredValue306;
                                                   }
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue350 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                             if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue350))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue351 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue351))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue352 = recoveredValue60;
                                                   recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue352);
                                                   break joinrecoveredValue306;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue354 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                   if (((java.lang.Object)(recoveredValue304)) != ((java.lang.Object)(recoveredValue354))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue355 = recoveredValue60;
                                                      recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue355);
                                                      break joinrecoveredValue306;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue357 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue358 = recoveredValue357;
                                                      recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue358);
                                                      break joinrecoveredValue306;
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue360 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                if (((java.lang.Object)(recoveredValue304)) == ((java.lang.Object)(recoveredValue360))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue361 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue362 = recoveredValue361;
                                                   recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue362);
                                                   break joinrecoveredValue306;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue364 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                   if (((java.lang.Object)(recoveredValue304)) == ((java.lang.Object)(recoveredValue364))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue365 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue366 = recoveredValue365;
                                                      recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue366);
                                                      break joinrecoveredValue306;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue368 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                      if (((java.lang.Object)(recoveredValue304)) != ((java.lang.Object)(recoveredValue368))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue369 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue369))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue370 = recoveredValue60;
                                                            recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue370);
                                                            break joinrecoveredValue306;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue372 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue304)) != ((java.lang.Object)(recoveredValue372))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue373 = recoveredValue60;
                                                               recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue373);
                                                               break joinrecoveredValue306;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue375 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue376 = recoveredValue375;
                                                               recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue376);
                                                               break joinrecoveredValue306;
                                                            }
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue378 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue379 = recoveredValue378;
                                                         recoveredValue381 = (com.spire.presentation.packages.sprnqaa)(recoveredValue379);
                                                         break joinrecoveredValue306;
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                       }
                                       int recoveredValue382 = (int)(recoveredValue270);
                                       int recoveredValue383 = (int)(recoveredValue270);
                                       looprecoveredValue384: while (true) {
                                          if (recoveredValue383 >= recoveredValue289) {
                                             int recoveredValue385 = (recoveredValue382 - 1);
                                             com.spire.presentation.packages.sprnqaa recoveredValue386 = arg0[recoveredValue385];
                                             com.spire.presentation.packages.sprnqaa recoveredValue387 = recoveredValue386;
                                             com.spire.presentation.packages.sprnqaa recoveredValue388 = (com.spire.presentation.packages.sprnqaa)(recoveredValue387);
                                             int recoveredValue389 = (int)(recoveredValue382);
                                             int recoveredValue390 = (int)(recoveredValue382);
                                             recoveredValue269 = recoveredValue388;
                                             recoveredValue270 = recoveredValue389;
                                             recoveredValue271 = recoveredValue390;
                                             continue looprecoveredValue272;
                                          } else {
                                             int recoveredValue391 = recoveredValue382 + (1);
                                             ((java.lang.Object[])(arg0))[recoveredValue382] = recoveredValue381;
                                             int recoveredValue392 = (int)(recoveredValue391);
                                             int recoveredValue393 = (int)(recoveredValue391);
                                             recoveredValue382 = recoveredValue392;
                                             recoveredValue383 = recoveredValue393;
                                             continue looprecoveredValue384;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprnqaa recoveredValue394 = arg0[recoveredValue289];
                                       boolean recoveredValue395 = com.spire.presentation.packages.sprtyaa.spr_u250D__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue394));
                                       if ((recoveredValue395 ? 1 : 0) == 0) {
                                          com.spire.presentation.packages.sprnqaa recoveredValue408;
                                          joinrecoveredValue396: {
                                    if (recoveredValue289 >= recoveredValue47) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue402;
                                             joinrecoveredValue397: {
                                       if (recoveredValue53 == 0) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue398 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                recoveredValue402 = (com.spire.presentation.packages.sprnqaa)(recoveredValue398);
                                                break joinrecoveredValue397;
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue400 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                recoveredValue402 = (com.spire.presentation.packages.sprnqaa)(recoveredValue400);
                                                break joinrecoveredValue397;
                                             }
                                             }
                                             com.spire.presentation.packages.sprnqaa recoveredValue403 = recoveredValue402;
                                             recoveredValue408 = (com.spire.presentation.packages.sprnqaa)(recoveredValue403);
                                             break joinrecoveredValue396;
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue405 = arg0[recoveredValue289];
                                             com.spire.presentation.packages.sprnqaa recoveredValue406 = recoveredValue405;
                                             recoveredValue408 = (com.spire.presentation.packages.sprnqaa)(recoveredValue406);
                                             break joinrecoveredValue396;
                                          }
                                          }
                                          com.spire.presentation.packages.sprnqaa recoveredValue409 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                          com.spire.presentation.packages.sprnqaa recoveredValue485;
                                          joinrecoveredValue410: {
                                    if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue409))) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue411 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                             if (((java.lang.Object)(recoveredValue408)) == ((java.lang.Object)(recoveredValue411))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue412 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                com.spire.presentation.packages.sprnqaa recoveredValue413 = recoveredValue412;
                                                recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue413);
                                                break joinrecoveredValue410;
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue415 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                if (((java.lang.Object)(recoveredValue408)) == ((java.lang.Object)(recoveredValue415))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue416 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue417 = recoveredValue416;
                                                   recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue417);
                                                   break joinrecoveredValue410;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue419 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                   if (((java.lang.Object)(recoveredValue408)) != ((java.lang.Object)(recoveredValue419))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue420 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue420))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue421 = recoveredValue60;
                                                         recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue421);
                                                         break joinrecoveredValue410;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue423 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue408)) != ((java.lang.Object)(recoveredValue423))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue424 = recoveredValue60;
                                                            recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue424);
                                                            break joinrecoveredValue410;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue426 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue427 = recoveredValue426;
                                                            recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue427);
                                                            break joinrecoveredValue410;
                                                         }
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue429 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue430 = recoveredValue429;
                                                      recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue430);
                                                      break joinrecoveredValue410;
                                                   }
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue432 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                             if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue432))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue433 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                if (((java.lang.Object)(recoveredValue408)) == ((java.lang.Object)(recoveredValue433))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue434 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue435 = recoveredValue434;
                                                   recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue435);
                                                   break joinrecoveredValue410;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue437 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                   if (((java.lang.Object)(recoveredValue408)) == ((java.lang.Object)(recoveredValue437))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue438 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue439 = recoveredValue438;
                                                      recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue439);
                                                      break joinrecoveredValue410;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue441 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                      if (((java.lang.Object)(recoveredValue408)) != ((java.lang.Object)(recoveredValue441))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue442 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue442))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue443 = recoveredValue60;
                                                            recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue443);
                                                            break joinrecoveredValue410;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue445 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue408)) != ((java.lang.Object)(recoveredValue445))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue446 = recoveredValue60;
                                                               recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue446);
                                                               break joinrecoveredValue410;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue448 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue449 = recoveredValue448;
                                                               recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue449);
                                                               break joinrecoveredValue410;
                                                            }
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue451 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue452 = recoveredValue451;
                                                         recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue452);
                                                         break joinrecoveredValue410;
                                                      }
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue454 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue454))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue455 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                   if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue455))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue456 = recoveredValue60;
                                                      recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue456);
                                                      break joinrecoveredValue410;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue458 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      if (((java.lang.Object)(recoveredValue408)) != ((java.lang.Object)(recoveredValue458))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue459 = recoveredValue60;
                                                         recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue459);
                                                         break joinrecoveredValue410;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue461 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue462 = recoveredValue461;
                                                         recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue462);
                                                         break joinrecoveredValue410;
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue464 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   if (((java.lang.Object)(recoveredValue408)) == ((java.lang.Object)(recoveredValue464))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue465 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue466 = recoveredValue465;
                                                      recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue466);
                                                      break joinrecoveredValue410;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue468 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                      if (((java.lang.Object)(recoveredValue408)) == ((java.lang.Object)(recoveredValue468))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue469 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue470 = recoveredValue469;
                                                         recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue470);
                                                         break joinrecoveredValue410;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue472 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                         if (((java.lang.Object)(recoveredValue408)) != ((java.lang.Object)(recoveredValue472))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue473 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue473))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue474 = recoveredValue60;
                                                               recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue474);
                                                               break joinrecoveredValue410;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue476 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               if (((java.lang.Object)(recoveredValue408)) != ((java.lang.Object)(recoveredValue476))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue477 = recoveredValue60;
                                                                  recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue477);
                                                                  break joinrecoveredValue410;
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue479 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue480 = recoveredValue479;
                                                                  recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue480);
                                                                  break joinrecoveredValue410;
                                                               }
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue482 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue483 = recoveredValue482;
                                                            recoveredValue485 = (com.spire.presentation.packages.sprnqaa)(recoveredValue483);
                                                            break joinrecoveredValue410;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                          }
                                          int recoveredValue486 = (int)(recoveredValue270);
                                          int recoveredValue487 = (int)(recoveredValue270);
                                          looprecoveredValue488: while (true) {
                                             if (recoveredValue487 >= recoveredValue289) {
                                                int recoveredValue489 = (recoveredValue486 - 1);
                                                com.spire.presentation.packages.sprnqaa recoveredValue490 = arg0[recoveredValue489];
                                                com.spire.presentation.packages.sprnqaa recoveredValue491 = recoveredValue490;
                                                com.spire.presentation.packages.sprnqaa recoveredValue492 = (com.spire.presentation.packages.sprnqaa)(recoveredValue491);
                                                int recoveredValue493 = (int)(recoveredValue486);
                                                int recoveredValue494 = (int)(recoveredValue486);
                                                recoveredValue269 = recoveredValue492;
                                                recoveredValue270 = recoveredValue493;
                                                recoveredValue271 = recoveredValue494;
                                                continue looprecoveredValue272;
                                             } else {
                                                int recoveredValue495 = recoveredValue486 + (1);
                                                ((java.lang.Object[])(arg0))[recoveredValue486] = recoveredValue485;
                                                int recoveredValue496 = (int)(recoveredValue495);
                                                int recoveredValue497 = (int)(recoveredValue495);
                                                recoveredValue486 = recoveredValue496;
                                                recoveredValue487 = recoveredValue497;
                                                continue looprecoveredValue488;
                                             }
                                          }
                                       } else {
                                          int recoveredValue498 = recoveredValue289 + (1);
                                          int recoveredValue499 = (int)(recoveredValue498);
                                          int recoveredValue500 = (int)(recoveredValue498);
                                          recoveredValue289 = recoveredValue499;
                                          recoveredValue290 = recoveredValue500;
                                          continue looprecoveredValue291;
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprnqaa recoveredValue501 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                 if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue501))) {
                                    int recoveredValue502 = (recoveredValue270 + 1);
                                    int recoveredValue503 = recoveredValue502;
                                    int recoveredValue504 = (int)(recoveredValue503);
                                    int recoveredValue505 = (int)(recoveredValue502);
                                    looprecoveredValue506: while (true) {
                                       if (recoveredValue505 >= recoveredValue47) {
                                          com.spire.presentation.packages.sprnqaa recoveredValue519;
                                          joinrecoveredValue507: {
                                    if (recoveredValue504 >= recoveredValue47) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue513;
                                             joinrecoveredValue508: {
                                       if (recoveredValue53 == 0) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue509 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                recoveredValue513 = (com.spire.presentation.packages.sprnqaa)(recoveredValue509);
                                                break joinrecoveredValue508;
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue511 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                recoveredValue513 = (com.spire.presentation.packages.sprnqaa)(recoveredValue511);
                                                break joinrecoveredValue508;
                                             }
                                             }
                                             com.spire.presentation.packages.sprnqaa recoveredValue514 = recoveredValue513;
                                             recoveredValue519 = (com.spire.presentation.packages.sprnqaa)(recoveredValue514);
                                             break joinrecoveredValue507;
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue516 = arg0[recoveredValue504];
                                             com.spire.presentation.packages.sprnqaa recoveredValue517 = recoveredValue516;
                                             recoveredValue519 = (com.spire.presentation.packages.sprnqaa)(recoveredValue517);
                                             break joinrecoveredValue507;
                                          }
                                          }
                                          com.spire.presentation.packages.sprnqaa recoveredValue520 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                          com.spire.presentation.packages.sprnqaa recoveredValue596;
                                          joinrecoveredValue521: {
                                    if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue520))) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue522 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                             if (((java.lang.Object)(recoveredValue519)) == ((java.lang.Object)(recoveredValue522))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue523 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                com.spire.presentation.packages.sprnqaa recoveredValue524 = recoveredValue523;
                                                recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue524);
                                                break joinrecoveredValue521;
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue526 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                if (((java.lang.Object)(recoveredValue519)) == ((java.lang.Object)(recoveredValue526))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue527 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue528 = recoveredValue527;
                                                   recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue528);
                                                   break joinrecoveredValue521;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue530 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                   if (((java.lang.Object)(recoveredValue519)) != ((java.lang.Object)(recoveredValue530))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue531 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue531))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue532 = recoveredValue60;
                                                         recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue532);
                                                         break joinrecoveredValue521;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue534 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue519)) != ((java.lang.Object)(recoveredValue534))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue535 = recoveredValue60;
                                                            recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue535);
                                                            break joinrecoveredValue521;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue537 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue538 = recoveredValue537;
                                                            recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue538);
                                                            break joinrecoveredValue521;
                                                         }
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue540 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue541 = recoveredValue540;
                                                      recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue541);
                                                      break joinrecoveredValue521;
                                                   }
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue543 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                             if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue543))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue544 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                if (((java.lang.Object)(recoveredValue519)) == ((java.lang.Object)(recoveredValue544))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue545 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue546 = recoveredValue545;
                                                   recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue546);
                                                   break joinrecoveredValue521;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue548 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                   if (((java.lang.Object)(recoveredValue519)) == ((java.lang.Object)(recoveredValue548))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue549 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue550 = recoveredValue549;
                                                      recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue550);
                                                      break joinrecoveredValue521;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue552 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                      if (((java.lang.Object)(recoveredValue519)) != ((java.lang.Object)(recoveredValue552))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue553 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue553))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue554 = recoveredValue60;
                                                            recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue554);
                                                            break joinrecoveredValue521;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue556 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue519)) != ((java.lang.Object)(recoveredValue556))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue557 = recoveredValue60;
                                                               recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue557);
                                                               break joinrecoveredValue521;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue559 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue560 = recoveredValue559;
                                                               recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue560);
                                                               break joinrecoveredValue521;
                                                            }
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue562 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue563 = recoveredValue562;
                                                         recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue563);
                                                         break joinrecoveredValue521;
                                                      }
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue565 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue565))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue566 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                   if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue566))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue567 = recoveredValue60;
                                                      recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue567);
                                                      break joinrecoveredValue521;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue569 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      if (((java.lang.Object)(recoveredValue519)) != ((java.lang.Object)(recoveredValue569))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue570 = recoveredValue60;
                                                         recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue570);
                                                         break joinrecoveredValue521;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue572 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue573 = recoveredValue572;
                                                         recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue573);
                                                         break joinrecoveredValue521;
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue575 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   if (((java.lang.Object)(recoveredValue519)) == ((java.lang.Object)(recoveredValue575))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue576 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue577 = recoveredValue576;
                                                      recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue577);
                                                      break joinrecoveredValue521;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue579 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                      if (((java.lang.Object)(recoveredValue519)) == ((java.lang.Object)(recoveredValue579))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue580 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue581 = recoveredValue580;
                                                         recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue581);
                                                         break joinrecoveredValue521;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue583 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                         if (((java.lang.Object)(recoveredValue519)) != ((java.lang.Object)(recoveredValue583))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue584 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue584))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue585 = recoveredValue60;
                                                               recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue585);
                                                               break joinrecoveredValue521;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue587 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               if (((java.lang.Object)(recoveredValue519)) != ((java.lang.Object)(recoveredValue587))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue588 = recoveredValue60;
                                                                  recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue588);
                                                                  break joinrecoveredValue521;
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue590 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue591 = recoveredValue590;
                                                                  recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue591);
                                                                  break joinrecoveredValue521;
                                                               }
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue593 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue594 = recoveredValue593;
                                                            recoveredValue596 = (com.spire.presentation.packages.sprnqaa)(recoveredValue594);
                                                            break joinrecoveredValue521;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                          }
                                          int recoveredValue597 = (int)(recoveredValue270);
                                          int recoveredValue598 = (int)(recoveredValue270);
                                          looprecoveredValue599: while (true) {
                                             if (recoveredValue598 >= recoveredValue504) {
                                                int recoveredValue600 = (recoveredValue597 - 1);
                                                com.spire.presentation.packages.sprnqaa recoveredValue601 = arg0[recoveredValue600];
                                                com.spire.presentation.packages.sprnqaa recoveredValue602 = recoveredValue601;
                                                com.spire.presentation.packages.sprnqaa recoveredValue603 = (com.spire.presentation.packages.sprnqaa)(recoveredValue602);
                                                int recoveredValue604 = (int)(recoveredValue597);
                                                int recoveredValue605 = (int)(recoveredValue597);
                                                recoveredValue269 = recoveredValue603;
                                                recoveredValue270 = recoveredValue604;
                                                recoveredValue271 = recoveredValue605;
                                                continue looprecoveredValue272;
                                             } else {
                                                int recoveredValue606 = recoveredValue597 + (1);
                                                ((java.lang.Object[])(arg0))[recoveredValue597] = recoveredValue596;
                                                int recoveredValue607 = (int)(recoveredValue606);
                                                int recoveredValue608 = (int)(recoveredValue606);
                                                recoveredValue597 = recoveredValue607;
                                                recoveredValue598 = recoveredValue608;
                                                continue looprecoveredValue599;
                                             }
                                          }
                                       } else {
                                          com.spire.presentation.packages.sprnqaa recoveredValue609 = arg0[recoveredValue504];
                                          boolean recoveredValue610 = com.spire.presentation.packages.sprtyaa.spr_u250D__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue609));
                                          if ((recoveredValue610 ? 1 : 0) == 0) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue623;
                                             joinrecoveredValue611: {
                                       if (recoveredValue504 >= recoveredValue47) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue617;
                                                joinrecoveredValue612: {
                                          if (recoveredValue53 == 0) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue613 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                   recoveredValue617 = (com.spire.presentation.packages.sprnqaa)(recoveredValue613);
                                                   break joinrecoveredValue612;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue615 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   recoveredValue617 = (com.spire.presentation.packages.sprnqaa)(recoveredValue615);
                                                   break joinrecoveredValue612;
                                                }
                                                }
                                                com.spire.presentation.packages.sprnqaa recoveredValue618 = recoveredValue617;
                                                recoveredValue623 = (com.spire.presentation.packages.sprnqaa)(recoveredValue618);
                                                break joinrecoveredValue611;
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue620 = arg0[recoveredValue504];
                                                com.spire.presentation.packages.sprnqaa recoveredValue621 = recoveredValue620;
                                                recoveredValue623 = (com.spire.presentation.packages.sprnqaa)(recoveredValue621);
                                                break joinrecoveredValue611;
                                             }
                                             }
                                             com.spire.presentation.packages.sprnqaa recoveredValue624 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                             com.spire.presentation.packages.sprnqaa recoveredValue700;
                                             joinrecoveredValue625: {
                                       if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue624))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue626 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                if (((java.lang.Object)(recoveredValue623)) == ((java.lang.Object)(recoveredValue626))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue627 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue628 = recoveredValue627;
                                                   recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue628);
                                                   break joinrecoveredValue625;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue630 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                   if (((java.lang.Object)(recoveredValue623)) == ((java.lang.Object)(recoveredValue630))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue631 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue632 = recoveredValue631;
                                                      recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue632);
                                                      break joinrecoveredValue625;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue634 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                      if (((java.lang.Object)(recoveredValue623)) != ((java.lang.Object)(recoveredValue634))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue635 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue635))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue636 = recoveredValue60;
                                                            recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue636);
                                                            break joinrecoveredValue625;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue638 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue623)) != ((java.lang.Object)(recoveredValue638))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue639 = recoveredValue60;
                                                               recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue639);
                                                               break joinrecoveredValue625;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue641 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue642 = recoveredValue641;
                                                               recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue642);
                                                               break joinrecoveredValue625;
                                                            }
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue644 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue645 = recoveredValue644;
                                                         recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue645);
                                                         break joinrecoveredValue625;
                                                      }
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue647 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue647))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue648 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   if (((java.lang.Object)(recoveredValue623)) == ((java.lang.Object)(recoveredValue648))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue649 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue650 = recoveredValue649;
                                                      recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue650);
                                                      break joinrecoveredValue625;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue652 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                      if (((java.lang.Object)(recoveredValue623)) == ((java.lang.Object)(recoveredValue652))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue653 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue654 = recoveredValue653;
                                                         recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue654);
                                                         break joinrecoveredValue625;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue656 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                         if (((java.lang.Object)(recoveredValue623)) != ((java.lang.Object)(recoveredValue656))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue657 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue657))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue658 = recoveredValue60;
                                                               recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue658);
                                                               break joinrecoveredValue625;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue660 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               if (((java.lang.Object)(recoveredValue623)) != ((java.lang.Object)(recoveredValue660))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue661 = recoveredValue60;
                                                                  recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue661);
                                                                  break joinrecoveredValue625;
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue663 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue664 = recoveredValue663;
                                                                  recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue664);
                                                                  break joinrecoveredValue625;
                                                               }
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue666 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue667 = recoveredValue666;
                                                            recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue667);
                                                            break joinrecoveredValue625;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue669 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                   if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue669))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue670 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue670))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue671 = recoveredValue60;
                                                         recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue671);
                                                         break joinrecoveredValue625;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue673 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue623)) != ((java.lang.Object)(recoveredValue673))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue674 = recoveredValue60;
                                                            recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue674);
                                                            break joinrecoveredValue625;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue676 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue677 = recoveredValue676;
                                                            recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue677);
                                                            break joinrecoveredValue625;
                                                         }
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue679 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      if (((java.lang.Object)(recoveredValue623)) == ((java.lang.Object)(recoveredValue679))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue680 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue681 = recoveredValue680;
                                                         recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue681);
                                                         break joinrecoveredValue625;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue683 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                         if (((java.lang.Object)(recoveredValue623)) == ((java.lang.Object)(recoveredValue683))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue684 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue685 = recoveredValue684;
                                                            recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue685);
                                                            break joinrecoveredValue625;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue687 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                            if (((java.lang.Object)(recoveredValue623)) != ((java.lang.Object)(recoveredValue687))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue688 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue688))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue689 = recoveredValue60;
                                                                  recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue689);
                                                                  break joinrecoveredValue625;
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue691 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  if (((java.lang.Object)(recoveredValue623)) != ((java.lang.Object)(recoveredValue691))) {
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue692 = recoveredValue60;
                                                                     recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue692);
                                                                     break joinrecoveredValue625;
                                                                  } else {
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue694 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue695 = recoveredValue694;
                                                                     recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue695);
                                                                     break joinrecoveredValue625;
                                                                  }
                                                               }
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue697 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue698 = recoveredValue697;
                                                               recoveredValue700 = (com.spire.presentation.packages.sprnqaa)(recoveredValue698);
                                                               break joinrecoveredValue625;
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             int recoveredValue701 = (int)(recoveredValue270);
                                             int recoveredValue702 = (int)(recoveredValue270);
                                             looprecoveredValue703: while (true) {
                                                if (recoveredValue702 >= recoveredValue504) {
                                                   int recoveredValue704 = (recoveredValue701 - 1);
                                                   com.spire.presentation.packages.sprnqaa recoveredValue705 = arg0[recoveredValue704];
                                                   com.spire.presentation.packages.sprnqaa recoveredValue706 = recoveredValue705;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue707 = (com.spire.presentation.packages.sprnqaa)(recoveredValue706);
                                                   int recoveredValue708 = (int)(recoveredValue701);
                                                   int recoveredValue709 = (int)(recoveredValue701);
                                                   recoveredValue269 = recoveredValue707;
                                                   recoveredValue270 = recoveredValue708;
                                                   recoveredValue271 = recoveredValue709;
                                                   continue looprecoveredValue272;
                                                } else {
                                                   int recoveredValue710 = recoveredValue701 + (1);
                                                   ((java.lang.Object[])(arg0))[recoveredValue701] = recoveredValue700;
                                                   int recoveredValue711 = (int)(recoveredValue710);
                                                   int recoveredValue712 = (int)(recoveredValue710);
                                                   recoveredValue701 = recoveredValue711;
                                                   recoveredValue702 = recoveredValue712;
                                                   continue looprecoveredValue703;
                                                }
                                             }
                                          } else {
                                             int recoveredValue713 = recoveredValue504 + (1);
                                             int recoveredValue714 = (int)(recoveredValue713);
                                             int recoveredValue715 = (int)(recoveredValue713);
                                             recoveredValue504 = recoveredValue714;
                                             recoveredValue505 = recoveredValue715;
                                             continue looprecoveredValue506;
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprnqaa recoveredValue716 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                    if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue716))) {
                                       int recoveredValue717 = recoveredValue270 + (1);
                                       ((java.lang.Object[])(arg0))[recoveredValue270] = recoveredValue60;
                                       int recoveredValue718 = (recoveredValue717 - 1);
                                       com.spire.presentation.packages.sprnqaa recoveredValue719 = arg0[recoveredValue718];
                                       com.spire.presentation.packages.sprnqaa recoveredValue720 = recoveredValue719;
                                       com.spire.presentation.packages.sprnqaa recoveredValue721 = (com.spire.presentation.packages.sprnqaa)(recoveredValue720);
                                       int recoveredValue722 = (int)(recoveredValue717);
                                       int recoveredValue723 = (int)(recoveredValue717);
                                       recoveredValue269 = recoveredValue721;
                                       recoveredValue270 = recoveredValue722;
                                       recoveredValue271 = recoveredValue723;
                                       continue looprecoveredValue272;
                                    } else {
                                       int recoveredValue724 = (recoveredValue270 + 1);
                                       int recoveredValue725 = recoveredValue724;
                                       int recoveredValue726 = (int)(recoveredValue725);
                                       int recoveredValue727 = (int)(recoveredValue724);
                                       looprecoveredValue728: while (true) {
                                          if (recoveredValue727 >= recoveredValue47) {
                                             com.spire.presentation.packages.sprnqaa recoveredValue741;
                                             joinrecoveredValue729: {
                                       if (recoveredValue726 >= recoveredValue47) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue735;
                                                joinrecoveredValue730: {
                                          if (recoveredValue53 == 0) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue731 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                   recoveredValue735 = (com.spire.presentation.packages.sprnqaa)(recoveredValue731);
                                                   break joinrecoveredValue730;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue733 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   recoveredValue735 = (com.spire.presentation.packages.sprnqaa)(recoveredValue733);
                                                   break joinrecoveredValue730;
                                                }
                                                }
                                                com.spire.presentation.packages.sprnqaa recoveredValue736 = recoveredValue735;
                                                recoveredValue741 = (com.spire.presentation.packages.sprnqaa)(recoveredValue736);
                                                break joinrecoveredValue729;
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue738 = arg0[recoveredValue726];
                                                com.spire.presentation.packages.sprnqaa recoveredValue739 = recoveredValue738;
                                                recoveredValue741 = (com.spire.presentation.packages.sprnqaa)(recoveredValue739);
                                                break joinrecoveredValue729;
                                             }
                                             }
                                             com.spire.presentation.packages.sprnqaa recoveredValue742 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                             com.spire.presentation.packages.sprnqaa recoveredValue818;
                                             joinrecoveredValue743: {
                                       if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue742))) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue744 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                if (((java.lang.Object)(recoveredValue741)) == ((java.lang.Object)(recoveredValue744))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue745 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue746 = recoveredValue745;
                                                   recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue746);
                                                   break joinrecoveredValue743;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue748 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                   if (((java.lang.Object)(recoveredValue741)) == ((java.lang.Object)(recoveredValue748))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue749 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue750 = recoveredValue749;
                                                      recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue750);
                                                      break joinrecoveredValue743;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue752 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                      if (((java.lang.Object)(recoveredValue741)) != ((java.lang.Object)(recoveredValue752))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue753 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue753))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue754 = recoveredValue60;
                                                            recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue754);
                                                            break joinrecoveredValue743;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue756 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue741)) != ((java.lang.Object)(recoveredValue756))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue757 = recoveredValue60;
                                                               recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue757);
                                                               break joinrecoveredValue743;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue759 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue760 = recoveredValue759;
                                                               recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue760);
                                                               break joinrecoveredValue743;
                                                            }
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue762 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue763 = recoveredValue762;
                                                         recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue763);
                                                         break joinrecoveredValue743;
                                                      }
                                                   }
                                                }
                                             } else {
                                                com.spire.presentation.packages.sprnqaa recoveredValue765 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue765))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue766 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   if (((java.lang.Object)(recoveredValue741)) == ((java.lang.Object)(recoveredValue766))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue767 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue768 = recoveredValue767;
                                                      recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue768);
                                                      break joinrecoveredValue743;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue770 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                      if (((java.lang.Object)(recoveredValue741)) == ((java.lang.Object)(recoveredValue770))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue771 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue772 = recoveredValue771;
                                                         recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue772);
                                                         break joinrecoveredValue743;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue774 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                         if (((java.lang.Object)(recoveredValue741)) != ((java.lang.Object)(recoveredValue774))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue775 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue775))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue776 = recoveredValue60;
                                                               recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue776);
                                                               break joinrecoveredValue743;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue778 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               if (((java.lang.Object)(recoveredValue741)) != ((java.lang.Object)(recoveredValue778))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue779 = recoveredValue60;
                                                                  recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue779);
                                                                  break joinrecoveredValue743;
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue781 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue782 = recoveredValue781;
                                                                  recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue782);
                                                                  break joinrecoveredValue743;
                                                               }
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue784 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue785 = recoveredValue784;
                                                            recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue785);
                                                            break joinrecoveredValue743;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue787 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                   if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue787))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue788 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue788))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue789 = recoveredValue60;
                                                         recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue789);
                                                         break joinrecoveredValue743;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue791 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue741)) != ((java.lang.Object)(recoveredValue791))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue792 = recoveredValue60;
                                                            recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue792);
                                                            break joinrecoveredValue743;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue794 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue795 = recoveredValue794;
                                                            recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue795);
                                                            break joinrecoveredValue743;
                                                         }
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue797 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      if (((java.lang.Object)(recoveredValue741)) == ((java.lang.Object)(recoveredValue797))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue798 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue799 = recoveredValue798;
                                                         recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue799);
                                                         break joinrecoveredValue743;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue801 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                         if (((java.lang.Object)(recoveredValue741)) == ((java.lang.Object)(recoveredValue801))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue802 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue803 = recoveredValue802;
                                                            recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue803);
                                                            break joinrecoveredValue743;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue805 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                            if (((java.lang.Object)(recoveredValue741)) != ((java.lang.Object)(recoveredValue805))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue806 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue806))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue807 = recoveredValue60;
                                                                  recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue807);
                                                                  break joinrecoveredValue743;
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue809 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  if (((java.lang.Object)(recoveredValue741)) != ((java.lang.Object)(recoveredValue809))) {
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue810 = recoveredValue60;
                                                                     recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue810);
                                                                     break joinrecoveredValue743;
                                                                  } else {
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue812 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue813 = recoveredValue812;
                                                                     recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue813);
                                                                     break joinrecoveredValue743;
                                                                  }
                                                               }
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue815 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue816 = recoveredValue815;
                                                               recoveredValue818 = (com.spire.presentation.packages.sprnqaa)(recoveredValue816);
                                                               break joinrecoveredValue743;
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             int recoveredValue819 = (int)(recoveredValue270);
                                             int recoveredValue820 = (int)(recoveredValue270);
                                             looprecoveredValue821: while (true) {
                                                if (recoveredValue820 >= recoveredValue726) {
                                                   int recoveredValue822 = (recoveredValue819 - 1);
                                                   com.spire.presentation.packages.sprnqaa recoveredValue823 = arg0[recoveredValue822];
                                                   com.spire.presentation.packages.sprnqaa recoveredValue824 = recoveredValue823;
                                                   com.spire.presentation.packages.sprnqaa recoveredValue825 = (com.spire.presentation.packages.sprnqaa)(recoveredValue824);
                                                   int recoveredValue826 = (int)(recoveredValue819);
                                                   int recoveredValue827 = (int)(recoveredValue819);
                                                   recoveredValue269 = recoveredValue825;
                                                   recoveredValue270 = recoveredValue826;
                                                   recoveredValue271 = recoveredValue827;
                                                   continue looprecoveredValue272;
                                                } else {
                                                   int recoveredValue828 = recoveredValue819 + (1);
                                                   ((java.lang.Object[])(arg0))[recoveredValue819] = recoveredValue818;
                                                   int recoveredValue829 = (int)(recoveredValue828);
                                                   int recoveredValue830 = (int)(recoveredValue828);
                                                   recoveredValue819 = recoveredValue829;
                                                   recoveredValue820 = recoveredValue830;
                                                   continue looprecoveredValue821;
                                                }
                                             }
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue831 = arg0[recoveredValue726];
                                             boolean recoveredValue832 = com.spire.presentation.packages.sprtyaa.spr_u250D__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue831));
                                             if ((recoveredValue832 ? 1 : 0) == 0) {
                                                com.spire.presentation.packages.sprnqaa recoveredValue845;
                                                joinrecoveredValue833: {
                                          if (recoveredValue726 >= recoveredValue47) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue839;
                                                   joinrecoveredValue834: {
                                             if (recoveredValue53 == 0) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue835 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                      recoveredValue839 = (com.spire.presentation.packages.sprnqaa)(recoveredValue835);
                                                      break joinrecoveredValue834;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue837 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      recoveredValue839 = (com.spire.presentation.packages.sprnqaa)(recoveredValue837);
                                                      break joinrecoveredValue834;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprnqaa recoveredValue840 = recoveredValue839;
                                                   recoveredValue845 = (com.spire.presentation.packages.sprnqaa)(recoveredValue840);
                                                   break joinrecoveredValue833;
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue842 = arg0[recoveredValue726];
                                                   com.spire.presentation.packages.sprnqaa recoveredValue843 = recoveredValue842;
                                                   recoveredValue845 = (com.spire.presentation.packages.sprnqaa)(recoveredValue843);
                                                   break joinrecoveredValue833;
                                                }
                                                }
                                                com.spire.presentation.packages.sprnqaa recoveredValue846 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                com.spire.presentation.packages.sprnqaa recoveredValue922;
                                                joinrecoveredValue847: {
                                          if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue846))) {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue848 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                   if (((java.lang.Object)(recoveredValue845)) == ((java.lang.Object)(recoveredValue848))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue849 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue850 = recoveredValue849;
                                                      recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue850);
                                                      break joinrecoveredValue847;
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue852 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                      if (((java.lang.Object)(recoveredValue845)) == ((java.lang.Object)(recoveredValue852))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue853 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue854 = recoveredValue853;
                                                         recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue854);
                                                         break joinrecoveredValue847;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue856 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                         if (((java.lang.Object)(recoveredValue845)) != ((java.lang.Object)(recoveredValue856))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue857 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue857))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue858 = recoveredValue60;
                                                               recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue858);
                                                               break joinrecoveredValue847;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue860 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               if (((java.lang.Object)(recoveredValue845)) != ((java.lang.Object)(recoveredValue860))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue861 = recoveredValue60;
                                                                  recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue861);
                                                                  break joinrecoveredValue847;
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue863 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue864 = recoveredValue863;
                                                                  recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue864);
                                                                  break joinrecoveredValue847;
                                                               }
                                                            }
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue866 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue867 = recoveredValue866;
                                                            recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue867);
                                                            break joinrecoveredValue847;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   com.spire.presentation.packages.sprnqaa recoveredValue869 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                   if (((java.lang.Object)(recoveredValue269)) == ((java.lang.Object)(recoveredValue869))) {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue870 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                      if (((java.lang.Object)(recoveredValue845)) == ((java.lang.Object)(recoveredValue870))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue871 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         com.spire.presentation.packages.sprnqaa recoveredValue872 = recoveredValue871;
                                                         recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue872);
                                                         break joinrecoveredValue847;
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue874 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                         if (((java.lang.Object)(recoveredValue845)) == ((java.lang.Object)(recoveredValue874))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue875 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue876 = recoveredValue875;
                                                            recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue876);
                                                            break joinrecoveredValue847;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue878 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                            if (((java.lang.Object)(recoveredValue845)) != ((java.lang.Object)(recoveredValue878))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue879 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue879))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue880 = recoveredValue60;
                                                                  recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue880);
                                                                  break joinrecoveredValue847;
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue882 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  if (((java.lang.Object)(recoveredValue845)) != ((java.lang.Object)(recoveredValue882))) {
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue883 = recoveredValue60;
                                                                     recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue883);
                                                                     break joinrecoveredValue847;
                                                                  } else {
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue885 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue886 = recoveredValue885;
                                                                     recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue886);
                                                                     break joinrecoveredValue847;
                                                                  }
                                                               }
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue888 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue889 = recoveredValue888;
                                                               recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue889);
                                                               break joinrecoveredValue847;
                                                            }
                                                         }
                                                      }
                                                   } else {
                                                      com.spire.presentation.packages.sprnqaa recoveredValue891 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                      if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue891))) {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue892 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                         if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue892))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue893 = recoveredValue60;
                                                            recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue893);
                                                            break joinrecoveredValue847;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue895 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                            if (((java.lang.Object)(recoveredValue845)) != ((java.lang.Object)(recoveredValue895))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue896 = recoveredValue60;
                                                               recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue896);
                                                               break joinrecoveredValue847;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue898 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue899 = recoveredValue898;
                                                               recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue899);
                                                               break joinrecoveredValue847;
                                                            }
                                                         }
                                                      } else {
                                                         com.spire.presentation.packages.sprnqaa recoveredValue901 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                         if (((java.lang.Object)(recoveredValue845)) == ((java.lang.Object)(recoveredValue901))) {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue902 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                            com.spire.presentation.packages.sprnqaa recoveredValue903 = recoveredValue902;
                                                            recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue903);
                                                            break joinrecoveredValue847;
                                                         } else {
                                                            com.spire.presentation.packages.sprnqaa recoveredValue905 = com.spire.presentation.packages.sprnqaa.spr_u00A9_;
                                                            if (((java.lang.Object)(recoveredValue845)) == ((java.lang.Object)(recoveredValue905))) {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue906 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                               com.spire.presentation.packages.sprnqaa recoveredValue907 = recoveredValue906;
                                                               recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue907);
                                                               break joinrecoveredValue847;
                                                            } else {
                                                               com.spire.presentation.packages.sprnqaa recoveredValue909 = com.spire.presentation.packages.sprnqaa.spr_u201C_;
                                                               if (((java.lang.Object)(recoveredValue845)) != ((java.lang.Object)(recoveredValue909))) {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue910 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                  if (((java.lang.Object)(recoveredValue269)) != ((java.lang.Object)(recoveredValue910))) {
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue911 = recoveredValue60;
                                                                     recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue911);
                                                                     break joinrecoveredValue847;
                                                                  } else {
                                                                     com.spire.presentation.packages.sprnqaa recoveredValue913 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                     if (((java.lang.Object)(recoveredValue845)) != ((java.lang.Object)(recoveredValue913))) {
                                                                        com.spire.presentation.packages.sprnqaa recoveredValue914 = recoveredValue60;
                                                                        recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue914);
                                                                        break joinrecoveredValue847;
                                                                     } else {
                                                                        com.spire.presentation.packages.sprnqaa recoveredValue916 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                                                        com.spire.presentation.packages.sprnqaa recoveredValue917 = recoveredValue916;
                                                                        recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue917);
                                                                        break joinrecoveredValue847;
                                                                     }
                                                                  }
                                                               } else {
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue919 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                                                  com.spire.presentation.packages.sprnqaa recoveredValue920 = recoveredValue919;
                                                                  recoveredValue922 = (com.spire.presentation.packages.sprnqaa)(recoveredValue920);
                                                                  break joinrecoveredValue847;
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                                }
                                                int recoveredValue923 = (int)(recoveredValue270);
                                                int recoveredValue924 = (int)(recoveredValue270);
                                                looprecoveredValue925: while (true) {
                                                   if (recoveredValue924 >= recoveredValue726) {
                                                      int recoveredValue926 = (recoveredValue923 - 1);
                                                      com.spire.presentation.packages.sprnqaa recoveredValue927 = arg0[recoveredValue926];
                                                      com.spire.presentation.packages.sprnqaa recoveredValue928 = recoveredValue927;
                                                      com.spire.presentation.packages.sprnqaa recoveredValue929 = (com.spire.presentation.packages.sprnqaa)(recoveredValue928);
                                                      int recoveredValue930 = (int)(recoveredValue923);
                                                      int recoveredValue931 = (int)(recoveredValue923);
                                                      recoveredValue269 = recoveredValue929;
                                                      recoveredValue270 = recoveredValue930;
                                                      recoveredValue271 = recoveredValue931;
                                                      continue looprecoveredValue272;
                                                   } else {
                                                      int recoveredValue932 = recoveredValue923 + (1);
                                                      ((java.lang.Object[])(arg0))[recoveredValue923] = recoveredValue922;
                                                      int recoveredValue933 = (int)(recoveredValue932);
                                                      int recoveredValue934 = (int)(recoveredValue932);
                                                      recoveredValue923 = recoveredValue933;
                                                      recoveredValue924 = recoveredValue934;
                                                      continue looprecoveredValue925;
                                                   }
                                                }
                                             } else {
                                                int recoveredValue935 = recoveredValue726 + (1);
                                                int recoveredValue936 = (int)(recoveredValue935);
                                                int recoveredValue937 = (int)(recoveredValue935);
                                                recoveredValue726 = recoveredValue936;
                                                recoveredValue727 = recoveredValue937;
                                                continue looprecoveredValue728;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprnqaa recoveredValue938 = arg0[recoveredValue264];
                     boolean recoveredValue939 = com.spire.presentation.packages.sprtyaa.spr_u2527__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue938));
                     if ((recoveredValue939 ? 1 : 0) != 0) {
                        com.spire.presentation.packages.sprnqaa recoveredValue940 = arg0[recoveredValue264];
                        com.spire.presentation.packages.sprnqaa recoveredValue941 = recoveredValue940;
                        int recoveredValue942 = recoveredValue264 + (1);
                        com.spire.presentation.packages.sprnqaa recoveredValue943 = (com.spire.presentation.packages.sprnqaa)(recoveredValue941);
                        int recoveredValue944 = (int)(recoveredValue942);
                        int recoveredValue945 = (int)(recoveredValue942);
                        recoveredValue263 = recoveredValue943;
                        recoveredValue264 = recoveredValue944;
                        recoveredValue265 = recoveredValue945;
                        continue looprecoveredValue266;
                     } else {
                        com.spire.presentation.packages.sprnqaa recoveredValue946 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                        if (((java.lang.Object)(recoveredValue263)) != ((java.lang.Object)(recoveredValue946))) {
                           com.spire.presentation.packages.sprnqaa recoveredValue947 = arg0[recoveredValue264];
                           com.spire.presentation.packages.sprnqaa recoveredValue948 = recoveredValue947;
                           int recoveredValue949 = recoveredValue264 + (1);
                           com.spire.presentation.packages.sprnqaa recoveredValue950 = (com.spire.presentation.packages.sprnqaa)(recoveredValue948);
                           int recoveredValue951 = (int)(recoveredValue949);
                           int recoveredValue952 = (int)(recoveredValue949);
                           recoveredValue263 = recoveredValue950;
                           recoveredValue264 = recoveredValue951;
                           recoveredValue265 = recoveredValue952;
                           continue looprecoveredValue266;
                        } else {
                           int recoveredValue953 = (recoveredValue264 + 1);
                           int recoveredValue954 = recoveredValue953;
                           int recoveredValue955 = (int)(recoveredValue954);
                           int recoveredValue956 = (int)(recoveredValue953);
                           looprecoveredValue957: while (true) {
                              if (recoveredValue956 >= recoveredValue47) {
                                 com.spire.presentation.packages.sprnqaa recoveredValue970;
                                 com.spire.presentation.packages.sprnqaa recoveredValue971;
                                 joinrecoveredValue958: {
                           if (recoveredValue955 >= recoveredValue47) {
                                    com.spire.presentation.packages.sprnqaa recoveredValue964;
                                    joinrecoveredValue959: {
                              if (recoveredValue53 == 0) {
                                       com.spire.presentation.packages.sprnqaa recoveredValue960 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                       recoveredValue964 = (com.spire.presentation.packages.sprnqaa)(recoveredValue960);
                                       break joinrecoveredValue959;
                                    } else {
                                       com.spire.presentation.packages.sprnqaa recoveredValue962 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                       recoveredValue964 = (com.spire.presentation.packages.sprnqaa)(recoveredValue962);
                                       break joinrecoveredValue959;
                                    }
                                    }
                                    com.spire.presentation.packages.sprnqaa recoveredValue965 = recoveredValue964;
                                    recoveredValue970 = (com.spire.presentation.packages.sprnqaa)(recoveredValue965);
                           recoveredValue971 = (com.spire.presentation.packages.sprnqaa)(recoveredValue965);
                                    break joinrecoveredValue958;
                                 } else {
                                    com.spire.presentation.packages.sprnqaa recoveredValue967 = arg0[recoveredValue955];
                                    com.spire.presentation.packages.sprnqaa recoveredValue968 = recoveredValue967;
                                    recoveredValue970 = (com.spire.presentation.packages.sprnqaa)(recoveredValue968);
                           recoveredValue971 = (com.spire.presentation.packages.sprnqaa)(recoveredValue967);
                                    break joinrecoveredValue958;
                                 }
                                 }
                                 com.spire.presentation.packages.sprnqaa recoveredValue972 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                 if (((java.lang.Object)(recoveredValue971)) != ((java.lang.Object)(recoveredValue972))) {
                                    int recoveredValue973 = recoveredValue955;
                                    int recoveredValue974 = (int)(recoveredValue973);
                                    recoveredValue261 = recoveredValue974;
                                    continue looprecoveredValue262;
                                 } else {
                                    int recoveredValue975 = (int)(recoveredValue264);
                                    int recoveredValue976 = (int)(recoveredValue264);
                                    looprecoveredValue977: while (true) {
                                       if (recoveredValue976 >= recoveredValue955) {
                                          int recoveredValue978 = (int)(recoveredValue975);
                                          recoveredValue261 = recoveredValue978;
                                          continue looprecoveredValue262;
                                       } else {
                                          com.spire.presentation.packages.sprnqaa recoveredValue979 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                          int recoveredValue980 = recoveredValue975 + (1);
                                          ((java.lang.Object[])(arg0))[recoveredValue975] = recoveredValue979;
                                          int recoveredValue981 = (int)(recoveredValue980);
                                          int recoveredValue982 = (int)(recoveredValue980);
                                          recoveredValue975 = recoveredValue981;
                                          recoveredValue976 = recoveredValue982;
                                          continue looprecoveredValue977;
                                       }
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprnqaa recoveredValue983 = arg0[recoveredValue955];
                                 boolean recoveredValue984 = com.spire.presentation.packages.sprtyaa.spr_u2527__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue983));
                                 if ((recoveredValue984 ? 1 : 0) != 0) {
                                    com.spire.presentation.packages.sprnqaa recoveredValue997;
                                    com.spire.presentation.packages.sprnqaa recoveredValue998;
                                    joinrecoveredValue985: {
                              if (recoveredValue955 >= recoveredValue47) {
                                       com.spire.presentation.packages.sprnqaa recoveredValue991;
                                       joinrecoveredValue986: {
                                 if (recoveredValue53 == 0) {
                                          com.spire.presentation.packages.sprnqaa recoveredValue987 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                          recoveredValue991 = (com.spire.presentation.packages.sprnqaa)(recoveredValue987);
                                          break joinrecoveredValue986;
                                       } else {
                                          com.spire.presentation.packages.sprnqaa recoveredValue989 = com.spire.presentation.packages.sprnqaa.spr_u2013_;
                                          recoveredValue991 = (com.spire.presentation.packages.sprnqaa)(recoveredValue989);
                                          break joinrecoveredValue986;
                                       }
                                       }
                                       com.spire.presentation.packages.sprnqaa recoveredValue992 = recoveredValue991;
                                       recoveredValue997 = (com.spire.presentation.packages.sprnqaa)(recoveredValue992);
                              recoveredValue998 = (com.spire.presentation.packages.sprnqaa)(recoveredValue992);
                                       break joinrecoveredValue985;
                                    } else {
                                       com.spire.presentation.packages.sprnqaa recoveredValue994 = arg0[recoveredValue955];
                                       com.spire.presentation.packages.sprnqaa recoveredValue995 = recoveredValue994;
                                       recoveredValue997 = (com.spire.presentation.packages.sprnqaa)(recoveredValue995);
                              recoveredValue998 = (com.spire.presentation.packages.sprnqaa)(recoveredValue994);
                                       break joinrecoveredValue985;
                                    }
                                    }
                                    com.spire.presentation.packages.sprnqaa recoveredValue999 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                    if (((java.lang.Object)(recoveredValue998)) != ((java.lang.Object)(recoveredValue999))) {
                                       int recoveredValue1000 = recoveredValue955;
                                       int recoveredValue1001 = (int)(recoveredValue1000);
                                       recoveredValue261 = recoveredValue1001;
                                       continue looprecoveredValue262;
                                    } else {
                                       int recoveredValue1002 = (int)(recoveredValue264);
                                       int recoveredValue1003 = (int)(recoveredValue264);
                                       looprecoveredValue1004: while (true) {
                                          if (recoveredValue1003 >= recoveredValue955) {
                                             int recoveredValue1005 = (int)(recoveredValue1002);
                                             recoveredValue261 = recoveredValue1005;
                                             continue looprecoveredValue262;
                                          } else {
                                             com.spire.presentation.packages.sprnqaa recoveredValue1006 = com.spire.presentation.packages.sprnqaa.spr_u203B_;
                                             int recoveredValue1007 = recoveredValue1002 + (1);
                                             ((java.lang.Object[])(arg0))[recoveredValue1002] = recoveredValue1006;
                                             int recoveredValue1008 = (int)(recoveredValue1007);
                                             int recoveredValue1009 = (int)(recoveredValue1007);
                                             recoveredValue1002 = recoveredValue1008;
                                             recoveredValue1003 = recoveredValue1009;
                                             continue looprecoveredValue1004;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue1010 = recoveredValue955 + (1);
                                    int recoveredValue1011 = (int)(recoveredValue1010);
                                    int recoveredValue1012 = (int)(recoveredValue1010);
                                    recoveredValue955 = recoveredValue1011;
                                    recoveredValue956 = recoveredValue1012;
                                    continue looprecoveredValue957;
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
      }
      int recoveredValue1015 = 0;
      int recoveredValue1016 = (int)(recoveredValue1015);
      int recoveredValue1017 = (int)(0);
      looprecoveredValue1018: while (true) {
         if (recoveredValue1017 >= recoveredValue1) {
            return;
         } else {
            com.spire.presentation.packages.sprnqaa recoveredValue1019 = arg0[recoveredValue1016];
            com.spire.presentation.packages.sprnqaa recoveredValue1020 = recoveredValue1019;
            com.spire.presentation.packages.sprosaa recoveredValue1021 = com.spire.presentation.packages.sprtyaa.spr_u252A__u25A5_((com.spire.presentation.packages.sprnqaa)(recoveredValue1019));
            com.spire.presentation.packages.sprosaa recoveredValue1022 = recoveredValue1021;
            boolean recoveredValue1023 = com.spire.presentation.packages.sprtyaa.spr_u2527__u25A4_((com.spire.presentation.packages.sprnqaa)(recoveredValue1019));
            boolean recoveredValue1024 = recoveredValue1023;
            joinrecoveredValue1025: {
      if ((recoveredValue1023 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprosaa recoveredValue1026 = com.spire.presentation.packages.sprosaa.spr_u2031_;
               if (((java.lang.Object)(recoveredValue1022)) != ((java.lang.Object)(recoveredValue1026))) {
                  com.spire.presentation.packages.sprosaa recoveredValue1027 = com.spire.presentation.packages.sprosaa.spr_u201D_;
                  if (((java.lang.Object)(recoveredValue1022)) != ((java.lang.Object)(recoveredValue1027))) {
                     
                     break joinrecoveredValue1025;
                  } else {
                     byte[] recoveredValue1029 = arg1[0];
                     byte recoveredValue1030 = recoveredValue1029[recoveredValue1016];
                     int recoveredValue1031 = (recoveredValue1030 | 1);
                     byte recoveredValue1032 = (byte)(recoveredValue1031);
                     recoveredValue1029[recoveredValue1016] = recoveredValue1032;
                     
                     break joinrecoveredValue1025;
                  }
               } else {
                  byte[] recoveredValue1034 = arg1[0];
                  byte recoveredValue1035 = recoveredValue1034[recoveredValue1016];
                  int recoveredValue1036 = (recoveredValue1035 & 254);
                  byte recoveredValue1037 = (byte)(recoveredValue1036);
                  recoveredValue1034[recoveredValue1016] = recoveredValue1037;
                  
                  break joinrecoveredValue1025;
               }
            } else {
               com.spire.presentation.packages.sprosaa recoveredValue1039 = com.spire.presentation.packages.sprosaa.spr_u2031_;
               if (((java.lang.Object)(recoveredValue1022)) != ((java.lang.Object)(recoveredValue1039))) {
                  com.spire.presentation.packages.sprosaa recoveredValue1040 = com.spire.presentation.packages.sprosaa.spr_u201D_;
                  if (((java.lang.Object)(recoveredValue1022)) != ((java.lang.Object)(recoveredValue1040))) {
                     
                     break joinrecoveredValue1025;
                  } else {
                     byte[] recoveredValue1042 = arg1[0];
                     recoveredValue1042[recoveredValue1016] = (byte)(3);
                     
                     break joinrecoveredValue1025;
                  }
               } else {
                  byte[] recoveredValue1044 = arg1[0];
                  recoveredValue1044[recoveredValue1016] = (byte)(0);
                  
                  break joinrecoveredValue1025;
               }
            }
            }
            int recoveredValue1046 = recoveredValue1016 + (1);
            int recoveredValue1047 = (int)(recoveredValue1046);
            int recoveredValue1048 = (int)(recoveredValue1046);
            recoveredValue1016 = recoveredValue1047;
            recoveredValue1017 = recoveredValue1048;
            continue looprecoveredValue1018;
         }
      }
   }

   public static boolean spr_u2507__u25A5_/* $VF was: spr┇▥ */(char i) {
      return (spr_u203B_[i] & 65535 & 2048) != 0;
   }

   public static boolean spr_u250D__u25A4_/* $VF was: spr┍▤ */(sprnqaa sprnqaa) {
      return sprnqaa.spr_u2540_/* $VF was: spr╀ */() >= sprnqaa.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
   }

   public static boolean spr_u2447__u25A4_/* $VF was: spr⑇▤ */(char i) {
      return spr_u21AE__u25A4_/* $VF was: spr↮▤ */((char)i) == sprdyaa.spr_u2031_;
   }

   public static char spr_u250B__u25A4_/* $VF was: spr┋▤ */(char i) {
      return spr_u2019_[i];
   }

   public static sprdyaa spr_u21AE__u25A4_/* $VF was: spr↮▤ */(char i) {
      return sprdyaa.spr_u258B__u25A5_/* $VF was: spr▋▥ */((spr_u203B_[i & 65535] & 65535) >> 8 & 3);
   }

   public static Map<Character, String> spr_u2535__u25A5_/* $VF was: spr┵▥ */() {
      return spr_u2026_;
   }

   public static boolean spr_u251D__u25A4_/* $VF was: spr┝▤ */(char i) {
      int j = i >> 8 & 0xFF;
      return spr_u2023_[j] == null ? false : spr_u2023_[j].spr_u201D_[i & 0xFF];
   }

   public static boolean spr_u257E__u25A5_/* $VF was: spr╾▥ */(short i) {
      int a;
      for (int k = a = 0; k < spr_u2018_.length; k = ++a) {
         if (i == spr_u2018_[a]) {
            return true;
         }
      }

      return false;
   }

   public sprtyaa() {
      spr_u00AC_.add('$');
      spr_u00AC_.add('(');
      spr_u00AC_.add('[');
      spr_u00AC_.add('{');
      spr_u00AC_.add('£');
      spr_u00AC_.add('¥');
      spr_u00AC_.add('«');
      spr_u00AC_.add('·');
      spr_u00AC_.add('‘');
      spr_u00AC_.add('〈');
      spr_u00AC_.add('《');
      spr_u00AC_.add('「');
      spr_u00AC_.add('『');
      spr_u00AC_.add('【');
      spr_u00AC_.add('〔');
      spr_u00AC_.add('〖');
      spr_u00AC_.add('〝');
      spr_u00AC_.add('﹙');
      spr_u00AC_.add('﹛');
      spr_u00AC_.add('﹝');
      spr_u00AC_.add('＄');
      spr_u00AC_.add('（');
      spr_u00AC_.add('．');
      spr_u00AC_.add('［');
      spr_u00AC_.add('｛');
      spr_u00AC_.add('￡');
      spr_u00AC_.add('￥');
      spr_u201D_.add('!');
      spr_u201D_.add('%');
      spr_u201D_.add(')');
      spr_u201D_.add(',');
      spr_u201D_.add('.');
      spr_u201D_.add(':');
      spr_u201D_.add(';');
      spr_u201D_.add('>');
      spr_u201D_.add('?');
      spr_u201D_.add(']');
      spr_u201D_.add('}');
      spr_u201D_.add('¢');
      spr_u201D_.add('¨');
      spr_u201D_.add('°');
      spr_u201D_.add('·');
      spr_u201D_.add('»');
      spr_u201D_.add('ˇ');
      spr_u201D_.add('ˉ');
      spr_u201D_.add('―');
      spr_u201D_.add('‖');
      spr_u201D_.add('’');
      spr_u201D_.add('”');
      spr_u201D_.add('…');
      spr_u201D_.add('‰');
      spr_u201D_.add('′');
      spr_u201D_.add('″');
      spr_u201D_.add('›');
      spr_u201D_.add('℃');
      spr_u201D_.add('∶');
      spr_u201D_.add('、');
      spr_u201D_.add('。');
      spr_u201D_.add('〃');
      spr_u201D_.add('〉');
      spr_u201D_.add('》');
      spr_u201D_.add('」');
      spr_u201D_.add('』');
      spr_u201D_.add('】');
      spr_u201D_.add('〕');
      spr_u201D_.add('〗');
      spr_u201D_.add('〞');
      spr_u201D_.add('︶');
      spr_u201D_.add('︺');
      spr_u201D_.add('︾');
      spr_u201D_.add('﹀');
      spr_u201D_.add('﹄');
      spr_u201D_.add('﹚');
      spr_u201D_.add('﹜');
      spr_u201D_.add('﹞');
      spr_u201D_.add('！');
      spr_u201D_.add('＂');
      spr_u201D_.add('％');
      spr_u201D_.add('＇');
      spr_u201D_.add('）');
      spr_u201D_.add('，');
      spr_u201D_.add('．');
      spr_u201D_.add('：');
      spr_u201D_.add('；');
      spr_u201D_.add('？');
      spr_u201D_.add('］');
      spr_u201D_.add('｀');
      spr_u201D_.add('｜');
      spr_u201D_.add('｝');
      spr_u201D_.add('～');
      spr_u201D_.add('￠');
   }

   public static boolean spr_u2526__u25A5_/* $VF was: spr┦▥ */(short i) {
      int a;
      for (int k = a = 0; k < spr_u2020_.length; k = ++a) {
         if (i == spr_u2020_[a]) {
            return true;
         }
      }

      return false;
   }

   public static sprosaa spr_u250A__u25A4_/* $VF was: spr┊▤ */(char i) {
      return spr_u232D_[spr_u2506__u25A4_/* $VF was: spr┆▤ */((char)i).spr_u2540_/* $VF was: spr╀ */()];
   }

   public static boolean spr_u2584__u25A5_/* $VF was: spr▄▥ */(char i) {
      if (i <= 8207) {
         return i >= 8206;
      } else {
         return i <= 8239 ? i >= 8234 : false;
      }
   }

   public static boolean spr_u2527__u25A4_/* $VF was: spr┧▤ */(sprnqaa sprnqaa) {
      return sprnqaa.spr_u2540_/* $VF was: spr╀ */() <= sprnqaa.spr_u2019_.spr_u2540_/* $VF was: spr╀ */();
   }

   public static void spr_u215D__u25A5_/* $VF was: spr⅝▥ */(char[] achar, byte i) {
      if (spr_u250A__u25A4_/* $VF was: spr┊▤ */(achar[0]) != sprosaa.spr_u2020_) {
         int j = achar[0] >> '\b' & 0xFF;
         if (spr_u2023_[j] != null) {
            int a;
            if ((a = spr_u2023_[j].spr_u2031_[achar[0] & 0xFF]) >= 0) {
               char ax;
               if ((ax = spr_u2022_[a * 5 + 4 - (i & 0xFF)]) > 0) {
                  achar[0] = ax;
               }
            }
         }
      }
   }

   public static boolean spr_u258C__u25A5_/* $VF was: spr▌▥ */(char i) {
      int j = i >> 8 & 0xFF;
      return spr_u2023_[j] == null ? false : spr_u2023_[j].spr_u203C_[i & 0xFF];
   }

   public static sprnqaa spr_u2506__u25A4_/* $VF was: spr┆▤ */(char i) {
      return sprnqaa.spr_u2544__u25A5_/* $VF was: spr╄▥ */(spr_u203B_[i] & 65535 & 31);
   }

   public static boolean spr_u222C__u25A4_/* $VF was: spr∬▤ */(char i) {
      return (spr_u203B_[i] & 65535 & 1024) != 0;
   }

   public static boolean spr_u232C__u25A5_/* $VF was: spr⌬▥ */(char i) {
      return spr_u201D_.contains(Character.valueOf((char)i));
   }

   public static boolean spr_u2515__u25A4_/* $VF was: spr┕▤ */(char i) {
      return (spr_u203B_[i] & 65535 & 32) != 0;
   }

   public static void spr_u2510__u25A5_(java.lang.String arg0, byte[][] arg1) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (!(recoveredValue0 >= 1)) {
         return;
      }
      int recoveredValue1 = ((java.lang.String)(arg0)).length();
      int recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = arg1[0];
      joinrecoveredValue4: {
if (recoveredValue3 != null) {
         
         break joinrecoveredValue4;
      } else {
         byte[] recoveredValue6 = new byte[recoveredValue2];
         ((java.lang.Object[])(arg1))[0] = recoveredValue6;
         byte[] recoveredValue7 = arg1[0];
         com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue7), (int)(0), (int)(recoveredValue2));
         
         break joinrecoveredValue4;
      }
      }
      com.spire.presentation.packages.sprosaa recoveredValue9 = com.spire.presentation.packages.sprosaa.spr_u2020_;
      com.spire.presentation.packages.sprosaa recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = 0;
      com.spire.presentation.packages.sprosaa recoveredValue13 = (com.spire.presentation.packages.sprosaa)(recoveredValue10);
      int recoveredValue14 = (int)(recoveredValue11);
      int recoveredValue15 = (int)(recoveredValue12);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 >= recoveredValue2) {
            joinrecoveredValue18: {
      if (recoveredValue15 <= 0) {
               
               break joinrecoveredValue18;
            } else {
               com.spire.presentation.packages.sprosaa recoveredValue20 = com.spire.presentation.packages.sprosaa.spr_u2020_;
               if (((java.lang.Object)(recoveredValue13)) == ((java.lang.Object)(recoveredValue20))) {
                  
                  break joinrecoveredValue18;
               } else {
                  byte[] recoveredValue22 = arg1[0];
                  int recoveredValue23 = (recoveredValue15 - 1);
                  byte[] recoveredValue24 = arg1[0];
                  int recoveredValue25 = (recoveredValue15 - 1);
                  byte recoveredValue26 = recoveredValue24[recoveredValue25];
                  int recoveredValue27 = (recoveredValue26 & 255);
                  int recoveredValue28 = (recoveredValue27 | 8);
                  byte recoveredValue29 = (byte)(recoveredValue28);
                  recoveredValue22[recoveredValue23] = recoveredValue29;
                  
                  break joinrecoveredValue18;
               }
            }
            }
            return;
         } else {
            char recoveredValue31 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue15));
            char recoveredValue32 = recoveredValue31;
            char recoveredValue33 = recoveredValue31;
            com.spire.presentation.packages.sprosaa recoveredValue34 = com.spire.presentation.packages.sprtyaa.spr_u250A__u25A4_((char)(recoveredValue32));
            com.spire.presentation.packages.sprosaa recoveredValue35 = recoveredValue34;
            int recoveredValue41;
            joinrecoveredValue36: {
      if (((java.lang.Object)(recoveredValue13)) == ((java.lang.Object)(recoveredValue35))) {
               recoveredValue41 = (int)(0);
               break joinrecoveredValue36;
            } else {
               com.spire.presentation.packages.sprosaa recoveredValue38 = com.spire.presentation.packages.sprosaa.spr_u2020_;
               if (((java.lang.Object)(recoveredValue35)) == ((java.lang.Object)(recoveredValue38))) {
                  recoveredValue41 = (int)(0);
                  break joinrecoveredValue36;
               } else {
                  recoveredValue41 = (int)(1);
                  break joinrecoveredValue36;
               }
            }
            }
            int recoveredValue42 = recoveredValue41;
            int recoveredValue48;
            joinrecoveredValue43: {
      if (((java.lang.Object)(recoveredValue13)) == ((java.lang.Object)(recoveredValue35))) {
               recoveredValue48 = (int)(0);
               break joinrecoveredValue43;
            } else {
               com.spire.presentation.packages.sprosaa recoveredValue45 = com.spire.presentation.packages.sprosaa.spr_u2020_;
               if (((java.lang.Object)(recoveredValue13)) == ((java.lang.Object)(recoveredValue45))) {
                  recoveredValue48 = (int)(0);
                  break joinrecoveredValue43;
               } else {
                  recoveredValue48 = (int)(1);
                  break joinrecoveredValue43;
               }
            }
            }
            int recoveredValue49 = recoveredValue48;
            com.spire.presentation.packages.sprosaa recoveredValue50 = com.spire.presentation.packages.sprosaa.spr_u2020_;
            com.spire.presentation.packages.sprosaa recoveredValue103;
            int recoveredValue104;
            int recoveredValue105;
            joinrecoveredValue51: {
      if (((java.lang.Object)(recoveredValue35)) == ((java.lang.Object)(recoveredValue50))) {
               recoveredValue103 = (com.spire.presentation.packages.sprosaa)(recoveredValue35);
      recoveredValue104 = (int)(recoveredValue42);
      recoveredValue105 = (int)(recoveredValue49);
               break joinrecoveredValue51;
            } else {
               int recoveredValue94;
               joinrecoveredValue53: {
         if (recoveredValue42 != 0) {
                  recoveredValue94 = (int)(recoveredValue42);
                  break joinrecoveredValue53;
               } else {
                  boolean recoveredValue55 = com.spire.presentation.packages.sprtyaa.spr_u258C__u25A5_((char)((char)(recoveredValue14)));
                  boolean recoveredValue56 = recoveredValue55;
                  if (recoveredValue14 != 1604) {
                     recoveredValue94 = (int)((recoveredValue56 ? 1 : 0));
                     break joinrecoveredValue53;
                  } else {
                     int recoveredValue61;
                     joinrecoveredValue58: {
               if (recoveredValue33 != 1570) {
                        recoveredValue61 = (int)(0);
                        break joinrecoveredValue58;
                     } else {
                        recoveredValue61 = (int)(1);
                        break joinrecoveredValue58;
                     }
                     }
                     int recoveredValue62 = recoveredValue61;
                     int recoveredValue67;
                     joinrecoveredValue63: {
               if (recoveredValue33 != 1571) {
                        recoveredValue67 = (int)(recoveredValue62);
                        break joinrecoveredValue63;
                     } else {
                        int recoveredValue65 = 1;
                        recoveredValue67 = (int)(recoveredValue65);
                        break joinrecoveredValue63;
                     }
                     }
                     int recoveredValue72;
                     joinrecoveredValue68: {
               if (recoveredValue33 != 1573) {
                        recoveredValue72 = (int)(recoveredValue67);
                        break joinrecoveredValue68;
                     } else {
                        int recoveredValue70 = 1;
                        recoveredValue72 = (int)(recoveredValue70);
                        break joinrecoveredValue68;
                     }
                     }
                     int recoveredValue77;
                     joinrecoveredValue73: {
               if (recoveredValue33 != 1575) {
                        recoveredValue77 = (int)(recoveredValue72);
                        break joinrecoveredValue73;
                     } else {
                        int recoveredValue75 = 1;
                        recoveredValue77 = (int)(recoveredValue75);
                        break joinrecoveredValue73;
                     }
                     }
                     if (recoveredValue77 == 0) {
                        recoveredValue94 = (int)((recoveredValue56 ? 1 : 0));
                        break joinrecoveredValue53;
                     } else {
                        byte[] recoveredValue79 = arg1[0];
                        int recoveredValue80 = (recoveredValue15 - 1);
                        byte[] recoveredValue81 = arg1[0];
                        int recoveredValue82 = (recoveredValue15 - 1);
                        byte recoveredValue83 = recoveredValue81[recoveredValue82];
                        int recoveredValue84 = (recoveredValue83 & 255);
                        int recoveredValue85 = (recoveredValue84 | 16);
                        byte recoveredValue86 = (byte)(recoveredValue85);
                        recoveredValue79[recoveredValue80] = recoveredValue86;
                        byte[] recoveredValue87 = arg1[0];
                        byte[] recoveredValue88 = arg1[0];
                        byte recoveredValue89 = recoveredValue88[recoveredValue15];
                        int recoveredValue90 = (recoveredValue89 & 255);
                        int recoveredValue91 = (recoveredValue90 | 32);
                        byte recoveredValue92 = (byte)(recoveredValue91);
                        recoveredValue87[recoveredValue15] = recoveredValue92;
                        recoveredValue94 = (int)((recoveredValue56 ? 1 : 0));
                        break joinrecoveredValue53;
                     }
                  }
               }
               }
               if (recoveredValue49 != 0) {
                  recoveredValue103 = (com.spire.presentation.packages.sprosaa)(recoveredValue35);
      recoveredValue104 = (int)(recoveredValue94);
      recoveredValue105 = (int)(recoveredValue49);
                  break joinrecoveredValue51;
               } else {
                  boolean recoveredValue96 = com.spire.presentation.packages.sprtyaa.spr_u251D__u25A4_((char)(recoveredValue32));
                  if ((recoveredValue96 ? 1 : 0) == 0) {
                     recoveredValue103 = (com.spire.presentation.packages.sprosaa)(recoveredValue35);
      recoveredValue104 = (int)(recoveredValue94);
      recoveredValue105 = (int)(recoveredValue49);
                     break joinrecoveredValue51;
                  } else {
                     int recoveredValue98 = 1;
                     int recoveredValue99 = 0;
                     com.spire.presentation.packages.sprosaa recoveredValue100 = com.spire.presentation.packages.sprosaa.spr_u2020_;
                     com.spire.presentation.packages.sprosaa recoveredValue101 = recoveredValue100;
                     recoveredValue103 = (com.spire.presentation.packages.sprosaa)(recoveredValue101);
      recoveredValue104 = (int)(recoveredValue99);
      recoveredValue105 = (int)(recoveredValue98);
                     break joinrecoveredValue51;
                  }
               }
            }
            }
            if (recoveredValue33 < 1611) {
               joinrecoveredValue106: {
         if (recoveredValue105 == 0) {
                  
                  break joinrecoveredValue106;
               } else {
                  byte[] recoveredValue108 = arg1[0];
                  int recoveredValue109 = (recoveredValue15 - 1);
                  byte[] recoveredValue110 = arg1[0];
                  int recoveredValue111 = (recoveredValue15 - 1);
                  byte recoveredValue112 = recoveredValue110[recoveredValue111];
                  int recoveredValue113 = (recoveredValue112 & 255);
                  int recoveredValue114 = (recoveredValue113 | 8);
                  byte recoveredValue115 = (byte)(recoveredValue114);
                  recoveredValue108[recoveredValue109] = recoveredValue115;
                  
                  break joinrecoveredValue106;
               }
               }
               joinrecoveredValue117: {
         if (recoveredValue104 == 0) {
                  
                  break joinrecoveredValue117;
               } else {
                  byte[] recoveredValue119 = arg1[0];
                  byte[] recoveredValue120 = arg1[0];
                  byte recoveredValue121 = recoveredValue120[recoveredValue15];
                  int recoveredValue122 = (recoveredValue121 & 255);
                  int recoveredValue123 = (recoveredValue122 | 4);
                  byte recoveredValue124 = (byte)(recoveredValue123);
                  recoveredValue119[recoveredValue15] = recoveredValue124;
                  
                  break joinrecoveredValue117;
               }
               }
               char recoveredValue126 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue15));
               int recoveredValue127 = recoveredValue15 + (1);
               char recoveredValue128 = recoveredValue126;
               com.spire.presentation.packages.sprosaa recoveredValue129 = recoveredValue103;
               com.spire.presentation.packages.sprosaa recoveredValue130 = (com.spire.presentation.packages.sprosaa)(recoveredValue129);
               int recoveredValue131 = (int)(recoveredValue128);
               int recoveredValue132 = (int)(recoveredValue127);
               int recoveredValue133 = (int)(recoveredValue127);
               recoveredValue13 = recoveredValue130;
               recoveredValue14 = recoveredValue131;
               recoveredValue15 = recoveredValue132;
               recoveredValue16 = recoveredValue133;
               continue looprecoveredValue17;
            } else {
               if (recoveredValue33 > 1630) {
                  joinrecoveredValue134: {
            if (recoveredValue105 == 0) {
                     
                     break joinrecoveredValue134;
                  } else {
                     byte[] recoveredValue136 = arg1[0];
                     int recoveredValue137 = (recoveredValue15 - 1);
                     byte[] recoveredValue138 = arg1[0];
                     int recoveredValue139 = (recoveredValue15 - 1);
                     byte recoveredValue140 = recoveredValue138[recoveredValue139];
                     int recoveredValue141 = (recoveredValue140 & 255);
                     int recoveredValue142 = (recoveredValue141 | 8);
                     byte recoveredValue143 = (byte)(recoveredValue142);
                     recoveredValue136[recoveredValue137] = recoveredValue143;
                     
                     break joinrecoveredValue134;
                  }
                  }
                  joinrecoveredValue145: {
            if (recoveredValue104 == 0) {
                     
                     break joinrecoveredValue145;
                  } else {
                     byte[] recoveredValue147 = arg1[0];
                     byte[] recoveredValue148 = arg1[0];
                     byte recoveredValue149 = recoveredValue148[recoveredValue15];
                     int recoveredValue150 = (recoveredValue149 & 255);
                     int recoveredValue151 = (recoveredValue150 | 4);
                     byte recoveredValue152 = (byte)(recoveredValue151);
                     recoveredValue147[recoveredValue15] = recoveredValue152;
                     
                     break joinrecoveredValue145;
                  }
                  }
                  char recoveredValue154 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue15));
                  int recoveredValue155 = recoveredValue15 + (1);
                  char recoveredValue156 = recoveredValue154;
                  com.spire.presentation.packages.sprosaa recoveredValue157 = recoveredValue103;
                  com.spire.presentation.packages.sprosaa recoveredValue158 = (com.spire.presentation.packages.sprosaa)(recoveredValue157);
                  int recoveredValue159 = (int)(recoveredValue156);
                  int recoveredValue160 = (int)(recoveredValue155);
                  int recoveredValue161 = (int)(recoveredValue155);
                  recoveredValue13 = recoveredValue158;
                  recoveredValue14 = recoveredValue159;
                  recoveredValue15 = recoveredValue160;
                  recoveredValue16 = recoveredValue161;
                  continue looprecoveredValue17;
               } else {
                  int recoveredValue162 = recoveredValue15;
                  int recoveredValue163 = (int)(recoveredValue162);
                  looprecoveredValue164: while (true) {
                     byte[] recoveredValue165 = arg1[0];
                     byte[] recoveredValue166 = arg1[0];
                     byte recoveredValue167 = recoveredValue166[recoveredValue163];
                     int recoveredValue168 = (recoveredValue167 & 255);
                     int recoveredValue169 = (recoveredValue168 | 32);
                     byte recoveredValue170 = (byte)(recoveredValue169);
                     int recoveredValue171 = recoveredValue163 + (-1);
                     recoveredValue165[recoveredValue163] = recoveredValue170;
                     byte[] recoveredValue172 = arg1[0];
                     byte[] recoveredValue173 = arg1[0];
                     byte recoveredValue174 = recoveredValue173[recoveredValue171];
                     int recoveredValue175 = (recoveredValue174 & 255);
                     int recoveredValue176 = (recoveredValue175 | 16);
                     byte recoveredValue177 = (byte)(recoveredValue176);
                     recoveredValue172[recoveredValue171] = recoveredValue177;
                     if (recoveredValue171 <= 0) {
                        joinrecoveredValue178: {
                  if (recoveredValue105 == 0) {
                           
                           break joinrecoveredValue178;
                        } else {
                           byte[] recoveredValue180 = arg1[0];
                           int recoveredValue181 = (recoveredValue15 - 1);
                           byte[] recoveredValue182 = arg1[0];
                           int recoveredValue183 = (recoveredValue15 - 1);
                           byte recoveredValue184 = recoveredValue182[recoveredValue183];
                           int recoveredValue185 = (recoveredValue184 & 255);
                           int recoveredValue186 = (recoveredValue185 | 8);
                           byte recoveredValue187 = (byte)(recoveredValue186);
                           recoveredValue180[recoveredValue181] = recoveredValue187;
                           
                           break joinrecoveredValue178;
                        }
                        }
                        joinrecoveredValue189: {
                  if (recoveredValue104 == 0) {
                           
                           break joinrecoveredValue189;
                        } else {
                           byte[] recoveredValue191 = arg1[0];
                           byte[] recoveredValue192 = arg1[0];
                           byte recoveredValue193 = recoveredValue192[recoveredValue15];
                           int recoveredValue194 = (recoveredValue193 & 255);
                           int recoveredValue195 = (recoveredValue194 | 4);
                           byte recoveredValue196 = (byte)(recoveredValue195);
                           recoveredValue191[recoveredValue15] = recoveredValue196;
                           
                           break joinrecoveredValue189;
                        }
                        }
                        char recoveredValue198 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue15));
                        int recoveredValue199 = recoveredValue15 + (1);
                        char recoveredValue200 = recoveredValue198;
                        com.spire.presentation.packages.sprosaa recoveredValue201 = recoveredValue103;
                        com.spire.presentation.packages.sprosaa recoveredValue202 = (com.spire.presentation.packages.sprosaa)(recoveredValue201);
                        int recoveredValue203 = (int)(recoveredValue200);
                        int recoveredValue204 = (int)(recoveredValue199);
                        int recoveredValue205 = (int)(recoveredValue199);
                        recoveredValue13 = recoveredValue202;
                        recoveredValue14 = recoveredValue203;
                        recoveredValue15 = recoveredValue204;
                        recoveredValue16 = recoveredValue205;
                        continue looprecoveredValue17;
                     } else {
                        char recoveredValue206 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue171));
                        com.spire.presentation.packages.sprosaa recoveredValue207 = com.spire.presentation.packages.sprtyaa.spr_u250A__u25A4_((char)(recoveredValue206));
                        com.spire.presentation.packages.sprosaa recoveredValue208 = com.spire.presentation.packages.sprosaa.spr_u2020_;
                        if (((java.lang.Object)(recoveredValue207)) == ((java.lang.Object)(recoveredValue208))) {
                           int recoveredValue209 = (int)(recoveredValue171);
                           recoveredValue163 = recoveredValue209;
                           continue looprecoveredValue164;
                        } else {
                           joinrecoveredValue210: {
                     if (recoveredValue105 == 0) {
                              
                              break joinrecoveredValue210;
                           } else {
                              byte[] recoveredValue212 = arg1[0];
                              int recoveredValue213 = (recoveredValue15 - 1);
                              byte[] recoveredValue214 = arg1[0];
                              int recoveredValue215 = (recoveredValue15 - 1);
                              byte recoveredValue216 = recoveredValue214[recoveredValue215];
                              int recoveredValue217 = (recoveredValue216 & 255);
                              int recoveredValue218 = (recoveredValue217 | 8);
                              byte recoveredValue219 = (byte)(recoveredValue218);
                              recoveredValue212[recoveredValue213] = recoveredValue219;
                              
                              break joinrecoveredValue210;
                           }
                           }
                           joinrecoveredValue221: {
                     if (recoveredValue104 == 0) {
                              
                              break joinrecoveredValue221;
                           } else {
                              byte[] recoveredValue223 = arg1[0];
                              byte[] recoveredValue224 = arg1[0];
                              byte recoveredValue225 = recoveredValue224[recoveredValue15];
                              int recoveredValue226 = (recoveredValue225 & 255);
                              int recoveredValue227 = (recoveredValue226 | 4);
                              byte recoveredValue228 = (byte)(recoveredValue227);
                              recoveredValue223[recoveredValue15] = recoveredValue228;
                              
                              break joinrecoveredValue221;
                           }
                           }
                           char recoveredValue230 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue15));
                           int recoveredValue231 = recoveredValue15 + (1);
                           char recoveredValue232 = recoveredValue230;
                           com.spire.presentation.packages.sprosaa recoveredValue233 = recoveredValue103;
                           com.spire.presentation.packages.sprosaa recoveredValue234 = (com.spire.presentation.packages.sprosaa)(recoveredValue233);
                           int recoveredValue235 = (int)(recoveredValue232);
                           int recoveredValue236 = (int)(recoveredValue231);
                           int recoveredValue237 = (int)(recoveredValue231);
                           recoveredValue13 = recoveredValue234;
                           recoveredValue14 = recoveredValue235;
                           recoveredValue15 = recoveredValue236;
                           recoveredValue16 = recoveredValue237;
                           continue looprecoveredValue17;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public static void spr_u25CF__u25A5_/* $VF was: spr●▥ */(String[] astring) {
      int a;
      if ((a = astring[0].length()) >= 2) {
         byte[] abyte3 = new byte[a];
         boolean flag = true;
         byte[] abyte = abyte3;
         sprnqaa[] asprnqaa1 = new sprnqaa[a];
         flag = true;
         sprnqaa[] asprnqaa = asprnqaa1;

         int ax;
         for (int k1 = ax = 0; k1 < a; k1 = ax) {
            int i2 = ax;
            asprnqaa[ax] = spr_u2506__u25A4_/* $VF was: spr┆▤ */(astring[0].charAt(ax));
            ax++;
            abyte[i2] = 3;
         }

         byte[][] abyte2 = new byte[1][];
         flag = true;
         abyte2[0] = abyte;
         byte[][] abyte1 = abyte2;
         spr_u2519__u25A5_/* $VF was: spr┙▥ */(asprnqaa, abyte1);
         abyte = abyte1[0];
         int k = 0;
         StringBuilder stringbuilder = new StringBuilder();
         char[] achar = astring[0].toCharArray();
         int l = (abyte[0] & 255 & 1) != 0 ? 1 : 0;

         int axx;
         for (int l1 = axx = 0; l1 < a; l1 = ++axx) {
            int j1 = (abyte[axx] & 255 & 1) != 0 ? 1 : 0;
            if (l != j1) {
               if (axx - k > 0) {
                  char[] achar3 = new char[axx - k];
                  flag = true;
                  char[] axxx = achar3;
                  System.arraycopy(achar, k, axxx, 0, axx - k);
                  stringbuilder.insert(0, spr_u2502__u25A5_/* $VF was: spr│▥ */(axxx, axx - k, abyte, k));
               }

               k = axx;
               l = j1;
            }
         }

         if (a - k > 0) {
            char[] achar4 = new char[a - k];
            flag = true;
            char[] achar2 = achar4;
            System.arraycopy(achar, k, achar2, 0, a - k);
            stringbuilder.insert(0, spr_u2502__u25A5_/* $VF was: spr│▥ */(achar2, a - k, abyte, k));
         }

         astring[0] = stringbuilder.toString();
      }
   }
}
