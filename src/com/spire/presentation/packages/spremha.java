package com.spire.presentation.packages;

@sprrsa
public final class spremha implements spruga, sprxt {
   private boolean spr_u203C_;
   private sprsrha spr_u201D_;
   private boolean spr_u2031_;

   public spremha(spremha spremha) {
      if (spremha.spr_u201D_ != null) {
         this.spr_u201D_ = new sprsrha(spremha.spr_u201D_);
      }

      this.spr_u2031_ = spremha.spr_u2031_;
      this.spr_u203C_ = true;
   }

   public spremha() {
   }

   public static sprulha spr_u224C__u21C7__uFEFF__u2014_/* $VF was: spr≌⇇﻿— */() {
      sprziha sprziha;
      (sprziha = com.spire.presentation.packages.sprziha.spr_u00AE__u21C7__uFEFF__u2014_/* $VF was: spr®⇇﻿— */()).spr_u2534__u21C7__uFEFF__u2014_/* $VF was: spr┴⇇﻿— */().spr_u2508__u21C6__uFEFF__u2014_/* $VF was: spr┈⇆﻿— */(true);
      return new sprulha(sprziha, 1);
   }

   public static boolean spr_u25A6__u21C7__uFEFF__u2014_/* $VF was: spr▦⇇﻿— */() {
      return sprziha.spr_u00AE__u21C7__uFEFF__u2014_/* $VF was: spr®⇇﻿— */().spr_u2534__u21C7__uFEFF__u2014_/* $VF was: spr┴⇇﻿— */().spr_u2242__u21C6__uFEFF__u2014_/* $VF was: spr≂⇆﻿— */();
   }

   public sprsrha spr_u2019__u21C6__uFEFF__u2014_/* $VF was: spr’⇆﻿— */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprsrha();
      }

      return this.spr_u201D_;
   }

   public static void spr_u2540__u21C7__uFEFF__u2014_/* $VF was: spr╀⇇﻿— */() {
      spremha spremha;
      if (!(spremha = sprziha.spr_u00AE__u21C7__uFEFF__u2014_/* $VF was: spr®⇇﻿— */().spr_u2534__u21C7__uFEFF__u2014_/* $VF was: spr┴⇇﻿— */()).spr_u2242__u21C6__uFEFF__u2014_/* $VF was: spr≂⇆﻿— */()) {
         throw new spreica();
      }

      spremha.spr_u2508__u21C6__uFEFF__u2014_/* $VF was: spr┈⇆﻿— */(false);
   }

   @Override
   public void spr_u252F__u00AE_/* $VF was: spr┯® */(sprsgia sprsgia, sprpjia sprpjia) {
      if (sprsgia == null) {
         throw new sprkyja(sprvzy.spr_u2156__u201C_/* $VF was: spr⅖“ */("j@eA"));
      } else {
         throw new sprrdia();
      }
   }

   @Override
   public void dispose() {
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.dispose();
      }
   }

   public void spr_u2508__u21C6__uFEFF__u2014_/* $VF was: spr┈⇆﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public static spremha spr_u257F__u21C7__uFEFF__u2014_/* $VF was: spr╿⇇﻿— */() {
      spremha spremha;
      return (spremha = sprziha.spr_u00AE__u21C7__uFEFF__u2014_/* $VF was: spr®⇇﻿— */().spr_u2534__u21C7__uFEFF__u2014_/* $VF was: spr┴⇇﻿— */()).spr_u2242__u21C6__uFEFF__u2014_/* $VF was: spr≂⇆﻿— */() ? null : new spremha(spremha);
   }

   public spremha(sprsgia sprsgia, sprpjia sprpjia) {
      throw new sprrdia();
   }

   public spremha spr_u250B__u21C6__uFEFF__u2014_/* $VF was: spr┋⇆﻿— */() {
      if (!this.spr_u203C_) {
         throw new spreica();
      } else {
         return new spremha(this);
      }
   }

   public void spr_u2512__u21C7__uFEFF__u2014_/* $VF was: spr┒⇇﻿— */(sprsrha sprsrha) {
      this.spr_u201D_ = sprsrha;
   }

   public boolean spr_u2242__u21C6__uFEFF__u2014_/* $VF was: spr≂⇆﻿— */() {
      return this.spr_u2031_;
   }

   public static void spr_u257C__u21C7__uFEFF__u2014_/* $VF was: spr╼⇇﻿— */(spremha spremha, sprroha sprroha, Object object) {
      if (spremha == null) {
         throw new spreica(sprjpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dx?asH+h0x'd<c\u0010b=y6u'"));
      }

      sprsrha.spr_u2594__u222C__uFEFF__u2014_/* $VF was: spr▔∬﻿— */(spremha.spr_u2019__u21C6__uFEFF__u2014_/* $VF was: spr’⇆﻿— */(), sprroha, object);
   }
}
