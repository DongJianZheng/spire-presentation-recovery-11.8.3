package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;

public abstract class sprzaea extends sprgwda implements sprmda {
   @Override
   public sprbnja spr_u252F__u2019_/* $VF was: spr┯’ */(boolean i) {
      this.spr_u2585__u2121_/* $VF was: spr▅℡ */();
      byte[] abyte1 = new byte[this.spr_u2031_ * this.spr_u2018_];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (!i) {
         if (this.spr_u201C__u2121_/* $VF was: spr“℡ */() == this.spr_u215E__u2121_/* $VF was: spr⅞℡ */()) {
            this.spr_u21AE__u2121_/* $VF was: spr↮℡ */(abyte);
         } else {
            this.spr_u2540__u2121_/* $VF was: spr╀℡ */(abyte);
         }
      }

      return new sprbnja(this.spr_u2026_, this.spr_u2018_, this.spr_u215E__u2121_/* $VF was: spr⅞℡ */(), this.spr_u2031_, 0, abyte);
   }

   public sprzaea(sprvkja sprvkja, sprehea sprehea) {
      super(sprvkja, sprehea);
   }

   public void spr_u2540__u2121_/* $VF was: spr╀℡ */(byte[] abyte) {
      BufferedImage bufferedimage = this.spr_u2514__u2121_/* $VF was: spr└℡ */();
      ColorModel colormodel = bufferedimage.getColorModel();
      WritableRaster writableraster;
      Object object = this.spr_u2339__u2120_/* $VF was: spr⌹℠ */(writableraster = bufferedimage.getRaster());
      spruxda spruxda = this.spr_u232B__u2121_/* $VF was: spr⌫℡ */(abyte);
      spruxda.spr_u21C6__u2120_/* $VF was: spr⇆℠ */(new spricea(this, colormodel, writableraster, object));
   }

   public abstract void spr_u21AE__u2121_/* $VF was: spr↮℡ */(byte[] abyte);

   public void spr_u2585__u2121_/* $VF was: spr▅℡ */() {
      if (this.spr_u00B6_ < 0
         || this.spr_u203C_ < 0
         || this.spr_u2026_ < 1
         || this.spr_u2018_ < 1
         || this.spr_u00B6_ + this.spr_u2026_ > this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
         || this.spr_u203C_ + this.spr_u2018_ > this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
         this.spr_u2546__u2121_/* $VF was: spr╆℡ */();
      }

      int i = this.spr_u215E__u2121_/* $VF was: spr⅞℡ */();
      if (this.spr_u201C__u2121_/* $VF was: spr“℡ */() != 1052676 && i == 1052676 && this.spr_u2476__u2121_/* $VF was: spr⑶℡ */(this.spr_u257D__u2121_/* $VF was: spr╽℡ */())) {
         this.spr_u2546__u2121_/* $VF was: spr╆℡ */();
      }

      if (this.spr_u257D__u2121_/* $VF was: spr╽℡ */() == 4) {
         this.spr_u2546__u2121_/* $VF was: spr╆℡ */();
      }

      if (i == 131072 || i == 2097152 || i == 262144 || i == 0 || i == 1048576 || i == 65536 || i == 15 || i == 524288) {
         this.spr_u2546__u2121_/* $VF was: spr╆℡ */();
      }
   }

   public abstract int spr_u2500__u2121_/* $VF was: spr─℡ */(int i);

   public abstract void spr_u252A__u2121_/* $VF was: spr┪℡ */(int i, sprdrda sprdrda);

   private void spr_u2546__u2121_() {
      throw new sprquha(sprdgb.spr_u2156__u201C_("\\]~]aYxY~\u001c+ZcNa]x\u001b,U\u007f\u001cbSx\u001cz]`Uh"));
   }
}
