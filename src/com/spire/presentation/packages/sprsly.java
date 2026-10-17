package com.spire.presentation.packages;

public class sprsly {
   public sprcmy[] spr_u2020_;
   public long spr_u2026_;
   public long spr_u203C_;
   public byte[] spr_u201D_;
   public long spr_u2031_;

   public byte[] spr_u258A__u258D_/* $VF was: spr▊▍ */(sprbjy sprbjy) {
      byte[] abyte3 = new byte[this.spr_u222B__u2518_/* $VF was: spr∫┘ */()];
      boolean flag = true;
      byte[] abyte = abyte3;
      abyte3 = new byte[8];
      flag = true;
      byte[] a = abyte3;
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(a, 0, (int)(this.spr_u2031_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(a, 4, (int)(this.spr_u203C_ & 4294967295L));
      byte[] ax;
      System.arraycopy(ax = sprbjy.spr_u2327__u258D_/* $VF was: spr⌧▍ */(0L).spr_u2520_/* $VF was: spr┠ */(a), 0, abyte, 0, ax.length);
      System.arraycopy(this.spr_u201D_, 0, abyte, 8, this.spr_u201D_.length);
      abyte3 = new byte[(int)(this.spr_u203C_ & 4294967295L)];
      flag = true;
      a = abyte3;
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte3, 0, (int)(this.spr_u2026_ & 4294967295L));
      int i = 0;
      int j = 4;

      for (int k = i; k < this.spr_u2020_.length; k = i) {
         this.spr_u2020_[i].spr_u2449__u2543_/* $VF was: spr⑉╃ */(j, a);
         sprcmy sprcmy = this.spr_u2020_[i];
         i++;
         j += sprcmy.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      System.arraycopy(ax = sprbjy.spr_u2327__u258D_/* $VF was: spr⌧▍ */(0L).spr_u2520_/* $VF was: spr┠ */(a), 0, abyte, 8 + this.spr_u201D_.length, ax.length);
      return abyte;
   }

   public byte[] spr_u2551__u258D_/* $VF was: spr║▍ */(sprbjy sprbjy, int i) {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != sprbjy);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(0L <= (i & 4294967295L));
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((i & 4294967295L) < (this.spr_u2026_ & 4294967295L));
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((this.spr_u2026_ & 4294967295L) == this.spr_u2020_.length);
      sprcmy sprcmy = this.spr_u2020_[i];
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != sprcmy);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(8L <= (sprcmy.spr_u2031_ & 4294967295L));
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((sprcmy.spr_u2031_ & 4294967295L) + (sprcmy.spr_u201C_ & 4294967295L) <= this.spr_u201D_.length + 8);
      byte[] abyte1 = new byte[(int)(sprcmy.spr_u201C_ & 4294967295L)];
      boolean flag = true;
      byte[] a = abyte1;
      System.arraycopy(this.spr_u201D_, (int)((sprcmy.spr_u2031_ & 4294967295L) - 8L), a, 0, (int)sprcmy.spr_u201C_);
      return sprbjy.spr_u2327__u258D_/* $VF was: spr⌧▍ */(i).spr_u2589__u2506_/* $VF was: spr▉┆ */(a);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = 5 << 4 ^ (2 ^ 5) << 1;
      int i2 = (2 ^ 5) << 4 ^ 2 ^ 5;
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

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprsly spr_u222C__u258D_/* $VF was: spr∬▍ */(spreen spreen, sprbjy sprbjy) throws Exception {
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != spreen);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(sprbjy != null);
      sprsly sprsly = new sprsly();
      sprgny sprgny = sprbjy.spr_u2327__u258D_/* $VF was: spr⌧▍ */(0L);
      byte[] abyte = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 8);
      byte[] abyte1;
      byte[] abyte3 = abyte1 = sprgny.spr_u2589__u2506_/* $VF was: spr▉┆ */(abyte);
      sprsly.spr_u2031_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte1, 0);
      sprsly.spr_u203C_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte3, 4);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((sprsly.spr_u2031_ & 4294967295L) > 8L);
      long j;
      sprsly.spr_u201D_ = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, (int)((j = (sprsly.spr_u2031_ & 4294967295L) - 8L) & 4294967295L));
      sprgny sprgnyx = sprbjy.spr_u2327__u258D_/* $VF was: spr⌧▍ */(0L);
      byte[] abyte2 = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, (int)(sprsly.spr_u203C_ & 4294967295L));
      abyte1 = sprgnyx.spr_u2589__u2506_/* $VF was: spr▉┆ */(abyte2);
      spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != abyte1);
      spreen spreenx = new sprpdja(abyte1);
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         sprsly.spr_u2026_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreenx);
         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(2L <= (sprsly.spr_u2026_ & 4294967295L));
         sprcmy[] asprcmy = new sprcmy[(int)(sprsly.spr_u2026_ & 4294967295L)];
         boolean flag1 = true;
         sprsly.spr_u2020_ = asprcmy;
         long k = 8L;

         int a;
         for (int l = a = 0; l != (sprsly.spr_u2026_ & 4294967295L); l = a) {
            sprcmy sprcmy = com.spire.presentation.packages.sprcmy.spr_u2523__u2588_/* $VF was: spr┣█ */(spreenx);
            spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(null != sprcmy);
            spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(k == sprcmy.spr_u2031_);
            spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */(((k = (k & 4294967295L) + (sprcmy.spr_u201C_ & 4294967295L)) & 4294967295L) <= (j & 4294967295L) + 8L);
            sprsly.spr_u2020_[a++] = sprcmy;
         }

         spramja.spr_u251F__u233E__uFEFF__u2014_/* $VF was: spr┟⌾﻿— */((k & 4294967295L) == (j & 4294967295L) + 8L);
         flag = false;
      } finally {
         if (flag) {
            if (spreenx != null) {
               spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      }

      if (spreenx != null) {
         spreenx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         return sprsly;
      } else {
         return sprsly;
      }
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2020_.length; k = a) {
         sprcmy sprcmy = this.spr_u2020_[a];
         a++;
         i += sprcmy.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      return 8 + this.spr_u201D_.length + 4 + i;
   }
}
