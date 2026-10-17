package com.spire.presentation.packages;

public final class spreaia extends sprvzha {
   public static final String spr_u2026_ = "Content Type";
   public static final String spr_u203C_ = "1.2.840.113549.1.9.3";
   private spravha spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u25D0__u2510_/* $VF was: spr◐┐ */() {
      return this.spr_u201D_ == null ? null : sprvuda.spr_u222B__u215E_/* $VF was: spr∫⅞ */(this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()).spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public spreaia(String s) {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.3", "Content Type"));
      this.spr_u201D_ = new spravha(s);
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(this.spr_u25D0__u2510_/* $VF was: spr◐┐ */());
      this.spr_u2031_ = null;
   }

   public spreaia(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja(sprtiha.spr_u2156__u201C_/* $VF was: spr⅖“ */("QhWiPcPE[h@cZr`\u007fDc"));
      }

      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.3", "Content Type"));
      this.spr_u2535__u2584_/* $VF was: spr┵▄ */(abyte);
      this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte);
   }

   public spravha spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      if (this.spr_u2031_ != null) {
         this.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(this.spr_u2031_);
      }

      return this.spr_u201D_;
   }

   public void spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(byte[] abyte) {
      if (abyte != null && spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[0], 6) == 6) {
         sprosda sprosda = new sprosda(abyte);
         this.spr_u201D_ = new spravha(sprvuda.spr_u00B6__u215F_/* $VF was: spr¶⅟ */(sprosda));
         this.spr_u2031_ = null;
      } else {
         throw new sprlcia(sprriia.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0002|\u001fo\u000ei\u001e,\u001bbZC3HT"));
      }
   }

   @Override
   public void spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia sprxaia) {
      super.spr_u2516__u222C__uFEFF__u2014_/* $VF was: spr┖∬﻿— */(sprxaia);
      this.spr_u2031_ = sprxaia.spr_u2556__u00A9_/* $VF was: spr╖© */();
   }

   public spreaia() {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this, sprxaia.class).spr_u2590__u222C__uFEFF__u2014_/* $VF was: spr▐∬﻿— */(new spravha("1.2.840.113549.1.9.3", "Content Type"));
      this.spr_u2031_ = null;
   }
}
