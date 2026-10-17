package com.spire.presentation.packages;

@sprtea
public class sprbip {
   private byte[] spr_u2031_;

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2031_.length;
   }

   public static sprbip spr_u251A__u2526_/* $VF was: spr┚┦ */(sprbhp sprbhp, int i) {
      sprbip sprbip = new sprbip();
      long j = sprbhp.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
      int k;
      sprbhp sprbhpx;
      switch (sprbhp.spr_u2532__u251E_/* $VF was: spr┲┞ */()) {
         case 0:

            k = spr_u2510__u2526_/* $VF was: spr┐┦ */(i);
            sprbhpx = sprbhp;
            break;
         case 3:
            sprbhpx = sprbhp;
            k = spr_u25CF__u2526_/* $VF was: spr●┦ */(sprbhp);
            break;
         default:
            throw new IllegalStateException(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("hmVmRtS#~E{#{GnfQf^w\u001deRqPbI-"));
      }

      sprbhpx.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(j);
      sprbip.spr_u2031_ = sprbhp.spr_u2046__u2514_/* $VF was: spr⁆└ */(k);
      return sprbip;
   }

   public void spr_u2476__u2526_/* $VF was: spr⑶┦ */(sprsjp sprsjp) {
      sprsjp.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
   }

   private static int spr_u2510__u2526_(int arg0) {
      int recoveredValue0 = (arg0 + 1);
      return (int)(recoveredValue0);
   }

   private static int spr_u25CF__u2526_(com.spire.presentation.packages.sprbhp arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprbhp)(arg0)).spr_u215B__u251E_();
      int recoveredValue1 = (recoveredValue0 & 65535);
      int recoveredValue2 = (recoveredValue1 * 3);
      int recoveredValue3 = (3 + recoveredValue2);
      int recoveredValue4 = (recoveredValue3 + 2);
      return (int)(recoveredValue4);
   }
}
