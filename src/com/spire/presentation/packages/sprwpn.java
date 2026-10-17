package com.spire.presentation.packages;

@sprtea
public class sprwpn extends sprsmn implements sprwp {
   private String spr_u201C_;
   @sprtea
   public boolean spr_u2018_;
   @sprtea
   public boolean spr_u2020_;
   private sprdto spr_u2026_ = new sprdto();
   private float spr_u203C_;
   private spryqn spr_u201D_;
   private sprkkn spr_u2031_;

   @Override
   public void spr_u258F__u2507_/* $VF was: spr▏┇ */(sprmrn sprmrn) {
      if (this.spr_u2535__u2508_/* $VF was: spr┵┈ */()
         && sprmrn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() != null
         && sprmrn.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1
         && sprmrn.spr_u2534_/* $VF was: spr┴ */(0) instanceof sprson) {
         sprson sprson = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprmrn.spr_u2534_/* $VF was: spr┴ */(0), sprson.class);
         sprmrn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */()
            .spr_u2544__u2520_/* $VF was: spr╄┠ */(
               new sprqgp(
                  1.0F / sprson.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                  0.0F,
                  0.0F,
                  -1.0F / sprson.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                  0.0F,
                  1.0F
               ),
               0
            );
         sprmrn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2544__u2520_/* $VF was: spr╄┠ */(new sprqgp(1.0F, 0.0F, 0.0F, -1.0F, 0.0F, this.spr_u203C_), 1);
      }

