package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprjco extends sprqqe {
   public static sprnrm spr_u2020_ = new sprnrm(sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z#"));
   private sprktm spr_u2026_;
   private sprupm spr_u203C_;
   private sprupm spr_u201D_;
   public static sprktm spr_u2031_ = new sprktm(4L);

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public sprjco spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      this.spr_u2026_ = new sprktm(i);
      return this;
   }

   public sprktm spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }

   public sprjco(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u203C_ = sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2026_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u201D_ = sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
   }

   public sprjco spr_u215E__u250E_/* $VF was: spr⅞┎ */(sprupm sprupm) {
      this.spr_u201D_ = sprupm;
      return this;
   }

   public sprjco spr_u201D__u250E_/* $VF was: spr”┎ */(String s) {
      this.spr_u201D_ = sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(s);
      return this;
   }

   public sprjco(sprktm sprktm, sprupm sprupm) {
      this.spr_u203C_ = spr_u2020_;
      this.spr_u2026_ = sprktm;
      this.spr_u201D_ = sprupm;
   }

   public sprjco spr_u2589__u250E_/* $VF was: spr▉┎ */(sprktm sprktm) {
      this.spr_u2026_ = sprktm;
      return this;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public sprupm spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public sprupm spr_uFE34__u250E_/* $VF was: spr︴┎ */() {
      return this.spr_u201D_;
   }

   public static sprjco spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprjco) {
         return (sprjco)object;
      } else {
         return object != null ? new sprjco(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprjco() {
   }

   @sprtea
   public void spr_u2031__u2512_/* $VF was: spr‱┒ */(sproen sproen) {
   }
}
