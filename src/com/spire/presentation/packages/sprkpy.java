package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class sprkpy {
   public static final long spr_u2046_ = 65536L;
   public static final long spr_u2122_ = 131072L;
   public static final long spr_u2021_ = 32L;
   public static final long spr_u2022_ = 2097152L;
   public static final long spr_u00AE_ = 16L;
   public static final int spr_u00A9_ = 14;
   public static final long spr_u2019_ = 64L;
   public static final long spr_u00B6_ = 1048576L;
   public static final long spr_u201C_ = 262144L;
   public static final long spr_u2018_ = 1L;
   public static final long spr_u2020_ = 4194304L;
   public static final long spr_u2026_ = 4L;
   public static final long spr_u203C_ = 524288L;
   public static final long spr_u201D_ = 2L;
   public static final long spr_u2031_ = 8L;

   public static long[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      long[] along = new long[14];
      boolean flag = true;
      along[0] = 4194304L;
      along[1] = 2097152L;
      along[2] = 1048576L;
      along[3] = 524288L;
      along[4] = 262144L;
      along[5] = 131072L;
      along[6] = 65536L;
      along[7] = 64L;
      along[8] = 32L;
      along[9] = 16L;
      along[10] = 8L;
      along[11] = 4L;
      along[12] = 2L;
      along[13] = 1L;
      return along;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3;
      int l1 = 4 << 4 ^ 3;
      int i2 = 4 << 3 ^ 5;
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

   public static Set<String> spr_u2510__u2518_/* $VF was: spr┐┘ */(long i) {
      Set set = new HashSet();
      if ((4194304L & i) == 4194304L) {
         set.add(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0003K0g\u0000r:F\u0000w\nx\nf:R\fx\tK$g:D\fw\u0011a\u0017q"));
      }

      if ((2097152L & i) == 2097152L) {
         set.add(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016G\u000bt'D2~\u0001R1~\u0007I5Q1~\u0015O7I;S"));
      }

      if ((1048576L & i) == 1048576L) {
         set.add(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&r:A\u0016q\u0003K#}\tx\u0000p"));
      }

      if ((524288L & i) == 524288L) {
         set.add(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e2~\u0001R1G\u000bi=U\u000bu1R ~\u0012H8M"));
      }

      if ((262144L & i) == 262144L) {
         set.add(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */(" r:A\u0016q\u0003}\tx:G\ru\u0015q"));
      }

      if ((131072L & i) == 131072L) {
         set.add(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g2~\u0001R1G=M8~\u0001R1~\u0006D7U"));
      }

      if ((65536L & i) == 65536L) {
         set.add(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"r:A\u0016q\u0003K+{:R\fx\tK-}\u0011K1q\u0016`"));
      }

      if ((64L & i) == 64L) {
         set.add(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cG\u000bs1B;M;S\u000bg=M8~\u0015R\u000bq=B T&D"));
      }

      if ((32L & i) == 32L) {
         set.add(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0003K0g\u0000K6|\u0004d\u0000K$z\u0006|\nf"));
      }

      if ((16L & i) == 16L) {
         set.add(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k2~\u0012H8M1E"));
      }

      if ((8L & i) == 8L) {
         set.add(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".r:\\\f`:@\u0000g\u0011K#}\tx"));
      }

      if ((4L & i) == 4L) {
         set.add(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m2H8M\u000br<@$D"));
      }

      if ((2L & i) == 2L) {
         set.add(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(r\fx\tK0g\u0000K7q\u0006`"));
      }

      if ((1L & i) == 1L) {
         set.add(sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o2~\u001aN\u000bg=M8~\u001cH ~\u0000D'U"));
      }

      return set;
   }

   public static long spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0003K0g\u0000r:F\u0000w\nx\nf:R\fx\tK$g:D\fw\u0011a\u0017q").equals(s)) {
         return 4194304L;
      } else if (sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016G\u000bt'D2~\u0001R1~\u0007I5Q1~\u0015O7I;S").equals(s)) {
         return 2097152L;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&r:A\u0016q\u0003K#}\tx\u0000p").equals(s)) {
         return 1048576L;
      } else if (sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e2~\u0001R1G\u000bi=U\u000bu1R ~\u0012H8M").equals(s)) {
         return 524288L;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */(" r:A\u0016q\u0003}\tx:G\ru\u0015q").equals(s)) {
         return 262144L;
      } else if (sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g2~\u0001R1G=M8~\u0001R1~\u0006D7U").equals(s)) {
         return 131072L;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"r:A\u0016q\u0003K+{:R\fx\tK-}\u0011K1q\u0016`").equals(s)) {
         return 65536L;
      } else if (sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cG\u000bs1B;M;S\u000bg=M8~\u0015R\u000bq=B T&D").equals(s)) {
         return 64L;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0003K0g\u0000K6|\u0004d\u0000K$z\u0006|\nf").equals(s)) {
         return 32L;
      } else if (sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k2~\u0012H8M1E").equals(s)) {
         return 16L;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".r:\\\f`:@\u0000g\u0011K#}\tx").equals(s)) {
         return 8L;
      } else if (sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m2H8M\u000br<@$D").equals(s)) {
         return 4L;
      } else if (sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(r\fx\tK0g\u0000K7q\u0006`").equals(s)) {
         return 2L;
      } else if (sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o2~\u001aN\u000bg=M8~\u001cH ~\u0000D'U").equals(s)) {
         return 1L;
      } else {
         throw new IllegalArgumentException(sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("0z\u000ez\nc\u000b4 g#}\tx6`\u001cx\u0000R\tu\u0002gEz\u0004y\u0000:"));
      }
   }

   public static long spr_u3027__u2501_/* $VF was: spr〧━ */(Set<String> set) {
      long i = 0L;

      Iterator a;
      for (Iterator iterator1 = a = set.iterator(); iterator1.hasNext(); iterator1 = a) {
         String s = (String)a.next();
         i |= spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(s);
      }

      return i;
   }

   public static String spr_u2583__u2515_/* $VF was: spr▃┕ */(long i) {
      if (4194304L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015G\u0001R1G\u0006D7N8N&g=M8`'q=B T&D");
      } else if (2097152L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("'r0g\u0000r0g\u0000G\ru\u0015q$z\u0006|\nf");
      } else if (1048576L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017G\u0001R1G\u0012H8M1E");
      } else if (524288L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0003A\u0016q\u0003\\\f`1q\u0016`#}\tx");
      } else if (262144L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011G\u0001R1G=M8r<@$D");
      } else if (131072L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#r0g\u0000r\fx\tA\u0016q7q\u0006`");
      } else if (65536L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("f2t'D2o;g=M8i=U\u0000D'U");
      } else if (64L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-r7q\u0006{\t{\u0017R\fx\tU\u0016D\fw\u0011a\u0017q");
      } else if (32L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dG\u0001R1r<@$D\u0015O7I;S");
      } else if (16L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("/r#}\tx\u0000p");
      } else if (8L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("j2i=U\u0000D'U\u0012H8M");
      } else if (4L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */(")r\fx\tG\ru\u0015q");
      } else if (2L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019G=M8t'D\u0006D7U");
      } else {
         return 1L == i
            ? sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0003Z\nR\fx\t\\\f`1q\u0016`")
            : sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("t:J:N#Otd'g=M8r X8D\u0012M5F'\u0001\"@8T1\u000f");
      }
   }

   public static String spr_u2532__u2515_/* $VF was: spr┲┕ */(long i) {
      if (4194304L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0003K0g\u0000r:F\u0000w\nx\nf:R\fx\tK$g:D\fw\u0011a\u0017q");
      } else if (2097152L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016G\u000bt'D2~\u0001R1~\u0007I5Q1~\u0015O7I;S");
      } else if (1048576L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&r:A\u0016q\u0003K#}\tx\u0000p");
      } else if (524288L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e2~\u0001R1G\u000bi=U\u000bu1R ~\u0012H8M");
      } else if (262144L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */(" r:A\u0016q\u0003}\tx:G\ru\u0015q");
      } else if (131072L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("g2~\u0001R1G=M8~\u0001R1~\u0006D7U");
      } else if (65536L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"r:A\u0016q\u0003K+{:R\fx\tK-}\u0011K1q\u0016`");
      } else if (64L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cG\u000bs1B;M;S\u000bg=M8~\u0015R\u000bq=B T&D");
      } else if (32L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0003K0g\u0000K6|\u0004d\u0000K$z\u0006|\nf");
      } else if (16L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k2~\u0012H8M1E");
      } else if (8L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */(".r:\\\f`:@\u0000g\u0011K#}\tx");
      } else if (4L == i) {
         return sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("m2H8M\u000br<@$D");
      } else if (2L == i) {
         return sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("(r\fx\tK0g\u0000K7q\u0006`");
      } else {
         return 1L == i
            ? sprvmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("o2~\u001aN\u000bg=M8~\u001cH ~\u0000D'U")
            : sprwtz.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u000b\u007f\u000b{\u0012zEQ\u0016R\fx\tG\u0011m\tq#x\u0004s\u00164\u0013u\ta\u0000:");
      }
   }
}
