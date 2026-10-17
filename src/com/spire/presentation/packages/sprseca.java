package com.spire.presentation.packages;

import com.spire.presentation.ISlideComponent;
import java.lang.reflect.InvocationTargetException;

public class sprseca {
   public spraxba spr_u201D_;
   public sprjzba spr_u2031_;

   public void spr_u25A6__u2539_(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2031_.spr_u2020_ != sprjxba.spr_u2018_ || this.spr_u201D_.spr_u2026_ != sprwbca.spr_u2020_) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_(s, s1);
         this.spr_u2120__u2539_(sprhfrx);
      }
   }

   public void spr_u2587__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_(s, s1)) != null) {
         this.spr_u2527__u2539_(sprhfrx);
      }
   }

   public sprseca(ISlideComponent islidecomponent) {
      this.spr_u2031_ = new sprjzba(islidecomponent);
      this.spr_u201D_ = new spraxba(islidecomponent);
   }

   public static String spr_u2156__u201C_(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = (3 ^ 5) << 4 ^ 5 << 1;
      int i2 = 2 << 3 ^ 4;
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


   private void spr_u2120__u2539_(sprhfr target) {
      this.spr_u2031_.spr_u203B__u253A_(target);
      this.spr_u201D_.spr_u203B__u253A_(target);
   }

   private void spr_u2527__u2539_(sprhfr source) {
      this.spr_u2031_.spr_u2504__u2538_(source);
      this.spr_u201D_.spr_u2504__u2538_(source);
   }
}
