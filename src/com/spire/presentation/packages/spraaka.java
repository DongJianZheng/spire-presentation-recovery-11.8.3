package com.spire.presentation.packages;

public final class spraaka implements sprkq, spryra {
   private int spr_u2019_;
   private int spr_u00B6_;
   private spragp spr_u201C_;
   private Object spr_u2018_;
   private Object spr_u2020_;
   private static String spr_u2026_ = "SortedList.Enumerator: snapshot out of sync.";
   private boolean spr_u203C_ = false;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public boolean hasNext() {
      if (spragp.spr_u2121__u2526_/* $VF was: spr℡┦ */(this.spr_u201C_) == this.spr_u2019_ && !this.spr_u203C_) {
         sprpwja[] asprpwja = spragp.spr_u252D__u251F_/* $VF was: spr┭┟ */(this.spr_u201C_);
         if (++this.spr_u201D_ < this.spr_u2031_) {
            sprpwja sprpwja = asprpwja[this.spr_u201D_].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
            this.spr_u2018_ = sprpwja.spr_u203C_;
            this.spr_u2020_ = sprpwja.spr_u2031_;
            return true;
         } else {
            this.spr_u2020_ = this.spr_u2018_ = null;
            return false;
         }
      } else {
         throw new spreica(spr_u2026_);
      }
   }

   @Override
   public Object spr_u2447_/* $VF was: spr⑇ */() {
      if (!this.spr_u203C_ && this.spr_u201D_ < this.spr_u2031_ && this.spr_u201D_ != -1) {
         return this.spr_u2018_;
      } else {
         throw new IllegalStateException(spr_u2026_);
      }
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      if (!this.spr_u203C_ && this.spr_u201D_ < this.spr_u2031_ && this.spr_u201D_ != -1) {
         return this.spr_u2020_;
      } else {
         throw new IllegalStateException(spr_u2026_);
      }
   }

   @Override
   public sprnyja spr_u2476__u2019_/* $VF was: spr⑶’ */() {
      if (!this.spr_u203C_ && this.spr_u201D_ < this.spr_u2031_ && this.spr_u201D_ != -1) {
         return new sprnyja(this.spr_u2018_, this.spr_u2020_);
      } else {
         throw new IllegalStateException(spr_u2026_);
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (spragp.spr_u2121__u2526_/* $VF was: spr℡┦ */(this.spr_u201C_) == this.spr_u2019_ && !this.spr_u203C_) {
         this.spr_u201D_ = -1;
         this.spr_u2018_ = null;
         this.spr_u2020_ = null;
      } else {
         throw new IllegalStateException(spr_u2026_);
      }
   }

   public spraaka(spragp spragp) {
      this(spragp, 2);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      spraaka spraaka = new spraaka(this.spr_u201C_, this.spr_u00B6_);
      spraaka.spr_u2019_ = this.spr_u2019_;
      spraaka.spr_u201D_ = this.spr_u201D_;
      spraaka.spr_u2031_ = this.spr_u2031_;
      spraaka.spr_u2018_ = this.spr_u2018_;
      spraaka.spr_u2020_ = this.spr_u2020_;
      spraaka.spr_u203C_ = this.spr_u203C_;
      return spraaka;
   }

   public spraaka(spragp spragp, int i) {
      this.spr_u201C_ = spragp;
      this.spr_u2019_ = spragp.spr_u2121__u2526_/* $VF was: spr℡┦ */(spragp);
      this.spr_u2031_ = spragp.size();
      this.spr_u00B6_ = i;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public Object next() {
      if (!this.spr_u203C_ && this.spr_u201D_ < this.spr_u2031_ && this.spr_u201D_ != -1) {
         switch (this.spr_u00B6_) {
            case 0:

               return this.spr_u2018_;
            case 1:
               return this.spr_u2020_;
            case 2:
               return this.spr_u2476__u2019_/* $VF was: spr⑶’ */();
            default:
               String[] astring = new String[2];
               boolean flag = true;
               astring[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprhdka.class, this.spr_u00B6_);
               astring[1] = sprdin.spr_u2156__u201C_/* $VF was: spr⅖“ */("|]/\u00142[(\u0014=\u0014/A,D3F(Q8\u00141[8Qr");
               throw new sprmmia(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         }
      } else {
         throw new IllegalStateException(spr_u2026_);
      }
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }
}
