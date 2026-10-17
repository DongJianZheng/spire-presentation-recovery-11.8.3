package com.spire.presentation.packages;

public class sprjur extends sprhds {
   private Integer spr_u2031_;

   public sprjur(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
      this.spr_u2120__u2543_/* $VF was: spr℠╃ */(sprhzr.spr_u2018_);
   }

   @Override
   public void spr_u252F__u251E_/* $VF was: spr┯┞ */() {
      this.spr_u2031_ = sprtxaa.spr_u2539__u25A5_/* $VF was: spr┹▥ */(this.spr_u2506__u2544_/* $VF was: spr┆╄ */());
   }

   public int spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u2031_ == null || this.spr_u2031_.equals(null) && this.spr_u2031_.equals("")) {
         this.spr_u252F__u251E_/* $VF was: spr┯┞ */();
      }

      return this.spr_u2031_;
   }

   public sprjur(int i) {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u25A6__u2543_/* $VF was: spr▦╃ */(abyte);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[0] = (byte)i;
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[1] = (byte)((i & 4294967295L) >> 8 & 255L);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[2] = (byte)((i & 4294967295L) >> 16 & 255L);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[3] = (byte)((i & 4294967295L) >> 24 & 255L);
      this.spr_u2120__u2543_/* $VF was: spr℠╃ */(sprhzr.spr_u2018_);
   }
}
