package com.spire.presentation.packages;

public final class sprgiba extends sprhyaa {
   private sprrys spr_u203C_;
   private sprrys spr_u201D_;
   private int spr_u2031_;

   public sprgiba(sprvzaa sprvzaa) {
      super(sprvzaa);
   }

   public sprgiba(sprvzaa sprvzaa, sprksaa sprksaa) throws Exception {
      super(sprvzaa, sprksaa);
      boolean flag1;
      label31: {
         boolean a = false;
         sprjoaa ax;
         if (sprksaa != null
            && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null
            && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */() != null
            && (ax = sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */()) != null
            && ax.spr_u21C6__u258B_/* $VF was: spr⇆▋ */() != null) {
            this.spr_u2031_ = (int)(sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */() & 4294967295L);
            sprydz axx;
            if ((
                  axx = this.spr_u25A6__u25A2_/* $VF was: spr▦▢ */()
                     .spr_u250B__u322E__u20DE_/* $VF was: spr┋㈮⃞ */()
                     .spr_u2447__u322E__u20DE_/* $VF was: spr⑇㈮⃞ */()
                     .spr_u232B__u2122_/* $VF was: spr⌫™ */()
                     .spr_u25D1__u2588_/* $VF was: spr◑█ */()
               )
               != null) {
               this.spr_u203C_ = axx.spr_u2328__u2590_/* $VF was: spr⌨▐ */(this.spr_u2031_);
               if (this.spr_u203C_ != null) {
                  flag1 = a = true;
                  break label31;
               }

               this.spr_u201D_ = axx.spr_u2594__u258F_/* $VF was: spr▔▏ */(this.spr_u2031_);
               if (this.spr_u201D_ != null) {
                  a = true;
               }
            }
         }

         flag1 = a;
      }

      if (!flag1) {
         throw new sprftaa(sprxcja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004n>!+oj`?e#nd"));
      }
   }

   public void spr_u2327__u2505_/* $VF was: spr⌧┅ */(String s) {
      if (!this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */()) {
         if (this.spr_u203C_ != null) {
            ((spryyy)this.spr_u203C_).spr_u2546__u258F_/* $VF was: spr╆▏ */(s);
            return;
         }

         if (this.spr_u201D_ != null) {
            ((sprvuy)this.spr_u201D_).spr_u2546__u258F_/* $VF was: spr╆▏ */(s);
         }
      }
   }

   public void spr_u00A9__u2588_/* $VF was: spr©█ */(boolean i) {
      if (this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */()) {
         ((sprvyy)this.spr_u203C_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u2526__u258F_/* $VF was: spr┦▏ */((boolean)i);
      } else if (this.spr_u203C_ != null) {
         ((spryyy)this.spr_u203C_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u2526__u258F_/* $VF was: spr┦▏ */((boolean)i);
      } else {
         if (this.spr_u201D_ != null) {
            ((sprvuy)this.spr_u201D_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u2526__u258F_/* $VF was: spr┦▏ */((boolean)i);
         }
      }
   }

   public boolean spr_u21C6__u322C__u20DD_/* $VF was: spr⇆㈬⃝ */() {
      if (this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */()) {
         return ((sprvyy)this.spr_u203C_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u2546__u2590_/* $VF was: spr╆▐ */();
      } else if (this.spr_u203C_ != null) {
         return ((spryyy)this.spr_u203C_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u2546__u2590_/* $VF was: spr╆▐ */();
      } else {
         return this.spr_u201D_ != null ? ((sprvuy)this.spr_u201D_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u2546__u2590_/* $VF was: spr╆▐ */() : false;
      }
   }

   public void spr_u25A6__u322C__u20DD_/* $VF was: spr▦㈬⃝ */(boolean i) {
      if (this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */()) {
         ((sprvyy)this.spr_u203C_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u258B__u2590_/* $VF was: spr▋▐ */((boolean)i);
      } else if (this.spr_u203C_ != null) {
         ((spryyy)this.spr_u203C_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u258B__u2590_/* $VF was: spr▋▐ */((boolean)i);
      } else {
         if (this.spr_u201D_ != null) {
            ((sprvuy)this.spr_u201D_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u258B__u2590_/* $VF was: spr▋▐ */((boolean)i);
         }
      }
   }

   public boolean spr_u2122__u2588_/* $VF was: spr™█ */() {
      if (this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */()) {
         return ((sprvyy)this.spr_u203C_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u222F__u2590_/* $VF was: spr∯▐ */();
      } else if (this.spr_u203C_ != null) {
         return ((spryyy)this.spr_u203C_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u222F__u2590_/* $VF was: spr∯▐ */();
      } else {
         return this.spr_u201D_ != null ? ((sprvuy)this.spr_u201D_).spr_u233C__u00A7_/* $VF was: spr⌼§ */().spr_u222F__u2590_/* $VF was: spr∯▐ */() : false;
      }
   }

   public int spr_u2518__u2588_/* $VF was: spr┘█ */() {
      return this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */() ? ((sprvyy)this.spr_u203C_).spr_u25CF__u258F_/* $VF was: spr●▏ */().spr_u2518__u2588_/* $VF was: spr┘█ */() : 0;
   }

   public void spr_u2557__u2588_/* $VF was: spr╗█ */(int i) {
      if (this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */()) {
         ((sprvyy)this.spr_u203C_).spr_u25CF__u258F_/* $VF was: spr●▏ */().spr_u2557__u2588_/* $VF was: spr╗█ */(i);
      }
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      if (!this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */()) {
         if (this.spr_u203C_ != null) {
            return ((spryyy)this.spr_u203C_).spr_u254B__u2590_/* $VF was: spr╋▐ */();
         }

         if (this.spr_u201D_ != null) {
            return ((sprvuy)this.spr_u201D_).spr_u254B__u2590_/* $VF was: spr╋▐ */();
         }
      }

      return "";
   }

   public boolean spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */() {
      return this.spr_u203C_ instanceof sprvyy;
   }

   public byte[] spr_u2243__u322F__u20E0_/* $VF was: spr≃㈯⃠ */() {
      if (this.spr_u21A1__u322F__u20E0_/* $VF was: spr↡㈯⃠ */()) {
         try {
            return this.spr_u25A6__u25A2_/* $VF was: spr▦▢ */()
               .spr_u250B__u322E__u20DE_/* $VF was: spr┋㈮⃞ */()
               .spr_u2447__u322E__u20DE_/* $VF was: spr⑇㈮⃞ */()
               .spr_u232B__u2122_/* $VF was: spr⌫™ */()
               .spr_u2554__u2588_/* $VF was: spr╔█ */()
               .spr_u2539__u2586_/* $VF was: spr┹▆ */(((sprvyy)this.spr_u203C_).spr_u25CF__u258F_/* $VF was: spr●▏ */().spr_u2551__u2586_/* $VF was: spr║▆ */())
               .spr_u25A6__u258F_/* $VF was: spr▦▏ */()
               .spr_u2522__u2590_/* $VF was: spr┢▐ */();
         } catch (Exception exception) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
            return null;
         }
      } else {
         return null;
      }
   }
}
