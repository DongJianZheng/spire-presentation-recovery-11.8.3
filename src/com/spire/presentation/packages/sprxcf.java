package com.spire.presentation.packages;

import java.security.SecureRandom;

public final class sprxcf implements sprii {
   private int spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      sprtdf sprtdfx;
      sprtdf sprtdfx__local12_14 = sprtdfx = (sprtdf)sprgye;
      this.spr_u2031_ = sprtdfx__local12_14.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      this.spr_u201D_ = sprtdfx__local12_14.spr_u253D__u222D_/* $VF was: spr┽∭ */();
   }

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      byte[] abyte = this.spr_u25A5__u222D_/* $VF was: spr▥∭ */(this.spr_u201D_);
      byte[] abyte1 = this.spr_u2593__u222E_/* $VF was: spr▓∮ */(this.spr_u201D_);
      switch (this.spr_u201D_) {
         case 5:

            sprnef.spr_u2553__u222E_/* $VF was: spr╓∮ */(abyte1, abyte, this.spr_u2031_);
            break;
         case 6:
            sprhcf.spr_u2553__u222E_/* $VF was: spr╓∮ */(abyte1, abyte, this.spr_u2031_);
            break;
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprnmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("T\u0001J\u0001N\u0018OOR\nB\u001aS\u0006U\u0016\u0001\f@\u001bD\bN\u001dXU\u0001"))
                  .append(this.spr_u201D_)
                  .toString()
            );
      }

      return new sprsil(new sprlff(this.spr_u201D_, abyte1), new sprybf(this.spr_u201D_, abyte));
   }

   private byte[] spr_u2593__u222E_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprpwe.spr_u252F__u222D_((int)(arg0));
      byte[] recoveredValue1 = new byte[recoveredValue0];
      return (byte[])(recoveredValue1);
   }

   private byte[] spr_u25A5__u222D_(int arg0) {
      int recoveredValue0 = com.spire.presentation.packages.sprpwe.spr_u257A__u222E_((int)(arg0));
      byte[] recoveredValue1 = new byte[recoveredValue0];
      return (byte[])(recoveredValue1);
   }
}
