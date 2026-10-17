package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class sprlfy {
   public static final int spr_u00B6_ = 64;
   public static final int spr_u201C_ = 4;
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 32;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 7;
   public static final int spr_u201D_ = 512;
   public static final int spr_u2031_ = 128;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("]Ml{pr");
         case 2:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006=%\u001f#");
         case 4:
            return sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("__pjP\u007fry");
         case 32:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0014\u0001uA!\t0");
         case 64:
            return sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y^wxw");
         case 128:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0011\u001f1\u0002!\u0015w");
         case 512:
            return sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("TOs}lhJ}y");
         default:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("$*\u001a*\u001e3\u001fd\"\r<%\u0002/7(\u0010#\u0002d\u0007%\u001d1\u0014j");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4, 32, 64, 128, 512};
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      Set set = new HashSet();
      if ((1 & i) == 1) {
         set.add(sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("_CMl{pr"));
      }

      if ((2 & i) == 2) {
         set.add(sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("3\u001b=%\u001f#"));
      }

      if ((4 & i) == 4) {
         set.add(sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("_A]rhAP\u007fry"));
      }

      if ((32 & i) == 32) {
         set.add(sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002.\u0014\u0001\u001b@t.!\t0"));
      }

      if ((64 & i) == 64) {
         set.add(sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("[A^wxw"));
      }

      if ((128 & i) == 128) {
         set.add(sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u001b$*\u00047\u0014 .w"));
      }

      if ((512 & i) == 512) {
         set.add(sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("TCMq\u007fnjCJ}y"));
      }

      return set;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005.\u0017\u0001!\u001d(");
         case 2:
            return sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("^AP\u007fry");
         case 4:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u001b0(\u0005\u001b=%\u001f#");
         case 32:
            return sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("XCNlA-.C{dj");
         case 64:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u001b3-\u0015-");
         case 128:
            return sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("TAIpimyzC-");
         case 512:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e.\u0017\u001c%\u00030.\u0010\u0010#");
         default:
            return sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ipwpsir>OWQ\u007fouZr}yo>j\u007fpky0");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005.\u0017\u0001!\u001d(").equals(s)) {
         return 1;
      } else if (sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("^AP\u007fry").equals(s)) {
         return 2;
      } else if (sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u001b0(\u0005\u001b=%\u001f#").equals(s)) {
         return 4;
      } else if (sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("XCNlA-.C{dj").equals(s)) {
         return 32;
      } else if (sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u001b3-\u0015-").equals(s)) {
         return 64;
      } else if (sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("TAIpimyzC-").equals(s)) {
         return 128;
      } else if (sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e.\u0017\u001c%\u00030.\u0010\u0010#").equals(s)) {
         return 512;
      } else {
         throw new IllegalArgumentException(sprizc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Krurqkp<MUS}mwXp\u007f{m<p}sy0"));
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
}
