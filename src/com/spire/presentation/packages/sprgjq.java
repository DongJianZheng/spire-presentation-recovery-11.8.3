package com.spire.presentation.packages;

import java.io.IOException;

public class sprgjq extends spreup {
   private final sprsia spr_u2026_;
   private final String spr_u203C_;
   private final sprfcq spr_u201D_;
   private final String spr_u2031_;

   public sprgjq(final sprfcq sprfcq, String s, String s1) {
      this.spr_u201D_ = sprfcq;
      this.spr_u203C_ = s;
      this.spr_u2031_ = s1;
      sprrca sprrca = sprfcq.spr_u233B__u2534_/* $VF was: spr⌻┴ */(1);
      this.spr_u2026_ = sprvwp.spr_u2021__u2535_/* $VF was: spr‡┵ */(new sprcqp(sprrca) {
         @Override
         public void close() throws IOException {
            sprfcq.close();
            super.close();
         }
      });
   }

   @Override
   public long spr_u2592__u2536_/* $VF was: spr▒┶ */() {
      try {
         return this.spr_u2031_ != null ? Long.parseLong(this.spr_u2031_) : -1L;
      } catch (NumberFormatException numberformatexception) {
         return -1L;
      }
   }

   @Override
   public sprsia spr_u2508__u2536_/* $VF was: spr┈┶ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprmiq spr_u2527__u2536_/* $VF was: spr┧┶ */() {
      return this.spr_u203C_ != null ? sprmiq.spr_u251E__u2512_/* $VF was: spr┞┒ */(this.spr_u203C_) : null;
   }

   public static com.spire.presentation.packages.sprfcq spr_u00A9__u2531_(com.spire.presentation.packages.sprgjq arg0) {
      com.spire.presentation.packages.sprfcq recoveredValue0 = ((com.spire.presentation.packages.sprgjq)(arg0)).spr_u201D_;
      return (com.spire.presentation.packages.sprfcq)(recoveredValue0);
   }
}
