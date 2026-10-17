package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprmyn extends sprrzn {
   @sprtea
   public sprmyn(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprmyn() {
      super(sprvdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a[0G"));
   }

   @sprtea
   public sprdz spr_u2328__u2512_/* $VF was: spr⌨┒ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprheb.spr_u2156__u201C_/* $VF was: spr⅖“ */("=8\u0019+"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprvzn(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprmyn spr_u233C__u2512_/* $VF was: spr⌼┒ */(sprvzn sprvzn) {
      if (sprvzn == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprvzn);
      return this;
   }
}
