package com.spire.presentation.packages;

import java.io.IOException;

public final class spreyp implements sproaa {
   private boolean spr_u2020_;
   private sprwda spr_u2026_;
   private sprwda spr_u203C_;
   private final sprwdq spr_u201D_;
   public final com.spire.presentation.packages.sprydq spr_u2031_;

   @Override
   public sprwda spr_u21C6__u00AE_/* $VF was: spr⇆® */() {
      return this.spr_u2026_;
   }

   public spreyp(sprydq sprydq, sprwdq sprwdq) throws IOException {
      this.spr_u2031_ = sprydq;
      this.spr_u201D_ = sprwdq;
      this.spr_u203C_ = sprwdq.spr_u2153__u2535_/* $VF was: spr⅓┵ */(1);
      this.spr_u2026_ = new sprjaq(this, this.spr_u203C_, sprydq, sprwdq);
   }

   @Override
   public void spr_u2109__u00AE_/* $VF was: spr℉® */() {
      synchronized (this.spr_u2031_) {
         if (this.spr_u2020_) {
            return;
         }

         this.spr_u2020_ = true;
         sprydq.spr_u250E__u2532_/* $VF was: spr┎┲ */(this.spr_u2031_);
      }

      sprtpp.spr_u25A1__u2535_/* $VF was: spr□┵ */(this.spr_u203C_);

      try {
         this.spr_u201D_.spr_u2109__u00AE_/* $VF was: spr℉® */();
      } catch (IOException ioexception) {
      }
   }

   public static boolean spr_u2579__u2532_(com.spire.presentation.packages.spreyp arg0, boolean arg1) {
      arg0.spr_u2020_ = arg1;
      return arg1;
   }

   public static boolean spr_u215F__u2532_(com.spire.presentation.packages.spreyp arg0) {
      boolean recoveredValue0 = arg0.spr_u2020_;
      return recoveredValue0;
   }
}
