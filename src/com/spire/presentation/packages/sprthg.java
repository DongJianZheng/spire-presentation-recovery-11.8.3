package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprthg implements sprge {
   private OutputStream spr_u201D_;
   private Signature[] spr_u2031_;

   public sprthg(Signature[] asignature) throws sprhjg {
      super();
      int l = 0;
      this.spr_u2031_ = asignature;
      int i = 0;

      while (l < asignature.length && asignature[i] == null) {
         l = ++i;
      }

      if (i == asignature.length) {
         throw new sprhjg(sprhrc.spr_u2156__u201C_/* $VF was: spr⅖“ */("b:,8m!o=e;ku\u007f<k;m!y'iuj:y;hue;,6c8|:\u007f<x0"));
      }

      this.spr_u201D_ = sprrxj.spr_u250B__u2444_/* $VF was: spr┋⑄ */(asignature[i]);

      int j;
      for (int k = j = i + 1; k != asignature.length; k = ++j) {
         if (asignature[j] != null) {
            this.spr_u201D_ = new sprmve(this.spr_u201D_, sprrxj.spr_u250B__u2444_/* $VF was: spr┋⑄ */(asignature[j]));
         }
      }
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      try {
         sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
         boolean flag = false;

         int i;
         for (int j = i = 0; j != sprszm.spr_u2339_/* $VF was: spr⌹ */(); j = ++i) {
            if (this.spr_u2031_[i] != null && !this.spr_u2031_[i].verify(sprgbf.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i)).spr_u00A7__u00AC_/* $VF was: spr§¬ */())
               )
             {
               flag = true;
            }
         }

         return !flag;
      } catch (SignatureException signatureexception) {
         throw new sprtig(
            new StringBuilder()
               .insert(0, sprbfb.spr_u2156__u201C_/* $VF was: spr⅖“ */("*E,X?I&R!\u001d _;\\&S&S(\u001d<T(S.I:O*\u0007o"))
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(sprow.spr_u2013_);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u201D_;
   }
}
