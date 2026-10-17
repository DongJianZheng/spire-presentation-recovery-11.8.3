package com.spire.presentation.packages;

public class sprsada implements sprxda {
   private sprije spr_u203C_;
   private sprjdda spr_u201D_;
   private sprvja spr_u2031_;

   @Override
   public sprije spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u203C_;
   }

   @Override
   public Object spr_u21A1__u2019_/* $VF was: spr↡’ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvja spr_u2542__u2018_/* $VF was: spr╂‘ */(sprnld sprnld) {
      try {
         this.spr_u201D_ = new sprjdda(sprmuca.spr_u21C7__u215A_/* $VF was: spr⇇⅚ */(this.spr_u203C_.spr_u2517__u21C6_/* $VF was: spr┗⇆ */()));
         spra spra;
         sprvva sprvva = (spra = this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */()) == null ? null : spra.spr_u201C_/* $VF was: spr“ */();
         sprt sprt = sprnld;
         sprsada sprsada;
         if (sprvva != null && !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprvva, sprcre.class)) {
            sprsada = this;
            sprt = sprobda.spr_u00AE__u215A_/* $VF was: spr®⅚ */(this.spr_u203C_.spr_u2517__u21C6_/* $VF was: spr┗⇆ */(), sprt, sprvva);
         } else {
            String s;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s = this.spr_u203C_.spr_u2517__u21C6_/* $VF was: spr┗⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), sprqwca.spr_u2042_)
               || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, "1.3.6.1.4.1.188.7.1.1.2")
               || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, "1.2.840.113533.7.66.10")) {
               byte[] abyte = new byte[8];
               boolean flag = true;
               sprt = new sprnjd(sprt, abyte);
            }

            sprsada = this;
         }

         sprsada.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(false, sprt);
      } catch (sprheda sprheda) {
         throw new sprybda(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0006;\u0005*\u0007i\u001dn\n<\f/\u001d+I-\u0000>\u0001+\u001b`"), sprheda);
      } catch (sprjyca sprjyca) {
         throw new sprybda(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d!\u000fd\u001f*\u0000%\u001a-\u0012d\u001f*V)\u00137\u0005%\u0011!X"), sprjyca);
      } catch (sprwdda sprwdda) {
         throw new sprybda(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f<\u001b!\u001bn\r+\n!\r'\u0007)I/\u0005)\u0006<\u0000:\u0001#I>\b<\b#\f:\f<\u001a`"), sprwdda);
      }

      try {
         return new sprluca(new sprnuca(this.spr_u2031_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */(), this.spr_u201D_, null));
      } catch (sprwdda sprwddax) {
         throw new sprybda(sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u00046\u00196V6\u0013%\u0012-\u0018#V'\u0019*\u0002!\u00180X"), sprwddax);
      }
   }

   public sprsada(sprije sprije, sprvja sprvja) {
      this.spr_u203C_ = sprije;
      this.spr_u2031_ = sprvja;
   }
}
