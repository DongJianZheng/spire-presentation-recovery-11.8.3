package com.spire.presentation.packages;

@sprtea
public class sprbhp {
   private sprmzo spr_u201D_;
   private long spr_u2031_;

   public sprbhp(sprmzo sprmzo) {
      this.spr_u201D_ = sprmzo;
      this.spr_u2031_ = sprmzo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */();
   }

   public byte[] spr_u2046__u2514_/* $VF was: spr⁆└ */(int i) {
      return this.spr_u201D_.spr_u2046__u2514_/* $VF was: spr⁆└ */(i);
   }

   public int spr_u215B__u251E_/* $VF was: spr⅛┞ */() {
      return this.spr_u201D_.spr_u201C__u2514_/* $VF was: spr“└ */();
   }

   public int spr_u2583__u2526_/* $VF was: spr▃┦ */() {
      return this.spr_u201D_.spr_u201C__u2514_/* $VF was: spr“└ */();
   }

   public short spr_u2532__u251E_/* $VF was: spr┲┞ */() {
      return this.spr_u201D_.spr_u2501__u00A9_/* $VF was: spr━© */();
   }

   public short spr_u2525__u2526_/* $VF was: spr┥┦ */() {
      return (short)(this.spr_u201D_.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF);
   }

   public void spr_u2554__u2526_/* $VF was: spr╔┦ */(int i) {
      this.spr_u201D_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(this.spr_u2031_ + i);
   }

   public spreen spr_u251A__u250B_/* $VF was: spr┚┋ */() {
      return this.spr_u201D_.spr_u251A__u250B_/* $VF was: spr┚┋ */();
   }

   public sprbmp spr_u21A0__u2526_/* $VF was: spr↠┦ */() {
      return sprbmp.spr_u2247__u2526_/* $VF was: spr≇┦ */(this);
   }

   public int[] spr_u252D__u2526_/* $VF was: spr┭┦ */(short i, int j) {
      int[] aint1 = new int[j];
      boolean flag = true;
      int[] aint = aint1;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         switch (i) {
            case 1:

               aint[k] = this.spr_u201D_.spr_u2501__u00A9_/* $VF was: spr━© */() & 255;
               break;
            case 2:
               aint[k] = this.spr_u201D_.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
               break;
            case 3:
               aint[k] = this.spr_u201D_.spr_u250C__u2517_/* $VF was: spr┌┗ */();
               break;
            case 4:
               aint[k] = (int)(this.spr_u201D_.spr_u00AC__u2518_/* $VF was: spr¬┘ */() & 4294967295L);
               break;
            default:
               throw new IllegalStateException(sprmnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\b=\u001e(\u0003;\u0012=\u0002x\t>\u0000+\u0003,F+\u000f\"\u0003v"));
         }
      }

      return aint;
   }
}
