package com.spire.presentation.packages;

import java.util.Iterator;

public class sprfaea {
   private String spr_u00A9_;
   private byte[] spr_u2019_;
   private spraxda spr_u00B6_;
   private sprwvn spr_u201C_;
   private sprcxda spr_u2018_;
   private sprwvn spr_u2020_;
   private byte spr_u2026_ = 1;
   private String spr_u203C_;
   private byte[] spr_u201D_;
   private byte[] spr_u2031_;

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u2031_ == null ? null : (byte[])this.spr_u2031_.clone();
   }

   public sprwvn spr_u2529__u21C7_/* $VF was: spr┩⇇ */() {
      return this.spr_u201C_;
   }

   public byte spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }

   public void spr_u2042__u258F_/* $VF was: spr⁂▏ */(byte i) {
      this.spr_u2026_ = (byte)i;
   }

   public sprosda spr_u2026__u215E_/* $VF was: spr…⅞ */() {
      if (this.spr_u2018_ != null && this.spr_u00A9_ != null) {
         byte[] abyte3 = new byte[1];
         boolean flag = true;
         abyte3[0] = this.spr_u2026_;
         byte[] abyte = abyte3;
         sprosda sprosdaxxxxx = new sprosda((byte)48);
         sprosdaxxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)2, abyte));
         sprosdaxxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprrrda.spr_u25D1__u215E_/* $VF was: spr◑⅞ */(this.spr_u00B6_));
         String s = sprheia.spr_u2546__u222D__uFEFF__u2014_/* $VF was: spr╆∭﻿— */(this.spr_u00A9_);
         sprosdaxxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprrrda.spr_u257D__u215E_/* $VF was: spr╽⅞ */(s));
         sprosda sprosdax = null;
         if (this.spr_u2020_.size() > 0) {
            sprosdax = sprosdaxxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)-96));
            this.spr_u2020_.sort(new sprhwda());
            Iterator iterator;
            Iterator iterator2 = iterator = this.spr_u2020_.iterator();

            while (iterator2.hasNext()) {
               sprosda sprosdaxx = (sprosda)iterator.next();
               iterator2 = iterator;
               sprosdax.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprosdaxx);
            }
         }

         if (this.spr_u2018_ instanceof sprrtda) {
            sprosdaxxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprrrda.spr_u257D__u215E_/* $VF was: spr╽⅞ */("1.2.840.113549.1.1.1"));
            sprosda sprosdaxx;
            if (sprosdax != null) {
               sprwrha sprwrha = new sprwrha(this.spr_u2018_);
               sprwrha.spr_u2500__u215F_/* $VF was: spr─⅟ */(this.spr_u00A9_);
               byte[] abyte2 = sprosdax.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
               abyte2[0] = 49;
               byte[] abyte1 = spryhda.spr_u252D__u215B_/* $VF was: spr┭⅛ */(this.spr_u00A9_).spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2);
               this.spr_u2031_ = sprwrha.spr_uFE3B__u215E_/* $VF was: spr︻⅞ */(abyte1);
               sprosdaxx = sprosdaxxxxx;
            } else {
               sprosdaxx = sprosdaxxxxx;
            }

            sprosdaxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)4, this.spr_u2031_));
            if (this.spr_u201C_.size() > 0) {
               sprosda sprosdaxxx = sprosdaxxxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda((byte)-95));
               this.spr_u201C_.sort(new sprhwda());
               Iterator iterator1;
               Iterator iterator3 = iterator1 = this.spr_u201C_.iterator();

               while (iterator3.hasNext()) {
                  sprosda sprosdaxxxx = (sprosda)iterator1.next();
                  iterator3 = iterator1;
                  sprosdaxxx.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprosdaxxxx);
               }
            }

            return sprosdaxxxxx;
         } else if (this.spr_u2018_ instanceof sprdzda) {
            throw new sprrdia(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("{ja%l`a"));
         } else {
            throw new sprlcia(sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013p-p)i(>'m5g+{2l/}f\u007f*y)l/j.s"));
         }
      } else {
         return null;
      }
   }

   public sprcxda spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2018_;
   }

   public String spr_u258A__u215C_/* $VF was: spr▊⅜ */() {
      return this.spr_u00A9_;
   }

   public sprwvn spr_u252D__u21C6_/* $VF was: spr┭⇆ */() {
      return this.spr_u2020_;
   }

   public sprfaea(byte[] abyte) {
      this(new sprosda(abyte));
   }

   public sprfaea(sprosda sprosda) {
      this();
      if (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 48 || sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2593__u00AC_/* $VF was: spr▓¬ */() < 5) {
         throw new sprquha(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("L{sti|a5V|b{`qAtqt"));
      }

      if (sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() != 2) {
         throw new sprquha(sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("W(h'r/zfh#l5w)p"));
      }

      this.spr_u2026_ = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u2540_/* $VF was: spr╀ */()[0];
      sprosda sprosdax;
      sprosda sprosdaxx;
      if (((sprosdax = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(1)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 255) == 128 && this.spr_u2026_ == 3) {
         sprosdaxx = sprosda;
         this.spr_u2019_ = sprosdax.spr_u2540_/* $VF was: spr╀ */();
      } else {
         this.spr_u203C_ = sprtyda.spr_u25D0__u215E_/* $VF was: spr◐⅞ */(sprosdax.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
         this.spr_u201D_ = sprosdax.spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u2540_/* $VF was: spr╀ */();
         sprosdaxx = sprosda;
      }

      sprosda sprosdaxxx = sprosdaxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(2);
      this.spr_u00A9_ = sprvuda.spr_u00B6__u215F_/* $VF was: spr¶⅟ */(sprosdaxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(0));
      int i = 3;
      sprosda sprosdaxxxx;
      if (((sprosdaxxxx = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 255) == 160) {
         int j;
         int l = j = 0;
         i++;

         while (l < sprosdaxxxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
            this.spr_u2020_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprosdaxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(j++));
            l = j;
         }
      }

      sprosda sprosdaxxxxx;
      sprosdaxx = sprosdaxxxxx = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(++i);
      i++;
      if (sprosdaxx.spr_u232E__u00AC_/* $VF was: spr⌮¬ */() == 4) {
         this.spr_u2031_ = sprosdaxxxxx.spr_u2540_/* $VF was: spr╀ */();
      }

      sprosda sprosdaxxxxxx;
      int k;
      if ((sprosdaxxxxxx = sprosda.spr_u232C__u00A9_/* $VF was: spr⌬© */(0).spr_u232C__u00A9_/* $VF was: spr⌬© */(i)) != null
         && (sprosdaxxxxxx.spr_u232E__u00AC_/* $VF was: spr⌮¬ */() & 255) == 161) {
         for (int i1 = k = 0; i1 < sprosdaxxxxxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = k) {
            this.spr_u201C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprosdaxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(k++));
         }
      }
   }

   public void spr_u250B__u215E_/* $VF was: spr┋⅞ */(spraxda spraxda) {
      this.spr_u00B6_ = spraxda;
   }

   public String spr_u2121__u21AE_/* $VF was: spr℡↮ */() {
      return this.spr_u203C_;
   }

   public void spr_u2588__u2511_/* $VF was: spr█┑ */(byte[] abyte) {
      if (abyte != null) {
         this.spr_u2031_ = (byte[])abyte.clone();
      }
   }

   public void spr_u2444__u215F_/* $VF was: spr⑄⅟ */(String s) {
      this.spr_u00A9_ = s;
   }

   public byte[] spr_u2509__u21A0_/* $VF was: spr┉↠ */() {
      return this.spr_u2019_ == null ? null : (byte[])this.spr_u2019_.clone();
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }

   public void spr_u2529__u215E_/* $VF was: spr┩⅞ */(sprcxda sprcxda) {
      this.spr_u2018_ = sprcxda;
   }

   public byte[] spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u201D_ == null ? null : (byte[])this.spr_u201D_.clone();
   }

   public sprfaea() {
      this.spr_u2020_ = new sprwvn();
      this.spr_u201C_ = new sprwvn();
   }

   public sprosda spr_u257A__u215D_/* $VF was: spr╺⅝ */() {
      return this.spr_u2026__u215E_/* $VF was: spr…⅞ */();
   }

   public spraxda spr_u2023__uFEFF__u2014_/* $VF was: spr‣﻿— */() {
      return this.spr_u00B6_;
   }
}
