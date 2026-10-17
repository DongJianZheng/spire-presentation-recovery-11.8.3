package com.spire.presentation.packages;

public final class sprhzz {
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2 ^ 5;
      int k1 = (2 ^ 5) << 3 ^ 4;
      int l1 = 3 << 3 ^ 2 ^ 5;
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

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 3;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */("f'Q>N/[\u000bL*m(q+A:K!L");
         case 3:
            return sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u000ep\u0017o\u0006z\"m\u0003L\u0001G\b`\u0012n\u0002m\u0013");
         default:
            return sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bL%L!U \u0002\u000bL*L!V+r!Q'V'M \u00028C\"W+\f");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("#j\u0014s\u000bb\u001eF\tg(e4f\u0004w\u000el\t");
         case 3:
            return sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nK=R\"C7g F\u0001D\nM-W#G V");
         default:
            return sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\th\tl\u0010mGF\tg\tl\u0013f7l\u0014j\u0013j\bmGu\u0006o\u0012fI");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */("f'Q>N/[\u000bL*m(q+A:K!L").equals(s)) {
         return 0;
      } else if (sproxfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u000ep\u0017o\u0006z\"m\u0003L\u0001G\b`\u0012n\u0002m\u0013").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */("w I M9Lng F M:G\u001eM=K:K!LnL/O+\f"));
      }
   }
}
