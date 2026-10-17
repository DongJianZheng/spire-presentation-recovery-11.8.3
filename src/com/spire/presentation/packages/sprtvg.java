package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtvg implements sprse<sprzyg> {
   public sprzyg[] spr_u2031_;

   public sprzyg spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_[i];
   }

   @Override
   public Iterator<sprzyg> iterator() {
      return new sprief<>(this.spr_u2031_);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.length;
   }

   

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_.length == 0;
   }

   


   public sprtvg(com.spire.presentation.packages.sprzyg arg0) {
      super();
      com.spire.presentation.packages.sprzyg[] recoveredValue0 = new com.spire.presentation.packages.sprzyg[1];
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprzyg[] recoveredValue1 = ((com.spire.presentation.packages.sprtvg)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue1))[0] = arg0;
      return;
   }

   public sprtvg(com.spire.presentation.packages.sprzyg[] arg0) {
      super();
      int recoveredValue0 = arg0.length;
      com.spire.presentation.packages.sprzyg[] recoveredValue1 = new com.spire.presentation.packages.sprzyg[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprzyg[] recoveredValue2 = ((com.spire.presentation.packages.sprtvg)(this)).spr_u2031_;
      int recoveredValue3 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue3));
      return;
   }
}
