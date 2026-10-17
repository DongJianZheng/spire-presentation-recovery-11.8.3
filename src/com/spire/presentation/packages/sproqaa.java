package com.spire.presentation.packages;

public class sproqaa {
   public char[] spr_u2020_;
   public int spr_u2026_;
   public short spr_u203C_;
   public short spr_u201D_;
   public int spr_u2031_;

   public void spr_u2019__u258D_/* $VF was: spr’▍ */(byte[] abyte, int i) {
      if (abyte.length >= this.spr_u2026__u21A0_/* $VF was: spr…↠ */() + i) {
         int a;
         for (int k = a = 0; k < this.spr_u2020_.length; k = a) {
            int l = i++;
            byte b0 = (byte)this.spr_u2020_[a];
            a++;
            abyte[l] = b0;
         }

         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u2031_);
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 4, this.spr_u201D_);
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 6, this.spr_u203C_);
         sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 8, this.spr_u2026_);
      }
   }

   public int spr_u2026__u21A0_/* $VF was: spr…↠ */() {
      return (this.spr_u2020_ == null ? 0 : this.spr_u2020_.length) + 12;
   }

   public sproqaa(com.spire.presentation.packages.spropaa arg0) {
      this();
   }

   private sproqaa() {
      super();
      this.spr_u2031_ = 0;
      this.spr_u201D_ = (short)0;
      this.spr_u203C_ = (short)0;
      this.spr_u2026_ = 0;
   }
}
