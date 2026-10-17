package com.spire.presentation.packages;

public abstract class sprlnq implements spryja {
   public sprmha spr_u00A9_;
   private sprzpq spr_u2019_;
   public sprjuq spr_u00B6_;
   public sprspq spr_u201C_;
   public static spralq spr_u2018_ = new spralq();
   public sprksq spr_u2020_;
   public sprqrq spr_u2026_;
   private Object spr_u203C_ = new Object();
   public spryjq spr_u201D_;
   public sprbnq spr_u2031_ = new sprbnq();

   @Override
   public spryjq spr_u2507__u00AE_/* $VF was: spr┇® */() {
      return this.spr_u201D_;
   }

   @Override
   public sprbnq spr_uFE3C__u00AE_/* $VF was: spr︼® */() {
      return this.spr_u2031_;
   }

   @Override
   public sprmha spr_u25A4__u00A9_/* $VF was: spr▤© */() {
      return this.spr_u00A9_;
   }

   @Override
   public sprksq spr_u253E__u00AE_/* $VF was: spr┾® */() {
      return this.spr_u2020_;
   }

   @Override
   public sprqrq spr_u00A9__u2122_/* $VF was: spr©™ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprspq spr_u2540__u00AE_/* $VF was: spr╀® */() {
      return this.spr_u201C_;
   }

   @Override
   public sprjuq spr_u2515__u00AE_/* $VF was: spr┕® */() {
      return this.spr_u00B6_;
   }

   public sprzpq spr_u250F__u252F_/* $VF was: spr┏┯ */() {
      return this.spr_u2019_;
   }

   public void spr_u2595__u252F_/* $VF was: spr▕┯ */(sprzpq sprzpq) {
      this.spr_u2019_ = sprzpq;
   }

   public abstract void spr_u2542__u252F_/* $VF was: spr╂┯ */(sprrhq sprrhq);

   public abstract sprrhq spr_u215E__u2530_/* $VF was: spr⅞┰ */(sprqdr sprqdr);

   public sprlnq() {
      this(new sprksq());
   }

   public sprlnq(sprksq sprksq) {
      this.spr_u201D_ = new spryjq();
      this.spr_u00B6_ = new sprjuq();
      this.spr_u201C_ = new sprspq();
      this.spr_u2026_ = new sprqrq();
      this.spr_u2020_ = sprksq;
      this.spr_u00A9_ = sprudr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u258A__u2538_/* $VF was: spr▊┸ */().spr_u25A4__u00A9_/* $VF was: spr▤© */();
   }

   @Override
   public void spr_u25CD__u00A9_/* $VF was: spr◍© */(sprqdr sprqdr) {
      try {
         sprrhq sprrhq = this.spr_u215E__u2530_/* $VF was: spr⅞┰ */(sprqdr);

         while (sprrhq.spr_u00A7_/* $VF was: spr§ */()) {
            this.spr_u2542__u252F_/* $VF was: spr╂┯ */(sprrhq);
         }
      } catch (Exception exception) {
         throw new sprpuq("Fail to run program", exception);
      }
   }

   public void spr_u2583__u2530_/* $VF was: spr▃┰ */(String s) {
      String s1 = new StringBuilder().insert(0, this.getClass().getCanonicalName()).append(s).toString();
      if (!spr_u2018_.containsKey(s1)) {
         synchronized (this.spr_u203C_) {
            if (!spr_u2018_.containsKey(s1)) {
               spr_u2018_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s1, s);
               sprmha sprmha = this.spr_u00A9_;
               Object[] aobject = new Object[1];
               boolean flag = true;
               aobject[0] = s;
               sprmha.spr_u201C__u2122_/* $VF was: spr“™ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */("Operator \"{0}\" is not supported.", aobject));
            }
         }
      }
   }
}
