package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprvkn {
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 5;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 8;
   public static final int spr_u2031_ = 1;

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((0 & i) == 0) {
         hashset.add(sprbeq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q|qv"));
      }

      if ((1 & i) == 1) {
         hashset.add("Top");
      }

      if ((2 & i) == 2) {
         hashset.add("Bottom");
      }

      if ((4 & i) == 4) {
         hashset.add("Left");
      }

      if ((8 & i) == 8) {
         hashset.add("Right");
      }

      return hashset;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015%5/");
         case 1:
            return "Top";
         case 2:
            return "Bottom";
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprbeq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fqxq|h}?_ptvp~\u007fLgmf|gjazRmgvu~pkRqpw|m3irsfz=");
         case 4:
            return "Left";
         case 8:
            return "Right";
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015%5/");
         case 1:
            return "Top";
         case 2:
            return "Bottom";
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprbeq.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fqxq|h}?_ptvp~\u007fLgmf|gjazRmgvu~pkRqpw|m3irsfz=");
         case 4:
            return "Left";
         case 8:
            return "Right";
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015%5/").equals(s)) {
         return 0;
      } else if ("Top".equals(s)) {
         return 1;
      } else if ("Bottom".equals(s)) {
         return 2;
      } else if ("Left".equals(s)) {
         return 4;
      } else if ("Right".equals(s)) {
         return 8;
      } else {
         throw new IllegalArgumentException(sprbeq.spr_u2156__u201C_/* $VF was: spr⅖“ */("J}t}pdq3S|xz|rs@kajpkfmv^akzyr|g^}|{pa?}~~z="));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 4;
      aint[4] = 8;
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
}
