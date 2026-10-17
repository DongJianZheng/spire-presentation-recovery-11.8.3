package com.spire.presentation.packages;

public final class sprplaa {
   public static final int spr_u00A9_ = 6;
   public static final int spr_u2019_ = 4;
   public static final int spr_u00B6_ = 2;
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 7;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 9;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[9];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      aint[6] = 6;
      aint[7] = 7;
      aint[8] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002|=z&s").equals(s)) {
         return 0;
      } else if (sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00182/6").equals(s)) {
         return 1;
      } else if (sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fr#h\"s").equals(s)) {
         return 2;
      } else if (sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010 2:2+'-!").equals(s)) {
         return 3;
      } else if (sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003x)i\u0002|=z&s\u000eo*|").equals(s)) {
         return 4;
      } else if (sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001!4 '\u00052:4!=\t!-2").equals(s)) {
         return 5;
      } else if (sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("T!s*o\u0002|=z&s\u000eo*|").equals(s)) {
         return 6;
      } else if (sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c='-!\u00052:4!=\t!-2").equals(s)) {
         return 7;
      } else if ("Default".equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001as$s j!=\u0007r=t5r!i.q\u0000o&z&sos.p*3"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00052:4!=");
         case 1:
            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f|(x");
         case 2:
            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b<$&%=h/h\u0017-5)&$'");
         case 3:
            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^'|=|,i*o");
         case 4:
            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00046.'\u00052:4!=\t!-2");
         case 5:
            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("O&z'i\u0002|=z&s\u000eo*|");
         case 6:
            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a&=-!\u00052:4!=\t!-2");
         case 7:
            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("R:i*o\u0002|=z&s\u000eo*|");
         default:
            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006&8&<?=h\u001b'!!)'=<2$\u001c::/:&s>2$&-}");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 1 << 1;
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

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002|=z&s");
         case 1:
            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00182/6");
         case 2:
            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fr#h\"soaoY*{.h#i");
         case 3:
            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010 2:2+'-!");
         case 4:
            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003x)i\u0002|=z&s\u000eo*|");
         case 5:
            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001!4 '\u00052:4!=\t!-2");
         case 6:
            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("T!s*o\u0002|=z&s\u000eo*|");
         case 7:
            return sprfpq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c='-!\u00052:4!=\t!-2");
         default:
            return sprdnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("H!v!r8soU o&g s;|#R=t(t!=9|#h*3");
      }
   }
}
