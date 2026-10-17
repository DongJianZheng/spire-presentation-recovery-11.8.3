package com.spire.presentation.packages;

public class sprekba implements sprlca {
   private sprueba spr_u2026_ = sprueba.spr_u2020_;
   private float spr_u203C_ = 0.0F;
   private sprffba spr_u201D_ = new sprffba();
   private sprbeba spr_u2031_ = sprbeba.spr_u2026_;

   @Override
   public void spr_u257E__u00B6_/* $VF was: spr╾¶ */(sprueba sprueba) {
      this.spr_u2026_ = sprueba;
   }

   public spricja spr_u2158__u322F__u20E0_(sprdrja path, sprfvja pathPen, boolean reversed, float colorGene) {
      if (pathPen != null) {
         path.spr_u251B__u233C__uFEFF__u2014_(pathPen);
      }
      sprgeja bounds = sprkgba.spr_u2153__u322F__u20E0_(path);
      if (bounds.spr_u222B__u00AC_() <= 0.0F || bounds.spr_u2525__uFEFF__u2014_() <= 0.0F) {
         return new sprpgja(sprmqja.spr_u2031_);
      }
      sprdlja gradient = this.spr_u2157__u322F__u20E0_(colorGene);
      if (this.spr_u2586__u00B6_() == sprueba.spr_u2020_) {
         sprwuja result = new sprwuja(bounds, sprmqja.spr_u2586__u2547_(), sprmqja.spr_u2536__u2557_(), this.spr_u2447__u00B6_());
         result.spr_u2444__u233C__uFEFF__u2014_(gradient);
         return result;
      }
      if (this.spr_u2586__u00B6_() == sprueba.spr_u201C_ || this.spr_u2586__u00B6_() == sprueba.spr_u2026_) {
         sprdrja rect = this.spr_u25A8__u322F__u20E0_(bounds);
         sprxpja result = new sprxpja(rect);
         result.spr_u2444__u233C__uFEFF__u2014_(gradient);
         return result;
      }
      sprxpja result = new sprxpja(path);
      result.spr_u2444__u233C__uFEFF__u2014_(gradient);
      return result;
   }

   @Override
   public sprfca spr_u2543__u00A7_/* $VF was: spr╃§ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprbeba spr_u2586__u00A7_/* $VF was: spr▆§ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2595__u00A7_/* $VF was: spr▕§ */(float f) {
      this.spr_u203C_ = f;
   }

   public boolean spr_u2589__u322B__u20E1_/* $VF was: spr▉㈫⃡ */(sprekba sprekba) {
      if (sprekba != null) {
         if (this.spr_u2586__u00B6_/* $VF was: spr▆¶ */() != sprekba.spr_u2586__u00B6_/* $VF was: spr▆¶ */()) {
            return false;
         } else if (this.spr_u2447__u00B6_/* $VF was: spr⑇¶ */() != sprekba.spr_u2447__u00B6_/* $VF was: spr⑇¶ */()) {
            return false;
         } else if (this.spr_u2586__u00A7_/* $VF was: spr▆§ */() != sprekba.spr_u2586__u00A7_/* $VF was: spr▆§ */()) {
            return false;
         } else {
            return this.spr_u2586__u00B6_/* $VF was: spr▆¶ */() != sprekba.spr_u2586__u00B6_/* $VF was: spr▆¶ */()
               ? false
               : this.spr_u3004__u322F__u20E0_/* $VF was: spr〄㈯⃠ */().spr_u2584__u322F__u20E0_/* $VF was: spr▄㈯⃠ */(sprekba.spr_u3004__u322F__u20E0_/* $VF was: spr〄㈯⃠ */());
         }
      } else {
         return false;
      }
   }

   @Override
   public void spr_u2555__u00B6_/* $VF was: spr╕¶ */(int i) {
      this.spr_u2026_ = sprueba.spr_u2536__u322B__u20E1_/* $VF was: spr┶㈫⃡ */(i);
   }

   @Override
   public float spr_u2447__u00B6_/* $VF was: spr⑇¶ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2121__u00A7_/* $VF was: spr℡§ */(sprbeba sprbeba) {
      this.spr_u2031_ = sprbeba;
   }

   @Override
   public sprueba spr_u2586__u00B6_/* $VF was: spr▆¶ */() {
      return this.spr_u2026_;
   }

   public sprffba spr_u3004__u322F__u20E0_/* $VF was: spr〄㈯⃠ */() {
      return this.spr_u201D_;
   }

