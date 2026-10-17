package com.spire.presentation.packages;

import java.io.IOException;

@sprtea
public class sprdye extends sprgbf {
   public static sprdye spr_u2102__u222D_/* $VF was: sprℂ∭ */(sproug sproug) {
      return new sprdye(sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */(), true);
   }

   

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) {
      return sproen.spr_u25A4__u2502_/* $VF was: spr▤│ */((boolean)i, this.spr_u201D_.length);
   }

   public static sprdye spr_u2528__u222E_/* $VF was: spr┨∮ */(sprgbf sprgbf) {
      return (sprdye)sprgbf.spr_u253C__u201D_/* $VF was: spr┼” */();
   }

   @Override
   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   

   

   

   @Override
   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return this;
   }

   

   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      int j = this.spr_u201D_[0] & 255;
      int k = this.spr_u201D_.length - 1;
      byte b0 = this.spr_u201D_[k];
      byte b1 = (byte)(this.spr_u201D_[k] & 255 << j);
      if (b0 == b1) {
         sproen.spr_u2510__u2502_/* $VF was: spr┐│ */((boolean)i, 3, this.spr_u201D_);
      } else {
         sproen.spr_u3027__u2502_/* $VF was: spr〧│ */((boolean)i, 3, this.spr_u201D_, 0, k, b1);
      }
   }

   

   @Override
   public boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */() {
      return false;
   }


   public sprdye(byte[] arg0, boolean arg1) {
      super((byte[])(arg0), (boolean)(arg1));
      return;
   }

   public sprdye(com.spire.presentation.packages.sprco arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprxgf recoveredValue0 = ((com.spire.presentation.packages.sprco)(arg0)).spr_u201C_();
      java.lang.String recoveredValue1 = "DER";
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprxgf)(recoveredValue0)).spr_u2339__u201C_((java.lang.String)(recoveredValue1));
      super((byte[])(recoveredValue2), (int)(0));
      return;
   }

   public sprdye(byte arg0, int arg1) {
      super((byte)(arg0), (int)(arg1));
      return;
   }

   public sprdye(int arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprdye.spr_u2587__u201D_((int)(arg0));
      int recoveredValue1 = com.spire.presentation.packages.sprdye.spr_u2476__u201D_((int)(arg0));
      super((byte[])(recoveredValue0), (int)(recoveredValue1));
      return;
   }

   public sprdye(byte[] arg0, int arg1) {
      super((byte[])(arg0), (int)(arg1));
      return;
   }

   public sprdye(byte[] arg0) {
      this((byte[])(arg0), (int)(0));
      return;
   }
}
