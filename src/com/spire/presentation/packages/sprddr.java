package com.spire.presentation.packages;

public class sprddr {
   private sprpdja spr_u2020_;
   private int spr_u2026_;
   private sprvrx<Integer> spr_u203C_ = new sprvrx<>();
   private int spr_u201D_;
   private byte spr_u2031_;

   public void spr_u232D__u2539_/* $VF was: spr⌭┹ */(byte[] abyte) throws Exception {
      if (this.spr_u203C_.size() == 0) {
         this.spr_u203C_.add(0);
      }

      this.spr_u2020_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      this.spr_u2026_ += abyte.length;
      this.spr_u203C_.add(this.spr_u2026_);
   }

   public sprfar spr_u252E__u2538_/* $VF was: spr┮┸ */() throws Exception {
      sprfar sprfar = new sprfar();
      this.spr_u2020_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      sprfar.spr_u2326__u2538_/* $VF was: spr⌦┸ */(this.spr_u2020_.spr_u2584__u222B_/* $VF was: spr▄∫ */());
      sprfar.spr_u2588__u2538_/* $VF was: spr█┸ */(this.spr_u203C_.size() - 1);
      sprfar.spr_u2508__u2538_/* $VF was: spr┈┸ */(sprhbga.spr_u322C__u20DD__u2042__uFEFF__u2014_/* $VF was: spr㈬⃝⁂﻿— */(this.spr_u203C_.toArray(), null));
      sprfar.spr_u25CF__u2538_/* $VF was: spr●┸ */(this.spr_u2031_);
      return sprfar;
   }

   public sprddr(byte i) throws Exception {
      this.spr_u2026_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u2020_ = new sprpdja();
      this.spr_u2031_ = (byte)i;
   }
}
