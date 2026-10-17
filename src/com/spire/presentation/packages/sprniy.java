package com.spire.presentation.packages;


import com.spire.presentation.packages.sprftaa;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprwmq;
import com.spire.presentation.packages.sprwmx;
import com.spire.presentation.packages.sprxmy;
import com.spire.presentation.packages.sprxsy;
import com.spire.presentation.ShapeCollection;

@sprtea
public final class sprniy {
   private sprxsy spr_u2018_;
   private sprxmy spr_u2020_;
   private sprwmx spr_u2026_;
   private int spr_u203C_;
   private sprniy spr_u201D_;
   private ShapeCollection spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 5 << 1;
      int l1 = 5 << 4 ^ 3 << 1;
      int i2 = 4 << 4 ^ 3 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public sprwmx spr_u2030__u258E_/* $VF was: spr‰▎ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public sprxsy spr_u251A__u258E_/* $VF was: spr┚▎ */() {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprxsy();
         this.spr_u2030__u258E_/* $VF was: spr‰▎ */().spr_u251F__u2556_/* $VF was: spr┟╖ */().add(this.spr_u2018_);
      }

      return this.spr_u2018_;
   }

   @sprtea
   public sprniy spr_u2247__u258F_/* $VF was: spr≇▏ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public int spr_u250B__u258E_/* $VF was: spr┋▎ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public ShapeCollection spr_u2501__u258E_/* $VF was: spr━▎ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public void spr_u2582__u258E_/* $VF was: spr▂▎ */() throws Exception {
      this.spr_u2506__u258E_/* $VF was: spr┆▎ */(this.spr_u250B__u258E_/* $VF was: spr┋▎ */() + 1);
      if (this.spr_u250B__u258E_/* $VF was: spr┋▎ */() > 7) {
         throw new sprftaa(sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fpAq\u0012gW%^`Av\u0012qZd\\%\n%BiSfWm]iV`@v\u0012l\\%]kW%Ai[aW+"));
      }
   }

   @sprtea
   public sprniy(ShapeCollection shapecollection, sprwmx sprwmx, sprniy sprniy) {
      this.spr_u2506__u258E_/* $VF was: spr┆▎ */(0);
      this.spr_u2519__u258E_/* $VF was: spr┙▎ */(shapecollection);
      this.spr_u257E__u258E_/* $VF was: spr╾▎ */(sprwmx);
      this.spr_u2530__u258D_/* $VF was: spr┰▍ */(sprniy);
      this.spr_u2523__u258D_/* $VF was: spr┣▍ */(this.spr_u2247__u258F_/* $VF was: spr≇▏ */().spr_u2103__u258C_/* $VF was: spr℃▌ */());
   }

   @sprtea
   public sprniy(ShapeCollection shapecollection, sprwmx sprwmx, sprxmy sprxmy) {
      this.spr_u2506__u258E_/* $VF was: spr┆▎ */(0);
      this.spr_u2519__u258E_/* $VF was: spr┙▎ */(shapecollection);
      this.spr_u257E__u258E_/* $VF was: spr╾▎ */(sprwmx);
      this.spr_u2530__u258D_/* $VF was: spr┰▍ */(null);
      this.spr_u2523__u258D_/* $VF was: spr┣▍ */(sprxmy);
   }

   @sprtea
   public sprxmy spr_u2103__u258C_/* $VF was: spr℃▌ */() {
      return this.spr_u2020_;
   }

   private void spr_u2506__u258E_(int value) {
      this.spr_u203C_ = value;
   }

   private /* synthetic */ void spr_u2519__u258E_(ShapeCollection value) {
        this.spr_u2031_ = value;
    }

   private /* synthetic */ void spr_u257E__u258E_(sprwmx value) {
        this.spr_u2026_ = value;
    }

   private /* synthetic */ void spr_u2530__u258D_(sprniy value) {
        this.spr_u201D_ = value;
    }

   private /* synthetic */ void spr_u2523__u258D_(sprxmy value) {
        this.spr_u2020_ = value;
    }
}
