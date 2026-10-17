package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprnyn {
   public static final int spr_u00AE_ = 16;
   public static final int spr_u00A9_ = 2;
   public static final int spr_u2019_ = 1;
   public static final int spr_u00B6_ = 10;
   public static final int spr_u201C_ = 32;
   public static final int spr_u2018_ = 64;
   public static final int spr_u2020_ = 8;
   public static final int spr_u2026_ = 128;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 512;
   public static final int spr_u2031_ = 256;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 4;
      int l1 = 4 << 3 ^ 1;
      int i2 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\rB\nG\nV\u000fQ").equals(s)) {
         return 1;
      } else if ("Hidden".equals(s)) {
         return 2;
      } else if (sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bn1r,").equals(s)) {
         return 4;
      } else if (sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[9[\fY").equals(s)) {
         return 8;
      } else if (sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R7N7h9h=").equals(s)) {
         return 16;
      } else if (sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[5]\u0006C").equals(s)) {
         return 32;
      } else if (sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("N=}<S6p!").equals(s)) {
         return 64;
      } else if (sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/[\u0000_\u0006P").equals(s)) {
         return 128;
      } else if (sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("H7{?p=R7J1y/").equals(s)) {
         return 256;
      } else if (sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\fW\bQ\u0007w\fZ\u0017Q\r@").equals(s)) {
         return 512;
      } else {
         throw new IllegalArgumentException(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("I6w6s/rxL<z\u0019r6s,},u7r\u001ep9{+<6}5yv"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\rB\nG\nV\u000fQ");
         case 2:
            return "Hidden";
         case 4:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bn1r,");
         case 8:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[9[\fY");
         case 16:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R7N7h9h=");
         case 32:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[5]\u0006C");
         case 64:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("N=}<S6p!");
         case 128:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/[\u0000_\u0006P");
         case 256:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("H7{?p=R7J1y/");
         case 512:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\fW\bQ\u0007w\fZ\u0017Q\r@");
         default:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rr3r7k6<\bx>]6r7h9h1s6Z4}?oxj9p-yv");
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((1 & i) == 1) {
         hashset.add(sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\rB\nG\nV\u000fQ"));
      }

      if ((2 & i) == 2) {
         hashset.add("Hidden");
      }

      if ((4 & i) == 4) {
         hashset.add(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bn1r,"));
      }

      if ((8 & i) == 8) {
         hashset.add(sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[9[\fY"));
      }

      if ((16 & i) == 16) {
         hashset.add(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R7N7h9h="));
      }

      if ((32 & i) == 32) {
         hashset.add(sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[5]\u0006C"));
      }

      if ((64 & i) == 64) {
         hashset.add(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("N=}<S6p!"));
      }

      if ((128 & i) == 128) {
         hashset.add(sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/[\u0000_\u0006P"));
      }

      if ((256 & i) == 256) {
         hashset.add(sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("H7{?p=R7J1y/"));
      }

      if ((512 & i) == 512) {
         hashset.add(sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\fW\bQ\u0007w\fZ\u0017Q\r@"));
      }

      return hashset;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011r.u+u:p=");
         case 2:
            return "Hidden";
         case 4:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0011]\r@");
         case 8:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R7F7s5");
         case 16:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("-[1[\u0017U\u0017Q");
         case 32:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R7J1y/");
         case 64:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1Q\u0002P,Z\u000fM");
         case 128:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("P7\u007f3y<");
         case 256:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7[\u0004S\u000fQ-[5]\u0006C");
         case 512:
            return sprazy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014s;w=x\u001bs6h=r,");
         default:
            return sprljaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\r_\r[\u0014ZCd\u0007R\"Z\r[\u0017U\u0017]\fZ%X\u0002S\u0010\u0014\u0015U\u000fA\u0006\u001a");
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512};
   }
}
