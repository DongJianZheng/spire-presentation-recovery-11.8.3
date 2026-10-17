package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprown extends sprqqe {
   private sprwxn spr_u201D_;
   private sprhwn spr_u2031_;

   public static sprown spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprown) {
         return (sprown)object;
      } else {
         return object != null ? new sprown(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprown spr_u2103__u250E_/* $VF was: spr℃┎ */(sprwxn sprwxn) {
      this.spr_u201D_ = sprwxn;
      return this;
   }

   public sprown spr_u2554__u250E_/* $VF was: spr╔┎ */(sprhwn sprhwn) {
      this.spr_u2031_ = sprhwn;
      return this;
   }

   public sprhwn spr_u2587__u250E_/* $VF was: spr▇┎ */() {
      return this.spr_u2031_;
   }

   public sprown(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u2031_ = sprhwn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u201D_ = sprwxn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
   }

   public sprwxn spr_u224C__u250E_/* $VF was: spr≌┎ */() {
      return this.spr_u201D_;
   }

   public sprown(sprhwn sprhwn, sprwxn sprwxn) {
      this.spr_u2031_ = sprhwn;
      this.spr_u201D_ = sprwxn;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public sprown() {
   }
}
