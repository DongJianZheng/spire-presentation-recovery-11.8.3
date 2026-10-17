package com.spire.presentation.packages;

import com.spire.presentation.drawing.GradientStop;

public class spreny {
   public sprlry spr_u2026_;
   public sprkoy spr_u203C_;
   public long spr_u201D_;
   public sprlky spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 1;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = (3 ^ 5) << 4 ^ 5 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public boolean spr_u2592__u258C_/* $VF was: spr▒▌ */(sprbjy sprbjy) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != sprbjy);
      sprgny sprgny = sprbjy.spr_u2327__u258D_/* $VF was: spr⌧▍ */(0L);
      byte[] abyte4 = new byte[this.spr_u2031_.spr_u203C_.length + this.spr_u2031_.spr_u2031_.length];
      boolean flag = true;
      byte[] abyte = abyte4;
      System.arraycopy(this.spr_u2031_.spr_u203C_, 0, abyte, 0, this.spr_u2031_.spr_u203C_.length);
      System.arraycopy(this.spr_u2031_.spr_u2031_, 0, abyte, this.spr_u2031_.spr_u203C_.length, this.spr_u2031_.spr_u2031_.length);
      byte[] abyte1 = sprgny.spr_u2589__u2506_/* $VF was: spr▉┆ */(abyte);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != abyte1);
      abyte4 = new byte[this.spr_u2031_.spr_u203C_.length];
      flag = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte1, 0, abyte2, 0, abyte2.length);
      sprwtha sprwtha = new spriaia();

      try {
         byte[] a;
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((a = sprwtha.spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2)).length == (this.spr_u2031_.spr_u2020_ & 4294967295L));

         for (int i = 0; i < a.length; i++) {
            if (a[i] != abyte1[abyte2.length + i]) {
               return false;
            }
         }

         return true;
      } finally {
         ;
      }
   }

   public spreny() {
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int a = this.spr_u203C_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      int j = this.spr_u2031_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      return 12 + a + j;
   }

   public sprbjy spr_u2505__u258D_/* $VF was: spr┅▍ */(String s) throws Exception {
      if (s.length() > 255) {
         throw new sprwjy(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Skb#wbtpplug'jt#slh#klid+#kfidsk'la#wbtpplug'nrps#ef'obpt#skfm'126)"));
      } else if (!this.spr_u203C_.spr_u2551__u258C_/* $VF was: spr║▌ */()) {
         throw new sprpvaa(GradientStop.spr_u2156__u201C_/* $VF was: spr⅖“ */("~%D'I8Z%\\'U>^w\\;Z8O.I:\u001d4\\9\u001d9R#\u001d5XwN\"M'R%I2Yy"));
      } else {
         return new sprbjy(s, this.spr_u2031_.spr_u2026_, this.spr_u203C_.spr_u00A9_);
      }
   }

   public long spr_u25D1__u258D_/* $VF was: spr◑▍ */() {
      return this.spr_u203C_.spr_u2020_.spr_u2031_;
   }

   public static spreny spr_u2523__u2588_/* $VF was: spr┣█ */(spreen spreen) throws Exception {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != spreen);
      spreny a;
      spreny sprenyx = a = new spreny();
      sprenyx.spr_u2026_ = sprlry.spr_u2523__u2588_/* $VF was: spr┣█ */(spreen);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((sprenyx.spr_u2026_.spr_u201D_ & 65535) == 2);
      long ax = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen) & 4294967295L;
      a.spr_u201D_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u203C_ = sprkoy.spr_u25D0__u258D_/* $VF was: spr◐▍ */(spreen, a.spr_u201D_);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(ax == a.spr_u203C_.spr_u2020_.spr_u2031_);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(a.spr_u25D1__u258D_/* $VF was: spr◑▍ */() == a.spr_u203C_.spr_u2020_.spr_u2031_);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(a.spr_u203C_.spr_u2020_.spr_u253B__u258D_/* $VF was: spr┻▍ */());
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((a.spr_u203C_.spr_u2026_ & 4294967295L) == 0L);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(a.spr_u203C_.spr_u203C_ == 26625);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(a.spr_u203C_.spr_u2018_ == 32772);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((a.spr_u203C_.spr_u00A9_ & 4294967295L) >= 40L);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((a.spr_u203C_.spr_u00A9_ & 4294967295L) <= 128L);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((a.spr_u203C_.spr_u2019_ & 4294967295L) == 1L);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((a.spr_u203C_.spr_u00B6_ & 4294967295L) == 0L);
      a.spr_u2031_ = sprlky.spr_u258F__u258D_/* $VF was: spr▏▍ */(spreen, 20);
      return a;
   }

   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      this.spr_u2026_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)(this.spr_u25D1__u258D_/* $VF was: spr◑▍ */() & 4294967295L));
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */((int)(this.spr_u201D_ & 4294967295L));
      this.spr_u203C_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      this.spr_u2031_.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
   }

   public spreny(String s) {
      this.spr_u2026_ = new sprlry();
      this.spr_u2026_.spr_u2031_ = 2;
      this.spr_u2026_.spr_u201D_ = 2;
      this.spr_u203C_ = new sprkoy();
      this.spr_u201D_ = this.spr_u203C_.spr_u201C_;
      this.spr_u2031_ = new sprlky(s, this.spr_u203C_.spr_u00A9_);
   }
}
