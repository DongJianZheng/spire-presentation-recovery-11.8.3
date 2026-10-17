package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class spraxn extends sprrzn implements sprky {
   @sprtea
   public sprdz spr_u2593__u00A7_/* $VF was: spr▓§ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprrob.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a@#A>"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprutn(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public spraxn spr_u2522__u2512_/* $VF was: spr┢┒ */(sprutn sprutn) {
      if (sprutn == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprutn);
      return this;
   }

   @sprtea
   public sprqsn spr_u2515__u250F_/* $VF was: spr┕┏ */() {
      sprnco sprnco;
      if ((sprnco = this.spr_u2022__u250E_/* $VF was: spr•┎ */("BackColor")) != null) {
         sprnco.spr_u25A2__u2511_/* $VF was: spr▢┑ */(new sprsjo("Color", sprxmo.spr_u2020_));
      }

      return sprnco == null ? null : new sprqsn(sprnco);
   }

   @sprtea
   public spraxn(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public spraxn(String s) {
      super(s);
   }

   @sprtea
   public spraxn() {
      super(sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\tL\u0014X\u0013]5Q\u0002"));
   }

   @sprtea
   public spraxn spr_u00A7__u250F_/* $VF was: spr§┏ */(sprqsn sprqsn) {
      if (sprqsn == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */("BackColor");
         return this;
      } else {
         sprqsn.spr_u232D__u250E_/* $VF was: spr⌭┎ */("BackColor");
         this.spr_u2525__u250E_/* $VF was: spr┥┎ */(sprqsn);
         return this;
      }
   }

   @sprtea
   public Boolean spr_u254B__u2512_/* $VF was: spr╋┒ */() {
      String s;
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprrob.spr_u2156__u201C_/* $VF was: spr⅖“ */("j2[/A.")), null)
            && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? Integer.parseInt(s) == 1
         : false;
   }

   @sprtea
   public spraxn spr_u2122__u250F_/* $VF was: spr™┏ */(Boolean obool) {
      if (obool == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u001eM\u0003W\u0002"));
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprrob.spr_u2156__u201C_/* $VF was: spr⅖“ */("j2[/A."), Integer.toString(obool ? 1 : 0));
         return this;
      }
   }
}
