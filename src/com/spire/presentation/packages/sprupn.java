package com.spire.presentation.packages;

@sprtea
public final class sprupn {
   public static final int spr_u2020_ = 4;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 0;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("w<W6");
         case 1:
            return sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015T+T/M.");
         case 2:
            return spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eP=P>L>");
         case 3:
            return sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("|5V,");
         default:
            return spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006W8W<N=\u0019\u0000Z!P#M\u0000Q2I:W4u6O6UsO2U&\\}");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("t/T%");
         case 1:
            return spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006W8W<N=");
         case 2:
            return sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rS.S-O-");
         case 3:
            return spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f&U?");
         default:
            return sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015T+T/M.\u001a\u0013Y2S0N\u0013R!J)T'v%L%V`L!V5_n");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 1;
      int l1 = 1 << 3 ^ 4;
      int i2 = (2 ^ 5) << 4 ^ 2 << 1;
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
      aint[3] = 3;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("w<W6").equals(s)) {
         return 0;
      } else if (sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015T+T/M.").equals(s)) {
         return 1;
      } else if (spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eP=P>L>").equals(s)) {
         return 2;
      } else if (sprlxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("|5V,").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(spraqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("l=R=V$Wsj0K:I'j;X#P=^\u001f\\%\\?\u0019=X>\\}"));
      }
   }
}
