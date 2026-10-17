package com.spire.presentation.packages;

import java.io.IOException;

public final class spruvp implements sprwda {
   private boolean spr_u203C_;
   private final sprnpp spr_u201D_;
   public final com.spire.presentation.packages.sprtop spr_u2031_;

   @Override
   public synchronized void flush() throws IOException {
      if (!this.spr_u203C_) {
         sprtop.spr_u25D1__u252B_/* $VF was: spr◑┫ */(this.spr_u2031_).flush();
      }
   }

   @Override
   public synchronized void close() throws IOException {
      if (!this.spr_u203C_) {
         this.spr_u203C_ = true;
         sprtop.spr_u25D1__u252B_/* $VF was: spr◑┫ */(this.spr_u2031_).spr_u250D__u00AE_/* $VF was: spr┍® */(sprlya.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u000b>\u000b>"));
         sprtop.spr_u322C__u20DD__u252B_/* $VF was: spr㈬⃝┫ */(this.spr_u2031_, this.spr_u201D_);
         sprtop.spr_u2591__u252B_/* $VF was: spr░┫ */(this.spr_u2031_, 3);
      }
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      if (this.spr_u203C_) {
         throw new IllegalStateException(sprkhfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0019[\u0006Q\u0011"));
      }

      if (i != 0L) {
         sprtop.spr_u25D1__u252B_/* $VF was: spr◑┫ */(this.spr_u2031_).spr_u2242__u00AE_/* $VF was: spr≂® */(i);
         sprtop.spr_u25D1__u252B_/* $VF was: spr◑┫ */(this.spr_u2031_).spr_u250D__u00AE_/* $VF was: spr┍® */("\r\n");
         sprtop.spr_u25D1__u252B_/* $VF was: spr◑┫ */(this.spr_u2031_).spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);
         sprtop.spr_u25D1__u252B_/* $VF was: spr◑┫ */(this.spr_u2031_).spr_u250D__u00AE_/* $VF was: spr┍® */("\r\n");
      }
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u201D_;
   }


   private spruvp(com.spire.presentation.packages.sprtop arg0) {
      this.spr_u2031_ = arg0;
      super();
      com.spire.presentation.packages.sprnpp recoveredValue4 = new com.spire.presentation.packages.sprnpp((com.spire.presentation.packages.spratp)((((com.spire.presentation.packages.sprhla)((com.spire.presentation.packages.sprtop.spr_u25D1__u252B_((com.spire.presentation.packages.sprtop)((((com.spire.presentation.packages.spruvp)(this)).spr_u2031_)))))).spr_u2527__u00A9_())));
      this.spr_u201D_ = recoveredValue4;
      return;
   }

   public spruvp(com.spire.presentation.packages.sprtop arg0, com.spire.presentation.packages.sprtqp arg1) {
      this((com.spire.presentation.packages.sprtop)(arg0));
      return;
   }
}
