package com.spire.presentation.packages;

@sprtea
public class sprdiy extends spraay {
   private Integer spr_u2031_;

   public int spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u2031_ == null) {
         this.spr_u252F__u251E_/* $VF was: spr┯┞ */();
      }

      return this.spr_u2031_;
   }

   public sprdiy(int i) {
      this();
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u25A6__u2543_/* $VF was: spr▦╃ */(abyte);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[0] = (byte)i;
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[1] = (byte)((i & 4294967295L) >> 8 & 255L);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[2] = (byte)((i & 4294967295L) >> 16 & 255L);
      this.spr_u2506__u2544_/* $VF was: spr┆╄ */()[3] = (byte)((i & 4294967295L) >> 24 & 255L);
   }

   public sprdiy() {
      this.spr_u253B__u2584_/* $VF was: spr┻▄ */(1);
   }

   @Override
   public void spr_u252F__u251E_/* $VF was: spr┯┞ */() {
      this.spr_u2031_ = sprtxaa.spr_u2539__u25A5_/* $VF was: spr┹▥ */(this.spr_u2506__u2544_/* $VF was: spr┆╄ */());
   }
}
