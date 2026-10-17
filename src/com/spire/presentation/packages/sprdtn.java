package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprdtn extends sprqqe {
   private sprupm spr_u2018_;
   private sprdao spr_u2020_;
   private sprgbf spr_u2026_;
   private sprjfn spr_u203C_;
   private sprsdo spr_u201D_;
   private sprktm spr_u2031_;

   public sprjfn spr_u258D__u2511_/* $VF was: spr▍┑ */() {
      return this.spr_u203C_;
   }

   public sprdtn spr_u215C__u2511_/* $VF was: spr⅜┑ */(sprjfn sprjfn) {
      this.spr_u203C_ = sprjfn;
      return this;
   }

   public sprdtn(sprszm sprszm) {
      Iterator iterator;
      (iterator = sprszm.iterator()).hasNext();
      this.spr_u2031_ = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u201D_ = sprsdo.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u203C_ = sprjfn.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2026_ = sprgbf.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      this.spr_u2018_ = sprupm.spr_u2531__u201C_/* $VF was: spr┱“ */(iterator.next());
      iterator.hasNext();
      Object object;
      if (iterator.hasNext() && (object = iterator.next()) instanceof sprnvm) {
         this.spr_u2020_ = sprdao.spr_u2531__u201C_/* $VF was: spr┱“ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprnvm.class).spr_u2444__u2502_/* $VF was: spr⑄│ */());
      }
   }

   public sprdtn spr_u2540__u250E_/* $VF was: spr╀┎ */(sprupm sprupm) {
      this.spr_u2018_ = sprupm;
      return this;
   }

   public sprupm spr_u222E__u250E_/* $VF was: spr∮┎ */() {
      return this.spr_u2018_;
   }

   public sprdtn spr_u2102__u250E_/* $VF was: sprℂ┎ */(sprgbf sprgbf) {
      this.spr_u2026_ = sprgbf;
      return this;
   }

   public static sprdtn spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprdtn) {
         return (sprdtn)object;
      } else {
         return object != null ? new sprdtn(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public sprsdo spr_u2523__u250E_/* $VF was: spr┣┎ */() {
      return this.spr_u201D_;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public sprdtn spr_u2511__u250E_/* $VF was: spr┑┎ */(byte[] abyte) {
      this.spr_u2026_ = new sprdye(abyte);
      return this;
   }

   public sprdtn spr_u2449__u250E_/* $VF was: spr⑉┎ */(sprsdo sprsdo) {
      this.spr_u201D_ = sprsdo;
      return this;
   }

   public sprdao spr_u257F__u250E_/* $VF was: spr╿┎ */() {
      return this.spr_u2020_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }

   public sprdtn() {
   }

   public sprdtn spr_u2589__u250E_/* $VF was: spr▉┎ */(sprktm sprktm) {
      this.spr_u2031_ = sprktm;
      return this;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   public sprdtn spr_u2023__u250E_/* $VF was: spr‣┎ */(String s) {
      this.spr_u2018_ = new sprnrm(s);
      return this;
   }

   public sprktm spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_;
   }

   public sprgbf spr_u233A__u250E_/* $VF was: spr⌺┎ */() {
      return this.spr_u2026_;
   }

   public sprdtn spr_u3004__u2511_/* $VF was: spr〄┑ */(sprdao sprdao) {
      this.spr_u2020_ = sprdao;
      return this;
   }

   public sprdtn(sprktm sprktm, sprsdo sprsdo, sprjfn sprjfn, sprgbf sprgbf, sprupm sprupm, sprdao sprdao) {
      this.spr_u2031_ = sprktm;
      this.spr_u201D_ = sprsdo;
      this.spr_u203C_ = sprjfn;
      this.spr_u2026_ = sprgbf;
      this.spr_u2018_ = sprupm;
      this.spr_u2020_ = sprdao;
   }
}
