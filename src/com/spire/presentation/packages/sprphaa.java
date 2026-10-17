package com.spire.presentation.packages;

public final class sprphaa {
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 5;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HFD[cHm");
         case 1:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(",(\u0015\u000e\r!\u0017 \f");
         case 2:
            return sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HLqygNc");
         case 3:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0014(\f\u001d\u0003*\u0007");
         case 4:
            return sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("IMbYgNc");
         default:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("7#\t#\r:\fm1(\u00019\u000b\"\f\u000f\u0010(\u0003&64\u0012(B;\u0003!\u0017(L");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3;
      int k1 = 5 << 4 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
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

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HFD[cHm");
         case 1:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(",(\u0015\u000e\r!\u0017 \f");
         case 2:
            return sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HLqygNc");
         case 3:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0014(\f\u001d\u0003*\u0007");
         case 4:
            return sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("IMbYgNc");
         default:
            return sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("7#\t#\r:\fm1(\u00019\u000b\"\f\u000f\u0010(\u0003&64\u0012(B;\u0003!\u0017(L");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      aint[4] = 4;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HFD[cHm").equals(s)) {
         return 0;
      } else if (sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(",(\u0015\u000e\r!\u0017 \f").equals(s)) {
         return 1;
      } else if (sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("HLqygNc").equals(s)) {
         return 2;
      } else if (sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0014(\f\u001d\u0003*\u0007").equals(s)) {
         return 3;
      } else if (sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("IMbYgNc").equals(s)) {
         return 4;
      } else {
         throw new IllegalArgumentException(
            sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\f&\f\"\u0015#B\u001e\u0007.\u0016$\r# ?\u0007,\t\u0019\u001b=\u0007m\f,\u000f(L")
         );
      }
   }
}
