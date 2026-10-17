package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprdco extends sprqqe {
   private sprpfn spr_u201D_;
   private sproug spr_u2031_;

   public sprdco spr_u21C7__u250E_/* $VF was: spr⇇┎ */(sprpfn sprpfn) {
      this.spr_u201D_ = sprpfn;
      return this;
   }

   public sprpfn spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u201D_;
   }

   public sprdco spr_u25A5__u232D_/* $VF was: spr▥⌭ */(byte[] abyte) {
      this.spr_u2031_ = new sprfvg(abyte);
      return this;
   }

   public sprdco(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u201D_ = sprpfn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2031_ = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
   }

   public sprdco(sprpfn sprpfn, sproug sproug) {
      this.spr_u201D_ = sprpfn;
      this.spr_u2031_ = sproug;
   }

   public sproug spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   public sprdco spr_u2587__u21AE_/* $VF was: spr▇↮ */(String s) {
      this.spr_u201D_ = new sprldn(s);
      return this;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public static sprdco spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprdco) {
         return (sprdco)object;
      } else {
         return object != null ? new sprdco(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public sprdco spr_u3028__u232D_/* $VF was: spr〨⌭ */(sproug sproug) {
      this.spr_u2031_ = sproug;
      return this;
   }

   public sprdco() {
   }
}
