package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprvxn extends sprqqe {
   private sprlem spr_u203C_;
   private sproug spr_u201D_;
   private sprbxm spr_u2031_;

   public sprbxm spr_u257B__u250E_/* $VF was: spr╻┎ */() {
      return this.spr_u2031_;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public sprvxn spr_u322B__u20E1__u250E_/* $VF was: spr㈫⃡┎ */(sprbxm sprbxm) {
      this.spr_u2031_ = sprbxm;
      return this;
   }

   public sproug spr_u2512__u21AE_/* $VF was: spr┒↮ */() {
      return this.spr_u201D_;
   }

   public sprvxn() {
      this.spr_u2031_ = sprbxm.spr_u2031_;
   }

   public sprlem spr_u2501__u250E_/* $VF was: spr━┎ */() {
      return this.spr_u203C_;
   }

   public sprvxn spr_u2557__u250E_/* $VF was: spr╗┎ */(sprlem sprlem) {
      this.spr_u203C_ = sprlem;
      return this;
   }

   public sprvxn(sprszm sprszm) {
      this.spr_u2031_ = sprbxm.spr_u2031_;
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u203C_ = sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2031_ = sprbxm.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u201D_ = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
   }

   public sprvxn spr_u2514__u250E_/* $VF was: spr└┎ */(sproug sproug) {
      this.spr_u201D_ = sproug;
      return this;
   }

   public sprvxn(sprlem sprlem, sprbxm sprbxm, sproug sproug) {
      this.spr_u2031_ = sprbxm.spr_u2031_;
      this.spr_u203C_ = sprlem;
      this.spr_u2031_ = sprbxm;
      this.spr_u201D_ = sproug;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public static sprvxn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprvxn) {
         return (sprvxn)object;
      } else {
         return object != null ? new sprvxn(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
