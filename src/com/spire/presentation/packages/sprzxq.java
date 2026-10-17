package com.spire.presentation.packages;

public class sprzxq {
   private spruyq spr_u201D_;
   private sprzbr spr_u2031_;

   public sprzxq(spruyq spruyq, sprzbr sprzbr) {
      this.spr_u2031_ = sprzbr;
      this.spr_u201D_ = spruyq;
   }

   public void spr_u2536__u2538_/* $VF was: spr┶┸ */(sprwyq sprwyq) throws Exception {
      this.spr_u2031_.spr_u233C__u252D_/* $VF was: spr⌼┭ */(this.spr_u201D_.spr_u2519__u2538_/* $VF was: spr┙┸ */().spr_u250D__u2538_/* $VF was: spr┍┸ */().spr_u21A0_);
      sprwyq.spr_u2109__u252C_/* $VF was: spr℉┬ */(this.spr_u2031_.spr_u2532__u251E_/* $VF was: spr┲┞ */());
      int a = 0;
      sprwyq sprwyqx;
      switch (sprwyq.spr_u2440__u00AC_/* $VF was: spr⑀¬ */()) {
         case 0:

            a = (int)this.spr_u201D_.spr_u00B6__u00AE_/* $VF was: spr¶® */().spr_u2509__u00AE_/* $VF was: spr┉® */();
            sprwyqx = sprwyq;
            break;
         case 3:
            a = (this.spr_u2031_.spr_u215B__u251E_/* $VF was: spr⅛┞ */() & 65535) * 3 + 2;
         default:
            sprwyqx = sprwyq;
      }

      byte[] abyte1 = new byte[a];
      boolean flag = true;
      sprwyqx.spr_u233A__u00AE_/* $VF was: spr⌺® */(abyte1);

      int a__local33_11;
      for (int k = a__local33_11 = 0; k < sprwyq.spr_u2534__u00AE_/* $VF was: spr┴® */().length; k = a__local33_11) {
         byte[] abyte = sprwyq.spr_u2534__u00AE_/* $VF was: spr┴® */();
         int l = a__local33_11;
         byte b0 = this.spr_u2031_.spr_u2532__u251E_/* $VF was: spr┲┞ */();
         a__local33_11++;
         abyte[l] = b0;
      }
   }
}
