package com.spire.presentation.collections;

import com.spire.presentation.IMasterSlide;
import com.spire.presentation.packages.sprdwaa;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.spriwba;
import com.spire.presentation.packages.sprouba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprrbaa;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprwmca;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprzlca;
import java.util.Iterator;

public class MasterSlideList {
   public sprwvn spr_u201D_ = new spriwba(this);
   private sprrbca spr_u2031_;

   public sprwmca spr_u2339__u3004_/* $VF was: spr⌹〄 */(sprwmca sprwmca) throws Exception {
      return this.spr_u215E__u2109_/* $VF was: spr⅞℉ */(sprwmca, null);
   }

   public void spr_u2583__u2109_/* $VF was: spr▃℉ */(boolean i) {
      synchronized (this.spr_u201D_.getSyncRoot()) {
         int j = 0;

         while (j < this.spr_u201D_.size()) {
            sprwmca sprwmca = (sprwmca)this.spr_u201D_.get(j);
            if ((i || !sprwmca.spr_u2539__u2582_/* $VF was: spr┹▂ */()) && !sprwmca.spr_u2590__u2156_/* $VF was: spr▐⅖ */()) {
               this.spr_u201D_.remove(j);
            } else {
               j++;
            }
         }
      }
   }

   public int spr_u25A2__u2109_/* $VF was: spr▢℉ */(sprwmca sprwmca) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprwmca);
   }

   public void cleanupDesigns() {
      this.spr_u2583__u2109_/* $VF was: spr▃℉ */(false);
   }

   public sprwmca spr_u250D__u3004_/* $VF was: spr┍〄 */(long i) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprwmca a;
         if ((a = (sprwmca)iterator.next()).getSlideID() == i) {
            return a;
         }
      }

      return null;
   }

   public IMasterSlide get(int i) {
      return (sprwmca)this.spr_u201D_.get(i);
   }

   public void remove(IMasterSlide imasterslide) throws sprdwaa {
      int a;
      for (int j = a = 0; j < this.spr_u201D_.size(); j = ++a) {
         if (imasterslide == this.spr_u201D_.get(a)) {
            this.removeAt(a);
            return;
         }
      }
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }

   public sprwmca spr_u215E__u2109_/* $VF was: spr⅞℉ */(sprwmca sprwmca, sprzlca[] asprzlca) throws Exception {
      sprwmca sprwmcax;
      if (sprwmca.spr_u222F__u2026_/* $VF was: spr∯… */() == this.spr_u2031_) {
         sprwmcax = (sprwmca)this.spr_u2031_.spr_u2551__u2154_/* $VF was: spr║⅔ */(sprwmca);
      } else {
         (sprwmcax = (sprwmca)this.spr_u2031_.spr_u2511__u2155_/* $VF was: spr┑⅕ */(sprwmca)).spr_u2540__u2153_/* $VF was: spr╀⅓ */(sprwmca.getPresentation().getDefaultTextStyle());
      }

      int a;
      for (int j = a = 0; j < sprwmca.spr_u2018_.getCount(); j = ++a) {
         sprzlca sprzlca;
         sprzlca sprzlcax;
         if (sprwmca.spr_u222F__u2026_/* $VF was: spr∯… */() == this.spr_u2031_) {
            sprzlcax = sprzlca = (sprzlca)this.spr_u2031_.spr_u2551__u2154_/* $VF was: spr║⅔ */((sprzlca)sprwmca.spr_u2018_.get(a));
         } else {
            if (asprzlca != null && sprwmca.spr_u2018_.get(a) == asprzlca[0]) {
               sprzlca = (sprzlca)this.spr_u2031_.spr_u2512__u2153_/* $VF was: spr┒⅓ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwmca.spr_u2018_.get(a), sprzlca.class), sprwmcax);
               asprzlca[0] = sprzlca;
               sprzlca.spr_u2521__u2156_/* $VF was: spr┡⅖ */(sprwmcax);
               sprwmcax.spr_u2018_.spr_u3020__u2109_/* $VF was: spr〠℉ */(sprzlca);
               this.spr_u2031_.spr_u224C__u2155_/* $VF was: spr≌⅕ */().spr_u3020__u2109_/* $VF was: spr〠℉ */(sprzlca);
               if (sprwmca.spr_u222F__u2026_/* $VF was: spr∯… */() != this.spr_u2031_) {
                  sprzlca.spr_u2540__u2153_/* $VF was: spr╀⅓ */(sprwmca.getPresentation().getDefaultTextStyle());
                  return sprwmcax;
               }
               break;
            }

            if (asprzlca != null) {
               continue;
            }

            sprzlcax = sprzlca = (sprzlca)this.spr_u2031_.spr_u2512__u2153_/* $VF was: spr┒⅓ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwmca.spr_u2018_.get(a), sprzlca.class), sprwmcax);
         }

         sprzlcax.spr_u2521__u2156_/* $VF was: spr┡⅖ */(sprwmcax);
         sprwmcax.spr_u2018_.spr_u3020__u2109_/* $VF was: spr〠℉ */(sprzlca);
         this.spr_u2031_.spr_u224C__u2155_/* $VF was: spr≌⅕ */().spr_u3020__u2109_/* $VF was: spr〠℉ */(sprzlca);
         if (sprwmca.spr_u222F__u2026_/* $VF was: spr∯… */() != this.spr_u2031_) {
            sprzlca.spr_u2540__u2153_/* $VF was: spr╀⅓ */(sprwmca.getPresentation().getDefaultTextStyle());
         }
      }

      return sprwmcax;
   }

   public int appendSlide(IMasterSlide imasterslide) throws Exception {
      return this.spr_u25A2__u2109_/* $VF was: spr▢℉ */(this.spr_u2339__u3004_/* $VF was: spr⌹〄 */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(imasterslide, sprwmca.class)));
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   public void insertSlide(int i, IMasterSlide imasterslide) throws Exception {
      this.spr_u2546__u3004_/* $VF was: spr╆〄 */(i, this.spr_u2339__u3004_/* $VF was: spr⌹〄 */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(imasterslide, sprwmca.class)));
   }

   public void spr_u2546__u3004_/* $VF was: spr╆〄 */(int i, sprwmca sprwmca) {
      this.spr_u201D_.add(i, sprwmca);
   }

   public MasterSlideList(sprrbca sprrbca) {
      this.spr_u2031_ = sprrbca;
   }

   public void removeAt(int i) throws sprdwaa {
      synchronized (this.spr_u201D_.getSyncRoot()) {
         if (i < 0 || i >= this.spr_u201D_.size()) {
            throw new IndexOutOfBoundsException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("};P0Lu[ @u[3\u0014'U;S0\u001a"));
         }

         if (((sprwmca)this.spr_u201D_.get(i)).spr_u2590__u2156_/* $VF was: spr▐⅖ */()) {
            throw new sprdwaa(sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Hcux<f}xhnn+oguoy+tjo+~nye<~onx%"));
         }

         this.spr_u201D_.remove(i);
      }
   }
}
