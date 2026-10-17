package com.spire.presentation.packages;

import java.util.concurrent.atomic.AtomicInteger;

public final class sprhwga implements sprmba<Object>, sprqq<Object> {
   public sprzzga spr_u00A9_;
   public sprzzga spr_u2019_;
   public String spr_u00B6_;
   public String spr_u201C_;
   public int spr_u2018_;
   public Object spr_u2020_;
   public sprzzga spr_u2026_;
   public sprzzga spr_u203C_;
   public String spr_u201D_;
   public String spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      throw new sprmmia();
   }

   @Override
   public void dispose() {
      this.spr_u2018_ = -1;
   }

   @Override
   public Object next() {
      return this.spr_u2020_;
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public sprmba<Object> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      AtomicInteger atomicinteger;
      if ((atomicinteger = new AtomicInteger(this.spr_u2018_)).compareAndSet(-2, 0)) {
         this.spr_u2018_ = atomicinteger.intValue();
         return this;
      } else {
         sprhwga sprhwga = new sprhwga();
         sprhwga.spr_u2026_ = this.spr_u00A9_;
         sprhwga.spr_u201C_ = this.spr_u00B6_;
         sprhwga.spr_u201D_ = this.spr_u2031_;
         return sprhwga;
      }
   }

   @Override
   public boolean hasNext() {
      long i = this.spr_u2018_;
      this.spr_u2018_ = -1;
      byte b0 = 0;
      byte b1;
      switch ((int)i) {
         case 0:

            if (!this.spr_u2026_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
               return false;
            }

            this.spr_u2026_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */();
            this.spr_u203C_ = this.spr_u2026_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            this.spr_u203C_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */();
            this.spr_u2019_ = this.spr_u203C_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
            b0 = 1;
            b1 = b0;
            break;
         case 1:
            b1 = b0 = 2;
            break;
         default:
            return false;
      }

      for (; b1 != 0; b1 = b0) {
         switch (b0) {
            case 1:

               if ((
                     sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201C_, sprraia.spr_u201D_)
                        || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u203C_.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), this.spr_u201C_)
                  )
                  && (
                     sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_, sprraia.spr_u201D_)
                        || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u203C_.spr_u25A0__u250E_/* $VF was: spr■┎ */(), this.spr_u201D_)
                  )) {
                  this.spr_u2019_.spr_u2530__u06E9__uFEFF__u2014_/* $VF was: spr┰۩﻿— */(this.spr_u203C_);
                  this.spr_u2020_ = this.spr_u2019_;
                  this.spr_u2018_ = 1;
                  return true;
               }

               b0 = 2;
               break;
            case 2:
               if (this.spr_u203C_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
                  b0 = 1;
               } else {
                  b0 = 0;
                  this.spr_u2018_ = -1;
               }
         }
      }

      return false;
   }
   @Override
   public sprtca<Object> iterator() {
      return this.spr_u222D__u00AC_();
   }

   private sprhwga() {
      super();
   }

   public sprhwga(com.spire.presentation.packages.spradha arg0) {
      this();
   }
}
