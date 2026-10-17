package com.spire.presentation.packages;

public class sprzmk extends sprgok {
   private sprosm spr_u203C_;
   private sprugk spr_u201D_;
   private sprblk spr_u2031_;

   public sprigm spr_u2512__u2022_/* $VF was: spr┒• */() {
      return this.spr_u203C_.spr_u2512__u2022_/* $VF was: spr┒• */();
   }

   public sprblk spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u2031_;
   }

   public sprzmk(sprlvm sprlvm) throws sprpfk {
      super(sprlvm);
      if (!sprvr.spr_u2031_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprlvm.spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */())) {
         throw new sprpfk(sprgud.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\bu\u0013~\to.u\u0001tGu\boGzG_1X4;5~\u0016n\u0002h\u0013"));
      }

      try {
         if (sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().spr_u201C_/* $VF was: spr“ */() instanceof sprszm) {
            this.spr_u203C_ = sprosm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
         } else {
            this.spr_u203C_ = sprosm.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(sprlvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         }
      } catch (Exception exception) {
         throw new sprpfk(
            new StringBuilder()
               .insert(0, sprqpja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"H\u0016D\u001bCWR\u0018\u0006\u0007G\u0005U\u0012\u0006\u0014I\u0019R\u0012H\u0003\u001cW"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      this.spr_u201D_ = new sprugk(this.spr_u203C_.spr_u2520__u21C7_/* $VF was: spr┠⇇ */());
      int i;
      if ((i = this.spr_u201D_.spr_u2580__u2022_/* $VF was: spr▀• */()) == sprwum.spr_u2026_.spr_u2540_/* $VF was: spr╀ */().intValue()) {
         this.spr_u2031_ = new sprpgk(this.spr_u203C_.spr_u2534__u00AE_/* $VF was: spr┴® */());
      } else if (i == sprwum.spr_u2031_.spr_u2540_/* $VF was: spr╀ */().intValue()) {
         this.spr_u2031_ = new sprfnk(this.spr_u203C_.spr_u2534__u00AE_/* $VF was: spr┴® */());
      } else if (i == sprwum.spr_u2020_.spr_u2540_/* $VF was: spr╀ */().intValue()) {
         this.spr_u2031_ = new sprxpk(this.spr_u203C_.spr_u2534__u00AE_/* $VF was: spr┴® */());
      } else if (i == sprwum.spr_u201D_.spr_u2540_/* $VF was: spr╀ */().intValue()) {
         this.spr_u2031_ = new sprdmk(this.spr_u203C_.spr_u2534__u00AE_/* $VF was: spr┴® */());
      } else {
         throw new sprpfk(
            new StringBuilder().insert(0, sprgud.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\tp\tt\u0010uGh\u0002i\u0011r\u0004~Go\u001ek\u0002!G")).append(i).toString()
         );
      }
   }

   public sprugk spr_u00A7__u2022_/* $VF was: spr§• */() {
      return this.spr_u201D_;
   }

   public sprzmk(sprywl sprywl) throws sprpfk {
      this(sprmnm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprywl.spr_u2509__u201D_/* $VF was: spr┉” */().spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()).spr_u2579__u21C6_/* $VF was: spr╹⇆ */());
   }

   @Override
   public sprco spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u203C_;
   }
}
