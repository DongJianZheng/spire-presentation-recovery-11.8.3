package com.spire.presentation.packages;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

public class sprveq extends sprhfq {
   public final sprhfq spr_u201D_;
   public final sprbdq spr_u2031_;

   public sprveq(sprbdq sprbdq, sprhfq sprhfq) {
      this.spr_u2031_ = sprbdq;
      this.spr_u201D_ = sprhfq;
   }

   public Timestamp spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      Date date;
      return (date = (Date)this.spr_u201D_.spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq)) != null ? new Timestamp(date.getTime()) : null;
   }

   public void spr_u2584__u2532_/* $VF was: spr▄┲ */(sprwzp sprwzp, Timestamp timestamp) throws IOException {
      this.spr_u201D_.spr_u21C6__u2532_/* $VF was: spr⇆┲ */(sprwzp, timestamp);
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.sql.Timestamp recoveredValue0 = (java.sql.Timestamp)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprveq)(this)).spr_u2584__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.sql.Timestamp)(recoveredValue0));
      return;
   }

}