      this.spr_u201D_.spr_u2581__u2508_/* $VF was: spr▁┈ */().spr_u258D__u2507_/* $VF was: spr▍┇ */(sprmrn);
   }

   public boolean spr_u2535__u2508_/* $VF was: spr┵┈ */() {
      return this.spr_u2018_;
   }

   @Override
   public sprqt spr_u2159__u00AC_/* $VF was: spr⅙¬ */() {
      return this.spr_u201D_.spr_u253E__u2508_/* $VF was: spr┾┈ */() != null && this.spr_u201D_.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2159__u00AC_/* $VF was: spr⅙¬ */() != null
         ? this.spr_u201D_.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2159__u00AC_/* $VF was: spr⅙¬ */()
         : sprxdn.spr_u2031_;
   }

   @Override
   public void spr_u2449__u2508_/* $VF was: spr⑉┈ */(sprxln sprxln) {
      if (this.spr_u2535__u2508_/* $VF was: spr┵┈ */()) {
         if (sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() == null) {
            sprxln.spr_u2595__u2508_/* $VF was: spr▕┈ */(new sprqgp(1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F));
         }

         sprxln.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2544__u2520_/* $VF was: spr╄┠ */(new sprqgp(1.0F, 0.0F, 0.0F, -1.0F, 0.0F, this.spr_u203C_), 1);
      }

      this.spr_u201D_.spr_u2581__u2508_/* $VF was: spr▁┈ */().spr_u253C__u2508_/* $VF was: spr┼┈ */(sprxln);
   }

   @Override
   public void spr_u322E__u20DE__u00AC_/* $VF was: spr㈮⃞¬ */() {
      this.spr_u201D_.spr_u2539__u2507_/* $VF was: spr┹┇ */();
   }

   @Override
   public void spr_u25A5__u2507_/* $VF was: spr▥┇ */(sprmrn sprmrn) {
      this.spr_u201D_.spr_u2581__u2508_/* $VF was: spr▁┈ */().spr_u2534__u2508_/* $VF was: spr┴┈ */();
   }

   public sprwpn(sprbgp sprbgp, sprfhn sprfhn) {
      this.spr_u201D_ = new spryqn(this.spr_u2026_, sprfhn);
      this.spr_u201D_.spr_u2513__u2507_/* $VF was: spr┓┇ */(sprbgp);
      this.spr_u2031_ = new sprkkn(sprfhn.spr_u2588__u2507_/* $VF was: spr█┇ */());
   }

   public String spr_u2516__u2507_/* $VF was: spr┖┇ */() {
      return this.spr_u201C_;
   }

   public sprwpn() {
      this.spr_u201D_ = new spryqn(this.spr_u2026_, new sprfhn());
      this.spr_u2031_ = new sprkkn(new sprcno());
      this.spr_u2020_ = true;
   }

   public void spr_u2518__u2508_/* $VF was: spr┘┈ */(String s) {
      this.spr_u201C_ = s;
   }

   public sprwpn(sprbgp sprbgp) {
      this(sprbgp, new sprfhn());
   }

   @Override
   public void spr_u2593__u2507_/* $VF was: spr▓┇ */(sprxln sprxln) {
      this.spr_u201D_.spr_u2581__u2508_/* $VF was: spr▁┈ */().spr_u2021__u00AC_/* $VF was: spr‡¬ */();
   }

   @Override
   public void spr_u224C__u2508_/* $VF was: spr≌┈ */(sprthn sprthn) {
      sprwpn sprwpn;
      label15: {
         if (this.spr_u2535__u2508_/* $VF was: spr┵┈ */()) {
            if (sprthn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() == null) {
               sprwpn = this;
               sprthn.spr_u257D__u2509_/* $VF was: spr╽┉ */(
                  new sprsuja(sprthn.spr_u2505__u2509_/* $VF was: spr┅┉ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u203C_ - sprthn.spr_u2505__u2509_/* $VF was: spr┅┉ */().spr_u3181_())
               );
               break label15;
            }

            sprthn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2544__u2520_/* $VF was: spr╄┠ */(new sprqgp(1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F), 0);
            sprthn.spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */().spr_u2544__u2520_/* $VF was: spr╄┠ */(new sprqgp(1.0F, 0.0F, 0.0F, -1.0F, 0.0F, this.spr_u203C_), 1);
         }

         sprwpn = this;
      }

      sprwpn.spr_u201D_.spr_u2581__u2508_/* $VF was: spr▁┈ */().spr_u2554__u2508_/* $VF was: spr╔┈ */(sprthn);
   }

   @Override
   public void spr_u2021__u2508_/* $VF was: spr‡┈ */(sprsqn sprsqn) {
      this.spr_u203C_ = sprsqn.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      this.spr_u201D_.spr_u258C__u2507_/* $VF was: spr▌┇ */(sprsqn.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprsqn.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      this.spr_u201D_.spr_u2581__u2508_/* $VF was: spr▁┈ */().spr_u2031_ = this.spr_u2020_;
      this.spr_u201D_.spr_u2516__u2508_/* $VF was: spr┖┈ */(sprsqn.spr_u252F__u2013_/* $VF was: spr┯– */());
   }

   @Override
   public void spr_u252B__u2507_/* $VF was: spr┫┇ */(sprwln sprwln) {
      this.spr_u201D_.spr_u2511__u2507_/* $VF was: spr┑┇ */(sprwln);
   }

   @Override
   public void spr_u252C__u2508_/* $VF was: spr┬┈ */(sprgqn sprgqn) {
      this.spr_u201D_.spr_u2587__u2507_/* $VF was: spr▇┇ */(sprgqn);
   }

   @Override
   public void spr_u2524__u2508_/* $VF was: spr┤┈ */(sprtqn sprtqn) {
      sprxln sprxln = com.spire.presentation.packages.sprxln.spr_u2538__u2509_/* $VF was: spr┸┉ */(sprtqn.spr_u203C_, sprtqn.spr_u201D_);
      sprxln.spr_u3028__u2508_/* $VF was: spr〨┈ */(sprtqn.spr_u2031_);
      sprxln.spr_u2591__u2509_/* $VF was: spr░┉ */(this);
      Object object = null;
   }

   @Override
   public void spr_u2512__u2507_/* $VF was: spr┒┇ */(sprson sprson) {
      if ((sprson = sprson.spr_u2557__u2509_/* $VF was: spr╗┉ */(this, this.spr_u2031_)) != null) {
         if (this.spr_u2535__u2508_/* $VF was: spr┵┈ */() && sprson.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 0.0F) {
            spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprson.spr_u222F__u2026_/* $VF was: spr∯… */(), sprmrn.class)
               .spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */()
               .spr_u2551__u2527_/* $VF was: spr║┧ */(new sprqgp(1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F));
         }

         this.spr_u201D_.spr_u2581__u2508_/* $VF was: spr▁┈ */().spr_u2583__u2507_/* $VF was: spr▃┇ */(sprson);
      }
   }

   public sprdto spr_u2022__u2122_/* $VF was: spr•™ */() {
      return this.spr_u2026_;
   }

   public void spr_u257B__u2508_/* $VF was: spr╻┈ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @Override
   public void spr_u3180__u2507_/* $VF was: sprㆀ┇ */(sprsqn sprsqn) {
      this.spr_u201D_.spr_u2519__u2507_/* $VF was: spr┙┇ */();
   }

   @Override
   public void spr_u2580__u2507_/* $VF was: spr▀┇ */(sprvjn sprvjn) {
      sprvjn.spr_u2591__u2509_/* $VF was: spr░┉ */(this);
   }
}
