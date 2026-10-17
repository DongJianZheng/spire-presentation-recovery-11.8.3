package com.spire.presentation.packages;

public class sprxvaa {
   private sprccba spr_u2031_;

   public void spr_u252A__u3180_/* $VF was: spr┪ㆀ */(int i) {
      sprkky a;
      if ((a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null) {
         a = this.spr_u2522__u3180_/* $VF was: spr┢ㆀ */();
      }

      a.spr_u2587__u258F_/* $VF was: spr▇▏ */((byte)(i / 100));
      a.spr_u2339__u2590_/* $VF was: spr⌹▐ */((byte)(i % 100));
   }

   public double spr_u203C__u3180_/* $VF was: spr‼ㆀ */() {
      sprkky a;
      return (a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null ? 0.0 : a.spr_u215A__u2586_/* $VF was: spr⅚▆ */() / 1000.0;
   }

   public void spr_u2533__u257E_/* $VF was: spr┳╾ */(boolean i) {
      sprkky a;
      if ((a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null) {
         a = this.spr_u2522__u3180_/* $VF was: spr┢ㆀ */();
      }

      if (i) {
         a.spr_u2019__u2586_/* $VF was: spr’▆ */((short)(a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 65535 | 4));
      } else {
         a.spr_u2019__u2586_/* $VF was: spr’▆ */((short)(a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 65535 & 65531));
      }
   }

   public sprxvaa(sprccba sprccba) {
      this.spr_u2031_ = sprccba;
   }

   public boolean spr_u2019__u3180_/* $VF was: spr’ㆀ */() {
      sprkky a;
      return (a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null ? true : (a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 1) != 0;
   }

   public void spr_u2540__u3180_/* $VF was: spr╀ㆀ */(boolean i) {
      sprkky a;
      if ((a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null) {
         a = this.spr_u2522__u3180_/* $VF was: spr┢ㆀ */();
      }

      if (i) {
         a.spr_u2019__u2586_/* $VF was: spr’▆ */((short)(a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 65535 | 1));
      } else {
         a.spr_u2019__u2586_/* $VF was: spr’▆ */((short)(a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 65535 & 65534));
      }
   }

   public sprewaa spr_u251E__u3180_/* $VF was: spr┞ㆀ */() {
      sprkky a;
      return (a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null
         ? sprewaa.spr_uFEFF__u2014_
         : sprewaa.spr_u215F__u25A2_/* $VF was: spr⅟▢ */((a.spr_u25A1__u258F_/* $VF was: spr□▏ */() & 255) * 100 + (a.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() & 255));
   }

   public boolean spr_u251B__u3180_/* $VF was: spr┛ㆀ */() {
      sprkky a;
      return (a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null ? false : (a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 64) != 0;
   }

   public boolean spr_u2526__u257D_/* $VF was: spr┦╽ */() {
      sprkky a;
      return (a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null ? false : (a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 4) != 0;
   }

   public boolean spr_u201D__u3180_/* $VF was: spr”ㆀ */() {
      sprkky a;
      return (a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null ? false : (a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 16) != 0;
   }

   public void spr_u3020__u3180_/* $VF was: spr〠ㆀ */(boolean i) {
      sprkky a;
      if ((a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null) {
         a = this.spr_u2522__u3180_/* $VF was: spr┢ㆀ */();
      }

      if (i) {
         a.spr_u2019__u2586_/* $VF was: spr’▆ */((short)(a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 65535 | 1024));
      } else {
         a.spr_u2019__u2586_/* $VF was: spr’▆ */((short)(a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 65535 & 64511));
      }
   }

   public void spr_u203B__u3181_/* $VF was: spr※ㆁ */(boolean i) {
      sprkky a;
      if ((a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null) {
         a = this.spr_u2522__u3180_/* $VF was: spr┢ㆀ */();
      }

      if (i) {
         a.spr_u2019__u2586_/* $VF was: spr’▆ */((short)(a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 65535 | 64));
      } else {
         a.spr_u2019__u2586_/* $VF was: spr’▆ */((short)(a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 65535 & 65471));
      }
   }

   public sprkky spr_u2522__u3180_/* $VF was: spr┢ㆀ */() {
      sprgly sprgly = this.spr_u2031_.spr_u201D_;
      sprkky a;
      (a = new sprkky()).spr_u2019_ = sprgly.spr_u2019_;
      sprgly.spr_u2031_.add(1, a);
      return a;
   }

   public void spr_u2328__u3181_/* $VF was: spr⌨ㆁ */(double d0) {
      sprkky a;
      if ((a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null) {
         a = this.spr_u2522__u3180_/* $VF was: spr┢ㆀ */();
      }

      a.spr_u257C__u2585_/* $VF was: spr╼▅ */((int)(d0 * 1000.0));
   }

   public void spr_u251A__u3180_/* $VF was: spr┚ㆀ */(int i) {
      sprkky a;
      if ((a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null) {
         a = this.spr_u2522__u3180_/* $VF was: spr┢ㆀ */();
      }

      a.spr_u2556__u2586_/* $VF was: spr╖▆ */((byte)i);
   }

   public boolean spr_u2120__u3180_/* $VF was: spr℠ㆀ */() {
      sprkky a;
      return (a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null ? false : (a.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 1024) != 0;
   }

   public sprjxaa spr_u2523__u2530_/* $VF was: spr┣┰ */() {
      sprkky a;
      return (a = this.spr_u2031_.spr_u201D_.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null ? sprjxaa.spr_u201D_ : sprjxaa.spr_u21A0__u3181_/* $VF was: spr↠ㆁ */(a.spr_u2523__u2530_/* $VF was: spr┣┰ */() & 0xFF);
   }
}
