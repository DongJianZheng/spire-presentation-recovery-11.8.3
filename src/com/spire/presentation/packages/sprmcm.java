package com.spire.presentation.packages;

import java.util.Vector;

public class sprmcm {
   private Vector spr_u2031_ = new Vector();

   public sprmcm spr_u2587__u2501_/* $VF was: spr▇━ */(sprigm sprigm) {
      this.spr_u2031_.addElement(sprigm);
      return this;
   }

   public spraem spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprigm[] asprigm1 = new sprigm[this.spr_u2031_.size()];
      boolean flag = true;
      sprigm[] asprigm = asprigm1;

      int i;
      for (int j = i = 0; j != asprigm.length; j = i) {
         int k = i;
         sprigm sprigm = (sprigm)this.spr_u2031_.elementAt(i);
         i++;
         asprigm[k] = sprigm;
      }

      return new spraem(asprigm);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3;
      int l1 = 4 << 4 ^ 5;
      int i2 = 2 << 3 ^ 3 ^ 5;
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

   public sprmcm spr_u25A2__u2500_/* $VF was: spr▢─ */(spraem spraem) {
      sprigm[] asprigm = spraem.spr_u2542__u2019_/* $VF was: spr╂’ */();

      int i;
      for (int j = i = 0; j != asprigm.length; j = i) {
         this.spr_u2031_.addElement(asprigm[i++]);
      }

      return this;
   }
}
