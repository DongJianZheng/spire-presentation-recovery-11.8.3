package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprvqg implements sprli {
   public final sprsm spr_u2018_;
   public final long spr_u2020_;
   public final sprebh spr_u2026_;
   public final sprsm spr_u203C_;
   public final java.security.Signature spr_u201D_;
   public final int spr_u2031_;

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return sprebh.spr_u2528__u232B_/* $VF was: spr┨⌫ */(this.spr_u2026_) == 22
         ? new sprmve(this.spr_u203C_.spr_u233C_/* $VF was: spr⌼ */(), this.spr_u2018_.spr_u233C_/* $VF was: spr⌼ */())
         : new sprmve(sprrxj.spr_u250B__u2444_/* $VF was: spr┋⑄ */(this.spr_u201D_), this.spr_u2018_.spr_u233C_/* $VF was: spr⌼ */());
   }

   @Override
   public int spr_u2541__u2013_/* $VF was: spr╁– */() {
      return sprebh.spr_u253A__u2326_/* $VF was: spr┺⌦ */(this.spr_u2026_);
   }

      public sprvqg(com.spire.presentation.packages.sprebh arg0, int arg1, long arg2, com.spire.presentation.packages.sprsm arg3, com.spire.presentation.packages.sprsm arg4, java.security.Signature arg5) {
      this.spr_u2026_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u2020_ = arg2;
      this.spr_u203C_ = arg3;
      this.spr_u2018_ = arg4;
      this.spr_u201D_ = arg5;
      super();
      return;
   }


   @Override
   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      try {
         if (sprebh.spr_u2528__u232B_/* $VF was: spr┨⌫ */(this.spr_u2026_) == 22) {
            this.spr_u201D_.update(this.spr_u203C_.spr_u2525_/* $VF was: spr┥ */());
         }

         return this.spr_u201D_.sign();
      } catch (SignatureException signatureexception) {
         throw new spreah(
            new StringBuilder()
               .insert(0, sprgoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("4@\u0000L\rKAZ\u000e\u000e\u0002\\\u0004O\u0015KA]\bI\u000fO\u0015[\u0013K[\u000e"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public int spr_u2446__u2013_/* $VF was: spr⑆– */() {
      return sprebh.spr_u2528__u232B_/* $VF was: spr┨⌫ */(this.spr_u2026_);
   }

   @Override
   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2018_.spr_u2525_/* $VF was: spr┥ */();
   }

   @Override
   public long spr_u2595__u2013_/* $VF was: spr▕– */() {
      return this.spr_u2020_;
   }
}
