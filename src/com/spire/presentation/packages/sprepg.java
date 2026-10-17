package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.security.Signature;
import java.security.SignatureException;

public class sprepg implements sprcf {
   public final java.security.Signature[] spr_u2026_;
   public final java.io.OutputStream spr_u201D_;
   public final sprhhg spr_u2031_;

   public OutputStream spr_u203C_;

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      try {
         sprrvm sprrvm = new sprrvm();

         int i;
         for (int j = i = 0; j != this.spr_u2026_.length; j = i) {
            Signature signature = this.spr_u2026_[i];
            i++;
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprdye(signature.sign()));
         }

         return new sprcen(sprrvm).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new sprtig(
            new StringBuilder()
               .insert(0, sprnuba.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0000#\u001d0\f)\u0017.X%\u0016#\u0017$\u0011.\u001f`\u000b)\u001f.\u00194\r2\u001dzX"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (SignatureException signatureexception) {
         throw new sprtig(
            new StringBuilder()
               .insert(
                  0,
                  sprlhs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u001c\u0010\u001a\r\t\u001c\u0010\u0007\u0017H\u0016\n\r\t\u0010\u0006\u0010\u0006\u001eH\n\u0001\u001e\u0006\u0018\u001c\f\u001a\u001cRY"
                  )
               )
               .append(signatureexception.getMessage())
               .toString(),
            signatureexception
         );
      }
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return sprhhg.spr_uFEFF__u2014__u2327_/* $VF was: spr﻿—⌧ */(this.spr_u2031_);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }

   public sprepg(sprhhg sprhhg, OutputStream outputstream, Signature[] asignature) {
      this.spr_u2031_ = sprhhg;
      this.spr_u201D_ = outputstream;
      this.spr_u2026_ = asignature;
      this.spr_u203C_ = this.spr_u201D_;
   }
}
