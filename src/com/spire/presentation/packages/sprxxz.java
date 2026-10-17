package com.spire.presentation.packages;

public class sprxxz {
   private sprmy[] spr_u2031_;

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.length; j = ++a) {
         if (this.spr_u2031_[a].spr_u2444__u00A9_/* $VF was: spr⑄© */(s)) {
            return true;
         }
      }

      return false;
   }

   public sprxxz(sprmy[] asprmy) {
      this.spr_u2031_ = asprmy;
   }

   public String spr_u251A_/* $VF was: spr┚ */(String s) {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.length; j = ++a) {
         Object ax;
         if ((ax = this.spr_u2031_[a].spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) != null) {
            return (String)ax;
         }
      }

      return null;
   }
}
