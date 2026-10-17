package com.spire.presentation.packages;

public class sprkoy {
   public long spr_u00A9_;
   public long spr_u2019_;
   public long spr_u00B6_;
   public long spr_u201C_;
   public int spr_u2018_;
   public sprjty spr_u2020_ = new sprjty();
   public long spr_u2026_;
   public int spr_u203C_;
   public String spr_u201D_;
   public long spr_u2031_;

   public static sprkoy spr_u25D0__u258D_/* $VF was: spr◐▍ */(spreen spreen, long i) throws Exception {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != spreen);
      long a = 32L;
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((32L & 4294967295L) < (i & 4294967295L));
      sprkoy ax = new sprkoy();
      ax.spr_u2020_ = sprjty.spr_u2523__u2588_/* $VF was: spr┣█ */(spreen);
      ax.spr_u2026_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      ax.spr_u203C_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      ax.spr_u2018_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      ax.spr_u00A9_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      if ((ax.spr_u00A9_ & 4294967295L) == 0L) {
         ax.spr_u00A9_ = 40L;
      }

      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((ax.spr_u00A9_ & 4294967295L) % 8L == 0L);
      ax.spr_u2019_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      ax.spr_u2031_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      ax.spr_u00B6_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      long axx;
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(((axx = (i & 4294967295L) - (a & 4294967295L)) & 4294967295L) % 2L == 0L);
      int l = (int)((axx & 4294967295L) / 2L - 1L);
      char[] achar = new sprfkha().spr_u25A5__u215B_/* $VF was: spr▥⅛ */(sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, l * 2), 0, l * 2);
      sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 2);
      ax.spr_u201D_ = new String(achar);
      return ax;
   }

   public boolean spr_u2551__u258C_/* $VF was: spr║▌ */() {
      if (this.spr_u2020_.spr_u2584__u258C_/* $VF was: spr▄▌ */()) {
         return false;
      }

      switch (this.spr_u2018_) {
         case 0:
         case 32772:

            return true;
         default:
            return false;
      }
   }

   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2020_.spr_u2031_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2026_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2018_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u00A9_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2019_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2031_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u00B6_);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(new sprfkha().spr_u2544__u215C_/* $VF was: spr╄⅜ */(this.spr_u201D_.toCharArray()));
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)0);
   }

   public sprkoy() {
      this.spr_u2020_.spr_u3180__u258C_/* $VF was: sprㆀ▌ */(true);
      this.spr_u2026_ = 0L;
      this.spr_u203C_ = 26625;
      this.spr_u2018_ = 32772;
      this.spr_u00A9_ = 40L;
      this.spr_u2019_ = 1L;
      this.spr_u2031_ = 0L;
      this.spr_u00B6_ = 0L;
      this.spr_u201D_ = "Microsoft Base Cryptographic Provider v1.0";
      this.spr_u201C_ = 118L;
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = new sprfkha().spr_u2544__u215C_/* $VF was: spr╄⅜ */(this.spr_u201D_.toCharArray()).length + 2;
      return 32 + i;
   }
}
