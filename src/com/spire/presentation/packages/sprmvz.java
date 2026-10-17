package com.spire.presentation.packages;

public final class sprmvz {
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("zOUUTN");
         case 1:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("0c\u000fe\u0014l");
         case 2:
            return sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("iA^E");
         default:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0013i\u0013m\nl]J\u0012p\u0014x\u0012l\tc\u0011P\u0018n\u001cv\u0014m\u0013\"\u000bc\u0011w\u0018,");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("zOUUTN").equals(s)) {
         return 0;
      } else if (sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("0c\u000fe\u0014l").equals(s)) {
         return 1;
      } else if (sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("iA^E").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("(l\u0016l\u0012u\u0013\"5m\u000fk\u0007m\u0013v\u001cn/g\u0011c\tk\u0012l]l\u001co\u0018,")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("zOUUTN");
         case 1:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("0c\u000fe\u0014l");
         case 2:
            return sprpvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("iA^E");
         default:
            return sprosq.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0013i\u0013m\nl]J\u0012p\u0014x\u0012l\tc\u0011P\u0018n\u001cv\u0014m\u0013\"\u000bc\u0011w\u0018,");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 4;
      int l1 = (2 ^ 5) << 3 ^ 2;
      int i2 = 4 << 4 ^ 1;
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
