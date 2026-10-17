package com.spire.presentation.packages;

@sprtea
public final class sprvwz {
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 1;
      int l1 = (2 ^ 5) << 4 ^ 3 << 1;
      int i2 = (3 ^ 5) << 3 ^ 3;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 0;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u00145\u0007(\u0002").equals(s)) {
         return 0;
      } else if (sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a;37\"3").equals(s)) {
         return 1;
      } else if (sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u001c#\u0010").equals(s)) {
         return 2;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00020<08)9~\u0004*%1<;\u0016,%1 \t>:#6w0632p"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u00145\u0007(\u0002g\tg1\"\u0013&\u0000+\u0001");
         case 1:
            return sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a;37\"3");
         case 2:
            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u001c#\u0010");
         default:
            return sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b9591 0w\r#,852\u001f%,8)\u000073*?~!?;+2p");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u00145\u0007(\u0002g\tg1\"\u0013&\u0000+\u0001");
         case 1:
            return sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a;37\"3");
         case 2:
            return sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u001c#\u0010");
         default:
            return sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b9591 0w\r#,852\u001f%,8)\u000073*?~!?;+2p");
      }
   }
}
