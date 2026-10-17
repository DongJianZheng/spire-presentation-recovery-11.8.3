package com.spire.presentation.packages;

import java.nio.ByteBuffer;

public class spriwda implements sprjba<spritda, Object> {
   public final sprbtia spr_u201D_;
   public final sprasda spr_u2031_;

   public spriwda(sprasda sprasda, sprbtia sprbtia) {
      this.spr_u2031_ = sprasda;
      this.spr_u201D_ = sprbtia;
   }

   public void spr_u2547__u2122_/* $VF was: spr╇™ */(spritda spritda, Object object) {
      sprasda sprasda = (sprasda)this.spr_u201D_.spr_u2512__u224B__uFEFF__u2014_/* $VF was: spr┒≋﻿— */().spr_u2158__u224B__uFEFF__u2014_/* $VF was: spr⅘≋﻿— */();
      sprasda.spr_u258E__u215F_/* $VF was: spr▎⅟ */(sprasda, spritda);
      if (this.spr_u201D_.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */() != null && this.spr_u201D_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 64) {
         int i = this.spr_u201D_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 64;
         ByteBuffer bytebuffer = ByteBuffer.wrap(this.spr_u201D_.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), this.spr_u201D_.spr_u257B__u00A7_/* $VF was: spr╻§ */(), i);
         spritda spritdax = sprasda.spr_u257E__u215F_/* $VF was: spr╾⅟ */(sprasda);
         Object object1 = null;
         spritdax.spr_u2243__u2122_/* $VF was: spr≃™ */(bytebuffer, null, new sprlrda(this));
      } else {
         this.spr_u201D_.spr_u253B__u224B__uFEFF__u2014_/* $VF was: spr┻≋﻿— */(0);
         this.spr_u201D_.spr_u2517__u224B__uFEFF__u2014_/* $VF was: spr┗≋﻿— */(this.spr_u201D_);
      }
   }

   @Override
   public void spr_u251D__u2019_/* $VF was: spr┝’ */(Throwable throwable, Object object) {
      this.spr_u201D_.spr_u253B__u224B__uFEFF__u2014_/* $VF was: spr┻≋﻿— */(10061);
      this.spr_u201D_.spr_u2517__u224B__uFEFF__u2014_/* $VF was: spr┗≋﻿— */(this.spr_u201D_);
   }

   public void spr_u00AC__u2019_(java.lang.Object arg0, java.lang.Object arg1) {
      com.spire.presentation.packages.spritda recoveredValue0 = (com.spire.presentation.packages.spritda)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.spriwda)(this)).spr_u2547__u2122_((com.spire.presentation.packages.spritda)(recoveredValue0), (java.lang.Object)(arg1));
      return;
   }

}
