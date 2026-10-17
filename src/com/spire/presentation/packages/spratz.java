package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class spratz {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 3;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0004\u0004\u0014\u000f\u0000\u0011").equals(s)) {
         return 0;
      } else if ("Italic".equals(s)) {
         return 1;
      } else if ("Bold".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fbAbE{D,hcEgGmXg~iRxyxS`O,DmGi\u0004"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0004\u0004\u0014\u000f\u0000\u0011");
         case 1:
            return "Italic";
         case 2:
            return "Bold";
         default:
            return spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("YDgDc]b\nNEcAaK~AXOt^_^uFi\nzK`_i\u0004");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0004\u0004\u0014\u000f\u0000\u0011");
         case 1:
            return "Italic";
         case 2:
            return "Bold";
         default:
            return spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("YDgDc]b\nNEcAaK~AXOt^_^uFi\nzK`_i\u0004");
      }
   }

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator a;
      for (Iterator iterator1 = a = set.iterator(); iterator1.hasNext(); iterator1 = a) {
         String s = (String)a.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      Set set = new HashSet();
      if ((0 & i) == 0) {
         set.add(sprltq.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0004\u0004\u0014\u000f\u0000\u0011"));
      }

      if ((1 & i) == 1) {
         set.add("Italic");
      }

      if ((2 & i) == 2) {
         set.add("Bold");
      }

      return set;
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }
}
