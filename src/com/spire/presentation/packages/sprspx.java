package com.spire.presentation.packages;

@sprtea
public final class sprspx {
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 1;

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

            return sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{EMhJB[");
         case 1:
            return sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6t\u0000V\u0007{\u0016p\u0010");
         case 2:
            return sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("pNF}MHL[");
         case 3:
            return sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0003w&p\u0001|\u000ft\u000e");
         default:
            return sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("qAOAKXJ\u000fpJ\\[pNF{]_A\u000fRNHZA\u0001");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4;
      int l1 = 5 << 3 ^ 3;
      int i2 = 4 << 4 ^ 5 << 1;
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
      if (sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0003w=Y\u0007s\u0016").equals(s)) {
         return 0;
      } else if (sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("pNFpgJJ[A]").equals(s)) {
         return 1;
      } else if (sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6t\u0000J0|\u0005}\u0016").equals(s)) {
         return 2;
      } else if (sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{EM{kALMBEC").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("7{\t{\rb\f56p\u001aa6t\u0000A\u001be\u00075\ft\u000fpL"));
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("pNFphJB[");
         case 1:
            return sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u0003w=V\u0007{\u0016p\u0010");
         case 2:
            return sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{EM{}MHL[");
         case 3:
            return sprzcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("6t\u0000J&p\u0001|\u000ft\u000e");
         default:
            return sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("qAOAKXJ\u000fpJ\\[pNF{]_A\u000fRNHZA\u0001");
      }
   }
}
