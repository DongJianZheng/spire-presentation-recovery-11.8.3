package com.spire.presentation.packages;

public class sprwey extends sprccy {
   private int spr_u2018_;
   public static final int spr_u2020_ = 1011;
   private long spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private long spr_u2031_;

   public void spr_u3180__u2542_/* $VF was: sprㆀ╂ */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2581__u2587_/* $VF was: spr▁▇ */(boolean i) {
      if (i) {
         this.spr_u2018_ |= 4;
      } else {
         this.spr_u2018_ &= -5;
      }
   }

   public sprwey(sprfgy sprfgy) {
      super(sprfgy);
      this.spr_u3180__u2542_/* $VF was: sprㆀ╂ */(0L);
      this.spr_u201D__u2587_/* $VF was: spr”▇ */(0);
      this.spr_u2339__u2585_/* $VF was: spr⌹▅ */(0L);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(1011);
   }

   public boolean spr_u215D__u2587_/* $VF was: spr⅝▇ */() {
      return (this.spr_u2018_ & 4) == 4;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public int spr_uFEFF__u2014__u2587_/* $VF was: spr﻿—▇ */() {
      return this.spr_u203C_;
   }

   public long spr_u252A__u2584_/* $VF was: spr┪▄ */() {
      return this.spr_u2031_;
   }

   public void spr_u2339__u2585_/* $VF was: spr⌹▅ */(long i) {
      this.spr_u2031_ = i;
   }

   public long spr_u25A1__u2541_/* $VF was: spr□╁ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u2585__u2587_/* $VF was: spr▅▇ */() {
      return (this.spr_u2018_ & 2) == 2;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u252A__u2584_/* $VF was: spr┪▄ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2018_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_uFEFF__u2014__u2587_/* $VF was: spr﻿—▇ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u25A1__u2541_/* $VF was: spr□╁ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u201D_);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2339__u2585_/* $VF was: spr⌹▅ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2018_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u201D__u2587_/* $VF was: spr”▇ */(sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
      this.spr_u3180__u2542_/* $VF was: sprㆀ╂ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u201D_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
   }

   public void spr_u06E9__u2587_/* $VF was: spr۩▇ */(boolean i) {
      if (i) {
         this.spr_u2018_ |= 2;
      } else {
         this.spr_u2018_ &= -3;
      }
   }

   public void spr_u201D__u2587_/* $VF was: spr”▇ */(int i) {
      this.spr_u203C_ = i;
   }
}
