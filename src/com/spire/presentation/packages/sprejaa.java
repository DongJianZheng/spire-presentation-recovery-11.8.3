package com.spire.presentation.packages;

@sprtea
public class sprejaa {
   @sprtea
   public static sprejaa spr_u2019_ = new sprejaa(0);
   @sprtea
   public static sprejaa spr_u00B6_ = new sprejaa(129);
   @sprtea
   public static sprejaa spr_u201C_ = new sprejaa(128);
   private int spr_u2018_;
   private static final int spr_u2020_ = 128;
   private static final int spr_u2026_ = 1;
   private static final int spr_u203C_ = 129;
   private static final int spr_u201D_ = 0;
   @sprtea
   public static sprejaa spr_u2031_ = new sprejaa(1);

   private sprejaa(int value) { this.spr_u2018_ = value; }

   @sprtea
   public int spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public sprejaa spr_u233A_/* $VF was: spr⌺ */() {
      switch (this.spr_u2018_) {
         case 0:

            return spr_u2031_;
         case 1:
            return spr_u2019_;
         default:
            throw new IllegalStateException(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007C=\f,T9I*X,HiC=D,^iN&C%I1\f?M%Y,_iD,^,\u0002"));
      }
   }

   @sprtea
   public static sprejaa spr_u2501__u2522_/* $VF was: spr━┢ */(boolean i) {
      return i ? spr_u2031_ : spr_u2019_;
   }

   @sprtea
   public sprejaa spr_u2510__u25A6_/* $VF was: spr┐▦ */(sprleaa sprleaa, int i) {
      switch (this.spr_u2018_) {
         case 0:
         case 1:

            return this;
         case 128:
            return (sprejaa)sprleaa.spr_u257E__u25D0_/* $VF was: spr╾◐ */(i);
         case 129:
            return ((sprejaa)sprleaa.spr_u257E__u25D0_/* $VF was: spr╾◐ */(i)).spr_u233A_/* $VF was: spr⌺ */();
         default:
            throw new IllegalStateException(sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("!+\u001f+\u001b2\u001ae\u0016*\u001b)\u0011=T3\u0015)\u0001 Z"));
      }
   }

   @sprtea
   public sprejaa(boolean i) {
      this.spr_u2018_ = i ? 1 : 0;
   }

   @sprtea
   public boolean spr_u2583__u25A6_/* $VF was: spr▃▦ */() {
      switch (this.spr_u2018_) {
         case 0:

            return false;
         case 1:
            return true;
         default:
            throw new IllegalStateException(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007C=\f,T9I*X,HiC=D,^iN&C%I1\f?M%Y,_iD,^,\u0002"));
      }
   }

   @sprtea
   public sprejaa spr_u2594__u25A6_/* $VF was: spr▔▦ */(sprvzz sprvzz, int i) {
      switch (this.spr_u2018_) {
         case 0:
         case 1:

            return this;
         case 128:
            return (sprejaa)sprvzz.spr_u257E__u25D0_/* $VF was: spr╾◐ */(i);
         case 129:
            return ((sprejaa)sprvzz.spr_u257E__u25D0_/* $VF was: spr╾◐ */(i)).spr_u233A_/* $VF was: spr⌺ */();
         default:
            throw new IllegalStateException(sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("!+\u001f+\u001b2\u001ae\u0016*\u001b)\u0011=T3\u0015)\u0001 Z"));
      }
   }

   @sprtea
   public sprejaa spr_u2544__u25A6_/* $VF was: spr╄▦ */(sprgja sprgja, int i) {
      switch (this.spr_u2018_) {
         case 0:
         case 1:

            return this;
         case 128:
            return (sprejaa)sprgja.spr_u2515__u2122_/* $VF was: spr┕™ */(i);
         case 129:
            return ((sprejaa)sprgja.spr_u2515__u2122_/* $VF was: spr┕™ */(i)).spr_u233A_/* $VF was: spr⌺ */();
         default:
            throw new IllegalStateException(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("y'G'C>Bin&C%i1\f?M%Y,\u0002"));
      }
   }

   @sprtea
   public Object spr_u2585__u25A6_/* $VF was: spr▅▦ */(sprgja sprgja, int i) {
      switch (this.spr_u2018_) {
         case 0:

            return false;
         case 1:
            return true;
         case 128:
            return null;
         case 129:
            if (sprgja != null) {
               return ((sprejaa)sprgja.spr_u2515__u2122_/* $VF was: spr┕™ */(i)).spr_u233A_/* $VF was: spr⌺ */().spr_u2583__u25A6_/* $VF was: spr▃▦ */();
            }

            return null;
         default:
            throw new IllegalStateException(sprhno.spr_u2156__u201C_/* $VF was: spr⅖“ */("!+\u001f+\u001b2\u001ae6*\u001b)1=T3\u0015)\u0001 Z"));
      }
   }
}
