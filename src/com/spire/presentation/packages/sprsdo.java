package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprsdo extends sprqqe {
   private sprywn spr_u2026_;
   private sprgbf spr_u203C_;
   private sproug spr_u201D_;
   private sprlem spr_u2031_;

   public static sprsdo spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprsdo) {
         return (sprsdo)object;
      } else {
         return object != null ? new sprsdo(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprsdo spr_u322E__u20DE__u2511_/* $VF was: spr㈮⃞┑ */(byte[] abyte) {
      this.spr_u203C_ = new sprdye(abyte);
      return this;
   }

   public sprsdo spr_u00A7__u250E_/* $VF was: spr§┎ */(sprlem sprlem) {
      this.spr_u2031_ = sprlem;
      return this;
   }

   public sprsdo spr_u2551__u250E_/* $VF was: spr║┎ */(sproug sproug) {
      this.spr_u201D_ = sproug;
      return this;
   }

   public sprsdo spr_u2524__u250E_/* $VF was: spr┤┎ */(sprywn sprywn) {
      this.spr_u2026_ = sprywn;
      return this;
   }

   public sprsdo(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u2026_ = sprywn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u201D_ = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2031_ = sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u203C_ = sprgbf.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
   }

   public sproug spr_u2542__u2339_/* $VF was: spr╂⌹ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public sprsdo(sprywn sprywn, sproug sproug, sprlem sprlem, sprgbf sprgbf) {
      this.spr_u2026_ = sprywn;
      this.spr_u201D_ = sproug;
      this.spr_u2031_ = sprlem;
      this.spr_u203C_ = sprgbf;
   }

   public sprlem spr_u253D__u250E_/* $VF was: spr┽┎ */() {
      return this.spr_u2031_;
   }

   public sprsdo spr_u2591__u250E_/* $VF was: spr░┎ */(sprgbf sprgbf) {
      this.spr_u203C_ = sprgbf;
      return this;
   }

   public sprywn spr_u2587__u250E_/* $VF was: spr▇┎ */() {
      return this.spr_u2026_;
   }

   public sprsdo() {
   }

   public sprgbf spr_u21C6__u250E_/* $VF was: spr⇆┎ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }
}
