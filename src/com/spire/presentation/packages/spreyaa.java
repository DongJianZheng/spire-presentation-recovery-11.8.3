package com.spire.presentation.packages;

public class spreyaa {
   public long spr_u2020_;
   public byte[] spr_u2026_;
   public long spr_u203C_;
   public byte[] spr_u201D_;
   public byte[] spr_u2031_;

   public spreyaa() {
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 40 + (int)(this.spr_u203C_ & 4294967295L);
   }

   public static spreyaa spr_u258F__u258D_/* $VF was: spr▏▍ */(spreen spreen, int i) throws Exception {
      spreyaa a = new spreyaa();
      a.spr_u2020_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u201D_ = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 16);
      a.spr_u2031_ = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 16);
      a.spr_u203C_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u2026_ = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, i);
      return a;
   }

   public void spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 0, (int)(this.spr_u2020_ & 4294967295L));
      System.arraycopy(this.spr_u201D_, 0, abyte, i + 4, this.spr_u201D_.length);
      System.arraycopy(this.spr_u2031_, 0, abyte, i + 4 + this.spr_u201D_.length, this.spr_u2031_.length);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4 + this.spr_u201D_.length + this.spr_u2031_.length, (int)(this.spr_u203C_ & 4294967295L));
      System.arraycopy(this.spr_u2026_, 0, abyte, i + 4 + this.spr_u201D_.length + this.spr_u2031_.length + 4, this.spr_u2026_.length);
   }

   public spreyaa(String s, long i) {
      this.spr_u2020_ = 16L;
      this.spr_u201D_ = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().spr_u21C7_/* $VF was: spr⇇ */();
      sprazaa sprazaa = new sprazaa(s, this.spr_u201D_, i);
      byte[] abyte = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().spr_u21C7_/* $VF was: spr⇇ */();
      spryxaa a;
      this.spr_u2031_ = (a = sprazaa.spr_u257F__u25A5_/* $VF was: spr╿▥ */(0)).spr_u2520_/* $VF was: spr┠ */(abyte);
      this.spr_u203C_ = 20L;
      sprwtha ax = new spriaia();
      this.spr_u2026_ = a.spr_u2520_/* $VF was: spr┠ */(ax.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte));
   }
}
