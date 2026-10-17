package com.spire.presentation.packages;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class sprqzx {
   public static final int spr_u2021_ = 32;
   public static final int spr_u2022_ = 8;
   public static final int spr_u00AE_ = 256;
   public static final int spr_u00A9_ = 15360;
   public static final int spr_u2019_ = 64;
   public static final int spr_u00B6_ = 1;
   public static final int spr_u201C_ = 12;
   public static final int spr_u2018_ = 16;
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 128;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 49152;
   public static final int spr_u2031_ = 512;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      return new int[]{1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 15360, 49152};
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";?8\u000f\u0016\u0004").equals(s)) {
         return 1;
      } else if (spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("3p8[\u0010C\u0018L").equals(s)) {
         return 2;
      } else if (sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("#%5\u0014\u0004\u001f\u0012\u0016\t\u0014\u0005").equals(s)) {
         return 4;
      } else if (spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5p$A\u0004\\\u0014K.\u001e").equals(s)) {
         return 8;
      } else if (sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("??)\b\u001b\u0004\u0015\u0017").equals(s)) {
         return 16;
      } else if (spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7p7J\u0019F\u001f[").equals(s)) {
         return 32;
      } else if (sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=?/\u000e\u000f\u0013\u001f\u0004%R").equals(s)) {
         return 64;
      } else if (spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9p:Z\u001cF").equals(s)) {
         return 128;
      } else if (sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("3?/\u000e\u000f\u0013\u001f\u0004%S").equals(s)) {
         return 256;
      } else if (spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";p4B\u0013@\u0002\\").equals(s)) {
         return 512;
      } else if (sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\n?C?\b\u0014").equals(s)) {
         return 15360;
      } else if (spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":p$A\u0004\\\u0014K.\u001b").equals(s)) {
         return 49152;
      } else {
         throw new IllegalArgumentException(
            sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000e\u0011\u000e\u0015\u0017\u0014@9&)\u0014\u0003\f\u001f&\u0016\u0001\u001d\u0013Z\u000e\u001b\r\u001fN")
         );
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

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 5;
      int l1 = 4 << 4 ^ 5 << 1;
      int i2 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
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

   public static Set<String> spr_u00A7__u2503_/* $VF was: spr§┃ */(int i) {
      Set set = new HashSet();
      if ((1 & i) == 1) {
         set.add(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("0p3@\u001dK"));
      }

      if ((2 & i) == 2) {
         set.add(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("8?3\u0014\u001b\f\u0013\u0003"));
      }

      if ((4 & i) == 4) {
         set.add(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("l.z\u001fK\u0014]\u001dF\u001fJ"));
      }

      if ((8 & i) == 8) {
         set.add(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */(">?/\u000e\u000f\u0013\u001f\u0004%Q"));
      }

      if ((16 & i) == 16) {
         set.add(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("4p\"G\u0010K\u001eX"));
      }

      if ((32 & i) == 32) {
         set.add(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("<?<\u0005\u0012\t\u0014\u0014"));
      }

      if ((64 & i) == 64) {
         set.add(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6p$A\u0004\\\u0014K.\u001d"));
      }

      if ((128 & i) == 128) {
         set.add(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("2?1\u0015\u0017\t"));
      }

      if ((256 & i) == 256) {
         set.add(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("8p$A\u0004\\\u0014K.\u001c"));
      }

      if ((512 & i) == 512) {
         set.add(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("0??\r\u0018\u000f\t\u0013"));
      }

      if ((15360 & i) == 15360) {
         set.add(spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0001pHp\u0003["));
      }

      if ((49152 & i) == 49152) {
         set.add(sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("1?/\u000e\u000f\u0013\u001f\u0004%T"));
      }

      return set;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 1:

            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("n3@\u001dK");
         case 2:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"3\u0014\u001b\f\u0013\u0003");
         case 4:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2z\u001fK\u0014]\u001dF\u001fJ");
         case 8:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */(">5\u0014\u0015\t\u0005\u001eQ");
         case 16:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\"G\u0010K\u001eX");
         case 32:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("&<\u0005\u0012\t\u0014\u0014");
         case 64:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6z\u001fZ\u0002J\u0015\u001d");
         case 128:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("(1\u0015\u0017\t");
         case 256:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("8z\u001fZ\u0002J\u0015\u001c");
         case 512:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("*?\r\u0018\u000f\t\u0013");
         case 15360:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0001\u0016\u0003[");
         case 49152:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("15\u0014\u0015\t\u0005\u001eT");
         default:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u001fD\u001f@\u0006AQl7|\u0005V\u001dJ7C\u0010H\u0002\u000f\u0007N\u001dZ\u0014\u0001");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 1:

            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";?8\u000f\u0016\u0004");
         case 2:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("3p8[\u0010C\u0018L");
         case 4:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("#%5\u0014\u0004\u001f\u0012\u0016\t\u0014\u0005");
         case 8:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("5p$A\u0004\\\u0014K.\u001e");
         case 16:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("??)\b\u001b\u0004\u0015\u0017");
         case 32:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7p7J\u0019F\u001f[");
         case 64:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("=?/\u000e\u000f\u0013\u001f\u0004%R");
         case 128:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9p:Z\u001cF");
         case 256:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("3?/\u000e\u000f\u0013\u001f\u0004%S");
         case 512:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(";p4B\u0013@\u0002\\");
         case 15360:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\n?C?\b\u0014");
         case 49152:
            return spruaz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":p$A\u0004\\\u0014K.\u001b");
         default:
            return sprggp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "5\u0014\u000b\u0014\u000f\r\u000eZ#<3\u000e\u0019\u0016\u0005<\f\u001b\u0007\t@\f\u0001\u0016\u0015\u001fN"
            );
      }
   }
}
