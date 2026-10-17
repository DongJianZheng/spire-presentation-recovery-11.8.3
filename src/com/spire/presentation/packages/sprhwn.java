package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprhwn extends sprqqe {
   private sprupm spr_u2020_;
   private sprjco spr_u2026_;
   private sprdao spr_u203C_;
   private sprjvn spr_u201D_;
   private sprvtn spr_u2031_;

   public sprhwn spr_u2019__u250E_/* $VF was: spr’┎ */(sprjvn sprjvn) {
      this.spr_u201D_ = sprjvn;
      return this;
   }

   public sprhwn spr_u2021__u2512_/* $VF was: spr‡┒ */(String s) {
      this.spr_u2020_ = new sprnrm(s);
      return this;
   }

   public sprhwn(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u2026_ = sprjco.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2020_ = sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u201D_ = sprjvn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2031_ = sprvtn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      if (iterator.hasNext()) {
         this.spr_u203C_ = sprdao.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      }
   }

   public sprjco spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u2026_;
   }

   public sprdao spr_u257F__u250E_/* $VF was: spr╿┎ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public sprupm spr_u251A__u250E_/* $VF was: spr┚┎ */() {
      return this.spr_u2020_;
   }

   public sprhwn(sprjco sprjco, sprupm sprupm, sprjvn sprjvn, sprvtn sprvtn, sprdao sprdao) {
      this.spr_u2026_ = sprjco;
      this.spr_u2020_ = sprupm;
      this.spr_u201D_ = sprjvn;
      this.spr_u2031_ = sprvtn;
      this.spr_u203C_ = sprdao;
   }

   public sprjvn spr_u2023__u2512_/* $VF was: spr‣┒ */() {
      return this.spr_u201D_;
   }

   public static sprhwn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprhwn) {
         return (sprhwn)object;
      } else {
         return object != null ? new sprhwn(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprvtn spr_u2500__u250E_/* $VF was: spr─┎ */() {
      return this.spr_u2031_;
   }

   public sprhwn spr_u2247__u250E_/* $VF was: spr≇┎ */(sprvtn sprvtn) {
      this.spr_u2031_ = sprvtn;
      return this;
   }

   public sprhwn spr_u2581__u250E_/* $VF was: spr▁┎ */(sprjco sprjco) {
      this.spr_u2026_ = sprjco;
      return this;
   }

   public sprhwn() {
   }

   public sprhwn spr_u3004__u2511_/* $VF was: spr〄┑ */(sprdao sprdao) {
      this.spr_u203C_ = sprdao;
      return this;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public sprhwn spr_u2578__u250E_/* $VF was: spr╸┎ */(sprupm sprupm) {
      this.spr_u2020_ = sprupm;
      return this;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }
}