   private sprdlja spr_u2157__u322F__u20E0_(float colorGene) {
      sprwvn sorted = new sprwvn();
      for (int i = 0; i < this.spr_u201D_.size(); i++) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_(sorted, this.spr_u201D_.spr_u2534_(i));
      }
      sorted.sort(new sprfhba());
      int count = sorted.size();
      sprwvn colors = new sprwvn();
      sprwvn stops = new sprwvn();
      for (int i = 0; i < count; i++) {
         spraea entry = (spraea)sorted.get(i);
         sprmqja rgba = entry.spr_u224C__u00B6_();
         sprmqja color = sprmqja.spr_u2579__u2527_(rgba.spr_u2589__u233C__uFEFF__u2014_(),
            (int)(rgba.spr_u201D__u233E__uFEFF__u2014_() * colorGene),
            (int)(rgba.spr_u2156__u233C__uFEFF__u2014_() * colorGene),
            (int)(rgba.spr_u2018__u233E__uFEFF__u2014_() * colorGene));
         float offset = entry.spr_u25A6_();
         sprovja.spr_u2122__u2446__uFEFF__u2014_(colors, color);
         sprovja.spr_u2122__u2446__uFEFF__u2014_(stops, Float.valueOf(offset));
         if (i == 0 && offset != 0.0F) {
            colors.add(0, color);
            stops.add(0, Integer.valueOf(0));
         }
         if (i == count - 1 && offset != 1.0F) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_(colors, color);
            sprovja.spr_u2122__u2446__uFEFF__u2014_(stops, Integer.valueOf(1));
         }
      }
      sprmqja[] colorArray = new sprmqja[colors.size()];
      float[] stopArray = new float[stops.size()];
      boolean reverse = this.spr_u2586__u00B6_() != sprueba.spr_u2020_;
      for (int i = 0; i < colors.size(); i++) {
         int index = reverse ? colors.size() - 1 - i : i;
         colorArray[i] = (sprmqja)colors.get(index);
         float offset = (float)sprpkja.spr_u250A__u2019_(stops.get(index));
         stopArray[i] = reverse ? 1.0F - offset : offset;
      }
      sprdlja gradient = new sprdlja();
      gradient.spr_u233E__u322B__u20E1_(colorArray);
      gradient.spr_u2556__u233E__uFEFF__u2014_(stopArray);
      return gradient;
   }

   private sprdrja spr_u25A8__u322F__u20E0_(sprgeja originalRect) {
      sprdrja result = new sprdrja();
      if (this.spr_u2586__u00A7_() == sprbeba.spr_u2026_ || this.spr_u2586__u00A7_() == sprbeba.spr_u201C_) {
         if (this.spr_u2586__u00B6_() == sprueba.spr_u201C_) {
            result.spr_u2023__u250A_(originalRect);
            return result;
         }
         float radius = (float)Math.sqrt(originalRect.spr_u222B__u00AC_() / 2.0F * originalRect.spr_u222B__u00AC_() / 2.0F
            + originalRect.spr_u2525__uFEFF__u2014_() / 2.0F * originalRect.spr_u2525__uFEFF__u2014_() / 2.0F);
         sprsuja center = new sprsuja(originalRect.spr_u2580__u2509_() + originalRect.spr_u222B__u00AC_() / 2.0F,
            originalRect.spr_u250E__u250A_() + originalRect.spr_u2525__uFEFF__u2014_() / 2.0F);
         result.spr_u2542__u2519_(center.spr_u2546__uFEFF__u2014_() - radius, center.spr_u3181_() - radius, 2.0F * radius, 2.0F * radius);
         return result;
      }
      sprsuja point;
      if (this.spr_u2586__u00A7_() == sprbeba.spr_u201D_) {
         point = new sprsuja(originalRect.spr_u2580__u2509_(), originalRect.spr_u2518__u250A_());
      } else if (this.spr_u2586__u00A7_() == sprbeba.spr_u2031_) {
         point = new sprsuja(originalRect.spr_u2109__u2513_(), originalRect.spr_u2518__u250A_());
      } else if (this.spr_u2586__u00A7_() == sprbeba.spr_u00B6_) {
         point = new sprsuja(originalRect.spr_u2580__u2509_(), originalRect.spr_u250E__u250A_());
      } else {
         point = new sprsuja(originalRect.spr_u2109__u2513_(), originalRect.spr_u250E__u250A_());
      }
      if (this.spr_u2586__u00B6_() == sprueba.spr_u201C_) {
         sprgeja shared = sprgeja.spr_u2031_;
         shared.spr_u25A0__u253F_(point.spr_u2546__uFEFF__u2014_() - originalRect.spr_u222B__u00AC_());
         shared.spr_u2514__u253F_(point.spr_u3181_() - originalRect.spr_u2525__uFEFF__u2014_());
         shared.spr_u2339__u00AC_(2.0F * originalRect.spr_u222B__u00AC_());
         shared.spr_u2581__u2539_(2.0F * originalRect.spr_u2525__uFEFF__u2014_());
         result.spr_u2023__u250A_(shared);
         return result;
      }
      float radius = (float)Math.sqrt(originalRect.spr_u222B__u00AC_() * originalRect.spr_u222B__u00AC_()
         + originalRect.spr_u2525__uFEFF__u2014_() * originalRect.spr_u2525__uFEFF__u2014_());
      result.spr_u2542__u2519_(point.spr_u2546__uFEFF__u2014_() - radius, point.spr_u3181_() - radius, 2.0F * radius, 2.0F * radius);
      return result;
   }

}
