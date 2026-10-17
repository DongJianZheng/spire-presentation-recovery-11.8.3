package com.spire.presentation.packages;

@sprtea
public abstract class sprvko extends spryjo {
   private int[] spr_u201D_;
   private int[] spr_u2031_;

   public abstract sprqgp spr_u257C__u2518_/* $VF was: spr╼┘ */(sprgeja sprgeja);

   @Override
   public void spr_u2508__u2518_/* $VF was: spr┈┘ */(sprhio sprhio, int i) {
      int l = 0;
      int[] aint2 = new int[i];
      boolean flag1 = true;
      this.spr_u2031_ = aint2;
      int[] aint1 = new int[i];
      boolean flag = true;
      this.spr_u201D_ = aint1;

      for (int j = 0; l < i; l = j) {
         this.spr_u2031_[j] = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         int[] aint = this.spr_u201D_;
         int i1 = j;
         int k = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         j++;
         aint[i1] = k;
      }
   }

   @Override
   public sprmrn spr_u250F__u2515_/* $VF was: spr┏┕ */(sprsuja[] asprsuja, sprwbp[] asprwbp) {
      sprmrn sprmrn = new sprmrn();

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         sprsuja sprsujax = asprsuja[this.spr_u2031_[i]];
         sprwbp sprwbpx = asprwbp[this.spr_u2031_[i]];
         sprsuja sprsujax__local38_18 = asprsuja[this.spr_u201D_[i]];
         sprwbp sprwbpx__local39_17 = asprwbp[this.spr_u201D_[i]];
         sprgeja sprgeja = com.spire.presentation.packages.sprgeja.spr_u2530__u2153_/* $VF was: spr┰⅓ */(
            sprsujax__local38_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsujax__local38_18.spr_u3181_(), sprsujax__local38_18.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprsujax__local38_18.spr_u3181_()
         );
         sprgdp sprgdp = new sprgdp(sprgeja, sprwbpx__local39_17, sprwbpx__local39_17);
         sprxln sprxln = com.spire.presentation.packages.sprxln.spr_u21A1__u250A_/* $VF was: spr↡┊ */(sprgeja);
         sprxln.spr_u2502__u2013_/* $VF was: spr│– */(sprgdp);
         i++;
         sprxln.spr_u2595__u2508_/* $VF was: spr▕┈ */(this.spr_u257C__u2518_/* $VF was: spr╼┘ */(sprgeja));
         sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln);
      }

      return sprmrn;
   }
}
