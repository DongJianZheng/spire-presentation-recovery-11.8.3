package com.spire.presentation.packages;

public final class sprwsha extends sprgoha {
   private boolean spr_u203C_;
   private int spr_u201D_;
   private String spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = false;
      this.spr_u201D_ = 0;
   }

   @Override
   public boolean spr_u2102__u2515_/* $VF was: sprℂ┕ */() {
      if (this.spr_u201D_ == 0) {
         return false;
      }

      this.spr_u201D_--;
      return true;
   }

   @Override
   public boolean spr_u2243__u21C7__uFEFF__u2014_/* $VF was: spr≃⇇﻿— */(byte[] abyte, int i) {
      if (abyte == null) {
         throw new sprkyja(sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("a2w.p\u001em m$t%"));
      } else if (this.spr_u203C_ && this.spr_u257A__u21C6_/* $VF was: spr╺⇆ */() != 0) {
         throw new sprquha(
            sprttl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Abvigurig'Uf\u007fkqfpl3jvs{hw'ziehpfgn|i3hpdfuvc='Zs3jz`{s3ev'qbpfftv'vngovu3s{n`'Uf\u007fkqfplQruavu3n`'ziphauvdgkj'`oruvc3ej'~r\u007fszw\u007fb3s{uvfwt?'ziehxbw'zi`nwb3B}d|czit'abpratzqvkj+3ha'Ab`bg'ziehpfgn|i3n`'uha`|sgb})"
            )
         );
      } else if (i >= 0 && abyte.length >= i) {
         this.spr_u203C_ = true;
         this.spr_u201D_ = 0;
         return this.spr_u2031_.length() > 0;
      } else {
         throw new sprawja("index");
      }
   }

   public sprwsha(sprzaia sprzaia) {
      if (sprzaia == null) {
         throw new sprkyja(sprsrf.spr_u2156__u201C_/* $VF was: spr⅖“ */("e*o'a*` "));
      }

      this.spr_u2031_ = sprzaia.spr_u3181__u21C6__uFEFF__u2014_/* $VF was: sprㆁ⇆﻿— */();
      this.spr_u201D_ = 0;
   }

   @Override
   public char spr_u00B6__u2516_/* $VF was: spr¶┖ */() {
      if (!this.spr_u203C_) {
         return '\u0000';
      } else {
         return this.spr_u201D_ >= this.spr_u2031_.length() ? '\u0000' : this.spr_u2031_.charAt(this.spr_u201D_++);
      }
   }

   @Override
   public int spr_u257A__u21C6_/* $VF was: spr╺⇆ */() {
      return this.spr_u203C_ ? this.spr_u2031_.length() - this.spr_u201D_ : 0;
   }
}
