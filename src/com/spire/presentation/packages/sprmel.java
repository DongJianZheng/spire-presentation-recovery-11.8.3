package com.spire.presentation.packages;

public class sprmel implements sprts {
   private final sprgf spr_u2020_;
   private int spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   @Override
   public sprgf spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2020_;
   }

   @Override
   public int spr_u2507__uFEFF__u2014_/* $VF was: spr┇﻿— */(byte[] abyte, int i, int j) throws sprddl, IllegalArgumentException {
      if (i + j > abyte.length) {
         throw new sprddl(sprvro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"79286m 8$+'?b9-\"b>/,.!"));
      }

      this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u201D_, 0, this.spr_u201D_.length);
      byte[] abyte1 = sprpxe.spr_u2046__u2021_/* $VF was: spr⁆‡ */(this.spr_u2026_++);
      this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      if (this.spr_u2031_ != null) {
         this.spr_u2020_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2031_, 0, this.spr_u2031_.length);
      }

      this.spr_u2020_.spr_u257E_/* $VF was: spr╾ */(this.spr_u203C_, 0);
      System.arraycopy(this.spr_u203C_, 0, abyte, i, j);
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(this.spr_u203C_);
      return j;
   }

   public sprmel(sprgf sprgf) {
      this.spr_u2020_ = sprgf;
      byte[] abyte = new byte[sprgf.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      this.spr_u203C_ = abyte;
   }

   @Override
   public void spr_u2590__u2013_/* $VF was: spr▐– */(sprut sprut) {
      if (sprut instanceof sprmgl) {
         this.spr_u201D_ = ((sprmgl)sprut).spr_u253E__uFE3C_/* $VF was: spr┾︼ */();
         this.spr_u2026_ = ((sprmgl)sprut).spr_u25D0__u246B_/* $VF was: spr◐⑫ */();
         this.spr_u2031_ = ((sprmgl)sprut).spr_u2587__u2013_/* $VF was: spr▇– */();
      } else {
         throw new IllegalArgumentException(sprueaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("9g'f;gly-{-d)}){?)8p<l"));
      }
   }
}
