package com.spire.presentation.packages;

@sprtea
public final class sprsmaa {
   public static final int spr_u2020_ = 0;
   public static final int spr_u2026_ = 4;
   public static final int spr_u203C_ = -1;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = -1;

   public static String spr_u2243_/* $VF was: spr≃ */(int i) {
      switch (i) {
         case -1:

            return sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#L\u0003FM_Mv\u0003G\bE\u0004M\bG");
         case 0:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"p\u0013v\u0012w\u0018u\u0005V\u0004u\u0014w\u0002f\u0003l\u0001q");
         case 1:
            return sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0003G\bQ\"U\bQ");
         default:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$k\u001ak\u001er\u001f%<d\u0005m=l\u001cl\u0005I\u001ef\u0010q\u0018j\u001f%\u0007d\u001dp\u0014+");
      }
   }

   public static int[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      int[] aint = new int[4];
      boolean flag = true;
      aint[0] = -1;
      aint[1] = 0;
      aint[2] = 1;
      aint[3] = -1;
      return aint;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3;
      int l1 = 4 << 3;
      int i2 = 4 << 4 ^ 2 << 2 ^ 3;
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
      if (sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("#L\u0003F").equals(s)) {
         return -1;
      } else if (sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"p\u0013v\u0012w\u0018u\u0005V\u0004u\u0014w\u0002f\u0003l\u0001q").equals(s)) {
         return 0;
      } else if (sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0003G\bQ\"U\bQ").equals(s)) {
         return 1;
      } else if (sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001fa\u0014c\u0018k\u0014a").equals(s)) {
         return -1;
      } else {
         throw new IllegalArgumentException(
            sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0003H\u0003L\u001aMMn\fW\u0005o\u0004N\u0004W!L\u000eB\u0019J\u0002MMM\fN\b\r")
         );
      }
   }

   public static String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      switch (i) {
         case -1:

            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("?j\u001f`QyQP\u001fa\u0014c\u0018k\u0014a");
         case 0:
            return sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */(">V\u000fP\u000eQ\u0004S\u0019p\u0018S\bQ\u001e@\u001fJ\u001dW");
         case 1:
            return sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u001fa\u0014w>s\u0014w");
         default:
            return sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("8M\u0006M\u0002T\u0003\u0003 B\u0019K!J\u0000J\u0019o\u0002@\fW\u0004L\u0003\u0003\u001bB\u0001V\b\r");
      }
   }
}
