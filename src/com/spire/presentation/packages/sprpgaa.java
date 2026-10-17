package com.spire.presentation.packages;

@sprtea
public final class sprpgaa {
   public static final int spr_u201C_ = 0;
   public static final int spr_u2018_ = 6;
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 3;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("([\u001dA");
         case 1:
            return sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0002q\fr");
         case 2:
            return sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u001eG\u001a]");
         case 3:
            return sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */(")y\u000es\u001f}\u0019u\u001by");
         case 4:
            return sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("$A\rK\u001b@");
         case 5:
            return sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u007f\u001fu\u001dh");
         default:
            return sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0007E\u0007A\u001e@Ih\u0006@\u001dh\bC\u0000B\u0010\u000e\u001fO\u0005[\f\u0000");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */(",i\u0019s");
         case 1:
            return sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0006C\b@");
         case 2:
            return sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u001au\u001eo");
         case 3:
            return sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("-K\nA\u001bO\u001dG\u001fK");
         case 4:
            return sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */(" s\ty\u001fr");
         case 5:
            return sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */(":M\u001bG\u0019Z");
         default:
            return sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0003w\u0003s\u001arMZ\u0002r\u0019Z\fq\u0004p\u0014<\u001b}\u0001i\b2");
      }
   }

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

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("([\u001dA").equals(s)) {
         return 0;
      } else if (sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0002q\fr").equals(s)) {
         return 1;
      } else if (sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u001eG\u001a]").equals(s)) {
         return 2;
      } else if (sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */(")y\u000es\u001f}\u0019u\u001by").equals(s)) {
         return 3;
      } else if (sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("$A\rK\u001b@").equals(s)) {
         return 4;
      } else if (sprneca.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u007f\u001fu\u001dh").equals(s)) {
         return 5;
      } else {
         throw new IllegalArgumentException(sprmsba.spr_u2156__u201C_/* $VF was: spr⅖“ */("<@\u0002@\u0006Y\u0007\u000e/A\u0007Z/O\u0004G\u0005WI@\bC\f\u0000"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      i1 = k;
      byte b0 = 1;

      while (i1 >= 0) {
         int j1 = i;
         int l = s.charAt(i);
         i--;
         achar[j1] = (char)(l ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }
}
