package com.spire.presentation.packages;

import java.awt.Container;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.font.TextAttribute;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.ArrayList;

public final class sprlsja implements Cloneable {
   private static final String[] spr_u21AE_;
   private static final String[] spr_u2247_;
   private static final int spr_u222D_ = 2048;
   private static final String[] spr_u21A1_;
   private static final String[] spr_u2328_;
   private static final String[] spr_u232E_;
   private FontMetrics spr_u222B_ = null;
   private static final String[] spr_u21C6_;
   private static final String[] spr_u06E9_;
   private static final String[] spr_u233A_;
   private static final String[] spr_u222C_;
   public static final sprlsja spr_u2326_;
   private static final String[] spr_u2243_;
   private Font spr_u2327_;
   private static final String[] spr_u232B_;
   private static Font[][] spr_u2339_;
   public static final sprlsja spr_u21A0_;
   private static final String[] spr_u233B_;
   private static final String[] spr_u224C_;
   private static final String[] spr_u232D_;
   private static final String[] spr_u222E_;
   private static final String[] spr_u232C_;
   private static final int spr_u224B_ = 571;
   private static final String[] spr_uFE34_;
   private static final String[] spr_u2042_;
   private static final String[] spr_u2030_;
   private static final String[] spr_uFE3C_;
   private static final String[] spr_u2023_;
   private static final String[] spr_u2013_;
   private static final String[] spr_uFEFF__u2014_;
   private static final String[] spr_u00AC_;
   public static final Container spr_uFE3B_ = new Container();
   private static String[][] spr_u203B_;
   private static final String[] spr_u00A7_;
   public static final sprtjja spr_u2046_ = new sprjija();
   private static final String[] spr_u2122_;
   public static final sprlsja spr_u2021_;
   private static Map<sprolja, Float> spr_u2022_ = new HashMap<>();
   private static final String[] spr_u00AE_;
   private static Map<String, String> spr_u00A9_ = new TreeMap<>(sprocia.spr_u2109__u2242__uFEFF__u2014_/* $VF was: spr℉≂﻿— */());
   private static final String[] spr_u2019_;
   private static final String[] spr_u00B6_;
   private static final String[] spr_u201C_;
   private static final String[] spr_u2018_;
   private static final String[] spr_u2020_;
   private static final String[] spr_u2026_;
   private final int spr_u203C_ = 0;
   private static final String[] spr_u201D_;
   private String spr_u2031_;

   public static String[] spr_u2156__u233B__uFEFF__u2014_/* $VF was: spr⅖⌻﻿— */() {
      return (String[])spr_u233B_.clone();
   }

   public static String[] spr_u25A8__u233B__uFEFF__u2014_/* $VF was: spr▨⌻﻿— */() {
      return (String[])spr_u2042_.clone();
   }

   public static String[] spr_u252B__u233B__uFEFF__u2014_/* $VF was: spr┫⌻﻿— */() {
      return (String[])spr_u00AE_.clone();
   }

