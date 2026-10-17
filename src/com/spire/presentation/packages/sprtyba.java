package com.spire.presentation.packages;

import com.spire.presentation.ISlideComponent;

public class sprtyba {
   private spralq spr_u2031_ = new spralq();

   public ISlideComponent spr_u2518__u2155_/* $VF was: spr┘⅕ */(String s) {
      return (ISlideComponent)this.spr_u2031_.get(s);
   }

   public void spr_u2542__u2154_/* $VF was: spr╂⅔ */(String s, ISlideComponent islidecomponent) {
      if (s != null && !"".equals(s)) {
         this.spr_u2031_.put(s, islidecomponent);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 2;
      int k1 = 4 << 4 ^ 5;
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
}
