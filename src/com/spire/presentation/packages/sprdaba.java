package com.spire.presentation.packages;

public abstract class sprdaba implements sprgca {
   public int spr_u203C_;
   public int spr_u201D_;
   public int[] spr_u2031_ = null;

   public void spr_uFE3B__u322C__u20DD_/* $VF was: spr︻㈬⃝ */() {
      if (this.spr_u2031_ == null) {
         int[] aint2 = new int[128];
         boolean flag1 = true;
         this.spr_u2031_ = aint2;
      } else {
         int[] aint1 = new int[this.spr_u2031_.length + 128];
         boolean flag = true;
         int[] a = aint1;
         spraqaa.spr_u21A1__u25A4_/* $VF was: spr↡▤ */(a, sprljba.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
         System.arraycopy(this.spr_u2031_, 0, a, 0, this.spr_u2031_.length);
         this.spr_u2031_ = a;
      }
   }

   public int spr_u2542__u322C__u20DD_/* $VF was: spr╂㈬⃝ */() {
      return this.spr_u2031_.length;
   }

   @Override
   public int spr_u2042__u2122_/* $VF was: spr⁂™ */(int i) {
      return (int)Math.ceil(this.spr_u2031_.length * 4.0 / i);
   }

   public void spr_u233A__u322C__u20DD_/* $VF was: spr⌺㈬⃝ */(sprxiba sprxiba, int i) {
      byte[] abyte2 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte2;
      int j = 0;
      byte[] abyte1 = sprxiba.spr_u2534__u00AE_/* $VF was: spr┴® */();

      for (int k = j; k < i; k = j) {
         int l = j;
         j += 4;
         System.arraycopy(abyte1, l, abyte, 0, 4);
         this.spr_u2031_[this.spr_u203C_] = sprtxaa.spr_u2539__u25A5_/* $VF was: spr┹▥ */(abyte);
         this.spr_u203C_++;
      }
   }

   @Override
   public sprwvn spr_u2247__u2122_/* $VF was: spr≇™ */(int i) {
      sprwvn sprwvn = new spraeba(this);

      int a;
      for (int j1 = a = 0; j1 < this.spr_u2542__u322C__u20DD_/* $VF was: spr╂㈬⃝ */(); j1 = a) {
         byte[] abyte1 = new byte[i];
         byte b0 = 1;
         byte[] ax = abyte1;
         spraqaa.spr_u222F__u25A4_/* $VF was: spr∯▤ */(ax, (byte)((byte)sprljba.spr_u2026_.spr_u2540_/* $VF was: spr╀ */() & 0xFF));
         int k = 0;
         int l = a * 4 + i < this.spr_u2542__u322C__u20DD_/* $VF was: spr╂㈬⃝ */() * 4 ? i : (this.spr_u2542__u322C__u20DD_/* $VF was: spr╂㈬⃝ */() - a) * 4;

         for (int i1 = k; i1 < l; i1 = k) {
            ax[k] = (byte)(this.spr_u2031_[a] & 0xFF);
            ax[k + 1] = (byte)(this.spr_u2031_[a] >> 8 & 0xFF);
            ax[k + 2] = (byte)(this.spr_u2031_[a] >> 16 & 0xFF);
            int k1 = k + 3;
            b0 = (byte)(this.spr_u2031_[a] >> 24 & 0xFF);
            k += 4;
            ax[k1] = b0;
            a++;
         }

         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, new sprxiba(ax));
      }

      return sprwvn;
   }

   public sprdaba() {
      this.spr_u203C_ = 0;
      this.spr_u201D_ = 0;
      int[] aint = new int[0];
      boolean flag = true;
      this.spr_u2031_ = aint;
   }

   public int[] spr_u224B__u322F__u20E0_/* $VF was: spr≋㈯⃠ */() {
      return this.spr_u2031_;
   }

   public int[] spr_uFEFF__u2014__u322F__u20E0_/* $VF was: spr﻿—㈯⃠ */(int i) {
      if (this.spr_u2031_.length == 0) {
         int[] aint = new int[0];
         boolean flag = true;
         return aint;
      }

      int j = 0;
      sprwvn sprwvn = new sprsgba(this);
      int k = i;

      label38:
      while (true) {
         int l = j;

         while (l == 0) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, k);
            if (this.spr_u2031_[k] != sprljba.spr_u2026_.spr_u2540_/* $VF was: spr╀ */()
               && this.spr_u2031_[k] != sprljba.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()
               && this.spr_u2031_[k] != sprljba.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()) {
               k = this.spr_u2031_[k];
               if (sprwvn.contains(k)) {
                  sprwvn.clear();
                  j = 1;
               }

               if (k != sprljba.spr_u203C_.spr_u2540_/* $VF was: spr╀ */() && this.spr_u2031_.length >= k) {
                  continue label38;
               }

               l = j = 1;
            } else {
               l = j = 1;
            }
         }

         return (int[])sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprwvn.spr_u2527__u2510_/* $VF was: spr┧┐ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(int.class)));
      }
   }
}
