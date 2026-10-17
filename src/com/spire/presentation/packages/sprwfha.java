package com.spire.presentation.packages;

public class sprwfha extends sprjnha {
   public sprjnha spr_u201D_;
   public sprfcga spr_u2031_;

   @Override
   public sprfcga spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */() {
      this.spr_u2031_ = this.spr_u2031_.spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */();
      this.spr_u201D_ = (sprjnha)this.spr_u201D_.spr_u2583__u203C__uFEFF__u2014_/* $VF was: spr▃‼﻿— */();
      return this;
   }

   @Override
   public boolean spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */() {
      return this.spr_u2031_.spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */() || this.spr_u201D_.spr_u2593__u203C__uFEFF__u2014_/* $VF was: spr▓‼﻿— */();
   }

   @Override
   public boolean spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */() {
      return this.spr_u2031_.spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */() || this.spr_u201D_.spr_u2555__u2042__uFEFF__u2014_/* $VF was: spr╕⁂﻿— */();
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      sprnaha sprnahax = this.spr_u2031_.spr_u2589__u203B__uFEFF__u2014_/* $VF was: spr▉※﻿— */(sprnaha);
      if (this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u201D_.spr_u322B__u20E1__u21A1__uFEFF__u2014_/* $VF was: spr㈫⃡↡﻿— */()) {
         return new sprhxga(sprnahax, this.spr_u201D_);
      }

      sprbbha sprbbha = new sprbbha(sprnahax, this.spr_u201D_);
      return new sprtcha(sprbbha);
   }

   @Override
   public String toString() {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = this.spr_u2031_.toString();
      astring[1] = "/";
      astring[2] = this.spr_u201D_.toString();
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return this.spr_u2031_.spr_u21A1__u2023_/* $VF was: spr↡‣ */() && this.spr_u201D_.spr_u21A1__u2023_/* $VF was: spr↡‣ */();
   }

   public sprwfha(sprfcga sprfcga, sprjnha sprjnha) {
      this.spr_u2031_ = sprfcga;
      this.spr_u201D_ = sprjnha;
   }

   @Override
   public boolean spr_u322B__u20E1__u21A1__uFEFF__u2014_/* $VF was: spr㈫⃡↡﻿— */() {
      sprjnha sprjnha = this.spr_u2031_ instanceof sprjnha ? (sprjnha)this.spr_u2031_ : null;
      return sprjnha != null && sprjnha.spr_u322B__u20E1__u21A1__uFEFF__u2014_/* $VF was: spr㈫⃡↡﻿— */() && this.spr_u201D_.spr_u322B__u20E1__u21A1__uFEFF__u2014_/* $VF was: spr㈫⃡↡﻿— */();
   }

   @Override
   public int spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */() {
      return this.spr_u201D_.spr_u2547__u203C__uFEFF__u2014_/* $VF was: spr╇‼﻿— */();
   }
}
