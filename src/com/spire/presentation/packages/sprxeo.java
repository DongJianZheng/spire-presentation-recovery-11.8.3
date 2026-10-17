package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprxeo {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((0 & i) == 0) {
         hashset.add("Default");
      }

      if ((1 & i) == 1) {
         hashset.add(sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0015[\u0003\u0006L"));
      }

      if ((2 & i) == 2) {
         hashset.add(sprpug.spr_u2156__u201C_/* $VF was: spr⅖“ */("hwTalw"));
      }

      return hashset;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Default".equals(s)) {
         return 0;
      } else if (sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0015[\u0003\u0006L").equals(s)) {
         return 1;
      } else if (sprpug.spr_u2156__u201C_/* $VF was: spr⅖“ */("hwTalw").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/Y\u0011Y\u0015@\u0014\u0017=S\u0013g\u0015[\u0003c\u0003G\u001f\u0017\u0014V\u0017RT")
         );
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprpug.spr_u2156__u201C_/* $VF was: spr⅖“ */("hwTa\t.");
         case 2:
            return sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0015[\u0003c\u0015");
         default:
            return sprpug.spr_u2156__u201C_/* $VF was: spr⅖“ */("mvSvWoV8\u007f|QHWtALAh]8NyTm]6");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Default";
         case 1:
            return sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0015[\u0003\u0006L");
         case 2:
            return sprpug.spr_u2156__u201C_/* $VF was: spr⅖“ */("hwTalw");
         default:
            return sprhxa.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0014\\\u0014X\rYZp\u001e^*X\u0016N.N\nRZA\u001b[\u000fRT");
      }
   }
}
