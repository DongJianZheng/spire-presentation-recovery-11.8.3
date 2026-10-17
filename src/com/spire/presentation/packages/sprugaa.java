package com.spire.presentation.packages;

public final class sprugaa {
   public static final int spr_u2020_ = 1;
   public static final int spr_u2026_ = 3;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 4;

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 3;
      return aint;
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0007+\u000b#\u0001-::");
         case 1:
            return sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(";D\tH\u0001B\u000fh\u0007[\u0006");
         case 2:
            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\"\u000e.\u0006$\b\u0005\u001a>");
         case 3:
            return sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(";D\tH\u0001B\u000fa\u0001H\f@\r");
         default:
            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001f\u0001!\u0001%\u0018$O\r\u001d+\u000b#\n$\u001b\u0019\u0007+\u000b#\u0001-9+\u001d#\u000e$\u001bj\u0019+\u0003?\nd"
            );
      }
   }

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(";D\tH\u0001B\u000fy\u0018");
         case 1:
            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0007+\u000b#\u0001-+%\u0018$");
         case 2:
            return sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\u0000M\fE\u0006K'Y\u001c");
         case 3:
            return sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0007+\u000b#\u0001-\"#\u000b.\u0003/");
         default:
            return sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */("=B\u0003B\u0007[\u0006\f/^\tH\u0001I\u0006X;D\tH\u0001B\u000fz\t^\u0001M\u0006XHZ\t@\u001dIF");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0007+\u000b#\u0001-::").equals(s)) {
         return 0;
      } else if (sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(";D\tH\u0001B\u000fh\u0007[\u0006").equals(s)) {
         return 1;
      } else if (sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("<\"\u000e.\u0006$\b\u0005\u001a>").equals(s)) {
         return 2;
      } else if (sprhfd.spr_u2156__u201C_/* $VF was: spr⅖“ */(";D\tH\u0001B\u000fa\u0001H\f@\r").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(":$\u0004$\u0000=\u0001j(8\u000e.\u0006/\u0001><\"\u000e.\u0006$\b\u001c\u000e8\u0006+\u0001>O$\u000e'\nd")
         );
      }
   }
}
