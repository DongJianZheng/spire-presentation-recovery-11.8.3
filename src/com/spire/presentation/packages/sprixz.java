package com.spire.presentation.packages;

@sprtea
public final class sprixz {
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 2;
   public static final int spr_u2031_ = 0;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("._\bO\u000fK");
         case 2:
            return sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002*\" ");
         default:
            return sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("(@\u0016@\u0012Y\u0013\u000e)K\u0005Z?A\u0005y\u000fO\rc\u0012J\u0018\u000e\u000bO\u0011[\u0018\u0000");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2;
      int l1 = 2 << 3 ^ 1;
      int i2 = 2 << 3;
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
      if (sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f49$> ").equals(s)) {
         return 0;
      } else if (sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("3A\u0013K").equals(s)) {
         return 2;
      } else {
         throw new IllegalArgumentException(sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\".\"*;+l\u0011)=8\u0007#=\u001b7-5\u0001*( l+-()k"));
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("._\bO\u000fK");
         case 2:
            return sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002*\" ");
         default:
            return sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("(@\u0016@\u0012Y\u0013\u000e)K\u0005Z?A\u0005y\u000fO\rc\u0012J\u0018\u000e\u000bO\u0011[\u0018\u0000");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[2];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 2;
      return aint;
   }
}
