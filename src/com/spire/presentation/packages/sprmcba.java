package com.spire.presentation.packages;

public class sprmcba {
   private float spr_u201C_;
   private short spr_u2018_;
   private int spr_u2020_;
   private float spr_u2026_;
   public static sprmcba[] spr_u203C_;
   private float spr_u201D_;
   private int spr_u2031_;

   public boolean spr_u2588__u25A4_/* $VF was: spr█▤ */(sprstaa sprstaa) {
      if (sprstaa.spr_u25A5__u25A2_/* $VF was: spr▥▢ */() != this.spr_u2026_) {
         return false;
      } else if (sprstaa.spr_u25A2__u25A4_/* $VF was: spr▢▤ */() != this.spr_u2018_) {
         return false;
      } else if (sprstaa.spr_u2444__u25A2_/* $VF was: spr⑄▢ */() != this.spr_u201D_) {
         return false;
      } else if (sprstaa.spr_u21A0__u25A2_/* $VF was: spr↠▢ */() != this.spr_u201C_) {
         return false;
      } else {
         return sprstaa.spr_u3027__u25A4_/* $VF was: spr〧▤ */() != this.spr_u2020_ ? false : sprstaa.spr_u2449__u25A2_/* $VF was: spr⑉▢ */() == this.spr_u2031_;
      }
   }

   public void spr_u2538__u25A4_/* $VF was: spr┸▤ */(sprstaa sprstaa) {
      sprstaa.spr_u2588__u25A2_/* $VF was: spr█▢ */(this.spr_u2026_);
      sprstaa.spr_u2543__u25A2_/* $VF was: spr╃▢ */(this.spr_u2018_);
      sprstaa.spr_u2530__u25A2_/* $VF was: spr┰▢ */(this.spr_u201D_);
      sprstaa.spr_u2339__u25A2_/* $VF was: spr⌹▢ */(this.spr_u201C_);
      sprstaa.spr_u2021__u25A2_/* $VF was: spr‡▢ */(this.spr_u2020_);
      sprstaa.spr_u2590__u25A4_/* $VF was: spr▐▤ */(this.spr_u2031_);
   }

   static {
      sprmcba[] asprmcba = new sprmcba[9];
      boolean flag = true;
      boolean flag1 = false;
      asprmcba[0] = new sprmcba(-45.0F, (short)50, 0.0F, 0.0F, -1250000, -1250000);
      asprmcba[1] = new sprmcba(-90.0F, (short)50, 0.5F, 0.0F, 0, -1250000);
      asprmcba[2] = new sprmcba(-135.0F, (short)50, 1.0F, 0.0F, 1250000, -1250000);
      asprmcba[3] = new sprmcba(180.0F, (short)50, 1.0F, 0.5F, 1250000, 0);
      asprmcba[4] = new sprmcba(135.0F, (short)50, 1.0F, 1.0F, 1250000, 1250000);
      asprmcba[5] = new sprmcba(90.0F, (short)50, 0.5F, 1.0F, 0, 1250000);
      asprmcba[6] = new sprmcba(45.0F, (short)50, 0.0F, 1.0F, -1250000, 1250000);
      asprmcba[7] = new sprmcba(-360.0F, (short)50, 0.0F, 0.5F, -1250000, 0);
      asprmcba[8] = new sprmcba(0.0F, (short)0, 0.5F, 0.5F, 0, 0);
      spr_u203C_ = asprmcba;
   }

   public sprmcba(float f, short i, float f1, float f2, int j, int k) {
      this.spr_u2026_ = f;
      this.spr_u2018_ = (short)i;
      this.spr_u201D_ = f1;
      this.spr_u201C_ = f2;
      this.spr_u2020_ = j;
      this.spr_u2031_ = k;
   }
}
