package com.spire.presentation.packages;

public class sprnzc extends sprotc {
   private sprazc spr_u203C_;
   private sprjme spr_u201D_;
   private sprhtc spr_u2031_;

   @Override
   public spra spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u201D_;
   }

   public sprmee spr_u2512__u2022_/* $VF was: spr┒• */() {
      return this.spr_u201D_.spr_u2512__u2022_/* $VF was: spr┒• */();
   }

   public sprnzc(sprnte sprnte) throws sprcbd {
      super(sprnte);
      if (!sprkm.spr_u2020_.equals(sprnte.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */())) {
         throw new sprcbd(sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016Q;J0P!w;X:\u001e;Q!\u001e4\u001e\u0011h\u0016mul0O [&J"));
      }

      try {
         if (sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().spr_u201C_/* $VF was: spr“ */() instanceof sprbne) {
            this.spr_u201D_ = sprjme.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
         } else {
            this.spr_u201D_ = sprjme.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         }
      } catch (Exception exception) {
         throw new sprcbd(
            new StringBuilder().insert(0, sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y>m2`5,$cp|1~#ipo?b$i>xj,")).append(exception.getMessage()).toString(), exception
         );
      }

      this.spr_u2031_ = new sprhtc(this.spr_u201D_.spr_u2520__u21C7_/* $VF was: spr┠⇇ */());
      int i;
      if ((i = this.spr_u2031_.spr_u2580__u2022_/* $VF was: spr▀• */()) == sprite.spr_u203C_.spr_u2540_/* $VF was: spr╀ */().intValue()) {
         this.spr_u203C_ = new sprhuc(this.spr_u201D_.spr_u2534__u00AE_/* $VF was: spr┴® */());
      } else if (i == sprite.spr_u2020_.spr_u2540_/* $VF was: spr╀ */().intValue()) {
         this.spr_u203C_ = new sprkcd(this.spr_u201D_.spr_u2534__u00AE_/* $VF was: spr┴® */());
      } else if (i == sprite.spr_u2031_.spr_u2540_/* $VF was: spr╀ */().intValue()) {
         this.spr_u203C_ = new sprpvc(this.spr_u201D_.spr_u2534__u00AE_/* $VF was: spr┴® */());
      } else if (i == sprite.spr_u201D_.spr_u2540_/* $VF was: spr╀ */().intValue()) {
         this.spr_u203C_ = new sprcyc(this.spr_u201D_.spr_u2534__u00AE_/* $VF was: spr┴® */());
      } else {
         throw new sprcbd(new StringBuilder().insert(0, sprcno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000P>P:I;\u001e&['H<]0\u001e!G%[o\u001e")).append(i).toString());
      }
   }

   public sprhtc spr_u00A7__u2022_/* $VF was: spr§• */() {
      return this.spr_u2031_;
   }

   public sprnzc(sprfud sprfud) throws sprcbd {
      this(sprcue.spr_u2531__u201C_/* $VF was: spr┱“ */(sprfud.spr_u2509__u201D_/* $VF was: spr┉” */().spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u2579__u21C6_/* $VF was: spr╹⇆ */());
   }

   public sprazc spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u203C_;
   }
}
