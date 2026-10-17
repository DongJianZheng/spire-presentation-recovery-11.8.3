package com.spire.presentation.packages;

import java.io.IOException;

public class sprjaq extends sprmjq {
   public final spreyp spr_u203C_;
   public final sprydq spr_u201D_;
   public final sprwdq spr_u2031_;

   @Override
   public void close() throws IOException {
      synchronized (this.spr_u203C_.spr_u2031_) {
         if (spreyp.spr_u215F__u2532_/* $VF was: spr⅟┲ */(this.spr_u203C_)) {
            return;
         }

         spreyp.spr_u2579__u2532_/* $VF was: spr╹┲ */(this.spr_u203C_, true);
         sprydq.spr_u2535__u2532_/* $VF was: spr┵┲ */(this.spr_u203C_.spr_u2031_);
      }

      super.close();
      this.spr_u2031_.spr_u232B__u2535_/* $VF was: spr⌫┵ */();
   }

   public sprjaq(spreyp spreyp, sprwda sprwda, sprydq sprydq, sprwdq sprwdq) {
      super(sprwda);
      this.spr_u203C_ = spreyp;
      this.spr_u201D_ = sprydq;
      this.spr_u2031_ = sprwdq;
   }
}
