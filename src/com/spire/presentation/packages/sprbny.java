package com.spire.presentation.packages;

public class sprbny {
   public short spr_u2020_;
   public int spr_u2026_;
   public char[] spr_u203C_;
   public int spr_u201D_;
   public short spr_u2031_;

   public void spr_u2019__u258D_/* $VF was: spr’▍ */(byte[] abyte, int i) {
      if (abyte.length >= this.spr_u2026__u21A0_/* $VF was: spr…↠ */() + i) {
         int a;
         for (int k = a = 0; k < this.spr_u203C_.length; k = a) {
            int l = i++;
            byte b0 = (byte)this.spr_u203C_[a];
            a++;
            abyte[l] = b0;
         }

         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u2026_);
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 4, this.spr_u2031_);
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 6, this.spr_u2020_);
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 8, this.spr_u201D_);
      }
   }

   public int spr_u2026__u21A0_/* $VF was: spr…↠ */() {
      return (this.spr_u203C_ == null ? 0 : this.spr_u203C_.length) + 12;
   }

   private sprbny() {
      super();
      this.spr_u2031_ = (short)0;
      this.spr_u2020_ = (short)0;
   }

   public sprbny(com.spire.presentation.packages.sprypy arg0) {
      this();
   }
}
