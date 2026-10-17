package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprefg;
import com.spire.presentation.packages.sprerha;
import com.spire.presentation.packages.sprjvo;
import com.spire.presentation.packages.sprkyja;
import com.spire.presentation.packages.sprpjo;
import com.spire.presentation.packages.sprquha;
public final class sprrvha extends sprpjo {
   private String spr_u203C_;
   private boolean spr_u201D_;
   private int spr_u2031_;

   public sprrvha(sprerha sprerha) {
      if (sprerha == null) {
         throw new sprkyja(sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\t!\u0004/\t.\u0003"));
      }

      this.spr_u203C_ = sprerha.spr_u3181__u21C6__uFEFF__u2014_/* $VF was: sprㆁ⇆﻿— */();
      this.spr_u2031_ = 0;
   }

   @Override
   public int spr_u257A__u21C6_/* $VF was: spr╺⇆ */() {
      return this.spr_u201D_ ? this.spr_u203C_.length() - this.spr_u2031_ : 0;
   }

   @Override
   public char spr_u00B6__u2516_/* $VF was: spr¶┖ */() {
      if (!this.spr_u201D_) {
         return '\u0000';
      } else {
         return this.spr_u2031_ >= this.spr_u203C_.length() ? '\u0000' : this.spr_u203C_.charAt(this.spr_u2031_++);
      }
   }

   @Override
   public boolean spr_uFE34__u2519_/* $VF was: spr︴┙ */(char i, int j) {
      return this.spr_u2550__u2519_/* $VF was: spr═┙ */(j);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = false;
      this.spr_u2031_ = 0;
   }

   @Override
   public boolean spr_u2102__u2515_/* $VF was: sprℂ┕ */() {
      if (this.spr_u2031_ == 0) {
         return false;
      }

      this.spr_u2031_--;
      return true;
   }

   @Override
   public boolean spr_u2508__u2519_/* $VF was: spr┈┙ */(char i, char j, int k) {
      return this.spr_u2550__u2519_/* $VF was: spr═┙ */(k);
   }

   private /* synthetic */ boolean spr_u2550__u2519_(int arg0) {
        if (this.spr_u201D_ && this.spr_u257A__u21C6_() != 0) {
            throw new sprquha(sprefg.spr_u2156__u201C_((String)"\u007ffHmYqLmY#kbAoObNh\rnHwElI#Dm[lNbYjBm\rlN`XqHg\u0003#dw\rnDdEw\raH#OfNbXpH#HjYkHq\rwEj^#kbAoObNhovKeHq\rj^#DmNl_qH`YoT#^kLqHg\raT#@vAwDsAf\rwEqHbIp\u0001#Dm[lFfI#Dm^jIf\rFC`BgDmJ#_fNv_pDuHoT/\rl_#\u007ff^fY#Dm[lNbYjBm\rj^#Kl_dBwYfC-"));
        }
        if (arg0 < 0) {
            throw new sprawja("index");
        }
        sprrvha sprrvha2 = this;
        sprrvha2.spr_u201D_ = true;
        sprrvha2.spr_u2031_ = 0;
        return this.spr_u203C_.length() > 0;
    }
}
