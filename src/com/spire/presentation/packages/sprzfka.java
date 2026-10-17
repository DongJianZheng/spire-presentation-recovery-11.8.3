package com.spire.presentation.packages;

public final class sprzfka<TKey, TValue> implements sprkq, spryra, sprtca {
   private int spr_u2019_;
   private static final String spr_u00B6_ = "SortedList.Enumerator: snapshot out of sync.";
   private sprefka<TKey, TValue> spr_u201C_;
   private Object spr_u2018_;
   private int spr_u2020_;
   private boolean spr_u2026_ = false;
   private int spr_u203C_;
   private Object spr_u201D_;
   private int spr_u2031_;

   @Override
   public Object spr_u2447_/* $VF was: spr⑇ */() {
      if (!this.spr_u2026_ && this.spr_u2031_ < this.spr_u203C_ && this.spr_u2031_ != -1) {
         return this.spr_u201D_;
      } else {
         throw new spreica("SortedList.Enumerator: snapshot out of sync.");
      }
   }

   @Override
   public sprnyja spr_u2476__u2019_/* $VF was: spr⑶’ */() {
      if (!this.spr_u2026_ && this.spr_u2031_ < this.spr_u203C_ && this.spr_u2031_ != -1) {
         return new sprnyja(this.spr_u201D_, this.spr_u2018_);
      } else {
         throw new spreica("SortedList.Enumerator: snapshot out of sync.");
      }
   }

   @Override
   public Object next() {
      if (!this.spr_u2026_ && this.spr_u2031_ < this.spr_u203C_ && this.spr_u2031_ != -1) {
         switch (this.spr_u2019_) {
            case 0:

               return this.spr_u201D_;
            case 1:
               return this.spr_u2018_;
            case 2:
               return this.spr_u2476__u2019_/* $VF was: spr⑶’ */();
            default:
               String[] astring = new String[2];
               boolean flag = true;
               astring[0] = sprjeq.spr_u253B__u252F_/* $VF was: spr┻┯ */(sprwaka.class, this.spr_u2019_);
               astring[1] = sprlql.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\u000enGs\biG|Gn\u0012m\u0017r\u0015i\u0002yGp\by\u00023");
               throw new sprmmia(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         }
      } else {
         throw new spreica("SortedList.Enumerator: snapshot out of sync.");
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprzfka sprzfka = new sprzfka<>(this.spr_u201C_, this.spr_u2019_);
      sprzfka.spr_u2020_ = this.spr_u2020_;
      sprzfka.spr_u2031_ = this.spr_u2031_;
      sprzfka.spr_u203C_ = this.spr_u203C_;
      sprzfka.spr_u201D_ = this.spr_u201D_;
      sprzfka.spr_u2018_ = this.spr_u2018_;
      sprzfka.spr_u2026_ = this.spr_u2026_;
      return sprzfka;
   }

   public sprzfka(sprefka<TKey, TValue> sprefka, int i) {
      this.spr_u201C_ = sprefka;
      this.spr_u2020_ = sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(sprefka);
      this.spr_u203C_ = sprefka.size();
      this.spr_u2019_ = i;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean hasNext() {
      if (sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(this.spr_u201C_) == this.spr_u2020_ && !this.spr_u2026_) {
         sprueka[] asprueka = sprefka.spr_u2594__u2446__uFEFF__u2014_/* $VF was: spr▔⑆﻿— */(this.spr_u201C_);
         if (++this.spr_u2031_ < this.spr_u203C_) {
            sprueka sprueka = asprueka[this.spr_u2031_].spr_u215C__u2530_/* $VF was: spr⅜┰ */();
            this.spr_u201D_ = sprueka.spr_u2447_/* $VF was: spr⑇ */();
            this.spr_u2018_ = sprueka.spr_u2540_/* $VF was: spr╀ */();
            return true;
         } else {
            this.spr_u2018_ = this.spr_u201D_ = null;
            return false;
         }
      } else {
         throw new spreica("SortedList.Enumerator: snapshot out of sync.");
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (sprefka.spr_u2157__u2446__uFEFF__u2014_/* $VF was: spr⅗⑆﻿— */(this.spr_u201C_) == this.spr_u2020_ && !this.spr_u2026_) {
         this.spr_u2031_ = -1;
         this.spr_u201D_ = null;
         this.spr_u2018_ = null;
      } else {
         throw new spreica("SortedList.Enumerator: snapshot out of sync.");
      }
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      if (!this.spr_u2026_ && this.spr_u2031_ < this.spr_u203C_ && this.spr_u2031_ != -1) {
         return this.spr_u2018_;
      } else {
         throw new spreica("SortedList.Enumerator: snapshot out of sync.");
      }
   }

   public sprzfka(sprefka<TKey, TValue> sprefka) {
      this(sprefka, 2);
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }
}
