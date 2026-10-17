package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class spraip {
   public static final int spr_u00B6_ = 8;
   public static final int spr_u201C_ = 1;
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 12;
   public static final int spr_u2026_ = 7;
   public static final int spr_u203C_ = 6;
   public static final int spr_u201D_ = 5;
   public static final int spr_u2031_ = 2;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3/\u0013%");
         case 1:
            return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("_)v5m\u001dx8|");
         case 2:
            return sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?!\u001e+;!\u001e%");
         case 3:
         case 4:
         case 7:
         case 9:
         case 10:
         case 11:
         default:
            return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ew0w4n59\u001fkh]\u001dx8|\u001e}<|\u000f`+|(9-x7l>7");
         case 5:
            return sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u000f/\u001348$\u001a%");
         case 6:
            return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019x8r\u001e}<|");
         case 8:
            return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bp?|\u001dx8|");
         case 12:
            return sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".)\u0019%8$\u001a%");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3/\u0013%").equals(s)) {
         return 0;
      } else if (sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("_)v5m\u001dx8|").equals(s)) {
         return 1;
      } else if (sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?!\u001e+;!\u001e%").equals(s)) {
         return 2;
      } else if (sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bp?|\u001dx8|").equals(s)) {
         return 8;
      } else if (sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u000f/\u001348$\u001a%").equals(s)) {
         return 5;
      } else if (sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019x8r\u001e}<|").equals(s)) {
         return 6;
      } else if (sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".)\u0019%8$\u001a%").equals(s)) {
         return 12;
      } else {
         throw new IllegalArgumentException(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("L5r5v,w{])*\u001f_:z>\\?~>M\"i>j{w:t>7"));
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((0 & i) == 0) {
         hashset.add(sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("3/\u0013%"));
      }

      if ((1 & i) == 1) {
         hashset.add(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("_)v5m\u001dx8|"));
      }

      if ((2 & i) == 2) {
         hashset.add(sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?!\u001e+;!\u001e%"));
      }

      if ((8 & i) == 8) {
         hashset.add(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bp?|\u001dx8|"));
      }

      if ((5 & i) == 5) {
         hashset.add(sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u000f/\u001348$\u001a%"));
      }

      if ((6 & i) == 6) {
         hashset.add(sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019x8r\u001e}<|"));
      }

      if ((12 & i) == 12) {
         hashset.add(sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".)\u0019%8$\u001a%"));
      }

      return hashset;
   }

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator iterator;
      for (Iterator iterator1 = iterator = set.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         String s = (String)iterator.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[7];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 8;
      aint[4] = 5;
      aint[5] = 6;
      aint[6] = 12;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015v5|");
         case 1:
            return sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u000f/\u00134;!\u001e%");
         case 2:
            return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019x8r\u001dx8|");
         case 3:
         case 4:
         case 7:
         case 9:
         case 10:
         case 11:
         default:
            return sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(.\u0016.\u00127\u0013`92N\u0004;!\u001e%8$\u001a%)9\r%\u000e`\u000b!\u00115\u0018n");
         case 5:
            return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("_)v5m\u001e}<|");
         case 6:
            return sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?!\u001e+8$\u001a%");
         case 8:
            return sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(".)\u0019%;!\u001e%");
         case 12:
            return sprjpm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bp?|\u001e}<|");
      }
   }
}
