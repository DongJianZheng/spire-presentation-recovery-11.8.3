package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class sprrcy {
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 1;

   public static int spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      int i = 0;

      Iterator a;
      for (Iterator iterator1 = a = set.iterator(); iterator1.hasNext(); iterator1 = a) {
         String s = (String)a.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u001ei0W\u000bi:C\u0014Z\u001dB");
         case 2:
            return sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u001a\u000b>!\u00108\u0019 #\u001c\u001d'#\u0012\u0013:\b");
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-X\u0013X\u0017A\u0016\u0016(p:C\u0014Z\u001dB>Z\u0019Q\u000b\u0016\u000eW\u0014C\u001d\u0018");
         case 4:
            return sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u001ei:C\u0014Z\u001dB'~\u0019E'u\u0017Z\u0017D");
         case 8:
            return sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u001a\u000b>!\u00108\u0019 #\u001c\u001d'#\u0007\u0015.\u0019");
      }
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      Set set = new HashSet();
      if ((1 & i) == 1) {
         set.add(sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=2#\u001c\u001d'#\u0016\t8\u00101\b"));
      }

      if ((2 & i) == 2) {
         set.add(sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":P't\rZ\u0014S\fi0W\u000bi>Y\u0016B"));
      }

      if ((4 & i) == 4) {
         set.add(sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?2#\u0016\t8\u00101\b\u000b45\u000f\u000b?;\u0010;\u000e"));
      }

      if ((8 & i) == 8) {
         set.add(sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<P't\rZ\u0014S\fi0W\u000bi+_\u0002S"));
      }

      return set;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("=2#\u001c\u001d'#\u0016\t8\u00101\b").equals(s)) {
         return 1;
      } else if (sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":P't\rZ\u0014S\fi0W\u000bi>Y\u0016B").equals(s)) {
         return 2;
      } else if (sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("?2#\u0016\t8\u00101\b\u000b45\u000f\u000b?;\u0010;\u000e").equals(s)) {
         return 4;
      } else if (sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("<P't\rZ\u0014S\fi0W\u000bi+_\u0002S").equals(s)) {
         return 8;
      } else {
         throw new IllegalArgumentException(sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("):\u0017:\u0013#\u0012t,\u0012>!\u00108\u0019 :8\u001d3\u000ft\u00125\u00111R"));
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4, 8};
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u001e~\u0019E:C\u0014Z\u001dB");
         case 2:
            return sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">2>!\u00108\u0019 45\u000f\u0012\u0013:\b");
         case 3:
         case 5:
         case 6:
         case 7:
         default:
            return sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-X\u0013X\u0017A\u0016\u0016(p:C\u0014Z\u001dB>Z\u0019Q\u000b\u0016\u000eW\u0014C\u001d\u0018");
         case 4:
            return sprpjz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";P:C\u0014Z\u001dB0W\u000bu\u0017Z\u0017D");
         case 8:
            return sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("82>!\u00108\u0019 45\u000f\u0007\u0015.\u0019");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 2 << 1;
      int l1 = (2 ^ 5) << 4 ^ 1;
      int i2 = 5 << 4 ^ 2 ^ 5;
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
}
