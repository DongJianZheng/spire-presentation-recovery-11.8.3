package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class spryng implements sprcf {
   public final java.security.Signature spr_u203C_;
   public final sprhhg spr_u201D_;
   public final sprddm spr_u2031_;

   private OutputStream spr_u2026_;

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2026_;
   }

   public spryng(sprhhg sprhhg, Signature signature, sprddm sprddm) {
      this.spr_u201D_ = sprhhg;
      this.spr_u203C_ = signature;
      this.spr_u2031_ = sprddm;
      this.spr_u2026_ = sprrxj.spr_u250B__u2444_/* $VF was: spr┋⑄ */(this.spr_u203C_);
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      try {
         return this.spr_u203C_.sign();
      } catch (SignatureException signatureexception) {
         throw new sprtig(
            new StringBuilder()
               .insert(0, sprpdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0005#\u00180\t)\u0012.]/\u001f4\u001c)\u0013)\u0013']3\u0014'\u0013!\t5\u000f%G`"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }
}
