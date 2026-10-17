package com.spire.presentation.packages;

public abstract class sprbhaa extends sprfgaa implements sproia {
   @sprtea
   public sprggaa spr_u203C_ = new sprggaa();
   @sprtea
   public sprbmaa spr_u201D_ = null;

   public void spr_u2512__u25A4_/* $VF was: spr┒▤ */(int i) {
      sprdzz a;
      (a = this.spr_u2534_/* $VF was: spr┴ */(i)).spr_u25A0__u25A1_/* $VF was: spr■□ */(null);
      this.spr_u203C_.spr_u224C__u25A4_/* $VF was: spr≌▤ */(1, a);
   }

   @Override
   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u250B__u2506_/* $VF was: spr┋┆ */();
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().clear();
   }

   @sprtea
   public sprdzz spr_u2507__u25A4_/* $VF was: spr┇▤ */(sprdzz sprdzz) {
      int a;
      return (a = this.spr_u2509__u25A4_/* $VF was: spr┉▤ */(sprdzz)) >= 1 && a <= this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1 ? this.spr_u2534_/* $VF was: spr┴ */(a - 1) : null;
   }

   public boolean spr_u3027__u25A5_/* $VF was: spr〧▥ */(sprlfa sprlfa) {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().contains(sprlfa);
   }

   public abstract Class[] spr_u233C__u25A5_/* $VF was: spr⌼▥ */();

   public sprdzz spr_u2594__u2529_/* $VF was: spr▔┩ */() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0 ? this.spr_u2534_/* $VF was: spr┴ */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1) : null;
   }

   @sprtea
   public boolean spr_u2109__u25A5_/* $VF was: spr℉▥ */() {
      return this.spr_uFE3B__u25D1_/* $VF was: spr︻◑ */() != null;
   }

   @sprtea
   public sprbhaa(sprbmaa sprbmaa) {
      this(sprbmaa, null);
   }

   @sprtea
   public sprdzz spr_u224C__u2122_/* $VF was: spr≌™ */() {
      return (sprdzz)this.spr_uFE3B__u25D1_/* $VF was: spr︻◑ */();
   }

   @sprtea
   public sprdzz spr_u2516__u25A5_/* $VF was: spr┖▥ */(int i) {
      int a;
      for (int k = a = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1; k >= 0; k = --a) {
         sprdzz ax;
         if ((ax = this.spr_u2534_/* $VF was: spr┴ */(a)).spr_u00AC__u00A7_/* $VF was: spr¬§ */() == i) {
            return ax;
         }
      }

      return null;
   }

   public void spr_u232B__u25A4_/* $VF was: spr⌫▤ */(int i, sprlfa sprlfa) {
      if (sprlfa == null) {
         throw new NullPointerException(sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("T^EYEI"));
      }

      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2103__u2506_/* $VF was: spr℃┆ */(i, sprlfa);
   }

   public sprdzz spr_u2541__u2529_/* $VF was: spr╁┩ */() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0 ? this.spr_u2534_/* $VF was: spr┴ */(0) : null;
   }

   public int spr_u2440__u25A5_/* $VF was: spr⑀▥ */(sprlfa sprlfa) {
      if (sprlfa == null) {
         throw new NullPointerException(sprjwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015j\u0004m\u0004}"));
      }

      int a = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
      a = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().add(sprlfa);
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprlfa, sprdzz.class).spr_u25A0__u25A1_/* $VF was: spr■□ */(this.spr_u224C__u2122_/* $VF was: spr≌™ */());
      return a;
   }

   @sprtea
   public sprbhaa(sprbmaa sprbmaa, sprdzz sprdzz) {
      super(sprbmaa, sprdzz);
   }

   @sprtea
   public int spr_u232E__u25A5_/* $VF was: spr⌮▥ */(int i, int j, boolean k) {
      while ((i += k ? 1 : -1) <= this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1 && i >= 0) {
         if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */().get(i), sprdzz.class).spr_u00AC__u00A7_/* $VF was: spr¬§ */() == j) {
            return i;
         }
      }

      return -1;
   }

   @Override
   public sprdzz spr_u2534_/* $VF was: spr┴ */(int i) {
      return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */().get(i), sprdzz.class);
   }

   public void spr_u2506__u25A5_/* $VF was: spr┆▥ */(sprlfa sprlfa) {
      this.spr_u2512__u25A4_/* $VF was: spr┒▤ */(this.spr_u2509__u25A4_/* $VF was: spr┉▤ */(sprlfa));
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().remove(sprlfa);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2512__u25A4_/* $VF was: spr┒▤ */(i);
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
   }

   @sprtea
   public sprdzz spr_u2515__u25A5_/* $VF was: spr┕▥ */(int i) {
      int j = 0;
      int k = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();

      for (int l = j; l < k; l = ++j) {
         sprdzz a;
         if ((a = this.spr_u2534_/* $VF was: spr┴ */(j)).spr_u00AC__u00A7_/* $VF was: spr¬§ */() == i) {
            return a;
         }
      }

      return null;
   }

   @sprtea
   public sprdzz spr_u2534__u25A4_/* $VF was: spr┴▤ */(sprdzz sprdzz) {
      int a;
      return (a = this.spr_u2509__u25A4_/* $VF was: spr┉▤ */(sprdzz)) >= 0 && a <= this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 2 ? this.spr_u2534_/* $VF was: spr┴ */(a + 1) : null;
   }

   public void spr_u250B__u2506_/* $VF was: spr┋┆ */() {
      int i = 0;
      int j = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();

      for (int k = i; k < j; k = i) {
         this.spr_u2534_/* $VF was: spr┴ */(i++).spr_u25A0__u25A1_/* $VF was: spr■□ */(null);
      }

      this.spr_u203C_.spr_u224C__u25A4_/* $VF was: spr≌▤ */(2, null);
   }

   @sprtea
   public void spr_uFE34__u25A4_/* $VF was: spr︴▤ */(int i) {
      int a;
      for (int k = a = 0; k < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++a) {
         sprdzz ax;
         if ((ax = this.spr_u2534_/* $VF was: spr┴ */(a)).spr_u00AC__u00A7_/* $VF was: spr¬§ */() == i) {
            ax.spr_u25A0__u25A1_/* $VF was: spr■□ */(null);
            this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u233B__u00A9_/* $VF was: spr⌻© */(a--);
         }
      }
   }

   @sprtea
   public void spr_u2514__u25A4_/* $VF was: spr└▤ */(int i, sprlfa sprlfa) {
      if (sprlfa == null) {
         throw new NullPointerException(sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("T^EYEI"));
      }

      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2103__u2506_/* $VF was: spr℃┆ */(i, sprlfa);
   }

   public int spr_u2509__u25A4_/* $VF was: spr┉▤ */(sprlfa sprlfa) {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().indexOf(sprlfa);
   }
}
