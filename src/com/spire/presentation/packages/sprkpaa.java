package com.spire.presentation.packages;

public class sprkpaa extends sprvyaa {
   private sprwvn spr_u2026_ = new sprwvn();
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public int spr_u2526__u25A2_/* $VF was: spr┦▢ */() {
      return this.spr_u203C_;
   }

   public int spr_u2546__u25A4_/* $VF was: spr╆▤ */() {
      int i = this.spr_u203C__u25A2_/* $VF was: spr‼▢ */();
      spralq spralq = new spralq(this.spr_u2026_.size());

      int a;
      for (int l = a = 0; l < this.spr_u2026_.size(); l = ++a) {
         sprjuaa ax;
         if ((ax = (sprjuaa)this.spr_u2026_.get(a)).spr_u2031_ > 0) {
            spralq.put(ax.spr_u2031_, ax.spr_u2031_);
         }
      }

      for (int k = a = 1; k < i; k = ++a) {
         if (!spralq.containsKey(a)) {
            return a;
         }
      }

      return i + 1;
   }

   public int spr_u2593__u25A2_/* $VF was: spr▓▢ */(int i) {
      int a;
      for (int l = a = 0; l < this.spr_u2026_.size(); l = ++a) {
         sprjuaa ax;
         if ((ax = (sprjuaa)this.spr_u2026_.get(a)).spr_u2031_ == i && ax.spr_u201D_ < 1023) {
            int axx = ax.spr_u201D_ + (a + 1) * 1024;
            ax.spr_u201D_++;
            return axx;
         }
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, new sprjuaa(i, 1));
      return this.spr_u2026_.size() * 1024;
   }

   public void spr_u2102__u25A4_/* $VF was: sprℂ▤ */(int i) {
      this.spr_u2031_ = i;
   }

   public sprwvn spr_u2581__u25A4_/* $VF was: spr▁▤ */() {
      return this.spr_u2026_;
   }

   public int spr_u2555__u258A_/* $VF was: spr╕▊ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      int i = 24;

      int a;
      for (int k = a = 0; k < this.spr_u2026_.size(); k = a) {
         sprjuaa sprjuaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.get(a), sprjuaa.class);
         a++;
         i += sprjuaa.spr_u222B__u2518_/* $VF was: spr∫┘ */();
      }

      return i;
   }

   public void spr_u2532__u25A2_/* $VF was: spr┲▢ */(int i) {
      this.spr_u201D_ = i;
   }

   public sprkpaa() {
      super(sprcyaa.spr_u2030_.spr_u2540_/* $VF was: spr╀ */(), 0);
   }

   public void spr_u253E__u25A2_/* $VF was: spr┾▢ */(spragp spragp, int i, boolean j) {
      int a;
      for (int i1 = a = 0; i1 < this.spr_u2026_.size(); i1 = ++a) {
         sprjuaa ax;
         if ((ax = (sprjuaa)this.spr_u2026_.get(a)).spr_u2031_ == i) {
            int l = (a + 1) * 1024;
            if (!spragp.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(l)) {
               spragp.spr_u257A__u00AC_/* $VF was: spr╺¬ */(l, j ? ax.spr_u201D_ : 0);
            }
         }
      }
   }

   public int spr_u250C__u00AE_/* $VF was: spr┌® */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2031_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      int a = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */() - 1;
      this.spr_u201D_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203C_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();

      int ax;
      for (int k = ax = 0; k < a; k = ax) {
         ax++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, new sprjuaa(sprujo));
      }
   }

   public void spr_u2109__u25A4_/* $VF was: spr℉▤ */(int i) {
      this.spr_u203C_ = i;
   }

   @Override
   public String toString() {
      StringBuilder a;
      StringBuilder stringbuilder1 = a = new StringBuilder();
      String s = sprnzja.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\tk3");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = super.toString();
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(stringbuilder1, s, aobject);
      s = sprixl.spr_u2156__u201C_/* $VF was: spr⅖“ */("h?R+v.Cu@\u007fFc\u001b\tR+X#x N!Ou@~Fc\u001b\u001cS.K*x N!Ou@}Fc\u001b\u000bI.L&U(x N!Ou@|FE");
      aobject = new Object[4];
      flag = true;
      aobject[0] = this.spr_u2031_;
      aobject[1] = this.spr_u2026_.size();
      aobject[2] = this.spr_u201D_;
      aobject[3] = this.spr_u203C_;
      sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(a, s, aobject);
      int ax = 0;

      for (int j = ax; j < this.spr_u2026_.size(); j = ax) {
         s = sprnzja.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\tk3");
         aobject = new Object[1];
         flag = true;
         String s1 = this.spr_u2026_.get(ax).toString();
         ax++;
         aobject[0] = s1;
         sprghha.spr_u252B__u21C7__uFEFF__u2014_/* $VF was: spr┫⇇﻿— */(a, s, aobject);
      }

      return a.toString();
   }

   public int spr_u203C__u25A2_/* $VF was: spr‼▢ */() {
      int i = 0;

      int a;
      for (int k = a = 0; k < this.spr_u2026_.size(); k = ++a) {
         sprjuaa ax;
         if ((ax = (sprjuaa)this.spr_u2026_.get(a)).spr_u2031_ > i) {
            i = ax.spr_u2031_;
         }
      }

      return i;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      int j = 0;
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2026_.size() + 1);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u201D_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);

      for (int a = 0; j < this.spr_u2026_.size(); j = a) {
         Object object = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2026_.get(a), sprjuaa.class);
         a++;
         ((sprjuaa)object).spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      }
   }
}
