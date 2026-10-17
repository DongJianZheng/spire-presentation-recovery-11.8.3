package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprywn extends sprqqe {
   private spreyn spr_u2020_;
   private sprvtn spr_u2026_;
   private sprupm spr_u203C_;
   private sprdao spr_u201D_;
   private sprjco spr_u2031_;

   public sprdao spr_u257F__u250E_/* $VF was: spr╿┎ */() {
      return this.spr_u201D_;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public sprywn spr_u2021__u2512_/* $VF was: spr‡┒ */(String s) {
      this.spr_u203C_ = new sprnrm(s);
      return this;
   }

   public sprupm spr_u251A__u250E_/* $VF was: spr┚┎ */() {
      return this.spr_u203C_;
   }

   public sprywn spr_u2578__u250E_/* $VF was: spr╸┎ */(sprupm sprupm) {
      this.spr_u203C_ = sprupm;
      return this;
   }

   public sprywn spr_u2581__u250E_/* $VF was: spr▁┎ */(sprjco sprjco) {
      this.spr_u2031_ = sprjco;
      return this;
   }

   public sprywn(sprjco sprjco, sprupm sprupm, spreyn spreyn, sprvtn sprvtn, sprdao sprdao) {
      this.spr_u2031_ = sprjco;
      this.spr_u203C_ = sprupm;
      this.spr_u2020_ = spreyn;
      this.spr_u2026_ = sprvtn;
      this.spr_u201D_ = sprdao;
   }

   public sprjco spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u2031_;
   }

   public spreyn spr_u2023__u2512_/* $VF was: spr‣┒ */() {
      return this.spr_u2020_;
   }

   public sprywn() {
   }

   public static sprywn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprywn) {
         return (sprywn)object;
      } else {
         return object != null ? new sprywn(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprywn spr_u2247__u250E_/* $VF was: spr≇┎ */(sprvtn sprvtn) {
      this.spr_u2026_ = sprvtn;
      return this;
   }

   public sprywn(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u2031_ = sprjco.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u203C_ = sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2020_ = spreyn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2026_ = sprvtn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      if (iterator.hasNext()) {
         this.spr_u201D_ = sprdao.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      }
   }

   public sprywn spr_u3004__u2511_/* $VF was: spr〄┑ */(sprdao sprdao) {
      this.spr_u201D_ = sprdao;
      return this;
   }

   public sprvtn spr_u2500__u250E_/* $VF was: spr─┎ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public sprywn spr_u2503__u250E_/* $VF was: spr┃┎ */(spreyn spreyn) {
      this.spr_u2020_ = spreyn;
      return this;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }
}
