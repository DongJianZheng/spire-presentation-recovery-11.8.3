package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprwxn extends sprqqe {
   private sprgbf spr_u203C_;
   private sprlem spr_u201D_;
   private sproug spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public sprwxn spr_u2551__u250E_/* $VF was: spr║┎ */(sproug sproug) {
      this.spr_u2031_ = sproug;
      return this;
   }

   public sprgbf spr_u253F__u250E_/* $VF was: spr┿┎ */() {
      return this.spr_u203C_;
   }

   public sprwxn spr_u2593__u250E_/* $VF was: spr▓┎ */(byte[] abyte) {
      this.spr_u203C_ = new sprdye(abyte);
      return this;
   }

   public sprwxn() {
   }

   public sproug spr_u2542__u2339_/* $VF was: spr╂⌹ */() {
      return this.spr_u2031_;
   }

   public sprwxn spr_u2583__u250E_/* $VF was: spr▃┎ */(sprlem sprlem) {
      this.spr_u201D_ = sprlem;
      return this;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public sprwxn(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u2031_ = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u201D_ = sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u203C_ = sprgbf.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
   }

   public sprwxn spr_u2530__u250E_/* $VF was: spr┰┎ */(sprgbf sprgbf) {
      this.spr_u203C_ = sprgbf;
      return this;
   }

   public sprwxn(sproug sproug, sprlem sprlem, sprgbf sprgbf) {
      this.spr_u2031_ = sproug;
      this.spr_u201D_ = sprlem;
      this.spr_u203C_ = sprgbf;
   }

   public sprlem spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u201D_;
   }

   public static sprwxn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprwxn) {
         return (sprwxn)object;
      } else {
         return object != null ? new sprwxn(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
