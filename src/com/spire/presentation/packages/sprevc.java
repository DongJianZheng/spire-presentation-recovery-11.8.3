package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprevc {
   public Object spr_u201D_;
   public short spr_u2031_;

   public sprevc(short i, Object object) {
      if (!spr_u2509__uFE3B_/* $VF was: spr┉︻ */((short)i, object)) {
         throw new IllegalArgumentException(sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */(" &b%r1t  tn'':h '5itn:t f:d1';ats<btd;u&b7sts-w1"));
      }

      this.spr_u2031_ = (short)i;
      this.spr_u201D_ = object;
   }

   public short spr_u233B__uFE3B_/* $VF was: spr⌻︻ */() {
      return this.spr_u2031_;
   }

   public static boolean spr_u2509__uFE3B_/* $VF was: spr┉︻ */(short i, Object object) {
      switch (i) {
         case 1:

            return object instanceof sprntc;
         default:
            throw new IllegalArgumentException(sprnuia.spr_u2156__u201C_/* $VF was: spr⅖“ */("0DcVcBdcnGr\u00107^d\u0017vY7ByDbGgXeCrS7Av[bR"));
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = 1 << 3;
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

   public sprntc spr_u2103__uFE34_/* $VF was: spr℃︴ */() {
      if (!spr_u2509__uFE3B_/* $VF was: spr┉︻ */((short)1, this.spr_u201D_)) {
         throw new IllegalStateException(sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("su1v!b'ss'=tti;stf:'\u001bD\u0007W\u0007s5s!t\u0006b%r1t "));
      } else {
         return (sprntc)this.spr_u201D_;
      }
   }

   public void spr_u251C__u2023_/* $VF was: spr├‣ */(OutputStream outputstream) throws IOException {
      sprzsc.spr_u2159__u2023_/* $VF was: spr⅙‣ */(this.spr_u2031_, outputstream);
      switch (this.spr_u2031_) {
         case 1:

            ((sprntc)this.spr_u201D_).spr_u251C__u2023_/* $VF was: spr├‣ */(outputstream);
            return;
         default:
            throw new spryad((short)80);
      }
   }

   public static sprevc spr_u2592__uFE34_/* $VF was: spr▒︴ */(InputStream inputstream) throws IOException {
      short short1;
      switch (short1 = sprzsc.spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream)) {
         case 1:

            sprntc sprntc = com.spire.presentation.packages.sprntc.spr_u2592__uFE34_/* $VF was: spr▒︴ */(inputstream);
            return new sprevc(short1, sprntc);
         default:
            throw new spryad((short)50);
      }
   }

   public Object spr_u2030__uFE3B_/* $VF was: spr‰︻ */() {
      return this.spr_u201D_;
   }
}
