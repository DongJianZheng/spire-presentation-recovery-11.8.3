package com.spire.presentation.packages;

@sprtea
public class sprnlo extends spryjo {
   private int[] spr_u203C_;
   private int[] spr_u201D_;
   private int[] spr_u2031_;

   @Override
   public sprmrn spr_u250F__u2515_/* $VF was: spr┏┕ */(sprsuja[] asprsuja, sprwbp[] asprwbp) {
      sprmrn sprmrn = new sprmrn();

      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         sprsuja sprsujaxx = asprsuja[this.spr_u2031_[i]];
         sprsuja sprsujax = asprsuja[this.spr_u201D_[i]];
         sprsuja sprsujaxx__local17_18 = asprsuja[this.spr_u203C_[i]];
         sprwbp sprwbpxx = asprwbp[this.spr_u2031_[i]];
         sprwbp sprwbpx = asprwbp[this.spr_u201D_[i]];
         sprwbp sprwbpxx__local20_17 = asprwbp[this.spr_u203C_[i]];
         sprsuja[] asprsuja1 = new sprsuja[3];
         boolean flag = true;
         asprsuja1[0] = sprsujaxx__local17_18;
         asprsuja1[1] = sprsujax;
         asprsuja1[2] = sprsujaxx__local17_18;
         sprxln sprxln = com.spire.presentation.packages.sprxln.spr_u257E__u2509_/* $VF was: spr╾┉ */(asprsuja1, false, true);
         sprlrn sprlrn = new sprlrn(sprxln.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), sprsujaxx__local17_18);
         sprlrn.spr_u2557__u250A_/* $VF was: spr╗┊ */(sprwbpxx__local20_17);
         sprwbp[] asprwbp1 = new sprwbp[3];
         boolean flag1 = true;
         asprwbp1[0] = sprwbpxx__local20_17;
         asprwbp1[1] = sprwbpx;
         asprwbp1[2] = sprwbpxx__local20_17;
         sprlrn.spr_u215B__u250A_/* $VF was: spr⅛┊ */(asprwbp1);
         sprxln.spr_u2502__u2013_/* $VF was: spr│– */(sprlrn.spr_u2516__u250B_/* $VF was: spr┖┋ */() ? sprlrn : null);
         i++;
         sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln);
      }

      return sprmrn;
   }

   @Override
   public void spr_u2508__u2518_/* $VF was: spr┈┘ */(sprhio sprhio, int i) {
      int l = 0;
      int[] aint3 = new int[i];
      boolean flag2 = true;
      this.spr_u2031_ = aint3;
      int[] aint2 = new int[i];
      boolean flag1 = true;
      this.spr_u201D_ = aint2;
      int[] aint1 = new int[i];
      boolean flag = true;
      this.spr_u203C_ = aint1;

      for (int j = 0; l < i; l = j) {
         this.spr_u2031_[j] = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         this.spr_u201D_[j] = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         int[] aint = this.spr_u203C_;
         int i1 = j;
         int k = sprhio.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         j++;
         aint[i1] = k;
      }
   }
}
