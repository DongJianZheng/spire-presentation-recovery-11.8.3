package com.spire.presentation.packages;

@sprtea
public final class sprzkaa {
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = -1;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4;
      int l1 = 2 << 3 ^ 3;
      int i2 = 1 << 3;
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
         case -1:

            return sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */(" e\"a1l0");
         case 0:
            return spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("/_=Y(T2N+T$C(F0T>G3H7");
         case 1:
            return sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("a(l+w;i*l-n!");
         case 2:
            return spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("B;E3Y9");
         default:
            return sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\nK\nO\u0013NDt\u0001X\u0010f\bO\u0013c\u000bN\u0010E\u001cTDV\u0005L\u0011EJ");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = 0;
      aint[2] = 1;
      aint[3] = 2;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("8N:J)G(").equals(s)) {
         return -1;
      } else if (sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("7t%r0\u007f*e3\u007f<h0m(\u007f&l+c/").equals(s)) {
         return 0;
      } else if (spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("J0G3\\#B2G5E9").equals(s)) {
         return 1;
      } else if (sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("i#n+r!").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(
            spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */(")e\u0017e\u0013|\u0012+(n\u0004\u007f:g\u0013|?d\u0012\u007f\u0019s\b+\u0012j\u0011nR")
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -1:

            return sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */(" e\"a1l0");
         case 0:
            return spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("/_=Y(T2N+T$C(F0T>G3H7");
         case 1:
            return sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("a(l+w;i*l-n!");
         case 2:
            return spriai.spr_u2156__u201C_/* $VF was: spr⅖“ */("B;E3Y9");
         default:
            return sprern.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\nK\nO\u0013NDt\u0001X\u0010f\bO\u0013c\u000bN\u0010E\u001cTDV\u0005L\u0011EJ");
      }
   }
}
