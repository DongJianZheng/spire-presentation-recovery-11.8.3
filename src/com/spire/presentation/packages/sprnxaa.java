package com.spire.presentation.packages;

public class sprnxaa {
   public sprwvn spr_u2031_ = new sprwvn();

   public sprccba spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprccba)this.spr_u2031_.get(i);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) throws Exception {
      sprccba a;
      sprvky sprvky;
      boolean i1;
      label56: {
         boolean j = (a = this.spr_u2534_/* $VF was: spr┴ */(i)) instanceof sprteba;
         sprvky = ((sprvzaa)a).spr_u201D_.spr_u2447__u322E__u20DE_/* $VF was: spr⑇㈮⃞ */();
         if (!j && a.spr_u203C_ != null) {
            sprijy ax;
            if ((ax = a.spr_u25D0__u322D__u20DF_/* $VF was: spr◐㈭⃟ */().spr_u2026_) != null) {
               sprvky.spr_u2031_.remove(ax);
            }

            sprnty axx;
            int axxx;
            if ((axx = ((sprvzaa)a).spr_u201D_.spr_u2447__u322E__u20DE_/* $VF was: spr⑇㈮⃞ */().spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u2042__u2590_/* $VF was: spr⁂▐ */()) != null) {
               for (int l1 = axxx = 0; l1 < axx.spr_u203C_.size(); l1 = ++axxx) {
                  if (((spraky)((sprqjy)axx.spr_u203C_.get(axxx)).spr_u2519__u2590_/* $VF was: spr┙▐ */(spraky.class)).spr_u2505__u2590_/* $VF was: spr┅▐ */()
                     == ax.spr_u2521__u2543_/* $VF was: spr┡╃ */()) {
                     i1 = j;
                     axx.spr_u203C_.remove(axxx);
                     break label56;
                  }
               }
            }
         }

         i1 = j;
      }

      if (i1) {
         sprljy sprljy = ((sprteba)a).spr_u201D_;
         sprvky.spr_u2031_.remove(sprljy);
      } else {
         sprgly sprgly = a.spr_u201D_;
         sprvky.spr_u2031_.remove(sprgly);
         if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1) {
            sprvky.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u2031_.remove(sprvky.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u2522__u258F_/* $VF was: spr┢▏ */());
         }
      }

      sprwvn sprwvn = new sprwvn();

      int l;
      for (int j1 = l = 0; j1 < a.spr_u250A__u2584_/* $VF was: spr┊▄ */().size(); j1 = l) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a.spr_u250A__u2584_/* $VF was: spr┊▄ */().get(l++));
      }

      for (int k1 = l = 0; k1 < sprwvn.size(); k1 = l) {
         ((sprqjy)sprwvn.get(l)).spr_u222F__u2026_/* $VF was: spr∯… */().spr_u203C_.remove(sprwvn.get(l++));
      }

      this.spr_u2031_.remove(i);
   }

   public int spr_u2504__u3180_/* $VF was: spr┄ㆀ */(sprccba sprccba) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprccba);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u232E__u3181_/* $VF was: spr⌮ㆁ */(int i, sprccba sprccba) {
      this.spr_u2031_.add(i, sprccba);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u2030__u3181_/* $VF was: spr‰ㆁ */(sprccba sprccba) throws Exception {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (sprccba == this.spr_u2031_.get(a)) {
            this.spr_u233B__u00A9_/* $VF was: spr⌻© */(a);
            return;
         }
      }
   }

   public int spr_u253F__u3180_/* $VF was: spr┿ㆀ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
         if ((this.spr_u2534_/* $VF was: spr┴ */(a).spr_u25A1__u2541_/* $VF was: spr□╁ */() & 4294967295L & 2147483648L) == 0L) {
            i++;
         }
      }

      return i;
   }
}
