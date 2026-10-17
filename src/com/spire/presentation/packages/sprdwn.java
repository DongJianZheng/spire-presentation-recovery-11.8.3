package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprdwn extends sprrzn {
   @sprtea
   public sprdwn spr_u322D__u20DF__u2512_/* $VF was: spr㈭⃟┒ */(spreco spreco) {
      if (spreco == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(spreco);
      return this;
   }

   @sprtea
   public sprdwn() {
      super(sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("(t\u0019i\u0003\u007f\u0004c\u0003\u007f"));
   }

   @sprtea
   public sprdwn(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprdz spr_u25A1__u201D_/* $VF was: spr□” */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */("Extension");
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new spreco(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }
}
