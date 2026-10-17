package com.spire.presentation.packages;

public final class sprgyz {
   public static final int spr_u201C_ = 5;
   public static final int spr_u2018_ = 1;
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 6;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[6];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      aint[5] = 5;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = 3 << 3 ^ 2 ^ 5;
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
      if (sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0004\u0019\u0014\u001e\u0010").equals(s)) {
         return 0;
      } else if (sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("fbttMuPh").equals(s)) {
         return 1;
      } else if (sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u001a\u0002\u0010").equals(s)) {
         return 2;
      } else if (sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("OKkftPoKv").equals(s)) {
         return 3;
      } else if (sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0004\u0007\u0003\u0000\u000b\u001d").equals(s)) {
         return 4;
      } else if (sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("muHrJ~").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(
            sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u001b\u0007\u001b\u0003\u0002\u0002U;\u0007\r\u0005!\u001a\b\u0010L\u001b\r\u0018\t[")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("wjQzV~");
         case 1:
            return sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\f<\u001a\u0005\u001b\u0018\u0006");
         case 2:
            return sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("jtJ~");
         case 3:
            return sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0003\u0005.\u001a\u0018\u0001\u0003\u0018");
         case 4:
            return sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("OLiKnCs");
         case 5:
            return sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u001b\u0000\u001c\u0002\u0010");
         default:
            return sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("NJpJtSu\u0004LVzTVK\u007fA;RzHnA5");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0004\u0019\u0014\u001e\u0010");
         case 1:
            return sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("fbttMuPh");
         case 2:
            return sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u001a\u0002\u0010");
         case 3:
            return sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("OKkftPoKv");
         case 4:
            return sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0004\u0007\u0003\u0000\u000b\u001d");
         case 5:
            return sprskea.spr_u2156__u201C_/* $VF was: spr⅖“ */("muHrJ~");
         default:
            return sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u0002\u001e\u0002\u001a\u001b\u001bL\"\u001e\u0014\u001c8\u0003\u0011\tU\u001a\u0014\u0000\u0000\t[");
      }
   }
}
