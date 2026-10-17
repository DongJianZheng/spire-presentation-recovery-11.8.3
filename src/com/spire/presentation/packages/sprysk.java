package com.spire.presentation.packages;

public class sprysk {
   private int spr_u2020_;
   private final byte[] spr_u2026_;
   private final byte[] spr_u203C_;
   private long spr_u201D_;
   public final com.spire.presentation.packages.sprltk spr_u2031_;

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2020_ = 0;
      this.spr_u201D_ = 0L;
   }

   public void spr_u322D__u20DF__u2447_/* $VF was: spr㈭⃟⑇ */() {
      if (this.spr_u2020_ > 0) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(sprltk.spr_u2122__u2447_/* $VF was: spr™⑇ */(this.spr_u2031_), (byte)0);
         sprltk.spr_u2018__u2447_/* $VF was: spr‘⑇ */(this.spr_u203C_, 0, this.spr_u2020_, sprltk.spr_u2122__u2447_/* $VF was: spr™⑇ */(this.spr_u2031_));
         sprltk.spr_u2504__u2447_/* $VF was: spr┄⑇ */(this.spr_u2031_, sprltk.spr_u2122__u2447_/* $VF was: spr™⑇ */(this.spr_u2031_));
      }
   }

   public void spr_u2122__u2447_/* $VF was: spr™⑇ */(byte[] abyte, int i, int j) {
      int k = 16 - this.spr_u2020_;
      int l = 0;
      int i1 = j;
      if (this.spr_u2020_ > 0 && j >= k) {
         System.arraycopy(abyte, i, this.spr_u203C_, this.spr_u2020_, k);
         sprltk.spr_u2018__u2447_/* $VF was: spr‘⑇ */(this.spr_u203C_, 0, 16, sprltk.spr_u2122__u2447_/* $VF was: spr™⑇ */(this.spr_u2031_));
         sprltk.spr_u2504__u2447_/* $VF was: spr┄⑇ */(this.spr_u2031_, sprltk.spr_u2122__u2447_/* $VF was: spr™⑇ */(this.spr_u2031_));
         l += k;
         i1 -= k;
         this.spr_u2020_ = 0;
      }

      for (int j1 = i1; j1 >= 16; j1 = i1) {
         sprltk.spr_u2018__u2447_/* $VF was: spr‘⑇ */(abyte, i + l, 16, sprltk.spr_u2122__u2447_/* $VF was: spr™⑇ */(this.spr_u2031_));
         l += 16;
         sprltk.spr_u2504__u2447_/* $VF was: spr┄⑇ */(this.spr_u2031_, sprltk.spr_u2122__u2447_/* $VF was: spr™⑇ */(this.spr_u2031_));
         i1 -= 16;
      }

      if (i1 > 0) {
         System.arraycopy(abyte, i + l, this.spr_u203C_, this.spr_u2020_, i1);
         this.spr_u2020_ += i1;
      }

      this.spr_u201D_ += j;
   }

   public void spr_u258A__u2447_/* $VF was: spr▊⑇ */(byte i) {
      this.spr_u2026_[0] = (byte)i;
      this.spr_u2122__u2447_/* $VF was: spr™⑇ */(this.spr_u2026_, 0, 1);
   }

   public long spr_u2587__u2447_/* $VF was: spr▇⑇ */() {
      return this.spr_u201D_;
   }


   public sprysk(com.spire.presentation.packages.sprltk arg0, com.spire.presentation.packages.sprdtk arg1) {
      this((com.spire.presentation.packages.sprltk)(arg0));
      return;
   }

   private sprysk(com.spire.presentation.packages.sprltk arg0) {
      this.spr_u2031_ = arg0;
      super();
      byte[] recoveredValue0 = new byte[16];
      this.spr_u203C_ = recoveredValue0;
      byte[] recoveredValue1 = new byte[1];
      this.spr_u2026_ = recoveredValue1;
      return;
   }
}
