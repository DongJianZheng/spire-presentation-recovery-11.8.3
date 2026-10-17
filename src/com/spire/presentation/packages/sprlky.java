package com.spire.presentation.packages;

public class sprlky {
   public long spr_u2020_;
   public byte[] spr_u2026_;
   public byte[] spr_u203C_;
   public long spr_u201D_;
   public byte[] spr_u2031_;

   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)(this.spr_u201D_ & 4294967295L));
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2026_);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u203C_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)(this.spr_u2020_ & 4294967295L));
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_);
   }

   public sprlky(String s, long i) {
      this.spr_u201D_ = 16L;
      this.spr_u2026_ = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().spr_u21C7_/* $VF was: spr⇇ */();
      sprbjy sprbjy = new sprbjy(s, this.spr_u2026_, i);

      sprgny sprgny;
      try {
         sprgny = sprbjy.spr_u2327__u258D_/* $VF was: spr⌧▍ */(0L);
      } finally {
         if (sprbjy != null) {
            sprbjy.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }

      byte[] a = sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().spr_u21C7_/* $VF was: spr⇇ */();
      this.spr_u203C_ = sprgny.spr_u2520_/* $VF was: spr┠ */(a);
      this.spr_u2020_ = 20L;
      sprwtha ax = new spriaia();
      this.spr_u2031_ = sprgny.spr_u2520_/* $VF was: spr┠ */(ax.spr_u2518__u215C_/* $VF was: spr┘⅜ */(a));
   }

   public static sprlky spr_u258F__u258D_/* $VF was: spr▏▍ */(spreen spreen, int i) throws Exception {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != spreen);
      sprlky a = new sprlky();
      a.spr_u201D_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u2026_ = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 16);
      a.spr_u203C_ = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 16);
      a.spr_u2020_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u2031_ = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, i);
      return a;
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 40 + (int)(this.spr_u2020_ & 4294967295L);
   }

   public sprlky() {
   }
}
