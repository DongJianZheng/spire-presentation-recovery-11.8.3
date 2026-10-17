package com.spire.presentation.packages;

import java.util.Iterator;

public class sprwsg implements sprse<sprpqg> {
   public sprpqg[] spr_u2031_;

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u2031_.length == 0;
   }

   public sprpqg spr_u2534_/* $VF was: spr┴ */(int i) {
      return this.spr_u2031_[i];
   }

   

   @Override
   public Iterator<sprpqg> iterator() {
      return new sprief<>(this.spr_u2031_);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.length;
   }

   


   public sprwsg(com.spire.presentation.packages.sprpqg arg0) {
      super();
      com.spire.presentation.packages.sprpqg[] recoveredValue0 = new com.spire.presentation.packages.sprpqg[1];
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprpqg[] recoveredValue1 = ((com.spire.presentation.packages.sprwsg)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue1))[0] = arg0;
      return;
   }

   public sprwsg(com.spire.presentation.packages.sprpqg[] arg0) {
      super();
      int recoveredValue0 = arg0.length;
      com.spire.presentation.packages.sprpqg[] recoveredValue1 = new com.spire.presentation.packages.sprpqg[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprpqg[] recoveredValue2 = ((com.spire.presentation.packages.sprwsg)(this)).spr_u2031_;
      int recoveredValue3 = arg0.length;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue3));
      return;
   }
}
