package com.spire.presentation.packages;

@sprtea
public class sprejy {
   public static void spr_u00A9__u258F_/* $VF was: spr©▏ */(sprybt sprybt, sprtxx sprtxx) {
      if (sprybt == null) {
         throw new IllegalStateException();
      }

      if (sprtxx == null) {
         throw new IllegalStateException();
      }

      spruhy a = new spruhy();
      sprtxx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
      sprybt sprybtx;
      if (sprybt.spr_u2328__u2553_/* $VF was: spr⌨╓ */() != sprryq.spr_u2031_) {
         sprybtx = sprybt;
         a.spr_u2545__u2556_/* $VF was: spr╅╖ */(true);
         a.spr_u251D__u2556_/* $VF was: spr┝╖ */(spr_u2476__u258F_/* $VF was: spr⑶▏ */(sprybt.spr_u2328__u2553_/* $VF was: spr⌨╓ */().spr_u2540_/* $VF was: spr╀ */()));
      } else {
         a.spr_u2545__u2556_/* $VF was: spr╅╖ */(false);
         a.spr_u251D__u2556_/* $VF was: spr┝╖ */(0L);
         sprybtx = sprybt;
      }

      spruhy spruhyx;
      if (sprybtx.spr_u2541__u2554_/* $VF was: spr╁╔ */() != null && sprybt.spr_u2541__u2554_/* $VF was: spr╁╔ */().spr_u2513__u2553_/* $VF was: spr┓╓ */().length > 0) {
         spruhyx = a;
         a.spr_u21A0__u2556_/* $VF was: spr↠╖ */(true);
      } else {
         spruhyx = a;
         a.spr_u21A0__u2556_/* $VF was: spr↠╖ */(false);
      }

      spruhyx.spr_u2553__u2556_/* $VF was: spr╓╖ */(0L);
      a.spr_u224C__u2556_/* $VF was: spr≌╖ */(0L);
   }

   public static void spr_u2581__u258E_/* $VF was: spr▁▎ */(sprybt sprybt, sprtxx sprtxx) {
      sprlby a = new sprlby();
      sprtxx.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
      if (sprybt != null && sprybt.spr_u2541__u2554_/* $VF was: spr╁╔ */() != null && sprybt.spr_u2541__u2554_/* $VF was: spr╁╔ */().spr_u2513__u2553_/* $VF was: spr┓╓ */().length != 0) {
         if (sprtxx == null) {
            throw new IllegalStateException();
         }

         String[] ax;
         int i = (ax = sprybt.spr_u2541__u2554_/* $VF was: spr╁╔ */().spr_u2513__u2553_/* $VF was: spr┓╓ */()).length;

         int axx;
         for (int k = axx = 0; k < i; k = axx) {
            String s = ax[axx];
            sprwxx sprwxx = new sprwxx(s);
            axx++;
            a.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(sprwxx);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 3;
      int k1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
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


    private static  long spr_u2476__u258F_(byte additiveType) {
        switch (additiveType) {
            case 1: {
                return 0L;
            }
            case 2: {
                return 1L;
            }
        }
        return 0L;
    }
}
