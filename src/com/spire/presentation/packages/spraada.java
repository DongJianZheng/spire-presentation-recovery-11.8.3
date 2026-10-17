package com.spire.presentation.packages;

public final class spraada {
   @sprwqa(spr_u2022__u201C_ = false)
   public static int spr_u25A1__u215A_/* $VF was: spr□⅚ */(String s, int i, sprcta sprcta) {
      long j;
      if ((j = sprhjha.spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, sprcta)) > 65535L) {
         throw new sprskia(sprsvh.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u0007\u0019\u0013\u0010F\u0001\t\u001aF\u0019\u0007\u0007\u0001\u0010H"));
      } else {
         return (int)(j & 4294967295L);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 5;
      int l1 = 4 << 4 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      byte b0 = 5;
      int j1 = l;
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

   @sprwqa(spr_u2022__u201C_ = false)
   public static boolean spr_u232C__u215B_/* $VF was: spr⌬⅛ */(String s, int i, sprcta sprcta, int[] aint) {
      long j = 0L;
      aint[0] = 0;
      long[] along1 = new long[1];
      boolean flag1 = true;
      along1[0] = j;
      long[] along = along1;
      boolean flag = !sprhjha.spr_u222F__u215A_/* $VF was: spr∯⅚ */(s, i, sprcta, along);
      j = along[0];
      if (flag) {
         return false;
      }

      if ((j & 4294967295L) > 65535L) {
         return false;
      }

      aint[0] = (int)(j & 4294967295L);
      return true;
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static int spr_u251E__u2512_/* $VF was: spr┞┒ */(String s) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 111, null);
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static int spr_u215F__u2159_/* $VF was: spr⅟⅙ */(String s, int i) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, i, null);
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static boolean spr_u258E__u215A_/* $VF was: spr▎⅚ */(String s, int[] aint) {
      return spr_u232C__u215B_/* $VF was: spr⌬⅛ */(s, 7, null, aint);
   }

   @sprwqa(spr_u2022__u201C_ = false)
   public static int spr_u258C__u215A_/* $VF was: spr▌⅚ */(String s, sprcta sprcta) {
      return spr_u25A1__u215A_/* $VF was: spr□⅚ */(s, 7, sprcta);
   }
}
