package com.spire.presentation.packages;

public class sprppha extends sprjnha {
   public sprjnha spr_u203C_;
   public sprfcga spr_u201D_;
   public static sprpkha spr_u2031_ = new sprbhha(5, 9);

   @Override
   public boolean spr_u322B__u20E1__u21A1__uFEFF__u2014_/* $VF was: spr㈫⃡↡﻿— */() {
      sprjnha sprjnha = this.spr_u201D_ instanceof sprjnha ? (sprjnha)this.spr_u201D_ : null;
      return sprjnha != null && sprjnha.spr_u322B__u20E1__u21A1__uFEFF__u2014_/* $VF was: spr㈫⃡↡﻿— */() && this.spr_u203C_.spr_u322B__u20E1__u21A1__uFEFF__u2014_/* $VF was: spr㈫⃡↡﻿— */();
   }

   @Override
   public int spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() {
      return this.spr_u203C_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */();
   }

   public sprppha(sprfcga sprfcga, sprjnha sprjnha) {
      this.spr_u201D_ = sprfcga;
      this.spr_u203C_ = sprjnha;
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return false;
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      sprnaha sprnahax = this.spr_u201D_.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(sprnaha);
      if (this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && !this.spr_u201D_.spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */()) {
         sprnahax = new sprhxga(sprnahax, spr_u2031_);
      } else {
         sprbbha sprbbhax = new sprbbha(sprnahax, spr_u2031_);
         sprnahax = this.spr_u201D_.spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */() ? new sprtcha(sprbbhax) : sprbbhax;
      }

      sprbbha sprbbha = new sprbbha(sprnahax, this.spr_u203C_);
      return new sprtcha(sprbbha);
   }

   @Override
   public sprfcga spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */() {
      this.spr_u201D_ = this.spr_u201D_.spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */();
      this.spr_u203C_ = (sprjnha)this.spr_u203C_.spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */();
      sprpkha sprpkha = this.spr_u203C_ instanceof sprpkha ? (sprpkha)this.spr_u203C_ : null;
      if (sprpkha != null && sprpkha.spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */().spr_u322B__u20E1__u253B_/* $VF was: spr㈫⃡┻ */() == 3) {
         sprgjha sprgjha = sprpkha instanceof sprgjha ? (sprgjha)sprpkha : null;
         if (sprgjha != null) {
            return new sprwfha(this.spr_u201D_, new sprgjha(sprgjha, 4));
         }

         sprbhha sprbhha = sprpkha instanceof sprbhha ? (sprbhha)sprpkha : null;
         if (sprbhha != null) {
            return new sprwfha(this.spr_u201D_, new sprbhha(sprbhha, 4));
         }
      }

      return this;
   }

   @Override
   public String toString() {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = this.spr_u201D_.toString();
      astring[1] = sproen.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u001f");
      astring[2] = this.spr_u203C_.toString();
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public boolean spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */() {
      return this.spr_u201D_.spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */() || this.spr_u203C_.spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */();
   }

   @Override
   public boolean spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */() {
      return this.spr_u201D_.spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */() || this.spr_u203C_.spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */();
   }
}
