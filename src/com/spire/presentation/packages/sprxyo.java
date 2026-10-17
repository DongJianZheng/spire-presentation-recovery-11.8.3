package com.spire.presentation.packages;

@sprtea
public final class sprxyo {
   public static sprxyo spr_u201C_ = new sprxyo(0.0F, 0.0F);
   public float spr_u2018_;
   public float spr_u2020_;
   public static sprxyo spr_u2026_ = new sprxyo(0.0F, 1.0F);
   public static sprxyo spr_u203C_ = new sprxyo(0.0F, 0.0F);
   public static sprxyo spr_u201D_ = new sprxyo(1.0F, 1.0F);
   public static sprxyo spr_u2031_ = new sprxyo(1.0F, 0.0F);

      public static com.spire.presentation.packages.sprxyo spr_u222B__u2524_(com.spire.presentation.packages.sprxyo arg0, com.spire.presentation.packages.sprxyo arg1) {
      com.spire.presentation.packages.sprxyo recoveredValue7 = new com.spire.presentation.packages.sprxyo((float)((((((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_) - (((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_)))), (float)((((((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_) - (((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_)))));
      return (com.spire.presentation.packages.sprxyo)(recoveredValue7);
   }


   public static sprxyo spr_u322C__u20DD__u251C_/* $VF was: spr㈬⃝├ */(sprxyo sprxyo, float f) {
      return new sprxyo(sprxyo.spr_u2020_ * f, sprxyo.spr_u2018_ * f);
   }

      public static boolean spr_u2593__u251C_(com.spire.presentation.packages.sprxyo arg0, com.spire.presentation.packages.sprxyo arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_;
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 != 0) {
         return ((0 & 1) != 0);
      } else {
         float recoveredValue3 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_;
         float recoveredValue4 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_;
         int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
         if (!(recoveredValue5 != 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public double spr_u2026__u21A0_/* $VF was: spr…↠ */() {
      return Math.sqrt(this.spr_u2020_ * this.spr_u2020_ + this.spr_u2018_ * this.spr_u2018_);
   }

   public static sprxyo spr_u2541__u2524_/* $VF was: spr╁┤ */() {
      return spr_u201D_;
   }

   public static sprxyo spr_u2449__u2524_/* $VF was: spr⑉┤ */() {
      return spr_u2031_;
   }

      public static com.spire.presentation.packages.sprxyo spr_u2579__u251C_(com.spire.presentation.packages.sprxyo arg0, com.spire.presentation.packages.sprxyo arg1) {
      com.spire.presentation.packages.sprxyo recoveredValue7 = new com.spire.presentation.packages.sprxyo((float)((((((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_) + (((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_)))), (float)((((((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_) + (((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_)))));
      return (com.spire.presentation.packages.sprxyo)(recoveredValue7);
   }


   public sprxyo() {
   }

      public static boolean spr_u252B__u251C_(com.spire.presentation.packages.sprxyo arg0, com.spire.presentation.packages.sprxyo arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_;
      int recoveredValue2 = (recoveredValue0 > recoveredValue1 ? 1 : recoveredValue0 == recoveredValue1 ? 0 : -1);
      if (recoveredValue2 != 0) {
         return ((1 & 1) != 0);
      } else {
         float recoveredValue3 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_;
         float recoveredValue4 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_;
         int recoveredValue5 = (recoveredValue3 > recoveredValue4 ? 1 : recoveredValue3 == recoveredValue4 ? 0 : -1);
         if (!(recoveredValue5 == 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   @Override
   public int hashCode() {
      return super.hashCode();
   }

   public static sprxyo spr_u21C7__u2524_/* $VF was: spr⇇┤ */(sprxyo sprxyo, float f) {
      return new sprxyo(sprxyo.spr_u2020_ + f, sprxyo.spr_u2018_ + f);
   }

      public static double spr_u222F__u2524_(com.spire.presentation.packages.sprxyo arg0, com.spire.presentation.packages.sprxyo arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_;
      float recoveredValue1 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_;
      float recoveredValue2 = (recoveredValue0 * recoveredValue1);
      float recoveredValue3 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_;
      float recoveredValue4 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_;
      float recoveredValue5 = (recoveredValue3 * recoveredValue4);
      float recoveredValue6 = (recoveredValue2 + recoveredValue5);
      double recoveredValue7 = (double)(recoveredValue6);
      return (double)(recoveredValue7);
   }


   public sprxyo(float f, float f1) {
      this.spr_u2020_ = f;
      this.spr_u2018_ = f1;
   }

   public static sprxyo spr_u2535__u251C_/* $VF was: spr┵├ */(sprxyo sprxyo) {
      double d0 = 1.0 / Math.sqrt(sprxyo.spr_u2020_ * sprxyo.spr_u2020_ + sprxyo.spr_u2018_ * sprxyo.spr_u2018_);
      return new sprxyo((float)(sprxyo.spr_u2020_ * d0), (float)(sprxyo.spr_u2018_ * d0));
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprxyo) {
         sprxyo sprxyo = (sprxyo)object;
         return spr_u2593__u251C_/* $VF was: spr▓├ */(this, sprxyo);
      } else {
         return false;
      }
   }

   public static sprxyo spr_u2588__u251C_/* $VF was: spr█├ */(float f, sprxyo sprxyo) {
      return new sprxyo(sprxyo.spr_u2020_ * f, sprxyo.spr_u2018_ * f);
   }

   public static sprxyo spr_u257D__u2524_/* $VF was: spr╽┤ */(sprxyo sprxyo, float f) {
      return new sprxyo(sprxyo.spr_u2020_ / f, sprxyo.spr_u2018_ / f);
   }

   public double spr_u2122__u2524_/* $VF was: spr™┤ */() {
      return this.spr_u2020_ * this.spr_u2020_ + this.spr_u2018_ * this.spr_u2018_;
   }

      public static com.spire.presentation.packages.sprxyo spr_u246B__u2524_(com.spire.presentation.packages.sprxyo arg0, com.spire.presentation.packages.sprxyo arg1) {
      float recoveredValue1;
      float recoveredValue2;
      int recoveredValue3;
      float recoveredValue9;
      float recoveredValue10;
      float recoveredValue11;
      int recoveredValue12;
      float recoveredValue18;
      com.spire.presentation.packages.sprxyo recoveredValue19 = new com.spire.presentation.packages.sprxyo((switch (0) { default -> {
         recoveredValue1 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_;
         recoveredValue2 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_;
         recoveredValue3 = (recoveredValue1 > recoveredValue2 ? 1 : recoveredValue1 == recoveredValue2 ? 0 : -1);
         joinrecoveredValue4: {
if (recoveredValue3 <= 0) {
         float recoveredValue5 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_;
         recoveredValue9 = (float)(recoveredValue5);
         break joinrecoveredValue4;
      } else {
         float recoveredValue7 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_;
         recoveredValue9 = (float)(recoveredValue7);
         break joinrecoveredValue4;
      }
      }
         recoveredValue10 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_;
         recoveredValue11 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_;
         recoveredValue12 = (recoveredValue10 > recoveredValue11 ? 1 : recoveredValue10 == recoveredValue11 ? 0 : -1);
         joinrecoveredValue13: {
if (recoveredValue12 <= 0) {
         float recoveredValue14 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_;
         recoveredValue18 = (float)(recoveredValue14);
         break joinrecoveredValue13;
      } else {
         float recoveredValue16 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_;
         recoveredValue18 = (float)(recoveredValue16);
         break joinrecoveredValue13;
      }
      }
         yield (float)(recoveredValue9);
      } }), (float)(recoveredValue18));
      return (com.spire.presentation.packages.sprxyo)(recoveredValue19);
   }


   public static sprxyo spr_u2546__u251C_/* $VF was: spr╆├ */() {
      return spr_u2026_;
   }

      public static com.spire.presentation.packages.sprxyo spr_u2584__u251C_(com.spire.presentation.packages.sprxyo arg0, com.spire.presentation.packages.sprxyo arg1) {
      float recoveredValue1;
      float recoveredValue2;
      int recoveredValue3;
      float recoveredValue9;
      float recoveredValue10;
      float recoveredValue11;
      int recoveredValue12;
      float recoveredValue18;
      com.spire.presentation.packages.sprxyo recoveredValue19 = new com.spire.presentation.packages.sprxyo((switch (0) { default -> {
         recoveredValue1 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_;
         recoveredValue2 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_;
         recoveredValue3 = (recoveredValue1 < recoveredValue2 ? -1 : recoveredValue1 == recoveredValue2 ? 0 : 1);
         joinrecoveredValue4: {
if (recoveredValue3 >= 0) {
         float recoveredValue5 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2020_;
         recoveredValue9 = (float)(recoveredValue5);
         break joinrecoveredValue4;
      } else {
         float recoveredValue7 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2020_;
         recoveredValue9 = (float)(recoveredValue7);
         break joinrecoveredValue4;
      }
      }
         recoveredValue10 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_;
         recoveredValue11 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_;
         recoveredValue12 = (recoveredValue10 < recoveredValue11 ? -1 : recoveredValue10 == recoveredValue11 ? 0 : 1);
         joinrecoveredValue13: {
if (recoveredValue12 >= 0) {
         float recoveredValue14 = ((com.spire.presentation.packages.sprxyo)(arg1)).spr_u2018_;
         recoveredValue18 = (float)(recoveredValue14);
         break joinrecoveredValue13;
      } else {
         float recoveredValue16 = ((com.spire.presentation.packages.sprxyo)(arg0)).spr_u2018_;
         recoveredValue18 = (float)(recoveredValue16);
         break joinrecoveredValue13;
      }
      }
         yield (float)(recoveredValue9);
      } }), (float)(recoveredValue18));
      return (com.spire.presentation.packages.sprxyo)(recoveredValue19);
   }

}
