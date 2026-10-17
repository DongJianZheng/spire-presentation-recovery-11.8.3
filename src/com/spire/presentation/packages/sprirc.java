package com.spire.presentation.packages;

public class sprirc implements sprzc {
   public spruuc spr_u201D_;
   public final byte[] spr_u2031_;

   @Override
   public synchronized byte[] spr_u2585__uFEFF__u2014_/* $VF was: spr▅﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public synchronized void spr_u215E_/* $VF was: spr⅞ */() {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u222D_/* $VF was: spr∭ */();
         this.spr_u201D_ = null;
      }
   }

   @Override
   public synchronized spruuc spr_u2592__uFEFF__u2014_/* $VF was: spr▒﻿— */() {
      return this.spr_u201D_ == null ? null : this.spr_u201D_.spr_u2030__uFEFF__u2014_/* $VF was: spr‰﻿— */();
   }

   public sprirc(byte[] abyte, spruuc spruuc) {
      if (abyte == null) {
         throw new IllegalArgumentException(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("f $ 2:.=\b\u0017fs\"2/=.'a1$s/&-?"));
      }

      if (abyte.length >= 1 && abyte.length <= 32) {
         this.spr_u2031_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
         this.spr_u201D_ = spruuc;
      } else {
         throw new IllegalArgumentException(sprctr.spr_u2156__u201C_/* $VF was: spr⅖“ */("b! !6;*<\f\u0016br('6&e:$$ r)7+51:e0 &27 <ece3+6eawr'+176~e;+1)'6;37"));
      }
   }

   @Override
   public synchronized boolean spr_u251F__uFEFF__u2014_/* $VF was: spr┟﻿— */() {
      return this.spr_u201D_ != null;
   }
}
