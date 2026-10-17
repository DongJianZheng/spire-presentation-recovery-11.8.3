package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprtln {
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 4;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4, 8, 0};
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013+3&%?").equals(s)) {
         return 1;
      } else if (sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("0j\u0017b\u0011c\u0010c").equals(s)) {
         return 2;
      } else if (sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013&!<$32&").equals(s)) {
         return 4;
      } else if (sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("&r\u0017t\u0010s").equals(s)) {
         return 8;
      } else if (sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e=.7").equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u001bl\u001bh\u0002iUA\u001ai\u0001A\u0019f\u0012tUi\u0014j\u0010)"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e=.7");
         case 1:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013+3&%?");
         case 2:
            return sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("0j\u0017b\u0011c\u0010c");
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */(" i\u001ei\u001ap\u001b'3h\u001bs3k\u0014`\u0006'\u0003f\u0019r\u0010)");
         case 4:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013&!<$32&");
         case 8:
            return sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("&r\u0017t\u0010s");
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((1 & i) == 1) {
         hashset.add(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013+3&%?"));
      }

      if ((2 & i) == 2) {
         hashset.add(sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("0j\u0017b\u0011c\u0010c"));
      }

      if ((4 & i) == 4) {
         hashset.add(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013&!<$32&"));
      }

      if ((8 & i) == 8) {
         hashset.add(sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("&r\u0017t\u0010s"));
      }

      if ((0 & i) == 0) {
         hashset.add(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e=.7"));
      }

      return hashset;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */(";h\u001bb");
         case 1:
            return sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("&~\u0006s\u0010j");
         case 2:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005?\"7$6%6");
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015<+</%.r\u0006=.&\u0006>!53r63,'%|");
         case 4:
            return sprwgs.spr_u2156__u201C_/* $VF was: spr⅖“ */("&s\u0014i\u0011f\u0007s");
         case 8:
            return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013'\"!%&");
      }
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
}
