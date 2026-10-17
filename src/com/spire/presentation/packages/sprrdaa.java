package com.spire.presentation.packages;

@sprtea
public final class sprrdaa {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 3;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("v0V:");
         case 1:
            return sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\t>\u0006\b\u000b\u000f");
         case 2:
            return sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016V\rW(");
         case 3:
            return sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0004$\u000f\u000b\u0006");
         default:
            return sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nV4V0O1\u0018\u001aT:U:V+h0K+Q0V\u007fN>T*]q");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 3;
      int l1 = 4 << 4 ^ (3 ^ 5) << 1;
      int i2 = 4 << 4 ^ 2 << 2 ^ 3;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0005\t\u000f");
         case 1:
            return sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016V\u000bY=T:");
         case 2:
            return sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\t8\b\u001d");
         case 3:
            return sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("q1{:T3");
         default:
            return sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "?\t\u0001\t\u0005\u0010\u0004G/\u000b\u000f\n\u000f\t\u001e7\u0005\u0014\u001e\u000e\u0005\tJ\u0011\u000b\u000b\u001f\u0002D"
            );
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("v0V:").equals(s)) {
         return 0;
      } else if (sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\t>\u0006\b\u000b\u000f").equals(s)) {
         return 1;
      } else if (sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016V\rW(").equals(s)) {
         return 2;
      } else if (sprxxd.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u0004$\u000f\u000b\u0006").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("m1S1W(V\u007f}3]2]1L\u000fW,L6W1\u00181Y2]q"));
      }
   }
}
