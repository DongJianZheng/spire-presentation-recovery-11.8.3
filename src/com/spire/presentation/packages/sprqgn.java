package com.spire.presentation.packages;

@sprtea
public final class sprqgn {
   public static final int spr_u2020_ = 3;
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0001'\u000b");
         case 1:
            return sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("ye|");
         case 2:
            return spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u001c");
         case 3:
            return sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("`dj");
         default:
            return spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0007%\u0007!\u001e I\u0002\u0006)\u0000-\b\"*!\u0007$\u001c \n:\u0000!\u0007n\u001f/\u0005;\f`");
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("ewe}");
         case 1:
            return spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f'\n");
         case 2:
            return sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("dj");
         case 3:
            return spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016&\u001c");
         default:
            return sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("mESEW\\V\u000btD_B[JThWER^VHLBWE\u0018]YGMN\u0016");
      }
   }

   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0001'\u000b").equals(s)) {
         return 0;
      } else if (sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("ye|").equals(s)) {
         return 1;
      } else if (spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u001c").equals(s)) {
         return 2;
      } else if (sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("`dj").equals(s)) {
         return 3;
      } else {
         throw new IllegalArgumentException(
            spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("< \u0002 \u00069\u0007n%!\u000e'\n/\u0005\r\u0006 \u0003;\u0007-\u001d'\u0006 I \b#\f`")
         );
      }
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
}
