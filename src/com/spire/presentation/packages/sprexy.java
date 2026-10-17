package com.spire.presentation.packages;

public class sprexy extends spraez {
   public static String spr_u2031_ = "sldMasterIdLst";

   public sprexy(String s, String s1, String s2, sprywq sprywq) {
      super(s, s1, s2, sprywq);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      sprnxga sprnxga = this.spr_u2545__u253B_/* $VF was: spr╅┻ */(sprpdz.spr_u2031_);
      if (i >= 0 && i < sprnxga.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
         this.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprnxga.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(i));
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public sprpdz spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprpdz)this.spr_u2545__u253B_/* $VF was: spr╅┻ */(sprpdz.spr_u2031_).spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(i);
   }

   public sprpdz spr_u222D__u2591_/* $VF was: spr∭░ */(int i, int j, sprnxy sprnxy) {
      sprpdz sprpdz = new sprpdz(this.spr_u233C__u2591_/* $VF was: spr⌼░ */(), j, sprnxy);
      sprnxga sprnxga = this.spr_u2545__u253B_/* $VF was: spr╅┻ */(sprpdz.spr_u2031_);
      if (i < sprnxga.spr_u2593__u00AC_/* $VF was: spr▓¬ */() && i >= 0) {
         this.spr_u2580__u253B_/* $VF was: spr▀┻ */(sprpdz, sprnxga.spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(i));
         return sprpdz;
      } else if (i == sprnxga.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
         this.spr_u2522__u253B_/* $VF was: spr┢┻ */(sprpdz, this.spr_u215D__u253A_/* $VF was: spr⅝┺ */());
         return sprpdz;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public sprpdz spr_u322C__u20DD__u2591_/* $VF was: spr㈬⃝░ */(int i, sprnxy sprnxy) {
      sprpdz sprpdz = new sprpdz(this.spr_u233C__u2591_/* $VF was: spr⌼░ */(), i, sprnxy);
      this.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprpdz);
      return sprpdz;
   }

   public void spr_u3020__u2590_/* $VF was: spr〠▐ */(sprpdz sprpdz) {
      this.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprpdz);
   }

   public void spr_u00AE__u2592_/* $VF was: spr®▒ */(int i, sprpdz sprpdz) {
      sprqwq sprqwq = (sprqwq)this.spr_u2545__u253B_/* $VF was: spr╅┻ */(sprpdz.spr_u2031_).spr_uFE3B__uFE3C__uFEFF__u2014_/* $VF was: spr︻︼﻿— */(i);
      this.spr_u2542__u253B_/* $VF was: spr╂┻ */(sprpdz, sprqwq);
   }
}
