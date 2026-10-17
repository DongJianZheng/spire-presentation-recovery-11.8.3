package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprxbn {
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 3;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 7;
   public static final int spr_u2031_ = 6;

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("anAd").equals(s)) {
         return 0;
      } else if ("Text".equals(s)) {
         return 1;
      } else if (sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00170#7-?-:%70\u000e,00<7)%:!").equals(s)) {
         return 2;
      } else if (sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("xiFuJr_`Ld").equals(s)) {
         return 4;
      } else if (sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r!!0\u0018*=\u00170#7-?-:%70").equals(s)) {
         return 3;
      } else if (sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dWunoKRFfAhIhL`AunoKHHo@sNcCd").equals(s)) {
         return 7;
      } else {
         throw new IllegalArgumentException(sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00117/7+.*y\u001c4(\u001d+:14!70\r!!0\u0011%7 5-7#y*8)<j"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("anAd");
         case 1:
            return "Text";
         case 2:
            return sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00170#7-?-:%70\u000e,00<7)%:!");
         case 3:
            return sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r!!0\u0018*=\u00170#7-?-:%70");
         case 4:
            return sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("xiFuJr_`Ld");
         case 5:
         case 6:
         default:
            return sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f*2*637d\u0001)5\u00006',)<*-\u0010<<-\f8*=(0*>d/%51<j");
         case 7:
            return sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dWunoKRFfAhIhL`AunoKHHo@sNcCd");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("anAd");
         case 1:
            return "Text";
         case 2:
            return sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00170#7-?-:%70\u000e,00<7)%:!");
         case 3:
            return sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r!!0\u0018*=\u00170#7-?-:%70");
         case 4:
            return sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("xiFuJr_`Ld");
         case 5:
         case 6:
         default:
            return sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f*2*637d\u0001)5\u00006',)<*-\u0010<<-\f8*=(0*>d/%51<j");
         case 7:
            return sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dWunoKRFfAhIhL`AunoKHHo@sNcCd");
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((0 & i) == 0) {
         hashset.add(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("anAd"));
      }

      if ((1 & i) == 1) {
         hashset.add("Text");
      }

      if ((2 & i) == 2) {
         hashset.add(sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00170#7-?-:%70\u000e,00<7)%:!"));
      }

      if ((4 & i) == 4) {
         hashset.add(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("xiFuJr_`Ld"));
      }

      if ((3 & i) == 3) {
         hashset.add(sprqmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r!!0\u0018*=\u00170#7-?-:%70"));
      }

      if ((7 & i) == 7) {
         hashset.add(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("{dWunoKRFfAhIhL`AunoKHHo@sNcCd"));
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
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 4;
      aint[4] = 3;
      aint[5] = 7;
      return aint;
   }
}
