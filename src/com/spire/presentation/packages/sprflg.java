package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprflg implements sprii {
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private sprgog spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      return this.spr_u2504__u2046_/* $VF was: spr┄⁆ */();
   }

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u201D_ = (sprgog)sprgye;
      this.spr_u2031_ = sprgye.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u2018_ = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
      this.spr_u2020_ = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2535__uFE3C_/* $VF was: spr┵︼ */();
      this.spr_u2026_ = this.spr_u2020_ / 8;
      this.spr_u203C_ = (this.spr_u2018_ + 7) / 8;
   }


   private /* synthetic */ sprsil spr_u2504__u2046_() {
           sprflg sprflg2 = this;
           spreig spreig2 = sprflg2.spr_u201D_.spr_u25D1_().spr_u2541__u201C_();
           byte[] byArray = new byte[sprflg2.spr_u203C_];
           byte[] byArray2 = new byte[sprflg2.spr_u203C_];
           byte[] byArray3 = new byte[sprflg2.spr_u203C_];
           byte[] byArray4 = new byte[sprflg2.spr_u2026_];
           spreig2.spr_u322C__u20DD__u2327_(byArray, byArray2, byArray4, byArray3, this.spr_u2031_);
           sprwig sprwig2 = new sprwig(this.spr_u201D_.spr_u25D1_(), byArray3);
           sprpkg sprpkg2 = new sprpkg(this.spr_u201D_.spr_u25D1_(), byArray, byArray2, byArray4);
           return new sprsil((spryye)sprwig2, (spryye)sprpkg2);
       }
}
