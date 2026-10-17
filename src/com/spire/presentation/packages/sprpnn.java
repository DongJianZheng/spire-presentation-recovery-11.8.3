package com.spire.presentation.packages;

@sprtea
public final class sprpnn {
   public static final int spr_u2020_ = 4;
   @sprtea
   public static final int spr_u2026_ = 2;
   @sprtea
   public static final int spr_u203C_ = 1;
   @sprtea
   public static final int spr_u201D_ = 0;
   @sprtea
   public static final int spr_u2031_ = 0;

   @sprtea
   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 2;
      aint[3] = 0;
      return aint;
   }

   @sprtea
   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case 0:

            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("~J]JGJ]@tWRU[@^@@\u0005O\u0005w@UDFIG");
         case 1:
            return sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("@zczyzcpN}lglvyp\u007ff");
         case 2:
            return "Characters";
         default:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("fKXK\\R]\u0005pIFVG@AiVSVI\u0013SRIF@\u001d");
      }
   }

   @sprtea
   public static int spr_u322B__u20E1__u222F_/* $VF was: spr㈫⃡∯ */(String s) {
      if (sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("Xb{bab{hR\u007ft}}hxhf").equals(s)) {
         return 0;
      } else if (sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\\K\\Q\\KVf[DADPQVW@").equals(s)) {
         return 1;
      } else if ("Characters".equals(s)) {
         return 2;
      } else if ("Default".equals(s)) {
         return 0;
      } else {
         throw new IllegalArgumentException(sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("X{f{bbc5Nyxfyp\u007fYhchy-{lxh;"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = 2 << 3 ^ 5;
      int j1 = 4 << 4 ^ 3 << 2 ^ 3;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 5;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   @sprtea
   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case 0:

            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("~J]JGJ]@tWRU[@^@@\u0005O\u0005w@UDFIG");
         case 1:
            return sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("@zczyzcpN}lglvyp\u007ff");
         case 2:
            return "Characters";
         default:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("fKXK\\R]\u0005pIFVG@AiVSVI\u0013SRIF@\u001d");
      }
   }
}
