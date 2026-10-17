package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprayl {
   private sprhkm spr_u201D_;
   private sprep spr_u2031_;

   public sprcom spr_u2530__u2476_/* $VF was: spr┰⑶ */(sprax sprax) throws sprcsl {
      return sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u00A7__u2476_/* $VF was: spr§⑶ */(sprax));
   }

   public sprddm spr_u2030__u222B_/* $VF was: spr‰∫ */() {
      return this.spr_u201D_.spr_u2030__u222B_/* $VF was: spr‰∫ */();
   }

   public char[] spr_u2023__u2500_/* $VF was: spr‣─ */(sprax sprax) throws sprcsl {
      return sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u00A7__u2476_/* $VF was: spr§⑶ */(sprax)).toCharArray();
   }

   public sprayl(sprhkm sprhkm) {
      this.spr_u201D_ = sprhkm;
   }

   public sprayl(sprhkm sprhkm, sprep sprep) {
      this.spr_u201D_ = sprhkm;
      this.spr_u2031_ = sprep;
   }

   public sprtpl spr_u203B__u2500_/* $VF was: spr※─ */(sprax sprax) throws sprcsl {
      return new sprtpl(sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u00A7__u2476_/* $VF was: spr§⑶ */(sprax)));
   }

   private byte[] spr_u00A7__u2476_(sprax arg0) throws sprcsl {
      if (this.spr_u201D_.spr_u25CD__u21C6_() != null) {
         throw new UnsupportedOperationException();
      } else {
         sprfj var2 = arg0.spr_u21A1__u00AC_(this.spr_u201D_.spr_u322D__u20DF__u222B_(), this.spr_u201D_.spr_u2524__u222B_(), this.spr_u201D_.spr_u00B6__u222B_().spr_u00A7__u00AC_());
         InputStream var3 = var2.spr_u2508_(new ByteArrayInputStream(this.spr_u201D_.spr_u2153__u222B_().spr_u00A7__u00AC_()));

         try {
            byte[] var4 = sprkqe.spr_u203C__u201D_(var3);
            return this.spr_u2031_ != null ? this.spr_u2031_.spr_u25A7__uFEFF__u2014_(var4) : var4;
         } catch (IOException var5) {
            throw new sprcsl((new StringBuilder()).insert(0, sprhsd.spr_u2156__u201C_("\u0015=829(v,7.%9v83?$%&(38v87(7fv")).append(var5.getMessage()).toString(), var5);
         }
      }
   }
}
