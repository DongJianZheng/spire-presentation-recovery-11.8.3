package com.spire.presentation.packages;

public class sprrmea {
   private static final double spr_u201D_ = 8.988465674311579E307;
   private static final double spr_u2031_ = -8.988465674311579E307;

   public static void spr_u2513__u00A9__uFEFF__u2014_/* $VF was: spr┓©﻿— */(sprnkea sprnkea, int i, int j) {
      spr_u2579__u00AC__uFEFF__u2014_/* $VF was: spr╹¬﻿— */(sprnkea, i, j >> 16 & 0xFF, j >> 8 & 0xFF, j & 0xFF);
   }

   public static byte[] spr_u250B__u00AC__uFEFF__u2014_/* $VF was: spr┋¬﻿— */(sprndea sprndea, byte[] abyte, byte[] abyte1, boolean i) {
      int j = sprndea.spr_u2031_;
      if (abyte1 == null || abyte1.length < j) {
         byte[] abyte2 = new byte[j];
         boolean flag = true;
         abyte1 = abyte2;
      }

      if (sprndea.spr_u2022_) {
         sprnkea.spr_u25A9__u00AC__uFEFF__u2014_/* $VF was: spr▩¬﻿— */(sprndea, abyte, abyte1, (boolean)i);
         return abyte1;
      } else {
         System.arraycopy(abyte, 0, abyte1, 0, j);
         return abyte1;
      }
   }

   public static double spr_u2593__u00AC__uFEFF__u2014_/* $VF was: spr▓¬﻿— */(sprnkea sprnkea, int i) {
      return sprnkea.spr_u2019_ == 16 ? i / 65535.0 : i / 255.0;
   }

   public static int[] spr_u258A__u00AC__uFEFF__u2014_/* $VF was: spr▊¬﻿— */(sprndea sprndea, int[] aint, int[] aint1, boolean i) {
      int j = sprndea.spr_u2018_;
      int k = sprndea.spr_u2031_;
      if (aint1 == null || aint1.length < j) {
         int[] aint2 = new int[j];
         boolean flag = true;
         aint1 = aint2;
      }

      if (sprndea.spr_u2022_) {
         sprnkea.spr_u21AE__u00A9__uFEFF__u2014_/* $VF was: spr↮©﻿— */(sprndea, aint, aint1, (boolean)i);
         return aint1;
      } else {
         System.arraycopy(aint, 0, aint1, 0, k);
         return aint1;
      }
   }

   public static int spr_u2521__u00AC__uFEFF__u2014_/* $VF was: spr┡¬﻿— */(sprnkea sprnkea, int i) {
      int j = i * sprnkea.spr_u201C_;
      int k = sprnkea.spr_u2018_[j] >> 8 & 0xFF;
      int l = sprnkea.spr_u2018_[j + 1] >> 8 & 0xFF;
      int i1 = sprnkea.spr_u2018_[j + 2] >> 8 & 0xFF;
      return ((sprnkea.spr_u2018_[j + 3] >> 8 & 0xFF) << 24) + (k << 16) + (l << 8) + i1;
   }

   public static void spr_u2503__u00A9__uFEFF__u2014_/* $VF was: spr┃©﻿— */(sprnkea sprnkea, int[] aint) {
      int i = 0;
      int j = 0;

      for (int l = i; l < sprnkea.spr_u00A9_.spr_u2021_; l = i) {
         sprnkea.spr_u2018_[j++] = aint[i] >> 16 & 0xFF;
         sprnkea.spr_u2018_[j++] = aint[i] >> 8 & 0xFF;
         int i1 = j++;
         int k = aint[i] & 0xFF;
         i++;
         sprnkea.spr_u2018_[i1] = k;
      }
   }

   public static int spr_u2535__u00AC__uFEFF__u2014_/* $VF was: spr┵¬﻿— */(sprnkea sprnkea, double d0) {
      d0 = d0 <= 0.0 ? 0.0 : (d0 >= 1.0 ? 1.0 : d0);
      return sprnkea.spr_u2019_ == 16 ? (int)(d0 * 65535.0 + 0.5) : (int)(d0 * 255.0 + 0.5);
   }

