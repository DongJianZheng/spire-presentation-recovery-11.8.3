package com.spire.presentation.packages;

public class sprkmfa {
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final int[] spr_u201D_;
   private String spr_u2031_;

   private sprkmfa(int[] values, int bitCount, int format, String name) {
      this.spr_u2026_ = bitCount;
      this.spr_u201D_ = values;
      this.spr_u203C_ = format;
      StringBuilder text = new StringBuilder(name);
      for (int i = 0; i < values.length; i++) {
         text.append(values[i]);
         if (i < values.length - 1) text.append(',');
      }
      this.spr_u2031_ = text.toString();
   }

   public static sprkmfa spr_u253D__u201C__uFEFF__u2014_/* $VF was: spr┽“﻿— */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 8;
      aint[1] = 8;
      aint[2] = 8;
      aint[3] = 8;
      return new sprkmfa(aint, 32, 4, sprvaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u000e2\b"));
   }

   public static sprkmfa spr_u25A8__u2019__uFEFF__u2014_/* $VF was: spr▨’﻿— */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 8;
      aint[1] = 8;
      aint[2] = 8;
      aint[3] = 8;
      return new sprkmfa(aint, 32, 2, sprvaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011,\u0001*pY\u0001\u001b3"));
   }

   public int[] spr_u2511__u2019_/* $VF was: spr┑’ */() {
      int[] aint1 = new int[this.spr_u201D_.length];
      boolean flag = true;
      int[] aint = aint1;
      sprvvja.spr_u215D__u2449__uFEFF__u2014_/* $VF was: spr⅝⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint), this.spr_u201D_.length);
      return aint;
   }

   public int spr_u258F__u25A5_/* $VF was: spr▏▥ */() {
      return this.spr_u2026_;
   }

      public static boolean spr_u2580__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkmfa arg0, com.spire.presentation.packages.sprkmfa arg1) {
      int recoveredValue0 = 0;
      boolean recoveredValue1 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg0), (java.lang.Object)(null));
      if ((recoveredValue1 ? 1 : 0) != 0) {
         boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg0), (java.lang.Object)(null));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            return ((recoveredValue0 & 1) != 0);
         } else {
            boolean recoveredValue3 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg1), (java.lang.Object)(null));
            if ((recoveredValue3 ? 1 : 0) == 0) {
               return ((recoveredValue0 & 1) != 0);
            } else {
               int recoveredValue4 = 1;
               return ((recoveredValue4 & 1) != 0);
            }
         }
      } else {
         boolean recoveredValue5 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg1), (java.lang.Object)(null));
         if (!((recoveredValue5 ? 1 : 0) != 0)) {
            java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprkmfa)(arg0)).spr_u2031_;
            java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprkmfa)(arg1)).spr_u2031_;
            boolean recoveredValue8 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue6), (java.lang.String)(recoveredValue7));
            boolean recoveredValue9 = recoveredValue8;
            return recoveredValue8;
         }
         boolean recoveredValue10 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg0), (java.lang.Object)(null));
         if ((recoveredValue10 ? 1 : 0) == 0) {
            return ((recoveredValue0 & 1) != 0);
         } else {
            boolean recoveredValue11 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(arg1), (java.lang.Object)(null));
            if ((recoveredValue11 ? 1 : 0) == 0) {
               return ((recoveredValue0 & 1) != 0);
            } else {
               int recoveredValue12 = 1;
               return ((recoveredValue12 & 1) != 0);
            }
         }
      }
   }


   public static sprkmfa spr_u2512__u201C__uFEFF__u2014_/* $VF was: spr┒“﻿— */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 8;
      aint[1] = 8;
      aint[2] = 8;
      aint[3] = 8;
      return new sprkmfa(aint, 32, 5, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0015f\u001d"));
   }

   @Override
   public String toString() {
      return this.spr_u2031_;
   }

   public static sprkmfa spr_u222F__u201C__uFEFF__u2014_/* $VF was: spr∯“﻿— */() {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = 8;
      return new sprkmfa(aint, 8, 0, sprvaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0019\"\u00120\b\"\u0007&"));
   }

   public static sprkmfa spr_u2590__u2019__uFEFF__u2014_/* $VF was: spr▐’﻿— */() {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = 4;
      return new sprkmfa(aint, 4, 1, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w1G\u001fK2@.@2\u0011\u0014U&"));
   }

      public static boolean spr_u2589__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkmfa arg0, com.spire.presentation.packages.sprkmfa arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprkmfa.spr_u2580__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkmfa)(arg0), (com.spire.presentation.packages.sprkmfa)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public static sprkmfa spr_u2476__u201C__uFEFF__u2014_/* $VF was: spr⑶“﻿— */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 8;
      aint[1] = 8;
      aint[2] = 8;
      return new sprkmfa(aint, 24, 1, sprvaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9$\tq_\u0001\u001b3"));
   }

   public static sprkmfa spr_u253C__u201C__uFEFF__u2014_/* $VF was: spr┼“﻿— */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 8;
      aint[1] = 8;
      aint[2] = 8;
      aint[3] = 8;
      return new sprkmfa(aint, 32, 1, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w1Ge\u0017\u0014U&"));
   }

   public static sprkmfa spr_u250E__u201C__uFEFF__u2014_/* $VF was: spr┎“﻿— */() {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = 2;
      return new sprkmfa(aint, 2, 1, sprvaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9$\t\n\u0005'\u000e;\u000e'Y\u0001\u001b3"));
   }

   public static sprkmfa spr_u25CD__u201C__uFEFF__u2014_/* $VF was: spr◍“﻿— */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 8;
      aint[1] = 8;
      aint[2] = 8;
      return new sprkmfa(aint, 24, 3, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ff4f$"));
   }

   public int spr_u2582__u2517_/* $VF was: spr▂┗ */() {
      return this.spr_u203C_;
   }

   public static sprkmfa spr_u2021__u201C__uFEFF__u2014_/* $VF was: spr‡“﻿— */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 5;
      aint[1] = 5;
      aint[2] = 5;
      aint[3] = 1;
      return new sprkmfa(aint, 16, 1, sprvaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\f!Zu)3\u001bv^v"));
   }

   public int spr_u2588__u00A7__uFEFF__u2014_/* $VF was: spr█§﻿— */() {
      return this.spr_u201D_.length;
   }

   public static sprkmfa spr_u2539__u2019__uFEFF__u2014_/* $VF was: spr┹’﻿— */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 8;
      aint[1] = 8;
      aint[2] = 8;
      return new sprkmfa(aint, 24, 2, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u0011gd\u0011\u0014U&"));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public static sprkmfa spr_u25A1__u201C__uFEFF__u2014_/* $VF was: spr□“﻿— */() {
      return new sprkmfa(new int[]{1}, 1, 1, sprvaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9$\t\n\u0005'\u000e;\u000e'Z\u0001\u001b3"));
   }

   @Override
   public boolean equals(Object object) {
      boolean flag = false;
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, sprkmfa.class)) {
         flag = sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(((sprkmfa)object).spr_u2031_, this.spr_u2031_);
      }

      return flag;
   }

   public static sprkmfa spr_u257A__u2019__uFEFF__u2014_/* $VF was: spr╺’﻿— */() {
      int[] aint = new int[1];
      boolean flag = true;
      aint[0] = 8;
      return new sprkmfa(aint, 8, 1, sprhcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("w1G\u001fK2@.@2\u001d\u0014U&"));
   }

   public static sprkmfa spr_u2532__u201C__uFEFF__u2014_/* $VF was: spr┲“﻿— */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 8;
      aint[1] = 8;
      return new sprkmfa(aint, 16, 0, sprvaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0019\"\u00120\b\"\u0007&*/\u001b+\nr]\u0001\u001b3"));
   }
}
