package com.spire.presentation.packages;

public class sprkby extends sprwmx {
   public static final int spr_u2031_ = 1041;

   public void spr_u2510__u2588_/* $VF was: spr┐█ */(String s) {
      sprcby sprcby = null;
      int a;
      int j = a = 0;

      while (true) {
         if (j >= this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size()) {
            sprcby = sprcby;
            break;
         }

         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprcby
            && ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == 0) {
            sprcby = sprcby = (sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
            break;
         }

         j = ++a;
      }

      if (sprcby == null || s != null && s.length() != 0) {
         if (sprcby == null) {
            sprvrx sprvrx = this.spr_u251F__u2556_/* $VF was: spr┟╖ */();
            boolean flag = false;
            sprvrx.spr_u2328__u00A9_/* $VF was: spr⌨© */(0, new sprcby(s, (short)0));
         } else {
            sprcby.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
         }
      } else {
         this.spr_u251F__u2556_/* $VF was: spr┟╖ */().remove(sprcby);
      }
   }

   public long[] spr_u00B6__u2588_/* $VF was: spr¶█ */() {
      int a;
      for (int j = a = 0; j < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); j = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof spraxx) {
            return (long[])((spraxx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2023__u2588_/* $VF was: spr‣█ */().clone();
         }
      }

      long[] along = new long[0];
      boolean flag = true;
      return along;
   }

   public String spr_u222F__u2588_/* $VF was: spr∯█ */(short i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprcby
            && ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == i) {
            return ((sprcby)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2327_/* $VF was: spr⌧ */();
         }
      }

      return "";
   }

   public String spr_u2446__u2588_/* $VF was: spr⑆█ */() {
      return this.spr_u222F__u2588_/* $VF was: spr∯█ */((short)0);
   }

   public void spr_u222C__u2587_/* $VF was: spr∬▇ */(long[] along) {
      spraxx spraxx = null;
      int a;
      int j = a = 0;

      while (true) {
         if (j >= this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size()) {
            spraxx = spraxx;
            break;
         }

         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof spraxx) {
            spraxx = spraxx = (spraxx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
            break;
         }

         j = ++a;
      }

      if (spraxx == null) {
         spraxx = new spraxx();
         this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(spraxx);
      }

      spraxx.spr_u2122__u2586_/* $VF was: spr™▆ */((long[])along.clone());
   }

   public sprkby() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1041);
   }
}
