package com.spire.presentation.packages;

public class sprmby extends sprwmx {
   public static final int spr_u2031_ = 2005;

   public sprjfy spr_u251A__u2588_/* $VF was: spr┚█ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprjfy
            && ((sprjfy)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == i) {
            return (sprjfy)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
         }
      }

      return null;
   }

   public int spr_u2581__u2588_/* $VF was: spr▁█ */() {
      int i = -1;

      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u257F__u2588_/* $VF was: spr╿█ */((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a))) {
            i = Math.max(i, ((sprppx)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */());
         }
      }

      return i;
   }

   public int spr_u257C__u2588_/* $VF was: spr╼█ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); k = ++a) {
         if (this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a) instanceof sprjfy) {
            i = Math.max(i, ((sprjfy)this.spr_u251F__u2556_/* $VF was: spr┟╖ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */());
         }
      }

      return i;
   }

   public sprmby() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(2005);
   }

   public void spr_u2515__u2584_/* $VF was: spr┕▄ */() {
      sprjfy a = new sprjfy();
      a.spr_u2515__u2584_/* $VF was: spr┕▄ */();
      a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2042__u258F_/* $VF was: spr⁂▏ */((byte)0);
      a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)0);
      this.spr_u251F__u2556_/* $VF was: spr┟╖ */().add(a);
   }

   private boolean spr_u257F__u2588_(com.spire.presentation.packages.sprppx arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjfy);
      return recoveredValue0;
   }
}
