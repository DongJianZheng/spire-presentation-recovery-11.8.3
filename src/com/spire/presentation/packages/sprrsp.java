package com.spire.presentation.packages;

import java.io.IOException;
import java.net.ProtocolException;

public final class sprrsp implements sprwda {
   private long spr_u2026_;
   private final sprnpp spr_u203C_;
   private boolean spr_u201D_;
   public final com.spire.presentation.packages.sprtop spr_u2031_;

   @Override
   public void flush() throws IOException {
      if (!this.spr_u201D_) {
         sprtop.spr_u25D1__u252B_/* $VF was: spr◑┫ */(this.spr_u2031_).flush();
      }
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      if (this.spr_u201D_) {
         throw new IllegalStateException(sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("&=*\" 5"));
      }

      sprtpp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(sprhrp.spr_u2339_/* $VF was: spr⌹ */(), 0L, i);
      if (i > this.spr_u2026_) {
         throw new ProtocolException(
            new StringBuilder()
               .insert(0, sprtkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fC\u0019^\nO\f_I"))
               .append(this.spr_u2026_)
               .append(sprmah.spr_u2156__u201C_/* $VF was: spr⅖“ */("e3<% \"e30%e# 2 834!q"))
               .append(i)
               .toString()
         );
      }

      sprtop.spr_u25D1__u252B_/* $VF was: spr◑┫ */(this.spr_u2031_).spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);
      this.spr_u2026_ -= i;
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u201D_) {
         this.spr_u201D_ = true;
         if (this.spr_u2026_ > 0L) {
            throw new ProtocolException(sprtkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u0007^\u0011K\fX\u001d^\r\u001b\fU\r\u001b\u0006]IH\u001dI\fZ\u0004"));
         }

         sprtop.spr_u322C__u20DD__u252B_/* $VF was: spr㈬⃝┫ */(this.spr_u2031_, this.spr_u203C_);
         sprtop.spr_u2591__u252B_/* $VF was: spr░┫ */(this.spr_u2031_, 3);
      }
   }


   private sprrsp(com.spire.presentation.packages.sprtop arg0, long arg1) {
      this.spr_u2031_ = arg0;
      super();
      com.spire.presentation.packages.sprnpp recoveredValue4 = new com.spire.presentation.packages.sprnpp((com.spire.presentation.packages.spratp)((((com.spire.presentation.packages.sprhla)((com.spire.presentation.packages.sprtop.spr_u25D1__u252B_((com.spire.presentation.packages.sprtop)((((com.spire.presentation.packages.sprrsp)(this)).spr_u2031_)))))).spr_u2527__u00A9_())));
      this.spr_u203C_ = recoveredValue4;
      this.spr_u2026_ = arg1;
      return;
   }

   public sprrsp(com.spire.presentation.packages.sprtop arg0, long arg1, com.spire.presentation.packages.sprtqp arg2) {
      this((com.spire.presentation.packages.sprtop)(arg0), (long)(arg1));
      return;
   }
}
