package com.spire.presentation.packages;

import java.io.IOException;

public class sprqtc extends sprrtc {
   public sprsc spr_u203C_;
   public sprhgb spr_u201D_;
   public sprbbd spr_u2031_;

   @Override
   public sprbbd spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u2031_;
   }

   public sprqtc(sprsc sprsc, sprbbd sprbbd, sprhgb sprhgb) {
      if (sprbbd == null) {
         throw new IllegalArgumentException(sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */(";xyihrzr\u007fzh~;;\u007fzruso<yy;rnpw"));
      }

      if (sprbbd.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         throw new IllegalArgumentException(sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */("sd1u n2n7f bs'7f:i;ste1'1j$s-"));
      }

      if (sprhgb == null) {
         throw new IllegalArgumentException(sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("<lium}oyPyb;;\u007fzruso<yy;rnpw"));
      }

      if (!sprhgb.spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
         throw new IllegalArgumentException(sprqtha.spr_u2156__u201C_/* $VF was: spr⅖“ */(" $u=q5s1L1~s'9r'ste1'$u=q5s1"));
      }

      if (sprhgb instanceof sprmtc) {
         this.spr_u203C_ = sprsc;
         this.spr_u2031_ = sprbbd;
         this.spr_u201D_ = sprhgb;
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprquq.spr_u2156__u201C_/* $VF was: spr⅖“ */("<lium}oyPyb;;hbl~<uso<hikltnoy\u007f&;"))
               .append(sprhgb.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public byte[] spr_u2440__uFEFF__u2014_/* $VF was: spr⑀﻿— */(byte[] abyte) throws IOException {
      return sprvxc.spr_u2046__u2023_/* $VF was: spr⁆‣ */(this.spr_u203C_, (sprmtc)this.spr_u201D_, abyte);
   }
}
