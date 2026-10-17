package com.spire.presentation.packages;

import java.util.Vector;

public class sprgee {
   private Vector spr_u2031_ = new Vector();

   public sprgee spr_u2026__u21C7_/* $VF was: spr…⇇ */(sprmee sprmee) {
      this.spr_u2031_.addElement(sprmee);
      return this;
   }

   public spryee spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprmee[] asprmee1 = new sprmee[this.spr_u2031_.size()];
      boolean flag = true;
      sprmee[] asprmee = asprmee1;

      int i;
      for (int j = i = 0; j != asprmee.length; j = i) {
         int k = i;
         sprmee sprmee = (sprmee)this.spr_u2031_.elementAt(i);
         i++;
         asprmee[k] = sprmee;
      }

      return new spryee(asprmee);
   }

   public sprgee spr_u2528__u21AE_/* $VF was: spr┨↮ */(spryee spryee) {
      sprmee[] asprmee = spryee.spr_u2542__u2019_/* $VF was: spr╂’ */();

      int i;
      for (int j = i = 0; j != asprmee.length; j = i) {
         this.spr_u2031_.addElement(asprmee[i++]);
      }

      return this;
   }
}
