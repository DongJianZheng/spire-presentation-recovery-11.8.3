package com.spire.presentation.packages;

public class sprice extends sprkra implements sprkj, sprx {
   private sprx spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return ((spra)this.spr_u2031_).spr_u201C_/* $VF was: spr“ */();
   }

   @Override
   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u2031_.spr_u2327_/* $VF was: spr⌧ */();
   }

   public static sprice spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprice) {
         return (sprice)object;
      } else if (object instanceof sprgme) {
         return new sprice((sprgme)object);
      } else if (object instanceof spraoe) {
         return new sprice((spraoe)object);
      } else if (object instanceof sprbqe) {
         return new sprice((sprbqe)object);
      } else if (object instanceof sprxte) {
         return new sprice((sprxte)object);
      } else if (object instanceof sprmne) {
         return new sprice((sprmne)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprzxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\nO\u0003D\u0007OFL\u0004I\u0003@\u0012\u0003\u000fMFD\u0003W/M\u0015W\u0007M\u0005F\\\u0003"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public static sprice spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(spramk.spr_u2156__u201C_/* $VF was: spr⅖“ */("NAB@NL\r@YL@\t@\\^]\rKH\tHQ]EDJD]AP\r]LNJLI"));
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
      }
   }

   @Override
   public String toString() {
      return this.spr_u2031_.spr_u2327_/* $VF was: spr⌧ */();
   }

   public sprice(String s) {
      this.spr_u2031_ = new sprxte(s);
   }

   private sprice(spraoe value) { super(); this.spr_u2031_ = (sprx)value; }
   private sprice(sprmne value) { super(); this.spr_u2031_ = (sprx)value; }
   private sprice(sprxte value) { super(); this.spr_u2031_ = (sprx)value; }
   private sprice(sprgme value) { super(); this.spr_u2031_ = (sprx)value; }
   private sprice(sprbqe value) { super(); this.spr_u2031_ = (sprx)value; }
}
