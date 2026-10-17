package com.spire.presentation.packages;

public class sprcxr extends sprhds {
   private Boolean spr_u2031_;

   public sprcxr(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u2120__u2543_/* $VF was: spr℠╃ */(sprhzr.spr_u201D_);
   }

   public boolean spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u252F__u251E_/* $VF was: spr┯┞ */();
      }

      return this.spr_u2031_;
   }

   @Override
   public void spr_u252F__u251E_/* $VF was: spr┯┞ */() {
      this.spr_u2031_ = this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[0] != 0;
   }

   public sprcxr(boolean i) {
      byte[] abyte = new byte[0];
      boolean flag = true;
      this.spr_u25A6__u2543_/* $VF was: spr▦╃ */(abyte);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[0] = (byte)(i ? 1 : 0);
      this.spr_u2120__u2543_/* $VF was: spr℠╃ */(sprhzr.spr_u201D_);
   }
}
