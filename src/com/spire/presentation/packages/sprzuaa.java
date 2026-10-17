package com.spire.presentation.packages;

public class sprzuaa {
   public sprjsaa[] spr_u2020_;
   public long spr_u2026_;
   public long spr_u203C_;
   public byte[] spr_u201D_;
   public long spr_u2031_;

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2020_.length; k = a) {
         sprjsaa sprjsaa = this.spr_u2020_[a];
         a++;
         i += sprjsaa.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      return 8 + this.spr_u201D_.length + 4 + i;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static sprzuaa spr_u2513__u25A4_/* $VF was: spr┓▤ */(spreen spreen, sprazaa sprazaa) throws Exception {
      sprzuaa sprzuaa = new sprzuaa();
      spryxaa spryxaa = sprazaa.spr_u257F__u25A5_/* $VF was: spr╿▥ */(0);
      byte[] abyte = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 8);
      byte[] abyte1 = spryxaa.spr_u2589__u2506_/* $VF was: spr▉┆ */(abyte);
      sprzuaa.spr_u203C_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte1, 0);
      sprzuaa.spr_u2031_ = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte1, 4);
      sprzuaa.spr_u201D_ = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, (int)((sprzuaa.spr_u203C_ & 4294967295L) - 8L & 4294967295L));
      spryxaa spryxaax = sprazaa.spr_u257F__u25A5_/* $VF was: spr╿▥ */(0);
      byte[] abyte2 = sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, (int)(sprzuaa.spr_u2031_ & 4294967295L));
      abyte1 = spryxaax.spr_u2589__u2506_/* $VF was: spr▉┆ */(abyte2);
      spreen spreenx = new sprpdja(abyte1);
      boolean flag = false /* VF: Semaphore variable */;

      try {
         flag = true;
         sprzuaa.spr_u2026_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreenx);
         sprjsaa[] asprjsaa = new sprjsaa[(int)(sprzuaa.spr_u2026_ & 4294967295L)];
         boolean flag1 = true;
         sprzuaa.spr_u2020_ = asprjsaa;
         long j = 8L;
         int a = 0;

         while (a != (sprzuaa.spr_u2026_ & 4294967295L)) {
            sprjsaa sprjsaa = com.spire.presentation.packages.sprjsaa.spr_u2523__u2588_/* $VF was: spr┣█ */(spreenx);
            j = (j & 4294967295L) + (sprjsaa.spr_u2020_ & 4294967295L);
            sprzuaa.spr_u2020_[a++] = sprjsaa;
         }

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
         return sprzuaa;
      } else {
         return sprzuaa;
      }
   }

   public byte[] spr_u25A1__u25A5_/* $VF was: spr□▥ */(sprazaa sprazaa, int i) {
      sprjsaa a;
      byte[] abyte1 = new byte[(int)((a = this.spr_u2020_[i]).spr_u2020_ & 4294967295L)];
      boolean flag = true;
      byte[] ax = abyte1;
      System.arraycopy(this.spr_u201D_, (int)((a.spr_u201D_ & 4294967295L) - 8L), ax, 0, (int)a.spr_u2020_);
      return sprazaa.spr_u257F__u25A5_/* $VF was: spr╿▥ */(i).spr_u2589__u2506_/* $VF was: spr▉┆ */(ax);
   }

   public byte[] spr_u2516__u25A4_/* $VF was: spr┖▤ */(sprazaa sprazaa) {
      byte[] abyte3 = new byte[this.spr_u222B__u2518_/* $VF was: spr∫┘ */()];
      boolean flag = true;
      byte[] abyte = abyte3;
      abyte3 = new byte[8];
      flag = true;
      byte[] a = abyte3;
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(a, 0, (int)(this.spr_u203C_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(a, 4, (int)(this.spr_u2031_ & 4294967295L));
      byte[] ax;
      System.arraycopy(ax = sprazaa.spr_u257F__u25A5_/* $VF was: spr╿▥ */(0).spr_u2520_/* $VF was: spr┠ */(a), 0, abyte, 0, ax.length);
      System.arraycopy(this.spr_u201D_, 0, abyte, 8, this.spr_u201D_.length);
      abyte3 = new byte[(int)(this.spr_u2031_ & 4294967295L)];
      flag = true;
      a = abyte3;
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte3, 0, (int)(this.spr_u2026_ & 4294967295L));
      int i = 0;
      int j = 4;

      for (int k = i; k < this.spr_u2020_.length; k = i) {
         this.spr_u2020_[i].spr_u2449__u2543_/* $VF was: spr⑉╃ */(j, a);
         sprjsaa sprjsaa = this.spr_u2020_[i];
         i++;
         j += sprjsaa.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      System.arraycopy(ax = sprazaa.spr_u257F__u25A5_/* $VF was: spr╿▥ */(0).spr_u2520_/* $VF was: spr┠ */(a), 0, abyte, 8 + this.spr_u201D_.length, ax.length);
      return abyte;
   }
}
