package com.spire.presentation.packages;

public class sprbmg extends sprygg {
   private final sprnil spr_u201D_;
   private final sprnil spr_u2031_ = new sprnil(128);

   @Override
   public void spr_u2022__u2328_/* $VF was: spr•⌨ */(byte[] abyte, int i, int j) {
      this.spr_u2031_.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
   }

   @Override
   public void spr_u252F__u2328_/* $VF was: spr┯⌨ */(byte[] abyte, short i) {
      this.spr_u2547__u2328_/* $VF was: spr╇⌨ */(this.spr_u2031_, abyte, (short)i);
   }

   @Override
   public void spr_u253F__u2247_/* $VF was: spr┿≇ */(byte[] abyte, short i) {
      this.spr_u2547__u2328_/* $VF was: spr╇⌨ */(this.spr_u201D_, abyte, (short)i);
   }

   public sprbmg() {
      super(168, 136);
      this.spr_u201D_ = new sprnil(256);
   }

   @Override
   public void spr_u222E__u2328_/* $VF was: spr∮⌨ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.spr_u2511__u2013_/* $VF was: spr┑– */(abyte, i, j);
   }

   private void spr_u2547__u2328_(com.spire.presentation.packages.sprnil arg0, byte[] arg1, short arg2) {
      ((com.spire.presentation.packages.sprnil)(arg0)).spr_u2504_();
      byte[] recoveredValue0 = new byte[2];
      byte[] recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = (byte)(arg2);
      recoveredValue1[0] = recoveredValue2;
      int recoveredValue3 = (arg2 >> 8);
      byte recoveredValue4 = (byte)(recoveredValue3);
      recoveredValue1[1] = recoveredValue4;
      int recoveredValue5 = arg1.length;
      ((com.spire.presentation.packages.sprnil)(arg0)).spr_u2449_((byte[])(arg1), (int)(0), (int)(recoveredValue5));
      int recoveredValue6 = recoveredValue1.length;
      ((com.spire.presentation.packages.sprnil)(arg0)).spr_u2449_((byte[])(recoveredValue1), (int)(0), (int)(recoveredValue6));
      return;
   }
}
