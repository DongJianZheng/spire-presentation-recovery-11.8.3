package com.spire.presentation.packages;

public class sprfqy extends sprtwr {
   public static final int spr_u00B6_ = 4006;
   private short[] spr_u201C_;
   private sprwpaa spr_u2018_ = new sprwpaa();
   private short[] spr_u2020_;
   private short spr_u2026_ = -1;
   public sprqjy spr_u203C_;
   public static byte[] spr_u201D_;
   private short spr_u2031_ = -1;

   public sprwpaa spr_u2519__u258F_/* $VF was: spr┙▏ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) throws sprdwaa {
      int k = 0;
      int k1 = k + 4;
      int a = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + k);
      if ((a & 1) != 0) {
         int j3 = k1;
         k1 += 2;
         this.spr_u2026_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j3);
      }

      if ((a & 2) != 0) {
         int k2 = k1;
         k1 += 2;
         this.spr_u2031_ = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k2);
      }

      if ((a & 4) != 0) {
         int j2 = k1;
         k1 += 2;
         int ax = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + j2);
         int axx;
         if (ax > 0) {
            for (int i3 = axx = 0; i3 < ax; i3 = axx) {
               int axxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k1);
               j2 = i + 2;
               int l2 = k1;
               k1 += 4;
               int axxxx = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, j2 + l2);
               axxxx %= 4;
               axx++;
               this.spr_u2018_.spr_u232B__u3181_/* $VF was: spr⌫ㆁ */(new sprqvaa(axxx, sprssaa.spr_u257E__u3180_/* $VF was: spr╾ㆀ */(axxxx)));
            }
         }
      }

      int l1;
      for (int i2 = l1 = 0; i2 < 5; i2 = ++l1) {
         if ((a & 8 << l1) != 0) {
            short[] ashort = this.spr_u2020_;
            short short3 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k1);
            k1 += 2;
            ashort[l1] = short3;
         }

         if ((a & 256 << l1) != 0) {
            short[] ashort1 = this.spr_u201C_;
            short short4 = sprtxaa.spr_u21C6__u25A5_/* $VF was: spr⇆▥ */(abyte, i + k1);
            k1 += 2;
            ashort1[l1] = short4;
         }
      }
   }

   public void spr_u253F__u258F_/* $VF was: spr┿▏ */(short i) {
      this.spr_u2031_ = (short)i;
   }

   public short[] spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */() {
      return this.spr_u2020_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      int i1 = i + 4;
      int j = i;
      int a = 0;
      if (this.spr_u2026_ != -1) {
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i1, this.spr_u2026_);
         i1 += 2;
         a |= 1;
      }

      if (this.spr_u2031_ != -1) {
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i1, this.spr_u2031_);
         i1 += 2;
         a |= 1;
      }

      if (this.spr_u2018_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         a |= 4;
         int k2 = i1;
         i1 += 2;
         sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, k2, (short)this.spr_u2018_.spr_u2593__u00AC_/* $VF was: spr▓¬ */());

         int ax;
         for (int k1 = ax = 0; k1 < this.spr_u2018_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k1 = ++ax) {
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i1, (short)this.spr_u2018_.spr_u2534_/* $VF was: spr┴ */(ax).spr_u25A6_/* $VF was: spr▦ */());
            k2 = 2 + i1;
            sprssaa sprssaa = this.spr_u2018_.spr_u2534_/* $VF was: spr┴ */(ax).spr_u2525__u2592_/* $VF was: spr┥▒ */();
            i1 += 4;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, k2, (short)sprssaa.spr_u2540_/* $VF was: spr╀ */());
         }
      }

      int j1;
      for (int l1 = j1 = 0; l1 < 5; l1 = ++j1) {
         if (this.spr_u2020_[j1] != -1) {
            a |= 8 << j1;
            int i2 = i1;
            i1 += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i2, this.spr_u2020_[j1]);
         }

         if (this.spr_u201C_[j1] != -1) {
            a |= 256 << j1;
            int j2 = i1;
            i1 += 2;
            sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, j2, this.spr_u201C_[j1]);
         }
      }

      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, j, a);
      return this.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public short[] spr_u2511__u258F_/* $VF was: spr┑▏ */() {
      return this.spr_u201C_;
   }

   public sprfqy(Object object, int i, int j, int k, byte[] abyte, sprqjy sprqjy) throws sprdwaa {
      short[] ashort1 = new short[5];
      boolean flag1 = true;
      ashort1[0] = -1;
      ashort1[1] = -1;
      ashort1[2] = -1;
      ashort1[3] = -1;
      ashort1[4] = -1;
      this.spr_u2020_ = ashort1;
      short[] ashort = new short[5];
      boolean flag = true;
      ashort[0] = -1;
      ashort[1] = -1;
      ashort[2] = -1;
      ashort[3] = -1;
      ashort[4] = -1;
      this.spr_u201C_ = ashort;
      this.spr_u2026_ = (short)i;
      this.spr_u203C_ = sprqjy;
      this.spr_u2019_ = object;
      this.spr_u00AC__u2544_/* $VF was: spr¬╄ */(abyte, j, k);
   }

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4006;
   }

   public void spr_u2511__u2590_/* $VF was: spr┑▐ */(sprwpaa sprwpaa) {
      this.spr_u2018_ = sprwpaa;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 4;
      if (this.spr_u2031_ != -1) {
         i += 2;
      }

      if (this.spr_u2018_.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         int a;
         int i1 = a = 0;

         for (i += 2; i1 < this.spr_u2018_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i += 4) {
            i1 = ++a;
         }
      }

      int k;
      for (int l = k = 0; l < 5; l = ++k) {
         if (this.spr_u2020_[k] != -1) {
            i += 2;
         }

         if (this.spr_u201C_[k] != -1) {
            i += 2;
         }
      }

      return i;
   }

   public short spr_u322F__u20E0__u2586_/* $VF was: spr㈯⃠▆ */() {
      return this.spr_u2026_;
   }

   public void spr_u222C__u2590_/* $VF was: spr∬▐ */(short i) {
      this.spr_u2026_ = (short)i;
   }

   static {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = 0;
      abyte[1] = 0;
      abyte[2] = 0;
      abyte[3] = 0;
      spr_u201D_ = abyte;
   }

   public short spr_u2031__u2590_/* $VF was: spr‱▐ */() {
      return this.spr_u2031_;
   }

   public sprfqy() {
      short[] ashort1 = new short[5];
      boolean flag1 = true;
      ashort1[0] = -1;
      ashort1[1] = -1;
      ashort1[2] = -1;
      ashort1[3] = -1;
      ashort1[4] = -1;
      this.spr_u2020_ = ashort1;
      short[] ashort = new short[5];
      boolean flag = true;
      ashort[0] = -1;
      ashort[1] = -1;
      ashort[2] = -1;
      ashort[3] = -1;
      ashort[4] = -1;
      this.spr_u201C_ = ashort;
      this.spr_u2026_ = 4006;
   }
}