   public static sprklja spr_u222D__u233C__uFEFF__u2014_/* $VF was: spr∭⌼﻿— */(sprklja sprklja, String s) {
      String[] astring = spr_u2326__u233B__uFEFF__u2014_/* $VF was: spr⌦⌻﻿— */();
      sprolja[] asprolja = sprolja.values();
      String[] astring1 = astring;
      int i = astring.length;

      int j;
      for (int k4 = j = 0; k4 < i; k4 = ++j) {
         String s1;
         if ((s1 = astring1[j]).equalsIgnoreCase(sprklja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
            return sprklja;
         }
      }

      int k1;
      if ((k1 = sprklja.spr_u2542__u233B__uFEFF__u2014_/* $VF was: spr╂⌻﻿— */(sprklja).canDisplayUpTo(s)) == -1) {
         return sprklja;
      }

      boolean[] aboolean1 = new boolean[asprolja.length];
      boolean flag = true;
      boolean[] aboolean = aboolean1;
      sprolja[] asprolja2 = asprolja;
      int l1 = asprolja.length;

      int k;
      for (int l2 = k = 0; l2 < l1; l2 = k) {
         sprolja sproljax = asprolja2[k];
         int l4 = sproljax.ordinal();
         k++;
         aboolean[l4] = false;
      }

      j = 0;
      char[] achar;
      k = Math.min((achar = s.toCharArray()).length, 100);

      int i2;
      for (int i3 = i2 = k1; i3 < k && j < aboolean.length; i3 = ++i2) {
         sprolja[] asprolja1 = asprolja;
         int l = asprolja.length;

         int i1;
         for (int j3 = i1 = 0; j3 < l; j3 = ++i1) {
            sprolja sprolja = asprolja1[i1];
            int[][] aint;
            int j1;
            if (!aboolean[sprolja.ordinal()] && (aint = spr_u2503__u233B__uFEFF__u2014_/* $VF was: spr┃⌻﻿— */(sprolja)) != null) {
               for (int k3 = j1 = 0; k3 < aint.length; k3 = ++j1) {
                  if (achar[i2] >= aint[j1][0] && achar[i2] <= aint[j1][1]) {
                     int j4 = sprolja.ordinal();
                     j++;
                     aboolean[j4] = true;
                     break;
                  }
               }
            }
         }
      }

      sprklja sprkljax = new sprklja(spr_u2326__u233C__uFEFF__u2014_/* $VF was: spr⌦⌼﻿— */(), 10.0F);

      int j2;
      int k2;
      for (int l3 = j2 = 0; l3 < asprolja.length; l3 = ++j2) {
         for (int i4 = k2 = 0; i4 < spr_u203B_[j2].length; i4 = ++k2) {
            if (j2 < spr_u2339_.length
               && k2 < spr_u2339_[j2].length
               && j2 < spr_u203B_.length
               && k2 < spr_u203B_[j2].length
               && (
                  !sprkljax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equalsIgnoreCase(spr_u2339_[j2][k2].getName())
                     || sprkljax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equalsIgnoreCase(spr_u203B_[j2][k2])
               )
               && spr_u2339_[j2][k2].canDisplayUpTo(s) == -1
               && (j2 < asprolja.length && aboolean[j2] || j2 >= asprolja.length && j > 0)) {
               return new sprklja(
                  spr_u203B_[j2][k2],
                  sprklja.spr_u252F__u2013_/* $VF was: spr┯– */() * spr_u2510__u233B__uFEFF__u2014_/* $VF was: spr┐⌻﻿— */(asprolja[j2]),
                  sprklja.spr_u2156__u00AE_/* $VF was: spr⅖® */(),
                  sprklja.spr_u252B__u00A7__uFEFF__u2014_/* $VF was: spr┫§﻿— */(),
                  sprklja.spr_u232E__u233B__uFEFF__u2014_/* $VF was: spr⌮⌻﻿— */(),
                  sprklja.spr_u3180__u233B__uFEFF__u2014_/* $VF was: sprㆀ⌻﻿— */()
               );
            }
         }
      }

      return sprklja;
   }

   public static sprlsja spr_u2326__u233C__uFEFF__u2014_/* $VF was: spr⌦⌼﻿— */() {
      return (sprlsja)spr_u2326_.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public static String[] spr_u2500__u233C__uFEFF__u2014_/* $VF was: spr─⌼﻿— */() {
      return (String[])spr_u2328_.clone();
   }

   public static String spr_u2013__u233C__uFEFF__u2014_/* $VF was: spr–⌼﻿— */(int i) {
      switch (i) {
         case 0:

            return sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001( $4");
         case 1:
            return sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M4p&M0l<x");
         default:
            return sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018q;q&n4}0z");
      }
   }

   public sprlsja(String s) {
      this(s, null);
   }

   public static String[] spr_u233B__u233C__uFEFF__u2014_/* $VF was: spr⌻⌼﻿— */() {
      return (String[])spr_u201C_.clone();
   }

   public static sprlsja spr_u2019__u233C__uFEFF__u2014_/* $VF was: spr’⌼﻿— */() {
      return (sprlsja)spr_u2021_.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public static float spr_u2510__u233B__uFEFF__u2014_/* $VF was: spr┐⌻﻿— */(sprolja sprolja) {
      return spr_u2022_.containsKey(sprolja) ? spr_u2022_.get(sprolja) : 1.0F;
   }

   public static String[] spr_u2120__u233A__uFEFF__u2014_/* $VF was: spr℠⌺﻿— */() {
      return (String[])spr_u224C_.clone();
   }

   public static String[] spr_u2121__u233B__uFEFF__u2014_/* $VF was: spr℡⌻﻿— */() {
      return (String[])spr_u232C_.clone();
   }

   public static String[] spr_u257B__u233B__uFEFF__u2014_/* $VF was: spr╻⌻﻿— */() {
      return (String[])spr_u00AC_.clone();
   }

   public static String[] spr_u2120__u233B__uFEFF__u2014_/* $VF was: spr℠⌻﻿— */() {
      return (String[])spr_u232E_.clone();
   }

   public static String[] spr_u2505__u233C__uFEFF__u2014_/* $VF was: spr┅⌼﻿— */() {
      return (String[])spr_u2030_.clone();
   }

   public int spr_u215A__u233B__uFEFF__u2014_/* $VF was: spr⅚⌻﻿— */(int i) {
      return this.spr_u2584__u233B__uFEFF__u2014_/* $VF was: spr▄⌻﻿— */(i).getMaxAscent() >> 1;
   }

   public static String[] spr_u2326__u233B__uFEFF__u2014_/* $VF was: spr⌦⌻﻿— */() {
      return (String[])spr_uFE34_.clone();
   }

   public static String[] spr_u222E__u233C__uFEFF__u2014_/* $VF was: spr∮⌼﻿— */() {
      return (String[])spr_u2023_.clone();
   }

   public static sprlsja[] spr_u2587__u232D__uFEFF__u2014_/* $VF was: spr▇⌭﻿— */() {
      return spr_u2046_.spr_u2587__u232D__uFEFF__u2014_/* $VF was: spr▇⌭﻿— */();
   }

   public static String[] spr_u2022__u233B__uFEFF__u2014_/* $VF was: spr•⌻﻿— */() {
      return (String[])spr_u21A1_.clone();
   }

   public sprlsja() {
   }

   public static String[] spr_u2595__u233B__uFEFF__u2014_/* $VF was: spr▕⌻﻿— */() {
      return (String[])spr_u00A7_.clone();
   }

   public static int[][] spr_u2503__u233B__uFEFF__u2014_/* $VF was: spr┃⌻﻿— */(sprolja sprolja) {
      if (sprolja == sprolja.spr_u2042_) {
         int[][] aint30 = new int[2][];
         boolean flag30 = true;
         int[] aint69 = new int[2];
         boolean flag61 = true;
         aint69[0] = 19968;
         aint69[1] = 40911;
         aint30[0] = aint69;
         int[] aint70 = new int[2];
         flag61 = true;
         aint70[0] = 63744;
         aint70[1] = 64255;
         aint30[1] = aint70;
         return aint30;
      } else if (sprolja == sprolja.spr_uFEFF__u2014_) {
         int[][] aint29 = new int[3][];
         boolean flag29 = true;
         int[] aint67 = new int[2];
         boolean flag60 = true;
         aint67[0] = 1536;
         aint67[1] = 1791;
         aint29[0] = aint67;
         int[] aint68 = new int[2];
         flag60 = true;
         aint68[0] = 64336;
         aint68[1] = 65023;
         aint29[1] = aint68;
         int[] aint72 = new int[2];
         boolean flag64 = true;
         aint72[0] = 65136;
         aint72[1] = 65279;
         aint29[2] = aint72;
         return aint29;
      } else if (sprolja == sprolja.spr_u21A0_) {
         int[][] aint28 = new int[2][];
         boolean flag28 = true;
         int[] aint65 = new int[2];
         boolean flag59 = true;
         aint65[0] = 3584;
         aint65[1] = 3632;
         aint28[0] = aint65;
         int[] aint66 = new int[2];
         flag59 = true;
         aint66[0] = 3663;
         aint66[1] = 3711;
         aint28[1] = aint66;
         return aint28;
      } else if (sprolja == sprolja.spr_u2022_) {
         int[][] aint27 = new int[1][];
         boolean flag27 = true;
         int[] aint64 = new int[2];
         boolean flag58 = true;
         aint64[0] = 3633;
         aint64[1] = 3662;
         aint27[0] = aint64;
         return aint27;
      } else if (sprolja == sprolja.spr_u232D_) {
         int[][] aint26 = new int[2][];
         boolean flag26 = true;
         int[] aint62 = new int[2];
         boolean flag57 = true;
         aint62[0] = 2304;
         aint62[1] = 2431;
         aint26[0] = aint62;
         int[] aint63 = new int[2];
         flag57 = true;
         aint63[0] = 43232;
         aint63[1] = 43263;
         aint26[1] = aint63;
         return aint26;
      } else if (sprolja == sprolja.spr_u2031_) {
         int[][] aint25 = new int[1][];
         boolean flag25 = true;
         int[] aint61 = new int[2];
         boolean flag56 = true;
         aint61[0] = 2944;
         aint61[1] = 3071;
         aint25[0] = aint61;
         return aint25;
      } else if (sprolja == sprolja.spr_u2018_) {
         int[][] aint24 = new int[1][];
         boolean flag24 = true;
         int[] aint60 = new int[2];
         boolean flag55 = true;
         aint60[0] = 3072;
         aint60[1] = 3199;
         aint24[0] = aint60;
         return aint24;
      } else if (sprolja == sprolja.spr_u2122_) {
         int[][] aint23 = new int[1][];
         boolean flag23 = true;
         int[] aint59 = new int[2];
         boolean flag54 = true;
         aint59[0] = 3840;
         aint59[1] = 4095;
         aint23[0] = aint59;
         return aint23;
      } else if (sprolja == sprolja.spr_u2046_) {
         int[][] aint22 = new int[1][];
         boolean flag22 = true;
         int[] aint58 = new int[2];
         boolean flag53 = true;
         aint58[0] = 6144;
         aint58[1] = 6319;
         aint22[0] = aint58;
         return aint22;
      } else if (sprolja == sprolja.spr_u00A9_) {
         int[][] aint21 = new int[1][];
         boolean flag21 = true;
         int[] aint57 = new int[2];
         boolean flag52 = true;
         aint57[0] = 4608;
         aint57[1] = 4991;
         aint21[0] = aint57;
         return aint21;
      } else if (sprolja == sprolja.spr_u2030_) {
         int[][] aint20 = new int[1][];
         boolean flag20 = true;
         int[] aint56 = new int[2];
         boolean flag51 = true;
         aint56[0] = 1792;
         aint56[1] = 1871;
         aint20[0] = aint56;
         return aint20;
      } else if (sprolja == sprolja.spr_u2019_) {
         int[][] aint19 = new int[1][];
         boolean flag19 = true;
         int[] aint55 = new int[2];
         boolean flag50 = true;
         aint55[0] = 1920;
         aint55[1] = 1983;
         aint19[0] = aint55;
         return aint19;
      } else if (sprolja == sprolja.spr_u222E_) {
         int[][] aint18 = new int[2][];
         boolean flag18 = true;
         int[] aint53 = new int[2];
         boolean flag49 = true;
         aint53[0] = 1328;
         aint53[1] = 1423;
         aint18[0] = aint53;
         int[] aint54 = new int[2];
         flag49 = true;
         aint54[0] = 64275;
         aint54[1] = 64279;
         aint18[1] = aint54;
         return aint18;
      } else if (sprolja == sprolja.spr_u232C_) {
         int[][] aint17 = new int[1][];
         boolean flag17 = true;
         int[] aint52 = new int[2];
         boolean flag48 = true;
         aint52[0] = 4256;
         aint52[1] = 4351;
         aint17[0] = aint52;
         return aint17;
      } else if (sprolja == sprolja.spr_u233B_) {
         int[][] aint16 = new int[2][];
         boolean flag16 = true;
         int[] aint50 = new int[2];
         boolean flag47 = true;
         aint50[0] = 8304;
         aint50[1] = 8305;
         aint16[0] = aint50;
         int[] aint51 = new int[2];
         flag47 = true;
         aint51[0] = 8308;
         aint51[1] = 8319;
         aint16[1] = aint51;
         return aint16;
      } else if (sprolja == sprolja.spr_u201C_) {
         int[][] aint15 = new int[1][];
         boolean flag15 = true;
         int[] aint49 = new int[2];
         boolean flag46 = true;
         aint49[0] = 8320;
         aint49[1] = 8351;
         aint15[0] = aint49;
         return aint15;
      } else if (sprolja == sprolja.spr_u2021_) {
         int[][] aint14 = new int[1][];
         boolean flag14 = true;
         int[] aint48 = new int[2];
         boolean flag45 = true;
         aint48[0] = 3712;
         aint48[1] = 3839;
         aint14[0] = aint48;
         return aint14;
      } else if (sprolja == sprolja.spr_uFE3B_) {
         int[][] aint13 = new int[1][];
         boolean flag13 = true;
         int[] aint47 = new int[2];
         boolean flag44 = true;
         aint47[0] = 6016;
         aint47[1] = 6143;
         aint13[0] = aint47;
         return aint13;
      } else if (sprolja == sprolja.spr_u00B6_) {
         int[][] aint12 = new int[1][];
         boolean flag12 = true;
         int[] aint46 = new int[2];
         boolean flag43 = true;
         aint46[0] = 12352;
         aint46[1] = 12447;
         aint12[0] = aint46;
         return aint12;
      } else if (sprolja == sprolja.spr_u2026_) {
         int[][] aint11 = new int[1][];
         boolean flag11 = true;
         int[] aint45 = new int[2];
         boolean flag42 = true;
         aint45[0] = 12448;
         aint45[1] = 12543;
         aint11[0] = aint45;
         return aint11;
      } else if (sprolja == sprolja.spr_u203B_) {
         int[][] aint10 = new int[1][];
         boolean flag10 = true;
         int[] aint44 = new int[2];
         boolean flag41 = true;
         aint44[0] = 40960;
         aint44[1] = 42127;
         aint10[0] = aint44;
         return aint10;
      } else if (sprolja == sprolja.spr_u2023_) {
         int[][] aint9 = new int[1][];
         boolean flag9 = true;
         int[] aint43 = new int[2];
         boolean flag40 = true;
         aint43[0] = 5024;
         aint43[1] = 5119;
         aint9[0] = aint43;
         return aint9;
      } else if (sprolja == sprolja.spr_u00AC_) {
         int[][] aint8 = new int[1][];
         boolean flag8 = true;
         int[] aint42 = new int[2];
         boolean flag39 = true;
         aint42[0] = 5120;
         aint42[1] = 5759;
         aint8[0] = aint42;
         return aint8;
      } else if (sprolja == sprolja.spr_u203C_) {
         int[][] aint7 = new int[2][];
         boolean flag7 = true;
         int[] aint40 = new int[2];
         boolean flag38 = true;
         aint40[0] = 4352;
         aint40[1] = 4607;
         aint7[0] = aint40;
         int[] aint41 = new int[2];
         flag38 = true;
         aint41[0] = 12592;
         aint41[1] = 12686;
         aint7[1] = aint41;
         return aint7;
      } else if (sprolja == sprolja.spr_uFE3C_) {
         int[][] aint6 = new int[2][];
         boolean flag6 = true;
         int[] aint38 = new int[2];
         boolean flag37 = true;
         aint38[0] = 65281;
         aint38[1] = 65374;
         aint6[0] = aint38;
         int[] aint39 = new int[2];
         flag37 = true;
         aint39[0] = 65504;
         aint39[1] = 65510;
         aint6[1] = aint39;
         return aint6;
      } else if (sprolja == sprolja.spr_u00A7_) {
         int[][] aint5 = new int[1][];
         boolean flag5 = true;
         int[] aint37 = new int[2];
         boolean flag36 = true;
         aint37[0] = 2433;
         aint37[1] = 2554;
         aint5[0] = aint37;
         return aint5;
      } else if (sprolja == sprolja.spr_u201D_) {
         int[][] aint4 = new int[1][];
         boolean flag4 = true;
         int[] aint36 = new int[2];
         boolean flag35 = true;
         aint36[0] = 2689;
         aint36[1] = 2801;
         aint4[0] = aint36;
         return aint4;
      } else if (sprolja == sprolja.spr_u2020_) {
         int[][] aint3 = new int[1][];
         boolean flag3 = true;
         int[] aint35 = new int[2];
         boolean flag34 = true;
         aint35[0] = 3202;
         aint35[1] = 3314;
         aint3[0] = aint35;
         return aint3;
      } else if (sprolja == sprolja.spr_u224B_) {
         int[][] aint2 = new int[1][];
         boolean flag2 = true;
         int[] aint34 = new int[2];
         boolean flag33 = true;
         aint34[0] = 3328;
         aint34[1] = 3455;
         aint2[0] = aint34;
         return aint2;
      } else if (sprolja == sprolja.spr_u00AE_) {
         int[][] aint1 = new int[1][];
         boolean flag1 = true;
         int[] aint33 = new int[2];
         boolean flag32 = true;
         aint33[0] = 2816;
         aint33[1] = 2943;
         aint1[0] = aint33;
         return aint1;
      } else if (sprolja == sprolja.spr_u224C_) {
         int[][] aint = new int[1][];
         boolean flag = true;
         int[] aint32 = new int[2];
         boolean flag31 = true;
         aint32[0] = 3456;
         aint32[1] = 3583;
         aint[0] = aint32;
         return aint;
      } else if (sprolja == sprolja.spr_u2013_) {
         int[][] aint71 = new int[1][];
         boolean flag62 = true;
         int[] aint31 = new int[2];
         boolean flag63 = true;
         aint31[0] = 44032;
         aint31[1] = 55203;
         aint71[0] = aint31;
         return aint71;
      } else {
         return (int[][])null;
      }
   }

   public static String[] spr_u251B__u233B__uFEFF__u2014_/* $VF was: spr┛⌻﻿— */() {
      return (String[])spr_u2122_.clone();
   }

   public static String[] spr_u2523__u233B__uFEFF__u2014_/* $VF was: spr┣⌻﻿— */() {
      return (String[])spr_u232B_.clone();
   }

   public static sprlsja[] spr_u252A__u233B__uFEFF__u2014_/* $VF was: spr┪⌻﻿— */(Object object) {
      if (object == null) {
         throw new sprkyja(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("* ,\"%;.!"));
      } else {
         return spr_u2046_.spr_u2587__u232D__uFEFF__u2014_/* $VF was: spr▇⌭﻿— */();
      }
   }

   public static String[] spr_u224C__u233B__uFEFF__u2014_/* $VF was: spr≌⌻﻿— */() {
      return (String[])spr_u222C_.clone();
   }

   public static String[] spr_u257E__u233B__uFEFF__u2014_/* $VF was: spr╾⌻﻿— */() {
      return (String[])spr_u2243_.clone();
   }

   public int spr_u21A0__u233B__uFEFF__u2014_/* $VF was: spr↠⌻﻿— */(int i) {
      return this.spr_u2584__u233B__uFEFF__u2014_/* $VF was: spr▄⌻﻿— */(i).getMaxDescent() >> 1;
   }

   public String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      try {
         Locale locale = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(new sprvfja(i));
         return this.spr_u215F__u233B__uFEFF__u2014_/* $VF was: spr⅟⌻﻿— */().getFamily(locale);
      } catch (Exception exception) {
         return this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      }
   }

   public static String[] spr_u2519__u233B__uFEFF__u2014_/* $VF was: spr┙⌻﻿— */() {
      return (String[])spr_u222E_.clone();
   }

   public static String[] spr_u2159__u233A__uFEFF__u2014_/* $VF was: spr⅙⌺﻿— */() {
      return (String[])spr_u2026_.clone();
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public Font spr_u215F__u233B__uFEFF__u2014_/* $VF was: spr⅟⌻﻿— */() {
      return this.spr_u2327_;
   }

   public static sprlsja spr_u21C6__u233B__uFEFF__u2014_/* $VF was: spr⇆⌻﻿— */() {
      return (sprlsja)spr_u21A0_.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else {
         return !(object instanceof sprlsja)
            ? false
            : sprraia.spr_u322C__u20DD__u21C6__uFEFF__u2014_/* $VF was: spr㈬⃝⇆﻿— */(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), ((sprlsja)object).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), true) == 0;
      }
   }

   public int spr_u06E9__u233B__uFEFF__u2014_/* $VF was: spr۩⌻﻿— */(int i) {
      return 571;
   }

   public sprlsja(int i) {
      this(spr_u2013__u233C__uFEFF__u2014_/* $VF was: spr–⌼﻿— */(i));
   }

   public static String[] spr_u2536__u233B__uFEFF__u2014_/* $VF was: spr┶⌻﻿— */() {
      return (String[])spr_u2018_.clone();
   }

   @Override
   public String toString() {
      String s = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("E..($uP4s0#./(C");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.getClass().getName();
      aobject[1] = this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public sprlsja(String s, sprtjja sprtjja) {
      if (s == null) {
         throw new sprkyja("name");
      }

      if (sprtjja == null) {
         sprtjja = spr_u2046_;
      }

      if (!sprtjja.spr_u2440__u2516_/* $VF was: spr⑀┖ */(s)) {
         s = this.spr_u2449__u233C__uFEFF__u2014_/* $VF was: spr⑉⌼﻿— */(s);
      }

      if (!sprtjja.spr_u2440__u2516_/* $VF was: spr⑀┖ */(s)) {
         String s1 = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b=#&\u000b3 ;!+mu6b0um<\"&m4\"'#6");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         throw new sprquha(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject), s);
      }

      this.spr_u2327_ = sprtjja.spr_u250B__u232D__uFEFF__u2014_/* $VF was: spr┋⌭﻿— */(s);
      this.spr_u2031_ = this.spr_u2327_.getFamily();
   }

   public String spr_u215A__u00A9_/* $VF was: spr⅚© */() {
      return this.spr_u2327_ != null ? this.spr_u2327_.getName() : this.spr_u2031_;
   }

   public sprlsja(sprrgja sprrgja) {
   }

   static {
      String[] astring1 = new String[5];
      boolean flag = true;
      astring1[0] = "Wingdings";
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002{7z<p2m");
      astring1[2] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005$<*6$<*!m`");
      astring1[3] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("I<p2z<p2mu-");
      astring1[4] = "Symbol";
      spr_u2023_ = astring1;
      astring1 = new String[3];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u001er\n=9:$1");
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006w8M p");
      astring1[2] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f$<*\u001e$\u0007");
      spr_u2026_ = astring1;
      astring1 = new String[11];
      flag = true;
      astring1[0] = "Microsoft Sans Serif";
      astring1[1] = "Arial";
      astring1[2] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M<s%r<x<{1>\u0014l4|<}");
      astring1[3] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019 ,6$&$=#3!r\f ,0$1");
      astring1[4] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018w6l:m:x!>\u0000w2v l");
      astring1[5] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f ,0$1m\u00064\"(!(&9;#5");
      astring1[6] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("K'z >\u0001g%{&m0j!w;y");
      astring1[7] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00193%= 3");
      astring1[8] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("_9z=\u007f7w");
      astring1[9] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013#6,>8!");
      astring1[10] = "Times New Roman";
      spr_u2042_ = astring1;
      astring1 = new String[6];
      flag = true;
      astring1[0] = "Microsoft Sans Serif";
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u007f=q8\u007f");
      astring1[2] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00017(>,%,6(7");
      astring1[3] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016q'z<\u007fuP0i");
      astring1[4] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010?=:3!>$3m\u001c(%");
      astring1[5] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("_;y&\u007f;\u007fuP0i");
      spr_u232E_ = astring1;
      astring1 = new String[5];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001,<>\u0001( $4");
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M0l<x");
      astring1[2] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000=#=>\",1(6");
      astring1[3] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z<\u007f9q2W;n j");
      astring1[4] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t;,>\"5");
      spr_u232D_ = astring1;
      astring1 = new String[4];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u007f;y4r");
      astring1[1] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013=3?3';93");
      astring1[2] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bw's4r4>\u0000W");
      astring1[3] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018&>3,:");
      spr_u2030_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("R4j=\u007f");
      spr_u21A1_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015,'93 ;");
      spr_u21C6_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018w6l:m:x!>\u001dw8\u007f9\u007f,\u007f");
      spr_u222C_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\"<*=!;,<m\u0010,;9;");
      spr_u2328_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("P,\u007f9\u007f");
      spr_u201D_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017>&?3#5(>\"r\b6(!>3");
      spr_u222E_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0003>\u0017q9w");
      spr_uFEFF__u2014_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00014>+3(<");
      spr_u233B_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M,r3\u007f0p");
      spr_u2247_ = astring1;
      astring1 = new String[5];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e7*=(r\u0018\u001b");
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]4r<|'w");
      astring1[2] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e=#!\">,!");
      astring1[3] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]4s7l<\u007f");
      astring1[4] = "Cambria Math";
      spr_u00AC_ = astring1;
      astring1 = new String[9];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011,>$0?;");
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006{2q0>\u0000WuR<y=j");
      astring1[2] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e7*=(r\u0018\u001b");
      astring1[3] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M0l<x");
      astring1[4] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001,<>\u0001( $4");
      astring1[5] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]4s7l<\u007f");
      astring1[6] = "Cambria Math";
      astring1[7] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t;,>\"5");
      astring1[8] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018q;q&n4}0z");
      spr_u201C_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\"9\u000e:,?=3");
      spr_u2019_ = astring1;
      astring1 = new String[3];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u007f p\u0005{;v");
      astring1[1] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\"=!\u0010\" ,<");
      astring1[2] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ev8{'>\u0000W");
      spr_u2020_ = astring1;
      astring1 = new String[7];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0001m\u0007\u0004r\n=9:$1");
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0006>\u0012q!v<}");
      astring1[2] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f(;?+\"r\u0018\u001b");
      astring1[3] = "Arial Unicode MS";
      astring1[4] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("S<}'q&q3juG4V0w");
      astring1[5] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e; \u001a(;");
      astring1[6] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("S<p2R<K");
      spr_u00B6_ = astring1;
      astring1 = new String[5];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0001m\u0007\u0004r\n=9:$1");
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("S0w'g:>\u0000W");
      astring1[2] = "Arial Unicode MS";
      astring1[3] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f$1?=>=+&m\u000b,\u001a(;");
      astring1[4] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006w8V0w");
      spr_u224C_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000;. \"!\"49r\u0014;m\u0010,;9;");
      spr_uFE3C_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005r4p!\u007f2{;{!>\u0016v0l:u0{");
      spr_u2122_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b'=:(?$3");
      spr_u232B_ = astring1;
      astring1 = new String[4];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M4p&M0l<x");
      astring1[1] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000=#=>\",1(6");
      astring1[2] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011w4r:y");
      astring1[3] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00158>$?");
      spr_u233A_ = astring1;
      astring1 = new String[5];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("S\u0006>\u0012q!v<}");
      astring1[1] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0001m\u0007\u0004r\n=9:$1");
      astring1[2] = "MS PGothic";
      astring1[3] = "Arial Unicode MS";
      astring1[4] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("M0l<x");
      spr_u2243_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b $<)3");
      spr_u21AE_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006v'k!w");
      spr_u232C_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00068<*3");
      spr_u00A7_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("U4l!w>\u007f");
      spr_u2013_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019,>$<*3");
      spr_u00AE_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cm>q:r4>\u0005q!\u007f");
      spr_u06E9_ = astring1;
      astring1 = new String[4];
      flag = true;
      astring1[0] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001,<>\u0001( $4");
      astring1[1] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018q;q&n4}0z");
      astring1[2] = sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00158>$?");
      astring1[3] = sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011w4r:y");
      spr_u2018_ = astring1;
      astring1 = new String[1];
      flag = true;
      astring1[0] = "Arial Unicode MS";
      spr_uFE34_ = astring1;
      String[][] astring = new String[33][];
      flag = true;
      astring[0] = spr_u2159__u233A__uFEFF__u2014_/* $VF was: spr⅙⌺﻿— */();
      astring[1] = spr_u25A8__u233B__uFEFF__u2014_/* $VF was: spr▨⌻﻿— */();
      astring[2] = spr_u2120__u233B__uFEFF__u2014_/* $VF was: spr℠⌻﻿— */();
      astring[3] = spr_u2505__u233C__uFEFF__u2014_/* $VF was: spr┅⌼﻿— */();
      astring[4] = spr_u2022__u233B__uFEFF__u2014_/* $VF was: spr•⌻﻿— */();
      astring[5] = spr_u2589__u233B__uFEFF__u2014_/* $VF was: spr▉⌻﻿— */();
      astring[6] = spr_u224C__u233B__uFEFF__u2014_/* $VF was: spr≌⌻﻿— */();
      astring[7] = spr_u2500__u233C__uFEFF__u2014_/* $VF was: spr─⌼﻿— */();
      astring[8] = spr_u2515__u233B__uFEFF__u2014_/* $VF was: spr┕⌻﻿— */();
      astring[9] = spr_u2519__u233B__uFEFF__u2014_/* $VF was: spr┙⌻﻿— */();
      astring[10] = spr_u203C__u233C__uFEFF__u2014_/* $VF was: spr‼⌼﻿— */();
      astring[11] = spr_u2156__u233B__uFEFF__u2014_/* $VF was: spr⅖⌻﻿— */();
      astring[12] = spr_u233C__u233C__uFEFF__u2014_/* $VF was: spr⌼⌼﻿— */();
      astring[13] = spr_u257B__u233B__uFEFF__u2014_/* $VF was: spr╻⌻﻿— */();
      astring[14] = spr_u233B__u233C__uFEFF__u2014_/* $VF was: spr⌻⌼﻿— */();
      astring[15] = spr_uFEFF__u2014__u233C__uFEFF__u2014_/* $VF was: spr﻿—⌼﻿— */();
      astring[16] = spr_u257A__u233B__uFEFF__u2014_/* $VF was: spr╺⌻﻿— */();
      astring[17] = spr_u215C__u233A__uFEFF__u2014_/* $VF was: spr⅜⌺﻿— */();
      astring[18] = spr_u2531__u233B__uFEFF__u2014_/* $VF was: spr┱⌻﻿— */();
      astring[19] = spr_u2120__u233A__uFEFF__u2014_/* $VF was: spr℠⌺﻿— */();
      astring[20] = spr_u00AC__u233B__uFEFF__u2014_/* $VF was: spr¬⌻﻿— */();
      astring[21] = spr_u251B__u233B__uFEFF__u2014_/* $VF was: spr┛⌻﻿— */();
      astring[22] = spr_u2523__u233B__uFEFF__u2014_/* $VF was: spr┣⌻﻿— */();
      astring[23] = spr_u21A1__u233C__uFEFF__u2014_/* $VF was: spr↡⌼﻿— */();
      astring[24] = spr_u257E__u233B__uFEFF__u2014_/* $VF was: spr╾⌻﻿— */();
      astring[25] = spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */();
      astring[26] = spr_u2121__u233B__uFEFF__u2014_/* $VF was: spr℡⌻﻿— */();
      astring[27] = spr_u2595__u233B__uFEFF__u2014_/* $VF was: spr▕⌻﻿— */();
      astring[28] = spr_u2582__u233B__uFEFF__u2014_/* $VF was: spr▂⌻﻿— */();
      astring[29] = spr_u252B__u233B__uFEFF__u2014_/* $VF was: spr┫⌻﻿— */();
      astring[30] = spr_u224B__u233B__uFEFF__u2014_/* $VF was: spr≋⌻﻿— */();
      astring[31] = spr_u2536__u233B__uFEFF__u2014_/* $VF was: spr┶⌻﻿— */();
      astring[32] = spr_u2326__u233B__uFEFF__u2014_/* $VF was: spr⌦⌻﻿— */();
      spr_u203B_ = astring;
      Font[][] afont = new Font[33][];
      flag = true;
      afont[0] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2042_);
      afont[1] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_uFEFF__u2014_);
      afont[2] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u21A0_);
      afont[3] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u232D_);
      afont[4] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2031_);
      afont[5] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2018_);
      afont[6] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2122_);
      afont[7] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2046_);
      afont[8] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u00A9_);
      afont[9] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2030_);
      afont[10] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2019_);
      afont[11] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u222E_);
      afont[12] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u232C_);
      afont[13] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u233B_);
      afont[14] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u201C_);
      afont[15] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2021_);
      afont[16] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_uFE3B_);
      afont[17] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2022_);
      afont[18] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u00B6_);
      afont[19] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2026_);
      afont[20] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u203B_);
      afont[21] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2023_);
      afont[22] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u00AC_);
      afont[23] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u203C_);
      afont[24] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_uFE3C_);
      afont[25] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u00A7_);
      afont[26] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u201D_);
      afont[27] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2020_);
      afont[28] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u224B_);
      afont[29] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u00AE_);
      afont[30] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u224C_);
      afont[31] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(sprolja.spr_u2013_);
      afont[32] = spr_u222C__u233C__uFEFF__u2014_/* $VF was: spr∬⌼﻿— */(null);
      spr_u2339_ = afont;
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f ,0$1m\u0006?3#!=3?7#&"), "Arial");
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("_'\u007f7w6>\u0001l4p&n4l0p!>\u0017q9z"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f $3!r\u000f=!6"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014l<\u007f9>\u0017\u007f9j<}"), "Arial");
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f $3!r\u000e\u0017"), "Arial");
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("_'w4ru],l"), "Arial");
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f $3!r\n (7&c"), "Arial");
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("_'w4ruJ\u0000L"), "Arial");
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e=8 $7?r\u00037:r\u000f3!&$1"), sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]:k'w0luP0i"));
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e=8 $7?r\u00037:r\u000e\u0017"), sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]:k'w0luP0i"));
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\"'?;( m\u001c(%m\u00114 "), sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]:k'w0luP0i"));
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\"'?;( m\u001c(%m\u0015?7(9"), sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]:k'w0luP0i"));
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\"'?;( m\u001c(%m\u0006\u0018\u0000"), sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("]:k'w0luP0i"));
      spr_u00A9_.put("Courier", sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\"'?;( m\u001c(%"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z4h<zuJ'\u007f;m%\u007f'{;j"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016,$$6"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("X4p2M:p2A\u0012\\g-d,"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b3#5\u001e=#5"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013w-{1>\u0018w'w4suJ'\u007f;m%\u007f'{;j"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000;?;,?m\u0014$*(6"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d{9h"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u001er\u001e3#!m\u0001( $4"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("V0r#{!w6\u007f"), "Arial");
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00063$\u0006$\r\n\u0010\u007fa|`"), sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("U4w\u0001w"));
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000;?;,?m\u0006?3#!=3?7#&"), sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018w'w4s"));
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0001m\u0001%7!>m\u0016!5"), "Microsoft Sans Serif");
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018MuM={9ruZ9yu,"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00193%= 3"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("L:zuJ'\u007f;m%\u007f'{;j"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\"6"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("J4v:s4>\u0014l8{;w4p"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00193%= 3"));
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("J<s0m"), "Times New Roman");
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019; 7>r\u00037:r\u001f= 3#r\u000f3!&$1"), "Times New Roman");
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001w8{&>\u001b{\">\u0007q8\u007f;>\u0016["), "Times New Roman");
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006$?(!m\u001c(%m\u0000\"?,<m\u00114 "), "Times New Roman");
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("J<s0muP0iuL:s4puY'{0u"), "Times New Roman");
      spr_u00A9_.put(sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006$?(!m\u001c(%m\u0000\"?,<m\u0006\u0018\u0000"), "Times New Roman");
      spr_u00A9_.put(sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("J8muL8p"), sprbyfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0001m\u0001( $4"));
      spr_u2022_.put(sprolja.spr_u2013_, 1.111F);
      Object object = null;
      Object object1 = null;
      Object object2 = null;
      object = new sprlsja(2);
      object1 = new sprlsja(1);
      sprlsja sprlsja = new sprlsja(0);
      spr_u2021_ = (sprlsja)object;
      spr_u2326_ = (sprlsja)object1;
      spr_u21A0_ = sprlsja;
   }

   public static String[] spr_u2122__u233C__uFEFF__u2014_/* $VF was: spr™⌼﻿— */() {
      return (String[])spr_u21AE_.clone();
   }

   public static String[] spr_u203C__u233C__uFEFF__u2014_/* $VF was: spr‼⌼﻿— */() {
      return (String[])spr_uFEFF__u2014_.clone();
   }

   public static String[] spr_u2531__u233B__uFEFF__u2014_/* $VF was: spr┱⌻﻿— */() {
      return (String[])spr_u00B6_.clone();
   }

   public static boolean spr_u2503__u233C__uFEFF__u2014_/* $VF was: spr┃⌼﻿— */(String s, Font font, int i) {
      if ((i & 2) == 0) {
         HashMap hashmap;
         (hashmap = new HashMap()).put(TextAttribute.FAMILY, s);
         hashmap.put(TextAttribute.POSTURE, TextAttribute.POSTURE_REGULAR);
         hashmap.put(TextAttribute.WEIGHT, TextAttribute.WEIGHT_REGULAR);
         sprklja.spr_u2109__u233B__uFEFF__u2014_/* $VF was: spr℉⌻﻿— */(hashmap, i, false);
         Font font1 = font.deriveFont(hashmap);
         if (!font.isItalic() && font.getItalicAngle() != 0.0F && font1.getItalicAngle() > 0.2 && font1.getItalicAngle() < 0.27) {
            return false;
         }
      }

      return true;
   }

   public static String[] spr_uFEFF__u2014__u233C__uFEFF__u2014_/* $VF was: spr﻿—⌼﻿— */() {
      return (String[])spr_u2019_.clone();
   }

   public static boolean spr_u2155__u233B__uFEFF__u2014_/* $VF was: spr⅕⌻﻿— */(String s, sprolja sprolja) {
      if (sprolja == null) {
         return true;
      }

      char[] achar;
      int i = Math.min((achar = s.toCharArray()).length, 100);
      int[][] aint;
      if ((aint = spr_u2503__u233B__uFEFF__u2014_/* $VF was: spr┃⌻﻿— */(sprolja)) == null) {
         return false;
      }

      int j;
      for (int i1 = j = 0; i1 < i; i1 = ++j) {
         int k = 0;
         int l;
         i1 = l = 0;

         while (true) {
            if (i1 >= aint.length) {
               i1 = k;
               break;
            }

            if (achar[j] >= aint[l][0] && achar[j] <= aint[l][1]) {
               i1 = ++k;
               break;
            }

            i1 = ++l;
         }

         if (i1 == 0) {
            return false;
         }
      }

      return true;
   }

   public static String[] spr_u233C__u233C__uFEFF__u2014_/* $VF was: spr⌼⌼﻿— */() {
      return (String[])spr_u2247_.clone();
   }

   public static String[] spr_u2589__u233B__uFEFF__u2014_/* $VF was: spr▉⌻﻿— */() {
      return (String[])spr_u21C6_.clone();
   }

   public int spr_u2243__u233B__uFEFF__u2014_/* $VF was: spr≃⌻﻿— */(int i) {
      return this.spr_u2584__u233B__uFEFF__u2014_/* $VF was: spr▄⌻﻿— */(i).getHeight() >> 1;
   }

   public int spr_u25CD__u233B__uFEFF__u2014_/* $VF was: spr◍⌻﻿— */(int i) {
      return 2048;
   }

   public static String[] spr_u21A1__u233C__uFEFF__u2014_/* $VF was: spr↡⌼﻿— */() {
      return (String[])spr_u233A_.clone();
   }

   public static String[] spr_u2582__u233B__uFEFF__u2014_/* $VF was: spr▂⌻﻿— */() {
      return (String[])spr_u2013_.clone();
   }

   public static String[] spr_u00AC__u233B__uFEFF__u2014_/* $VF was: spr¬⌻﻿— */() {
      return (String[])spr_uFE3C_.clone();
   }

   public static String[] spr_u2515__u233B__uFEFF__u2014_/* $VF was: spr┕⌻﻿— */() {
      return (String[])spr_u201D_.clone();
   }

   @Override
   public int hashCode() {
      return this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().toLowerCase().hashCode();
   }

   public boolean spr_u258A__u233B__uFEFF__u2014_/* $VF was: spr▊⌻﻿— */(int i) {
      return spr_u2503__u233C__uFEFF__u2014_/* $VF was: spr┃⌼﻿— */(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), this.spr_u2327_, i);
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
   }

   public static String[] spr_u215C__u233A__uFEFF__u2014_/* $VF was: spr⅜⌺﻿— */() {
      return (String[])spr_u232D_.clone();
   }

   public static String[] spr_u257A__u233B__uFEFF__u2014_/* $VF was: spr╺⌻﻿— */() {
      return (String[])spr_u2020_.clone();
   }

   public static String[] spr_u224B__u233B__uFEFF__u2014_/* $VF was: spr≋⌻﻿— */() {
      return (String[])spr_u06E9_.clone();
   }

   private static Font[] spr_u222C__u233C__uFEFF__u2014_(sprolja arg0) {
      String[] var1 = arg0 == null ? spr_u203B_[spr_u203B_.length - 1] : spr_u203B_[arg0.ordinal()];
      ArrayList var2 = new ArrayList();
      sprjija var3 = new sprjija();

      int var4;
      for(int var10000 = var4 = 0; var10000 < var1.length; var10000 = var4) {
         try {
            Font var5 = sprklja.spr_u258D__u233B__uFEFF__u2014_(var1[var4], 10.0F, var3);
            var2.add(var5);
         } catch (Exception var6) {
         }

         ++var4;
      }

      Font[] var9 = new Font[var2.size()];
      boolean var10002 = true;
      Font[] var7 = var9;

      int var8;
      for(int var10 = var8 = 0; var10 < var2.size(); var10 = var8) {
         int var10001 = var8;
         Font var11 = (Font)var2.get(var8);
         ++var8;
         var7[var10001] = var11;
      }

      return var7;
   }

   private FontMetrics spr_u2584__u233B__uFEFF__u2014_(int arg0) {
      if (0 != arg0 || this.spr_u222B_ == null) {
         Map var2;
         (var2 = sprklja.spr_u2109__u233B__uFEFF__u2014_(this.spr_u215F__u233B__uFEFF__u2014_().getAttributes(), arg0, true)).put(TextAttribute.SIZE, new Float(4096.0F));
         this.spr_u222B_ = spr_uFE3B_.getFontMetrics(this.spr_u215F__u233B__uFEFF__u2014_().deriveFont(var2));
      }

      return this.spr_u222B_;
   }

   private java.lang.String spr_u2449__u233C__uFEFF__u2014_(java.lang.String arg0) {
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sprlsja.spr_u00A9_;
      java.lang.Object recoveredValue1 = ((java.util.Map)(recoveredValue0)).get((java.lang.Object)(arg0));
      java.lang.String recoveredValue2 = (java.lang.String)(recoveredValue1);
      java.lang.String recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != null) {
         return (java.lang.String)(recoveredValue3);
      } else {
         return (java.lang.String)(arg0);
      }
   }
}