   public static void spr_u2544__u00AC__uFEFF__u2014_/* $VF was: spr╄¬﻿— */(sprnkea sprnkea, int i, double d0) {
      sprnkea.spr_u2018_[i] = spr_u2535__u00AC__uFEFF__u2014_/* $VF was: spr┵¬﻿— */(sprnkea, d0);
   }

   public static byte[] spr_u253E__u00AC__uFEFF__u2014_/* $VF was: spr┾¬﻿— */(sprndea sprndea, byte[] abyte, byte[] abyte1, boolean i) {
      int j = sprndea.spr_u2018_;
      int k = sprndea.spr_u2031_;
      if (abyte1 == null || abyte1.length < j) {
         byte[] abyte2 = new byte[j];
         boolean flag = true;
         abyte1 = abyte2;
      }

      if (sprndea.spr_u2022_) {
         sprnkea.spr_u201D__u00A9__uFEFF__u2014_/* $VF was: spr”©﻿— */(sprndea, abyte, abyte1, (boolean)i);
         return abyte1;
      } else {
         System.arraycopy(abyte, 0, abyte1, 0, k);
         return abyte1;
      }
   }

   public static void spr_u2579__u00AC__uFEFF__u2014_/* $VF was: spr╹¬﻿— */(sprnkea sprnkea, int i, int j, int k, int l) {
      i *= sprnkea.spr_u201C_;
      sprnkea.spr_u2018_[i++] = j;
      sprnkea.spr_u2018_[i++] = k;
      sprnkea.spr_u2018_[i] = l;
   }

   public static int spr_u252A__u00AC__uFEFF__u2014_/* $VF was: spr┪¬﻿— */(int i) {
      if (i > 127) {
         return 127;
      } else {
         return i < -128 ? -128 : i;
      }
   }

