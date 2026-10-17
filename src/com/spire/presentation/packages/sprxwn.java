package com.spire.presentation.packages;

@sprtea
public class sprxwn extends sprrzn {
   @sprtea
   public sprxwn(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprxwn() {
      super(sprqks.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\b\u001b\u0000\u0019\u0003\b"));
   }

   @sprtea
   public sprxwn spr_u2506__u2512_/* $VF was: spr┆┒ */(Double d0) {
      if (d0 == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */("Position");
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */("Position", d0.toString());
         return this;
      }
   }

   @sprtea
   public Double spr_u25A6_/* $VF was: spr▦ */() {
      String s;
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */("Position"), null)
            && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? sprssja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
         : null;
   }

   @sprtea
   public sprxwn spr_u250F__u250F_/* $VF was: spr┏┏ */(sprqsn sprqsn) {
      if (sprqsn == null) {
         throw new IllegalArgumentException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("毠風舧＼\u0016[9['］乯穎"));
      }

      this.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprqsn);
      return this;
   }

   @sprtea
   public sprqsn spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      sprnco sprnco;
      return (sprnco = this.spr_u2022__u250E_/* $VF was: spr•┎ */("Color")) == null ? null : new sprqsn(sprnco);
   }

   @sprtea
   public sprxwn(sprqsn sprqsn) {
      this();
      this.spr_u250F__u250F_/* $VF was: spr┏┏ */(sprqsn);
   }

   @sprtea
   public sprxwn(Double d0, sprqsn sprqsn) {
      this();
      this.spr_u250F__u250F_/* $VF was: spr┏┏ */(sprqsn).spr_u2506__u2512_/* $VF was: spr┆┒ */(d0);
   }
}
