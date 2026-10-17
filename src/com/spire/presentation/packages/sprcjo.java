package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprcjo extends sprrzn implements Iterable {
   @sprtea
   public sprcjo(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprdz spr_u2521__u250F_/* $VF was: spr┡┏ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(spruci.spr_u2156__u201C_/* $VF was: spr⅖“ */("I#r:o8c\u0013j3k"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprino(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprcjo() {
      super(sprgxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("3i\bp\u0015r\u0019o"));
   }

   @Override
   public Iterator iterator() {
      return this.spr_u2521__u250F_/* $VF was: spr┡┏ */().spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   @sprtea
   public sprcjo spr_u251B__u2512_/* $VF was: spr┛┒ */(sprino sprino) {
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprino);
      return this;
   }
}
