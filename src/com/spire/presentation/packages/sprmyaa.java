package com.spire.presentation.packages;

public class sprmyaa extends sprvqaa {
   private int[] spr_u201D_ = null;
   private boolean spr_u2031_ = false;

   private void spr_u322F__u20E0__u258A_() {
      int size = this.spr_u201D_.length;
      sprsoaa value = new sprsoaa(928, size, 4);
      for (int i = 0; i < size; i++) value.spr_u00AC__u224C_(i, this.spr_u201D_[i]);
      this.spr_u25A5__u251F_().spr_u257A__u00AC_(928, value);
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      super.spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo);
      sprsoaa a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(928), sprsoaa.class)) != null) {
         int ax;
         int[] aint1 = new int[ax = a.spr_u2528__u25A2_/* $VF was: spr┨▢ */()];
         boolean flag = true;
         this.spr_u201D_ = aint1;

         int axx;
         for (int l = axx = 0; l < ax; l = axx) {
            int[] aint = this.spr_u201D_;
            int k = axx;
            int i1 = (int)(a.spr_u2534_/* $VF was: spr┴ */(axx) & 4294967295L);
            axx++;
            aint[k] = i1;
         }
      }

      this.spr_u2031_ = true;
      spryra spryra = this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u222D__u00AC_/* $VF was: spr∭¬ */();

      while (spryra.hasNext()) {
         if ((Integer)spryra.spr_u2447_/* $VF was: spr⑇ */() != 937) {
            this.spr_u2031_ = false;
         }
      }

      this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(937);
   }

   public boolean spr_u2507__u258A_/* $VF was: spr┇▊ */() {
      sprotaa a;
      return (a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(927), sprotaa.class)) != null
         ? (a.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 1L) != 0L
         : false;
   }

   public int[] spr_u233C__u258A_/* $VF was: spr⌼▊ */() {
      return this.spr_u201D_;
   }

   public sprmyaa(Object object) {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031_ = object;
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250A__u2544_/* $VF was: spr┊╄ */(false);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2515__u2590_/* $VF was: spr┕▐ */(2);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(sprcyaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */());
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2554__u21C7_/* $VF was: spr╔⇇ */(3);
      this.spr_u2557__u258A_/* $VF was: spr╗▊ */(null);
      this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u257A__u00AC_/* $VF was: spr╺¬ */(927, new sprotaa(927, false, 1L));
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (this.spr_u201D_ != null && this.spr_u201D_.length > 0) {
         this.spr_u322F__u20E0__u258A_/* $VF was: spr㈯⃠▊ */();
      }

      super.spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
   }

   public void spr_u2557__u258A_/* $VF was: spr╗▊ */(int[] aint) {
      if (aint != null) {
         this.spr_u201D_ = aint;
      } else {
         int[] aint1 = new int[0];
         boolean flag = true;
         this.spr_u201D_ = aint1;
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      if (this.spr_u201D_ != null && this.spr_u201D_.length > 0) {
         this.spr_u322F__u20E0__u258A_/* $VF was: spr㈯⃠▊ */();
      }

      return super.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public boolean spr_u2019__u25A2_/* $VF was: spr’▢ */() {
      return this.spr_u2031_;
   }

   public sprmyaa() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(sprcyaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */());
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2554__u21C7_/* $VF was: spr╔⇇ */(3);
   }
}
