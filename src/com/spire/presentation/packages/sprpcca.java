package com.spire.presentation.packages;

public class sprpcca {
   private boolean spr_u2018_;
   private byte spr_u2020_;
   private double spr_u2026_;
   private int spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public boolean spr_u222B__u3020_/* $VF was: spr∫〠 */() {
      return this.spr_u2018_;
   }

   public boolean spr_u2122__u3004_/* $VF was: spr™〄 */() {
      return (this.spr_u2020_ & 2) == 2;
   }

   public void spr_u222F__u3020_/* $VF was: spr∯〠 */(boolean i) {
      if (i) {
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 64);
      } else {
         this.spr_u2020_ = (byte)(this.spr_u2020_ & 191);
      }
   }

   public double spr_u2502__u3027_/* $VF was: spr│〧 */() {
      return this.spr_u201D_;
   }

   public void spr_u250C__u3027_/* $VF was: spr┌〧 */(int i) {
      if (i > 0) {
         this.spr_u25A4__u3020_/* $VF was: spr▤〠 */((byte)3);
         this.spr_u203C_ = i;
      }
   }

   @Override
   public boolean equals(Object object) {
      sprpcca sprpcca = (sprpcca)object;
      return this.spr_u2020_ == sprpcca.spr_u2020_
         && this.spr_u2026_ == sprpcca.spr_u2026_
         && this.spr_u203C_ == sprpcca.spr_u203C_
         && this.spr_u201D_ == sprpcca.spr_u201D_
         && this.spr_u2031_ == sprpcca.spr_u2031_
         && this.spr_u2018_ == sprpcca.spr_u2018_;
   }

   public void spr_uFE3C__u3027_/* $VF was: spr︼〧 */(double d0) {
      this.spr_u2020_ = (byte)(this.spr_u2020_ | 16);
      this.spr_u201D_ = d0;
      this.spr_u2555__u3020_/* $VF was: spr╕〠 */(true);
   }

   public int spr_u258A__u3020_/* $VF was: spr▊〠 */() {
      return this.spr_u203C_;
   }

   public byte spr_u233E__u3027_/* $VF was: spr⌾〧 */() {
      return this.spr_u2020_;
   }

   public double spr_u2589__u3020_/* $VF was: spr▉〠 */() {
      return this.spr_u2031_;
   }

   public void spr_u203B__u3027_/* $VF was: spr※〧 */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public boolean spr_u2522__u3020_/* $VF was: spr┢〠 */() {
      return (this.spr_u2020_ & 64) == 64;
   }

   public void spr_u2326__u3027_/* $VF was: spr⌦〧 */(sprpcca sprpcca) {
      this.spr_u2020_ = sprpcca.spr_u2020_;
      this.spr_u2026_ = sprpcca.spr_u2026_;
      this.spr_u203C_ = sprpcca.spr_u203C_;
      this.spr_u201D_ = sprpcca.spr_u201D_;
      this.spr_u2031_ = sprpcca.spr_u2031_;
      this.spr_u2018_ = sprpcca.spr_u2018_;
   }

   public void spr_u253B__u3020_/* $VF was: spr┻〠 */(double d0) {
      if (d0 > 0.0) {
         this.spr_u25A4__u3020_/* $VF was: spr▤〠 */((byte)2);
         this.spr_u2026_ = d0;
      }
   }

   public boolean spr_uFEFF__u2014__u3027_/* $VF was: spr﻿—〧 */() {
      return (this.spr_u2020_ & 128) == 128;
   }

   public void spr_u2525__u3020_/* $VF was: spr┥〠 */(boolean i) {
      if (i) {
         this.spr_u25A4__u3020_/* $VF was: spr▤〠 */((byte)1);
      } else {
         this.spr_u2020_ = (byte)(this.spr_u2020_ & 253);
      }
   }

   public void spr_u253E__u3020_/* $VF was: spr┾〠 */(double d0) {
      this.spr_u2020_ = (byte)(this.spr_u2020_ | 32);
      this.spr_u2031_ = d0;
      this.spr_u203B__u3027_/* $VF was: spr※〧 */(true);
   }

   public double spr_u21A0__u3027_/* $VF was: spr↠〧 */() {
      return this.spr_u2026_;
   }

   public void spr_u322D__u20DF__u3020_/* $VF was: spr㈭⃟〠 */(boolean i) {
      if (i) {
         this.spr_u25A4__u3020_/* $VF was: spr▤〠 */((byte)0);
      } else {
         this.spr_u2020_ = (byte)(this.spr_u2020_ & 254);
      }
   }

   public void spr_u2555__u3020_/* $VF was: spr╕〠 */(boolean i) {
      if (i) {
         this.spr_u2020_ = (byte)(this.spr_u2020_ | -128);
      } else {
         this.spr_u2020_ = (byte)(this.spr_u2020_ & 127);
      }
   }

   public boolean spr_u2503__u3020_/* $VF was: spr┃〠 */() {
      return (this.spr_u2020_ & 15) == 0 ? true : (this.spr_u2020_ & 1) == 1;
   }

   private void spr_u25A4__u3020_(byte bitPosition) {
      this.spr_u2020_ = (byte)(this.spr_u2020_ & 240);
      this.spr_u2020_ |= (byte)(1 << bitPosition);
      if (bitPosition != 2) {
         this.spr_u2026_ = (double)0.0F;
      } else {
         if (bitPosition != 3) {
            this.spr_u203C_ = 0;
         }

      }
   }
}
