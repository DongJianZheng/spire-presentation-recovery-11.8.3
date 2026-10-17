package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprnxn extends sprrzn {
   @sprtea
   public sprnxn() {
      super(sprvoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n662.#?"));
   }

   @sprtea
   public sprdz spr_u250C__u250F_/* $VF was: spr┌┏ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0005"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprgyn(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprvio spr_u203C__u250F_/* $VF was: spr‼┏ */(Integer integer) {
      return this.spr_u2516__u2512_/* $VF was: spr┖┒ */(integer).spr_u224C__u00B6_/* $VF was: spr≌¶ */();
   }

   @sprtea
   public sprgyn spr_u2516__u2512_/* $VF was: spr┖┒ */(Integer integer) {
      if (integer != null && integer >= 0) {
         sprdz sprdz = this.spr_u2543__u2031_/* $VF was: spr╃‱ */();
         if (integer >= sprdz.size()) {
            throw new IndexOutOfBoundsException(
               new StringBuilder().insert(0, sprywe.spr_u2156__u201C_/* $VF was: spr⅖“ */("飗寃业伔缽飅舡乔嬋坱s\u0010==6!ｉ")).append(integer).toString()
            );
         } else {
            return new sprgyn((sprnco)sprdz.spr_u232C__u00A9_/* $VF was: spr⌬© */(integer));
         }
      } else {
         throw new NumberFormatException(sprvoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00139>2\"w徟頬好仙笓仙j"));
      }
   }

   @sprtea
   public sprnxn(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprnxn spr_u2588__u2512_/* $VF was: spr█┒ */(sprgyn sprgyn) {
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprgyn);
      return this;
   }
}
