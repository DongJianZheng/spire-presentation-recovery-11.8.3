package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

@sprtea
public final class sprrio {
   public static final int spr_u2022_ = 256;
   public static final int spr_u00AE_ = 6;
   public static final int spr_u00A9_ = 8;
   public static final int spr_u2019_ = 24;
   public static final int spr_u00B6_ = 0;
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 24;
   public static final int spr_u2020_ = 11;
   public static final int spr_u2026_ = 6;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u00000\u001f\u0001\u000e\u0011\n&?E\u0013E#\u0000\t\u0011O\u0019O1\u0000\u0015");
         case 1:
            return spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("&y\u0017h\u0007l0Y");
         case 2:
            return "Right";
         case 6:
            return sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\n\u000b\u001b\u0000\u001dE\u0013E'\n\u001d\f\u0015\n\u0001\u0011\u000e\t");
         case 8:
            return "Bottom";
         case 24:
            return spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012z\u0016e\u001ag\u0016)\u000f)%l\u0001}\u001aj\u0012e");
         case 256:
            return sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0011\u00037\n\u0004\u000b\f\u0001\u0002");
         default:
            return spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u001db\u001df\u0004gSN\u0017`'l\u000b}2e\u001an\u001d)\u0005h\u001f|\u0016'");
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u00000\u001f\u0001\u000e\u0011\n&?E\u0013E#\u0000\t\u0011O\u0019O1\u0000\u0015");
         case 1:
            return spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("&y\u0017h\u0007l0Y");
         case 2:
            return "Right";
         case 6:
            return sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\n\u000b\u001b\u0000\u001dE\u0013E'\n\u001d\f\u0015\n\u0001\u0011\u000e\t");
         case 8:
            return "Bottom";
         case 24:
            return spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("K\u0012z\u0016e\u001ag\u0016)\u000f)%l\u0001}\u001aj\u0012e");
         case 256:
            return sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0011\u00037\n\u0004\u000b\f\u0001\u0002");
         default:
            return spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u001db\u001df\u0004gSN\u0017`'l\u000b}2e\u001an\u001d)\u0005h\u001f|\u0016'");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[11];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 0;
      aint[3] = 2;
      aint[4] = 6;
      aint[5] = 0;
      aint[6] = 8;
      aint[7] = 24;
      aint[8] = 256;
      aint[9] = 6;
      aint[10] = 24;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\n:\u0015\u000b\u0004\u001b\u0000,5").equals(s)) {
         return 0;
      } else if (spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("&y\u0017h\u0007l0Y").equals(s)) {
         return 1;
      } else if ("Left".equals(s)) {
         return 0;
      } else if ("Right".equals(s)) {
         return 2;
      } else if (sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0000\u0001\u0011\n\u0017").equals(s)) {
         return 6;
      } else if ("Top".equals(s)) {
         return 0;
      } else if ("Bottom".equals(s)) {
         return 8;
      } else if (spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("1h\u0000l\u001f`\u001dl").equals(s)) {
         return 24;
      } else if (sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0011\u00037\n\u0004\u000b\f\u0001\u0002").equals(s)) {
         return 256;
      } else if ("Horizontal".equals(s)) {
         return 6;
      } else if ("Vertical".equals(s)) {
         return 24;
      } else {
         throw new IllegalArgumentException(spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("&g\u0018g\u001c~\u001d)4m\u001a]\u0016q\u0007H\u001f`\u0014gSg\u0012d\u0016'"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1 << 1;
      int k1 = 4 << 4 ^ 1;
      int l1 = 4 << 4 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      HashSet hashset = new HashSet();
      if ((0 & i) == 0) {
         hashset.add(sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\n:\u0015\u000b\u0004\u001b\u0000,5"));
      }

      if ((1 & i) == 1) {
         hashset.add(spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("&y\u0017h\u0007l0Y"));
      }

      if ((0 & i) == 0) {
         hashset.add("Left");
      }

      if ((2 & i) == 2) {
         hashset.add("Right");
      }

      if ((6 & i) == 6) {
         hashset.add(sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0000\u0001\u0011\n\u0017"));
      }

      if ((0 & i) == 0) {
         hashset.add("Top");
      }

      if ((8 & i) == 8) {
         hashset.add("Bottom");
      }

      if ((24 & i) == 24) {
         hashset.add(spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("1h\u0000l\u001f`\u001dl"));
      }

      if ((256 & i) == 256) {
         hashset.add(sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u0011\u00037\n\u0004\u000b\f\u0001\u0002"));
      }

      if ((6 & i) == 6) {
         hashset.add("Horizontal");
      }

      if ((24 & i) == 24) {
         hashset.add("Vertical");
      }

      return hashset;
   }
}
