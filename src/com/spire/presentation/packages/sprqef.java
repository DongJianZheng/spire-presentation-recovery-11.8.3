package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprqef implements sprgm {
   private SecureRandom spr_u203C_;
   private sprlff spr_u201D_;
   private sprybf spr_u2031_;

   @Override
   public boolean spr_u2506_/* $VF was: spr┆ */(byte[] abyte, byte[] abyte1) {
      int i;
      switch (this.spr_u201D_.spr_u253D__u222D_/* $VF was: spr┽∭ */()) {
         case 5:

            i = sprnef.spr_u2513__u222E_/* $VF was: spr┓∮ */(abyte, abyte1, 0, abyte1.length, this.spr_u201D_.spr_u2103__u2013_/* $VF was: spr℃– */());
            break;
         case 6:
            i = sprhcf.spr_u2513__u222E_/* $VF was: spr┓∮ */(abyte, abyte1, 0, abyte1.length, this.spr_u201D_.spr_u2103__u2013_/* $VF was: spr℃– */());
            break;
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprdqd.spr_u2156__u201C_/* $VF was: spr⅖“ */("gcyc}z|-ahqx`dft2nsywj}\u007fk72"))
                  .append(this.spr_u201D_.spr_u253D__u222D_/* $VF was: spr┽∭ */())
                  .toString()
            );
      }

      return 0 == i;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (i) {
         sprqef sprqef;
         if (sprbj instanceof sprbgk) {
            this.spr_u203C_ = ((sprbgk)sprbj).spr_u257D__u2046_/* $VF was: spr╽⁆ */();
            this.spr_u2031_ = (sprybf)((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
            sprqef = this;
         } else {
            this.spr_u203C_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
            this.spr_u2031_ = (sprybf)sprbj;
            sprqef = this;
         }

         sprqef.spr_u201D_ = null;
         sprpwe.spr_u25A0__u222D_/* $VF was: spr■∭ */(this.spr_u2031_.spr_u253D__u222D_/* $VF was: spr┽∭ */());
      } else {
         this.spr_u2031_ = null;
         this.spr_u201D_ = (sprlff)sprbj;
         sprpwe.spr_u25A0__u222D_/* $VF was: spr■∭ */(this.spr_u201D_.spr_u253D__u222D_/* $VF was: spr┽∭ */());
      }
   }

   @Override
   public byte[] spr_u2476_/* $VF was: spr⑶ */(byte[] abyte) {
      byte[] abyte2 = new byte[sprpwe.spr_u2531__u222D_/* $VF was: spr┱∭ */(this.spr_u2031_.spr_u253D__u222D_/* $VF was: spr┽∭ */())];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      switch (this.spr_u2031_.spr_u253D__u222D_/* $VF was: spr┽∭ */()) {
         case 5:

            sprnef.spr_u203C__u222E_/* $VF was: spr‼∮ */(abyte1, abyte, 0, abyte.length, this.spr_u2031_.spr_u2519__u2013_/* $VF was: spr┙– */(), this.spr_u203C_);
            return abyte1;
         case 6:
            sprhcf.spr_u203C__u222E_/* $VF was: spr‼∮ */(abyte1, abyte, 0, abyte.length, this.spr_u2031_.spr_u2519__u2013_/* $VF was: spr┙– */(), this.spr_u203C_);
            return abyte1;
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0, sprveda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015I\u000bI\u000fP\u000e\u0007\u0013B\u0003R\u0012N\u0014^@D\u0001S\u0005@\u000fU\u0019\u001d@")
                  )
                  .append(this.spr_u2031_.spr_u253D__u222D_/* $VF was: spr┽∭ */())
                  .toString()
            );
      }
   }
}
