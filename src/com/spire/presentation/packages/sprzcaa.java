package com.spire.presentation.packages;

@sprtea
public final class sprzcaa {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 3;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 0;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 1 << 1;
      int l1 = (2 ^ 5) << 3 ^ 3;
      int i2 = 2 << 3 ^ 5;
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

            return sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("e-H&B7\f?\f\u0007I%M6@7");
         case 1:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("<%\u0003#\u0018*");
         default:
            return sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("y-G-C4Bcx\"N\u0011I/M7E5I\u0017C\u0013C0E7E,BcZ\"@6Im");
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("8*\u0015!\u001f0Q8Q\u0000\u0014\"\u00101\u001d0");
         case 1:
            return sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\"^$E-");
         default:
            return sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "$*\u001a*\u001e3\u001fd%%\u0013\u0016\u0014(\u00100\u00182\u0014\u0010\u001e\u0014\u001e7\u00180\u0018+\u001fd\u0007%\u001d1\u0014j"
            );
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Indent".equals(s)) {
         return 0;
      } else if (sprouaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\"^$E-").equals(s)) {
         return 1;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(
            sprzbs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001f/\u001f+\u0006*Q\u0010\u0010&#!\u001d%\u0005-\u0007!%+!+\u0002-\u0005-\u001e*Q*\u0010)\u0014j")
         );
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 0;
      return aint;
   }
}
