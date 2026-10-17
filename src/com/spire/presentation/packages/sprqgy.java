package com.spire.presentation.packages;

import com.spire.presentation.pdf.security.PdfSecurity;

@sprtea
public final class sprqgy {
   public static final int spr_u2019_ = 8;
   public static final int spr_u00B6_ = 8;
   public static final int spr_u201C_ = 5;
   public static final int spr_u2018_ = 4;
   public static final int spr_u2020_ = 2;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 7;
   public static final int spr_u201D_ = 6;
   public static final int spr_u2031_ = 0;

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return "Title";
         case 1:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("D b6");
         case 2:
            return "Notes";
         case 3:
         default:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ah$h q!&\u001bc7r\u001b\u007f?c\nh:kop.j:ca");
         case 4:
            return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0013\u001f\u0002\u0005");
         case 5:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fc!r*t\u0010D b6");
         case 6:
            return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0012\t\u0003\u0002\u00058#\u000e\u0003\u000b\u0012");
         case 7:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007g#`\u0010D b6");
         case 8:
            return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0002\u0006\u0005\u0013\u0012\u0015(%\u0018\u0003\u000e");
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2;
      int k1 = (2 ^ 5) << 4 ^ 3;
      int l1 = 4 << 4 ^ (2 ^ 5) << 1;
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
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 4;
      aint[4] = 5;
      aint[5] = 6;
      aint[6] = 7;
      aint[7] = 8;
      return aint;
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if ("Title".equals(s)) {
         return 0;
      } else if (PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0018\u0003\u000e").equals(s)) {
         return 1;
      } else if ("Notes".equals(s)) {
         return 2;
      } else if (sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000r'c=").equals(s)) {
         return 4;
      } else if (PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0002\u0019\u0013\u0012\u0015(%\u0018\u0003\u000e").equals(s)) {
         return 5;
      } else if (sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("E*h;c=Y\u001bo;j*").equals(s)) {
         return 6;
      } else if (PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u0006\u001b\u0001(%\u0018\u0003\u000e").equals(s)) {
         return 7;
      } else if (sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("W:g=r*t\u0010D b6").equals(s)) {
         return 8;
      } else {
         throw new IllegalArgumentException(
            PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "2\u0019\f\u0019\b\u0000\tW3\u0012\u001f\u00033\u000e\u0017\u0012\"\u0019\u0012\u001aG\u0019\u0006\u001a\u0002Y"
            )
         );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return "Title";
         case 1:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("D b6");
         case 2:
            return "Notes";
         case 3:
         default:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ah$h q!&\u001bc7r\u001b\u007f?c\nh:kop.j:ca");
         case 4:
            return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u0013\u001f\u0002\u0005");
         case 5:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("E*h;c=D b6");
         case 6:
            return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0002\u0019\u0013\u0012\u0015#\u000e\u0003\u000b\u0012");
         case 7:
            return sprpdp.spr_u2156__u201C_/* $VF was: spr⅖“ */("N.j)D b6");
         case 8:
            return PdfSecurity.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0012\u0016\u0015\u0003\u0002\u0005%\u0018\u0003\u000e");
      }
   }
}
