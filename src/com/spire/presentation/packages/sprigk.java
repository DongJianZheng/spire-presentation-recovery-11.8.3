package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprigk {
   private final sprjj spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 1 << 1;
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 3 << 3 ^ 2 ^ 5;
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

   public sprdgk spr_u2542__u2013_/* $VF was: spr╂– */(byte[] abyte) throws sprvgk {
      try {
         OutputStream outputstream = this.spr_u2031_.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(abyte);
         outputstream.close();
         return new sprdgk(new sprdim(this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */(), this.spr_u2031_.spr_u2525_/* $VF was: spr┥ */()));
      } catch (Exception exception) {
         throw new sprvgk(
            new StringBuilder()
               .insert(0, sprdfp.spr_u2156__u201C_/* $VF was: spr⅖“ */("F]RQ_V\u0013G\\\u0013QFZ_W\u0013~V@@RTVz^CAZ]G\t\u0013"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprigk(sprjj sprjj) {
      this.spr_u2031_ = sprjj;
   }
}
