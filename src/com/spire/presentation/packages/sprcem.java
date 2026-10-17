package com.spire.presentation.packages;

public class sprcem extends sprqqe implements sprlm {
   public sprco spr_u203C_;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public int spr_uFE3B__u21AE_/* $VF was: spr︻↮ */() {
      return ((sprktm)this.spr_u203C_).spr_u2122__u232E_/* $VF was: spr™⌮ */();
   }

   public boolean spr_u2247__u21C7_/* $VF was: spr≇⇇ */() {
      return this.spr_u203C_ instanceof sprktm;
   }

   public sprcem(sprlem sprlem) {
      this.spr_u203C_ = sprlem;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u203C_.spr_u201C_/* $VF was: spr“ */();
   }

   public static sprcem spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprcem) {
         return (sprcem)object;
      } else if (object instanceof sprktm) {
         int i = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(object).spr_u2122__u232E_/* $VF was: spr™⌮ */();
         return new sprcem(i);
      } else if (object instanceof sprlem) {
         sprlem sprlem = com.spire.presentation.packages.sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         return new sprcem(sprlem);
      } else {
         throw new IllegalArgumentException(sprzgia.spr_u2156__u201C_/* $VF was: spr⅖“ */(":N$N W!\u0000 B%E,ToI!\u0000(E;i!S;A!C*"));
      }
   }

   public sprcem(int i) {
      if (i != 0 && i != 1) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("*M4M0T\u007fs-F;F9J1F;a6L2F+Q6@\u000bZ/F\u007f\u0019\u007f")).append(i).toString()
         );
      }

      this.spr_u203C_ = new sprktm(i);
   }

   public sprlem spr_u2533__u21AE_/* $VF was: spr┳↮ */() {
      return (sprlem)this.spr_u203C_;
   }
}
