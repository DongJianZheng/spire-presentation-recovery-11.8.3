package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprwao extends sprqqe {
   private sprgbf spr_u201D_;
   private sprzzn spr_u2031_;

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public sprwao(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u2031_ = sprzzn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u201D_ = sprgbf.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
   }

   public sprgbf spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_;
   }

   public sprwao() {
   }

   public sprwao spr_u2030__u203B_/* $VF was: spr‰※ */(byte[] abyte) {
      this.spr_u201D_ = new sprdye(abyte);
      return this;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public sprwao spr_u258D__u250E_/* $VF was: spr▍┎ */(sprgbf sprgbf) {
      this.spr_u201D_ = sprgbf;
      return this;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public sprzzn spr_u2020__u2512_/* $VF was: spr†┒ */() {
      return this.spr_u2031_;
   }

   public sprwao(sprzzn sprzzn, sprgbf sprgbf) {
      this.spr_u2031_ = sprzzn;
      this.spr_u201D_ = sprgbf;
   }

   public static sprwao spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) throws Exception {
      if (object instanceof sprwao) {
         return (sprwao)object;
      } else {
         return object != null ? new sprwao(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprwao spr_u215D__u2511_/* $VF was: spr⅝┑ */(sprzzn sprzzn) {
      this.spr_u2031_ = sprzzn;
      return this;
   }
}
