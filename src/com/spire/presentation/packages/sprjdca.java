package com.spire.presentation.packages;

import com.spire.presentation.charts.QuartileCalculation;

public class sprjdca {
   private byte spr_u2031_;

   public void spr_u215D__u3020_/* $VF was: spr⅝〠 */(boolean i) {
      if (i) {
         this.spr_u2031_ = (byte)(this.spr_u2031_ | 2);
      } else {
         this.spr_u2031_ = (byte)(this.spr_u2031_ & 253);
      }
   }

   public QuartileCalculation spr_u2547__u3020_/* $VF was: spr╇〠 */() {
      return (this.spr_u2031_ & 16) == 16 ? QuartileCalculation.InclusiveMedian : QuartileCalculation.ExclusiveMedian;
   }

   public void spr_u224C__u3020_/* $VF was: spr≌〠 */(QuartileCalculation quartilecalculation) {
      if (quartilecalculation == QuartileCalculation.InclusiveMedian) {
         this.spr_u2031_ = (byte)(this.spr_u2031_ | 16);
      } else {
         this.spr_u2031_ = (byte)(this.spr_u2031_ & 239);
      }
   }

   public boolean spr_u2527__u2103_/* $VF was: spr┧℃ */() {
      return (this.spr_u2031_ & 4) == 4;
   }

   public boolean spr_u2508__u2109_/* $VF was: spr┈℉ */() {
      return (this.spr_u2031_ & 2) == 2;
   }

   public void spr_u215C__u3027_/* $VF was: spr⅜〧 */(byte i) {
      this.spr_u2031_ = (byte)i;
   }

   public byte spr_u253E__u2508_/* $VF was: spr┾┈ */() {
      return this.spr_u2031_;
   }

   public void spr_u2517__u3027_/* $VF was: spr┗〧 */(boolean i) {
      if (i) {
         this.spr_u2031_ = (byte)(this.spr_u2031_ | 1);
      } else {
         this.spr_u2031_ = (byte)(this.spr_u2031_ & 254);
      }
   }

   public boolean spr_u2524__u2109_/* $VF was: spr┤℉ */() {
      return (this.spr_u2031_ & 1) == 1;
   }

   public void spr_u2530__u3020_/* $VF was: spr┰〠 */(boolean i) {
      if (i) {
         this.spr_u2031_ = (byte)(this.spr_u2031_ | 8);
      } else {
         this.spr_u2031_ = (byte)(this.spr_u2031_ & 247);
      }
   }

   public boolean spr_u2545__u2109_/* $VF was: spr╅℉ */() {
      return (this.spr_u2031_ & 8) == 8;
   }

   public void spr_u222F__u3027_/* $VF was: spr∯〧 */(boolean i) {
      if (i) {
         this.spr_u2031_ = (byte)(this.spr_u2031_ | 4);
      } else {
         this.spr_u2031_ = (byte)(this.spr_u2031_ & 251);
      }
   }
}
