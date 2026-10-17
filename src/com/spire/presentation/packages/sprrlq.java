package com.spire.presentation.packages;

public class sprrlq {
   private long spr_u2018_;
   private sprltq spr_u2020_;
   private sprltq spr_u2026_;
   private sprltq spr_u203C_;
   public sprlpq[] spr_u201D_;
   public sprltq spr_u2031_;

   public void spr_u253A__u2503_/* $VF was: spr┺┃ */(spreen spreen) throws Exception {
      sprujo sprujo = new sprujo(spreen);
      this.spr_u2018_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      if ((this.spr_u2018_ & 4294967295L) == 1717793908L) {
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(12L, 0);
         byte[] a;
         long ax = (((a = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(4))[0] & 255) << 24) + ((a[1] & 255) << 16) + ((a[2] & 255) << 8) + ((a[3] & 255) << 0)
            & 4294967295L;
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(ax & 4294967295L, 0);
         this.spr_u2018_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      }

      this.spr_u2031_ = sprltq.spr_u2533__u252C_/* $VF was: spr┳┬ */(sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535);
      this.spr_u203C_ = sprltq.spr_u2533__u252C_/* $VF was: spr┳┬ */(sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535);
      this.spr_u2026_ = sprltq.spr_u2533__u252C_/* $VF was: spr┳┬ */(sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535);
      this.spr_u2020_ = sprltq.spr_u2533__u252C_/* $VF was: spr┳┬ */(sprujo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535);
      sprlpq[] asprlpq = new sprlpq[sprltq.spr_u258D__u252C_/* $VF was: spr▍┬ */(this.spr_u2031_)];
      boolean flag = true;
      this.spr_u201D_ = asprlpq;

      int j;
      for (int k = j = 0; k < sprltq.spr_u258D__u252C_/* $VF was: spr▍┬ */(this.spr_u2031_); k = j) {
         sprlpq sprlpq = new sprlpq();
         sprlpq.spr_u253A__u2503_/* $VF was: spr┺┃ */(spreen);
         this.spr_u201D_[j++] = sprlpq;
      }
   }
}
