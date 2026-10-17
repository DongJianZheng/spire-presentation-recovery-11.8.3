package com.spire.presentation.packages;

public class sprtcda extends sprrtca {
   private int spr_u2031_ = -1;

   @Override
   public int spr_u2501__u00A9_/* $VF was: spr━© */() {
      if (this.spr_u2031_ != -1) {
         int i = this.spr_u2031_;
         this.spr_u2031_ = -1;
         return i;
      } else {
         return super.spr_u2501__u00A9_/* $VF was: spr━© */();
      }
   }

   public sprtcda(spreen spreen) {
      super(spreen);
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_ != -1 && j > 0) {
         abyte[i] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(this.spr_u2031_, 9);
         this.spr_u2031_ = -1;
         return 1;
      } else {
         return super.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
      }
   }

   public void spr_u257E__u2158_/* $VF was: spr╾⅘ */(int i) {
      if (this.spr_u2031_ != -1) {
         throw new spreica(sprksy.spr_u2156__u201C_/* $VF was: spr⅖“ */(",O\u0001\u000e\u0000@\u0003WO^\u001a]\u0007\u000e\rO\fEOA\u0001KOL\u0016Z\n"));
      }

      this.spr_u2031_ = i & 0xFF;
   }
}
