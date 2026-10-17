package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

public class sprkcj implements Runnable {
   private static final Logger spr_u2020_ = Logger.getLogger(sprkcj.class.getName());
   private final AtomicBoolean spr_u2026_;
   private final AtomicReference<byte[]> spr_u203C_;
   private final spriz spr_u201D_;
   private final long spr_u2031_;

   @Override
   public void run() {
      try {
         this.spr_u203C_.set(this.spr_u201D_.spr_u2530__u2013_/* $VF was: spr┰– */(this.spr_u2031_));
         this.spr_u2026_.set(true);
      } catch (InterruptedException interruptedexception) {
         if (spr_u2020_.isLoggable(Level.FINE)) {
            spr_u2020_.fine(sprhmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\1M-V/@\u007fK:H*\\,M\u007fP1M:K-L/M:]\u007f\u0014\u007f\\'P+P1^"));
         }

         Thread.currentThread().interrupt();
      }
   }

   public sprkcj(spriz spriz, AtomicBoolean atomicboolean, AtomicReference<byte[]> atomicreference) {
      this.spr_u201D_ = spriz;
      this.spr_u2026_ = atomicboolean;
      this.spr_u203C_ = atomicreference;
      this.spr_u2031_ = spr_u2544__u233C_/* $VF was: spr╄⌼ */();
   }

   private static long spr_u2544__u233C_() {
      java.lang.String recoveredValue0 = "=Q3\u0010-N7L;\u0010.M3Q:[2\u0010-[=K,W*GpZ,\\9\u00109_*V;L\u0001N?K-[\u0001M;]-";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprnraa.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.String recoveredValue2 = com.spire.presentation.packages.sprjcf.spr_u2535__u222C_((java.lang.String)(recoveredValue1));
      java.lang.String recoveredValue3 = recoveredValue2;
      if (!(recoveredValue2 == null)) {
         try {
            long recoveredValue4 = java.lang.Long.parseLong((java.lang.String)(recoveredValue3));
            long recoveredValue5 = (recoveredValue4 * 1000L);
            return (long)(recoveredValue5);
         } catch (java.lang.Exception recoveredValue6) {
            return (long)(5000L);
         }
      }
      return (long)(5000L);
   }
}
