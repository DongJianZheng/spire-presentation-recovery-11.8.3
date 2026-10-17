package com.spire.presentation.packages;

public class sprtjfa extends sprqffa {
   private int spr_u2022_;
   private int spr_u00AE_;
   private int spr_u00A9_;
   private int spr_u2019_;
   private final sprvsea spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2020_;
   private byte[] spr_u203C_;
   private int spr_u201D_;
   private final int spr_u2031_;

   @Override
   public sprgmfa spr_u258C__u215D_/* $VF was: spr▌⅝ */() {
      sprgmfa sprgmfax = new sprgmfa();
      sprtjfa sprtjfa = this;
      sprgmfax.spr_u203C_ = true;
      int i = this.spr_u2157__u2018__uFEFF__u2014_/* $VF was: spr⅗‘﻿— */();

      while (true) {
         if (sprtjfa.spr_u201C_ >= this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */()) {
            sprtjfa = this;
            break;
         }

         if (this.spr_u00AE_ < this.spr_u2020_) {
            this.spr_u2022_ = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u203C_[this.spr_u00AE_++], 6) << this.spr_u201C_ | this.spr_u2022_;
            sprtjfa = this;
            this.spr_u201C_ += 8;
         } else {
            sprgmfa sprgmfax__local33_21;
            if (!(sprgmfax__local33_21 = this.spr_u2509__u2019__uFEFF__u2014_/* $VF was: spr┉’﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u203C_) {
               return sprgmfax__local33_21;
            }

            this.spr_u2020_ = sprgmfax__local33_21.spr_u201D_;
            if (this.spr_u2020_ <= 0) {
               sprtjfa = this;
               break;
            }

            sprtjfa = this;
            this.spr_u2020_ = this.spr_u2020_ + this.spr_u2031_;
            this.spr_u00AE_ = this.spr_u2031_;
         }
      }

      if (sprtjfa.spr_u2020_ > 0) {
         i = this.spr_u2022_ & this.spr_u2019_;
         this.spr_u00A9_ = this.spr_u2022_;
         this.spr_u2022_ = this.spr_u2022_ >> this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */();
         this.spr_u201D_ = this.spr_u201C_;
         this.spr_u201C_ = this.spr_u201C_ - this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */();
      }

      sprgmfax.spr_u201D_ = i;
      return sprgmfax;
   }

   public void spr_uFE34__u2018__uFEFF__u2014_/* $VF was: spr︴‘﻿— */() {
      this.spr_u2022_ = this.spr_u00A9_;
      this.spr_u2022_ >>= 1;
      this.spr_u201C_ = this.spr_u201D_;
      this.spr_u201C_--;
   }

   @Override
   public sprgmfa spr_u2507__u2018__uFEFF__u2014_/* $VF was: spr┇‘﻿— */() {
      sprgmfa sprgmfa = this.spr_u258C__u215D_/* $VF was: spr▌⅝ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      if (this.spr_u2020_ != 0 && sprgmfa.spr_u203C_ && sprgmfa.spr_u201D_ != this.spr_u2154__u2018__uFEFF__u2014_/* $VF was: spr⅔‘﻿— */()) {
         this.spr_uFE34__u2018__uFEFF__u2014_/* $VF was: spr︴‘﻿— */();
         return this.spr_u2507__u2018__uFEFF__u2014_/* $VF was: spr┇‘﻿— */();
      } else {
         return sprgmfa;
      }
   }

   public sprvsea spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */() {
      return this.spr_u00B6_;
   }

   public sprgmfa spr_u2509__u2019__uFEFF__u2014_/* $VF was: spr┉’﻿— */() {
      sprgmfa sprgmfa = new sprgmfa();
      sprgmfa.spr_u203C_ = false;
      if (this.spr_u00B6_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u203C_, 0, 1) != 1) {
         sprgmfa.spr_u2026_ = "Unexpected end of stream. Cannot decompress data.";
         return sprgmfa;
      } else {
         int i = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u203C_[0], 6);
         if (this.spr_u00B6_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u203C_, 1, i) == i) {
            sprgmfa.spr_u203C_ = true;
            sprgmfa.spr_u201D_ = i;
            return sprgmfa;
         } else {
            sprgmfa.spr_u2026_ = "Unexpected end of stream. Cannot decompress data.";
            return sprgmfa;
         }
      }
   }

   @Override
   public void spr_u215A__u2018__uFEFF__u2014_/* $VF was: spr⅚‘﻿— */() {
      this.spr_u2019_ = (1 << this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */()) - 1;
   }

   public sprtjfa(sprvsea sprvsea, int i, int j, int k) {
      super(i, j);
      if (sprvsea == null) {
         throw new sprkyja(sprffea.spr_u2156__u201C_/* $VF was: spr⅖“ */("KXJIYA{CVXYEVIJ"));
      }

      this.spr_u00B6_ = sprvsea;
      this.spr_u2031_ = k;
      byte[] abyte = new byte[255 + this.spr_u2031_];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      this.spr_u2019_ = (1 << this.spr_u2500__u2019__uFEFF__u2014_/* $VF was: spr─’﻿— */()) - 1;
      this.spr_u2020_ = this.spr_u2031_;
      this.spr_u00AE_ = this.spr_u2031_;
   }

   public sprtjfa(sprvsea sprvsea, int i) {
      this(sprvsea, i, 0, 1);
   }

   public byte[] spr_u222F__u2018__uFEFF__u2014_/* $VF was: spr∯‘﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2447__u2018__uFEFF__u2014_/* $VF was: spr⑇‘﻿— */(byte[] abyte) {
      this.spr_u203C_ = abyte;
   }
}