   public static String spr_u203C__u00A9__uFEFF__u2014_/* $VF was: spr‼©﻿— */(sprnkea sprnkea) {
      sprpkea sprpkea = new sprpkea(sprnkea);
      return new StringBuilder()
         .insert(0, sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("IPL\u0002"))
         .append(sprnkea.spr_u250E__u00AC__uFEFF__u2014_/* $VF was: spr┎¬﻿— */())
         .append(" ")
         .append(sprpkea.toString())
         .append(sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0014m"))
         .append(spr_uFE3B__u00AC__uFEFF__u2014_/* $VF was: spr︻¬﻿— */(sprnkea))
         .toString();
   }

   public static int[] spr_u25A5__u00AC__uFEFF__u2014_/* $VF was: spr▥¬﻿— */(sprnkea sprnkea, sprdfea sprdfea, int[] aint) {
      return spr_u21A0__u00A9__uFEFF__u2014_/* $VF was: spr↠©﻿— */(sprnkea, sprdfea, null, aint);
   }

   public static int[] spr_u21A0__u00A9__uFEFF__u2014_/* $VF was: spr↠©﻿— */(sprnkea sprnkea, sprdfea sprdfea, sprpiea sprpiea, int[] aint) {
      boolean flag = sprpiea != null;
      int i = flag ? 4 : 3;
      int j = sprnkea.spr_u00A9_.spr_u2021_ * i;
      if (aint == null || aint.length < j) {
         int[] aint1 = new int[j];
         boolean flag2 = true;
         aint = aint1;
      }

      if (!sprnkea.spr_u201D_) {
         sprnkea = sprnkea.spr_u2328__u00A9__uFEFF__u2014_/* $VF was: spr⌨©﻿— */();
      }

      boolean flag1 = sprnkea.spr_u2020_ == sprddea.spr_u2031_;
      int k = sprpiea != null ? sprpiea.spr_u2013__u2013__uFEFF__u2014_/* $VF was: spr––﻿— */().length : 0;

      int l;
      for (int k1 = l = 0; k1 < sprnkea.spr_u00A9_.spr_u2021_; k1 = ++l) {
         int i1 = flag1 ? sprnkea.spr_u00B6_[l] & 0xFF : sprnkea.spr_u2018_[l];
         sprdfea.spr_u2583__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▃﻿—﻿— */(i1, aint, l * i);
         if (flag) {
            int j1 = i1 < k ? sprpiea.spr_u2013__u2013__uFEFF__u2014_/* $VF was: spr––﻿— */()[i1] : 255;
            aint[l * i + 3] = j1;
         }
      }

      return aint;
   }

   public static int spr_u2243__u00A9__uFEFF__u2014_/* $VF was: spr≃©﻿— */(int i, int j, int k, int l, double d0, double d1) {
      double d2 = i * (1.0 - d0) + j * d0;
      double d3 = k * (1.0 - d0) + l * d0;
      return (int)(d2 * (1.0 - d1) + d3 * d1 + 0.5);
   }

   public static int spr_u2531__u00AC__uFEFF__u2014_/* $VF was: spr┱¬﻿— */(sprnkea sprnkea, int i) {
      int j = i * sprnkea.spr_u201C_;
      return (sprnkea.spr_u2018_[j] << 16) + (sprnkea.spr_u2018_[j + 1] << 8) + sprnkea.spr_u2018_[j + 2];
   }

   public static int spr_u252E__u00AC__uFEFF__u2014_/* $VF was: spr┮¬﻿— */(sprnkea sprnkea, double d0) {
      d0 = d0 <= 0.0 ? 0.0 : (d0 >= 1.0 ? 1.0 : d0);
      return sprnkea.spr_u2019_ == 16 ? (int)(d0 * 65535.0 + 0.5) : (int)(d0 * 255.0 + 0.5);
   }

   public static int spr_u2046__u00A9__uFEFF__u2014_/* $VF was: spr⁆©﻿— */(int i) {
      if (i == 4) {
         return 15;
      } else {
         return i == 2 ? 3 : 1;
      }
   }

   public static String spr_uFE3B__u00AC__uFEFF__u2014_/* $VF was: spr︻¬﻿— */(sprnkea sprnkea) {
      if (sprnkea.spr_u00A9_.spr_u2019_ == 1) {
         String s = sprhqba.spr_u2156__u201C_/* $VF was: spr⅖“ */("]VILO\u0002\u0013\u001a_\u0016\u001bSZLO\u0002\u0013\u001a_\u0016");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = sprnkea.spr_u2018_[0];
         aobject[1] = sprnkea.spr_u2018_[sprnkea.spr_u2018_.length - 1];
         return String.format(s, aobject);
      } else {
         String s1 = sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("R$F>@p\u001chPm\u0011)\u0014hPd\u0014!U>@p\u001chPm\u0011)\u0014hPd");
         Object[] aobject1 = new Object[6];
         boolean flag1 = true;
         aobject1[0] = sprnkea.spr_u2018_[0];
         aobject1[1] = sprnkea.spr_u2018_[1];
         aobject1[2] = sprnkea.spr_u2018_[2];
         aobject1[3] = sprnkea.spr_u2018_[sprnkea.spr_u2018_.length - sprnkea.spr_u00A9_.spr_u2019_];
         aobject1[4] = sprnkea.spr_u2018_[sprnkea.spr_u2018_.length - sprnkea.spr_u00A9_.spr_u2019_ + 1];
         aobject1[5] = sprnkea.spr_u2018_[sprnkea.spr_u2018_.length - sprnkea.spr_u00A9_.spr_u2019_ + 2];
         return String.format(s1, aobject1);
      }
   }

   public static int spr_u233C__u00AC__uFEFF__u2014_/* $VF was: spr⌼¬﻿— */(int i) {
      if (i == 4) {
         return 240;
      } else {
         return i == 2 ? 192 : 128;
      }
   }

   public static int spr_u257B__u00AC__uFEFF__u2014_/* $VF was: spr╻¬﻿— */(int i) {
      if (i > 255) {
         return 255;
      } else {
         return i < 0 ? 0 : i;
      }
   }

   public static int spr_u2326__u00AC__uFEFF__u2014_/* $VF was: spr⌦¬﻿— */(sprnkea sprnkea, int i) {
      int j = i * sprnkea.spr_u201C_;
      return (sprnkea.spr_u2018_[j + 3] << 24) + (sprnkea.spr_u2018_[j] << 16) + (sprnkea.spr_u2018_[j + 1] << 8) + sprnkea.spr_u2018_[j + 2];
   }

   public static void spr_u232E__u00AC__uFEFF__u2014_/* $VF was: spr⌮¬﻿— */(sprnkea sprnkea, int i, int j) {
      spr_u2021__u00AC__uFEFF__u2014_/* $VF was: spr‡¬﻿— */(sprnkea, i, j >> 16 & 0xFF, j >> 8 & 0xFF, j & 0xFF, j >> 24 & 0xFF);
   }

   public static int spr_u25A7__u00AC__uFEFF__u2014_/* $VF was: spr▧¬﻿— */(sprnkea sprnkea, int i) {
      int j = i * sprnkea.spr_u201C_;
      int k = sprnkea.spr_u2018_[j] >> 8 & 0xFF;
      int l = sprnkea.spr_u2018_[j + 1] >> 8 & 0xFF;
      int i1 = sprnkea.spr_u2018_[j + 2] >> 8 & 0xFF;
      return (k << 16) + (l << 8) + i1;
   }

   public static void spr_u2021__u00AC__uFEFF__u2014_/* $VF was: spr‡¬﻿— */(sprnkea sprnkea, int i, int j, int k, int l, int i1) {
      i *= sprnkea.spr_u201C_;
      sprnkea.spr_u2018_[i++] = j;
      sprnkea.spr_u2018_[i++] = k;
      sprnkea.spr_u2018_[i++] = l;
      sprnkea.spr_u2018_[i] = i1;
   }

   public static void spr_u2476__u00AC__uFEFF__u2014_/* $VF was: spr⑶¬﻿— */(sprnkea sprnkea, int[] aint) {
      int i = 0;
      int j = 0;

      for (int l = i; l < sprnkea.spr_u00A9_.spr_u2021_; l = i) {
         sprnkea.spr_u2018_[j++] = aint[i] >> 16 & 0xFF;
         sprnkea.spr_u2018_[j++] = aint[i] >> 8 & 0xFF;
         sprnkea.spr_u2018_[j++] = aint[i] & 0xFF;
         int i1 = j++;
         int k = aint[i] >> 24 & 0xFF;
         i++;
         sprnkea.spr_u2018_[i1] = k;
      }
   }

   public static int spr_u222D__u00AC__uFEFF__u2014_/* $VF was: spr∭¬﻿— */(int i) {
      if (i > 65535) {
         return 65535;
      } else {
         return i < 0 ? 0 : i;
      }
   }

   public static double spr_u2587__u00AC__uFEFF__u2014_/* $VF was: spr▇¬﻿— */(sprnkea sprnkea, int i) {
      double d0 = sprnkea.spr_u2019_ == 16 ? i / 65535.0 : i / 255.0;
      if (d0 <= 0.0) {
         return 0.0;
      } else {
         return d0 >= 1.0 ? 1.0 : d0;
      }
   }

   public static int[] spr_u21C6__u00AC__uFEFF__u2014_/* $VF was: spr⇆¬﻿— */(sprndea sprndea, int[] aint, int[] aint1, boolean i) {
      int j = sprndea.spr_u2031_;
      if (aint1 == null || aint1.length < j) {
         int[] aint2 = new int[j];
         boolean flag = true;
         aint1 = aint2;
      }

      if (sprndea.spr_u2022_) {
         sprnkea.spr_u201C__u00A9__uFEFF__u2014_/* $VF was: spr“©﻿— */(sprndea, aint, aint1, (boolean)i);
         return aint1;
      } else {
         System.arraycopy(aint, 0, aint1, 0, j);
         return aint1;
      }
   }
}
