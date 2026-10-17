package com.spire.presentation.packages;

import java.io.IOException;

public class sprxpm extends sprqqe implements sprlm {
   private int spr_u203C_;
   private sprqqe spr_u201D_;
   private sprndm spr_u2031_;

   public sprxpm(sprndm sprndm) {
      if (sprndm.spr_u2546__u21AE_/* $VF was: spr╆↮ */() != 3) {
         throw new IllegalArgumentException(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("z.y956p2f)z.5s5#p2a)s)v!a%f`t,y/b%q"));
      }

      this.spr_u2031_ = sprndm;
   }

   public static sprxpm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      if (sprnvm != null) {
         if (i) {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprnvm.spr_u2525__u2502_/* $VF was: spr┥│ */());
         } else {
            throw new IllegalArgumentException(sprrpk.spr_u2156__u201C_/* $VF was: spr⅖“ */(">f-''r9sje/'/\u007f:k#d#s"));
         }
      } else {
         return null;
      }
   }

   public sprxpm(int i, sprqqe sprqqe) {
      this.spr_u203C_ = i;
      this.spr_u201D_ = sprqqe;
   }

   public sprqqe spr_u2529__u2500_/* $VF was: spr┩─ */() {
      return this.spr_u201D_;
   }

   public sprndm spr_u25A1__u21C6_/* $VF was: spr□⇆ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ != null ? new sprycn(true, this.spr_u203C_, this.spr_u201D_) : this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public static sprxpm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object != null && !(object instanceof sprxpm)) {
         Object object1;
         if (object instanceof byte[]) {
            try {
               object = sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object);
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t{6t,|$5%{#z$|.r`|.5\u0003X\u0010V%g4|&|#t4p"));
            }

            object1 = object;
         } else {
            object1 = object;
         }

         if (object1 instanceof sprszm) {
            return new sprxpm(sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
         } else if (object instanceof sprnvm) {
            sprnvm sprnvm = com.spire.presentation.packages.sprnvm.spr_u233E__u224B_/* $VF was: spr⌾≋ */(object, 128);
            return new sprxpm(sprnvm.spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */(), sprnvm.spr_u2444__u2502_/* $VF was: spr⑄│ */());
         } else {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprrpk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003i<f&n.'%e b)sp'")).append(object.getClass().getName()).toString()
            );
         }
      } else {
         return (sprxpm)object;
      }
   }

   /** @deprecated */
   public sprkim spr_u2591__u21C6_/* $VF was: spr░⇆ */() {
      return sprkim.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_);
   }

   public boolean spr_u2528__u222B_/* $VF was: spr┨∫ */() {
      return this.spr_u2031_ != null;
   }

   public int spr_u2528__u2501_/* $VF was: spr┨━ */() {
      return this.spr_u203C_;
   }

   /** @deprecated */
   public sprxpm(sprkim sprkim) {
      this(1, sprkim);
   }
}
