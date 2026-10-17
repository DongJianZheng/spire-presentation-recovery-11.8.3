package com.spire.presentation.packages;

import com.spire.presentation.TextFont;
import java.util.Iterator;

@sprtea
public class sprevx {
   public static final String spr_u201C_ = "Arial";
   public static TextFont spr_u2018_ = new TextFont("Arial");
   public static final int spr_u2020_ = 65535;
   private sprvrx spr_u2026_ = new sprvrx();
   public static final int spr_u203C_ = sprftca.LATIN.spr_u2540_/* $VF was: spr╀ */();
   private sprtyo spr_u201D_ = new sprtyo();
   private boolean spr_u2031_;

   public sprcnx spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i != 65535 && i < this.spr_u2026_.size()) {
         return (sprcnx)this.spr_u2026_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      }

      int a;
      if ((a = this.spr_u258E__u2584_/* $VF was: spr▎▄ */(spr_u203C_, new TextFont("Arial"))) != -1) {
         return (sprcnx)this.spr_u2026_.spr_u232C__u00A9_/* $VF was: spr⌬© */(a);
      }

      if (this.spr_u2026_.size() == 0) {
         this.spr_u252B__u2584_/* $VF was: spr┫▄ */(spr_u203C_, new TextFont("Arial"));
      }

      return (sprcnx)this.spr_u2026_.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2026_.size();
   }

   public boolean spr_u258C__u2584_/* $VF was: spr▌▄ */(TextFont textfont, TextFont textfont1) {
      int i = 0;
      int[] a;
      int j = (a = sprftca.spr_u2551__u00AC_/* $VF was: spr║¬ */()).length;

      int ax;
      for (int i1 = ax = 0; i1 < j; i1 = ++ax) {
         int axx;
         if ((axx = this.spr_u258E__u2584_/* $VF was: spr▎▄ */(a[ax], textfont)) != -1) {
            sprcnx axxx;
            if ((axxx = this.spr_u2534_/* $VF was: spr┴ */(axx)).spr_u2022__u250D_/* $VF was: spr•┍ */() == null) {
               return false;
            }

            axxx.spr_u2584__u2584_/* $VF was: spr▄▄ */(textfont1);
            i = 1;
         }
      }

      return i != 0;
   }

   public void spr_u322B__u20E1__u2584_/* $VF was: spr㈫⃡▄ */(sprevx sprevx) {
      Iterator a;
      Iterator iterator1 = a = sprevx.spr_u2026_.iterator();

      while (iterator1.hasNext()) {
         sprcnx ax = (sprcnx)a.next();
         iterator1 = a;
         this.spr_u222E__u2585_/* $VF was: spr∮▅ */(ax.spr_u2554__u2584_/* $VF was: spr╔▄ */(), ax.spr_u2022__u250D_/* $VF was: spr•┍ */(), false, ax.spr_u251C__u2585_/* $VF was: spr├▅ */());
      }
   }

   public int spr_u222E__u2585_(int arg0, com.spire.presentation.TextFont arg1, boolean arg2, java.lang.Integer arg3) {
      boolean recoveredValue0 = this.spr_u2581__u2584_((com.spire.presentation.TextFont)(arg1));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         java.lang.String recoveredValue1 = ((com.spire.presentation.TextFont)(arg1)).getFontName();
         if (recoveredValue1 != null) {
            java.lang.String recoveredValue2 = "Arial";
            java.lang.String recoveredValue3 = ((com.spire.presentation.TextFont)(arg1)).getFontName();
            boolean recoveredValue4 = ((java.lang.String)(recoveredValue2)).equals((java.lang.Object)(recoveredValue3));
            if ((recoveredValue4 ? 1 : 0) == 0) {
               int recoveredValue5 = arg0;
               if ((arg2 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprvrx recoveredValue6 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                  int recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(recoveredValue6)).size();
                  if (!(recoveredValue7 < 65535)) {
                     java.lang.IllegalStateException recoveredValue9 = new java.lang.IllegalStateException();
                     throw recoveredValue9;
                  }
                  com.spire.presentation.packages.sprvrx recoveredValue10 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprcnx recoveredValue13 = new com.spire.presentation.packages.sprcnx((int)(recoveredValue5), (com.spire.presentation.TextFont)(arg1), (java.lang.Integer)(arg3), (boolean)((((com.spire.presentation.packages.sprevx)(this)).spr_u215F__u2584_())));
                  boolean recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(recoveredValue10)).add((java.lang.Object)(recoveredValue13));
                  com.spire.presentation.packages.sprvrx recoveredValue15 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                  int recoveredValue16 = ((com.spire.presentation.packages.sprvrx)(recoveredValue15)).size();
                  int recoveredValue17 = (recoveredValue16 - 1);
                  int recoveredValue18 = recoveredValue17;
                  this.spr_u2518__u2585_((com.spire.presentation.TextFont)(arg1), (int)(recoveredValue18));
                  return (int)(recoveredValue18);
               } else {
                  boolean recoveredValue19 = this.spr_u25CF__u2584_((int)(recoveredValue5), (com.spire.presentation.TextFont)(arg1));
                  if ((recoveredValue19 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprvrx recoveredValue20 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                     int recoveredValue21 = ((com.spire.presentation.packages.sprvrx)(recoveredValue20)).size();
                     if (!(recoveredValue21 < 65535)) {
                        java.lang.IllegalStateException recoveredValue23 = new java.lang.IllegalStateException();
                        throw recoveredValue23;
                     }
                     com.spire.presentation.packages.sprvrx recoveredValue24 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprcnx recoveredValue27 = new com.spire.presentation.packages.sprcnx((int)(recoveredValue5), (com.spire.presentation.TextFont)(arg1), (java.lang.Integer)(arg3), (boolean)((((com.spire.presentation.packages.sprevx)(this)).spr_u215F__u2584_())));
                     boolean recoveredValue28 = ((com.spire.presentation.packages.sprvrx)(recoveredValue24)).add((java.lang.Object)(recoveredValue27));
                     com.spire.presentation.packages.sprvrx recoveredValue29 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                     int recoveredValue30 = ((com.spire.presentation.packages.sprvrx)(recoveredValue29)).size();
                     int recoveredValue31 = (recoveredValue30 - 1);
                     int recoveredValue32 = recoveredValue31;
                     this.spr_u2518__u2585_((com.spire.presentation.TextFont)(arg1), (int)(recoveredValue32));
                     return (int)(recoveredValue32);
                  } else {
                     int recoveredValue33 = ((com.spire.presentation.packages.sprevx)(this)).spr_u258E__u2584_((int)(recoveredValue5), (com.spire.presentation.TextFont)(arg1));
                     int recoveredValue34 = recoveredValue33;
                     com.spire.presentation.packages.sprvrx recoveredValue35 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                     java.lang.Object recoveredValue36 = ((com.spire.presentation.packages.sprvrx)(recoveredValue35)).spr_u232C__u00A9_((int)(recoveredValue34));
                     com.spire.presentation.packages.sprcnx recoveredValue37 = (com.spire.presentation.packages.sprcnx)((java.lang.Object)(recoveredValue36));
                     boolean recoveredValue38 = ((com.spire.presentation.packages.sprevx)(this)).spr_u215F__u2584_();
                     ((com.spire.presentation.packages.sprcnx)(recoveredValue37)).spr_u246B__u2584_((boolean)(recoveredValue38));
                     int recoveredValue39 = recoveredValue34;
                     this.spr_u2518__u2585_((com.spire.presentation.TextFont)(arg1), (int)(recoveredValue39));
                     return (int)(recoveredValue39);
                  }
               }
            } else {
               int recoveredValue40 = com.spire.presentation.packages.sprevx.spr_u203C_;
               int recoveredValue41 = recoveredValue40;
               if ((arg2 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprvrx recoveredValue42 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                  int recoveredValue43 = ((com.spire.presentation.packages.sprvrx)(recoveredValue42)).size();
                  if (!(recoveredValue43 < 65535)) {
                     java.lang.IllegalStateException recoveredValue45 = new java.lang.IllegalStateException();
                     throw recoveredValue45;
                  }
                  com.spire.presentation.packages.sprvrx recoveredValue46 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                  com.spire.presentation.packages.sprcnx recoveredValue49 = new com.spire.presentation.packages.sprcnx((int)(recoveredValue41), (com.spire.presentation.TextFont)(arg1), (java.lang.Integer)(arg3), (boolean)((((com.spire.presentation.packages.sprevx)(this)).spr_u215F__u2584_())));
                  boolean recoveredValue50 = ((com.spire.presentation.packages.sprvrx)(recoveredValue46)).add((java.lang.Object)(recoveredValue49));
                  com.spire.presentation.packages.sprvrx recoveredValue51 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                  int recoveredValue52 = ((com.spire.presentation.packages.sprvrx)(recoveredValue51)).size();
                  int recoveredValue53 = (recoveredValue52 - 1);
                  int recoveredValue54 = recoveredValue53;
                  this.spr_u2518__u2585_((com.spire.presentation.TextFont)(arg1), (int)(recoveredValue54));
                  return (int)(recoveredValue54);
               } else {
                  boolean recoveredValue55 = this.spr_u25CF__u2584_((int)(recoveredValue41), (com.spire.presentation.TextFont)(arg1));
                  if ((recoveredValue55 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprvrx recoveredValue56 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                     int recoveredValue57 = ((com.spire.presentation.packages.sprvrx)(recoveredValue56)).size();
                     if (!(recoveredValue57 < 65535)) {
                        java.lang.IllegalStateException recoveredValue59 = new java.lang.IllegalStateException();
                        throw recoveredValue59;
                     }
                     com.spire.presentation.packages.sprvrx recoveredValue60 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                     com.spire.presentation.packages.sprcnx recoveredValue63 = new com.spire.presentation.packages.sprcnx((int)(recoveredValue41), (com.spire.presentation.TextFont)(arg1), (java.lang.Integer)(arg3), (boolean)((((com.spire.presentation.packages.sprevx)(this)).spr_u215F__u2584_())));
                     boolean recoveredValue64 = ((com.spire.presentation.packages.sprvrx)(recoveredValue60)).add((java.lang.Object)(recoveredValue63));
                     com.spire.presentation.packages.sprvrx recoveredValue65 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                     int recoveredValue66 = ((com.spire.presentation.packages.sprvrx)(recoveredValue65)).size();
                     int recoveredValue67 = (recoveredValue66 - 1);
                     int recoveredValue68 = recoveredValue67;
                     this.spr_u2518__u2585_((com.spire.presentation.TextFont)(arg1), (int)(recoveredValue68));
                     return (int)(recoveredValue68);
                  } else {
                     int recoveredValue69 = ((com.spire.presentation.packages.sprevx)(this)).spr_u258E__u2584_((int)(recoveredValue41), (com.spire.presentation.TextFont)(arg1));
                     int recoveredValue70 = recoveredValue69;
                     com.spire.presentation.packages.sprvrx recoveredValue71 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
                     java.lang.Object recoveredValue72 = ((com.spire.presentation.packages.sprvrx)(recoveredValue71)).spr_u232C__u00A9_((int)(recoveredValue70));
                     com.spire.presentation.packages.sprcnx recoveredValue73 = (com.spire.presentation.packages.sprcnx)((java.lang.Object)(recoveredValue72));
                     boolean recoveredValue74 = ((com.spire.presentation.packages.sprevx)(this)).spr_u215F__u2584_();
                     ((com.spire.presentation.packages.sprcnx)(recoveredValue73)).spr_u246B__u2584_((boolean)(recoveredValue74));
                     int recoveredValue75 = recoveredValue70;
                     this.spr_u2518__u2585_((com.spire.presentation.TextFont)(arg1), (int)(recoveredValue75));
                     return (int)(recoveredValue75);
                  }
               }
            }
         } else {
            int recoveredValue76 = com.spire.presentation.packages.sprevx.spr_u203C_;
            com.spire.presentation.TextFont recoveredValue79 = new com.spire.presentation.TextFont((java.lang.String)(("Arial")));
            int recoveredValue80 = ((com.spire.presentation.packages.sprevx)(this)).spr_u258E__u2584_((int)(recoveredValue76), (com.spire.presentation.TextFont)(recoveredValue79));
            int recoveredValue81 = recoveredValue80;
            com.spire.presentation.packages.sprvrx recoveredValue82 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
            java.lang.Object recoveredValue83 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).spr_u232C__u00A9_((int)(recoveredValue81));
            com.spire.presentation.packages.sprcnx recoveredValue84 = (com.spire.presentation.packages.sprcnx)((java.lang.Object)(recoveredValue83));
            boolean recoveredValue85 = ((com.spire.presentation.packages.sprevx)(this)).spr_u215F__u2584_();
            ((com.spire.presentation.packages.sprcnx)(recoveredValue84)).spr_u246B__u2584_((boolean)(recoveredValue85));
            int recoveredValue86 = recoveredValue81;
            this.spr_u2518__u2585_((com.spire.presentation.TextFont)(arg1), (int)(recoveredValue86));
            return (int)(recoveredValue86);
         }
      } else {
         int recoveredValue87 = 65535;
         this.spr_u2518__u2585_((com.spire.presentation.TextFont)(arg1), (int)(recoveredValue87));
         return (int)(recoveredValue87);
      }
   }

   public void spr_u2502__u2585_/* $VF was: spr│▅ */(boolean i) {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprcnx)a.next()).spr_u246B__u2584_/* $VF was: spr⑫▄ */((boolean)i);
      }
   }

   public boolean spr_u06E9__u2585_/* $VF was: spr۩▅ */(TextFont textfont, TextFont textfont1, int i) {
      int j = 0;
      int[] a;
      int k = (a = sprftca.spr_u2551__u00AC_/* $VF was: spr║¬ */()).length;

      int ax;
      for (int j1 = ax = 0; j1 < k; j1 = ++ax) {
         int axx;
         if ((axx = this.spr_u258E__u2584_/* $VF was: spr▎▄ */(a[ax], textfont)) != -1) {
            sprcnx axxx;
            if ((axxx = this.spr_u2534_/* $VF was: spr┴ */(axx)).spr_u2546__u2584_/* $VF was: spr╆▄ */()) {
               throw new IllegalStateException(
                  sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */("(Y\u001bP\bQ\u0010\u0015\u001a@\u000bF\u0000A\u001cA\fQIZ\u000f\u0015\u001d]\f\u0015\u000fZ\u0007AG")
               );
            }

            if (axxx.spr_u2022__u250D_/* $VF was: spr•┍ */() == null) {
               return false;
            }

            axxx.spr_u2013__u2585_/* $VF was: spr–▅ */(textfont1);
            axxx.spr_u253A__u2584_/* $VF was: spr┺▄ */(i);
            j = 1;
         }
      }

      return j != 0;
   }

   public void spr_u2532__u2584_/* $VF was: spr┲▄ */() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2510__u2013_/* $VF was: spr┐– */().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprcnx)a.next()).spr_u2013__u2585_/* $VF was: spr–▅ */(null);
      }
   }

   public TextFont spr_u2543__u2584_/* $VF was: spr╃▄ */(int i, TextFont textfont) {
      return this.spr_u2534_/* $VF was: spr┴ */(this.spr_u252B__u2584_/* $VF was: spr┫▄ */(i, textfont) & 65535).spr_u2022__u250D_/* $VF was: spr•┍ */();
   }

   public sprtyo spr_u2520__u2584_/* $VF was: spr┠▄ */() {
      return this.spr_u201D_;
   }

   public void spr_u253A__u2585_/* $VF was: spr┺▅ */() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2026_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprcnx)a.next()).spr_u2019__u2585_/* $VF was: spr’▅ */();
      }
   }

   public sprvrx<sprcnx> spr_u222D__u2585_/* $VF was: spr∭▅ */() {
      sprcnx[] asprcnx2 = new sprcnx[this.spr_u2026_.size()];
      boolean flag = true;
      sprcnx[] asprcnx = asprcnx2;
      this.spr_u2026_.spr_u2534__u2521_/* $VF was: spr┴┡ */(asprcnx);
      sprvrx sprvrx = new sprvrx();
      sprcnx[] a = asprcnx;
      int i = asprcnx.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprcnx axx = a[ax];
         ax++;
         sprvrx.add(axx);
      }

      sprvrx.sort(new sprztx(this));
      return sprvrx;
   }

   public int spr_u258E__u2584_/* $VF was: spr▎▄ */(int i, TextFont textfont) {
      int a;
      for (int k = a = 0; k < this.spr_u2026_.size(); k = ++a) {
         sprcnx sprcnx = (sprcnx)this.spr_u2026_.get(a);
         if (spr_u222B__u2585_/* $VF was: spr∫▅ */(i, sprcnx, textfont)) {
            return a;
         }
      }

      return -1;
   }

   public int spr_u2444__u2584_/* $VF was: spr⑄▄ */() {
      int i = 0;
      Iterator iterator = this.spr_u2026_.iterator();

      while (iterator.hasNext()) {
         if (((sprcnx)iterator.next()).spr_u251C__u2585_/* $VF was: spr├▅ */() != null) {
            i++;
         }
      }

      return i;
   }

   public boolean spr_u215F__u2584_/* $VF was: spr⅟▄ */() {
      return this.spr_u2031_;
   }

   public sprvz spr_u2510__u2013_/* $VF was: spr┐– */() {
      return (sprvz)this.spr_u2026_.spr_u3027__u2584_/* $VF was: spr〧▄ */();
   }

   public void spr_u2594__u06E9_/* $VF was: spr▔۩ */(int i) {
      if (this.spr_u2026_.size() > i) {
         this.spr_u222D_/* $VF was: spr∭ */();
         this.spr_u252B__u2584_/* $VF was: spr┫▄ */(spr_u203C_, new TextFont("Arial"));
      }
   }

   public sprcnx spr_u00B6__u2585_/* $VF was: spr¶▅ */(int i) {
      int j = -1;

      int a;
      for (int l = a = 0; l < this.spr_u2026_.size(); l = ++a) {
         sprcnx ax;
         if ((ax = (sprcnx)this.spr_u2026_.get(a)).spr_u251C__u2585_/* $VF was: spr├▅ */() != null && ax.spr_u251C__u2585_/* $VF was: spr├▅ */() == i) {
            j = a;
         }
      }

      return j == -1 ? this.spr_u2534_/* $VF was: spr┴ */(this.spr_u258E__u2584_/* $VF was: spr▎▄ */(spr_u203C_, new TextFont("Arial"))) : this.spr_u2534_/* $VF was: spr┴ */(j);
   }

   public int spr_u252B__u2584_/* $VF was: spr┫▄ */(int i, TextFont textfont) {
      return this.spr_u222E__u2585_/* $VF was: spr∮▅ */(i, textfont, false, null);
   }

   @sprtea
   public static boolean spr_u222B__u2585_/* $VF was: spr∫▅ */(int i, sprcnx sprcnx, TextFont textfont) {
      int j = sprcnx.spr_u2554__u2584_/* $VF was: spr╔▄ */() == i
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprcnx.spr_u2022__u250D_/* $VF was: spr•┍ */().getFontName(), textfont.getFontName())
         ? 1
         : 0;
      TextFont textfont1 = textfont;
      TextFont textfont2 = sprcnx.spr_u2022__u250D_/* $VF was: spr•┍ */();
      if (textfont1 != null) {
         j = j != 0 && textfont1.spr_u2515__u2543_/* $VF was: spr┕╃ */() == textfont2.spr_u2515__u2543_/* $VF was: spr┕╃ */() ? 1 : 0;
      }

      return j != 0;
   }

   public static int spr_u2022__u2585_/* $VF was: spr•▅ */(String s) {
      if (TextFont.spr_u25A9__u3027_/* $VF was: spr▩〧 */(s)) {
         return sprftca.LATIN.spr_u2540_/* $VF was: spr╀ */();
      } else if (TextFont.spr_u2586__u3028_/* $VF was: spr▆〨 */(s)) {
         return sprftca.EAST_ASIAN.spr_u2540_/* $VF was: spr╀ */();
      } else {
         return TextFont.spr_u252F__u3028_/* $VF was: spr┯〨 */(s) ? sprftca.COMPLEX_SCRIPT.spr_u2540_/* $VF was: spr╀ */() : sprftca.LATIN.spr_u2540_/* $VF was: spr╀ */();
      }
   }

   public void spr_u00A9__u2585_/* $VF was: spr©▅ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   private void spr_u222D_() {
      com.spire.presentation.packages.sprvrx recoveredValue0 = this.spr_u2026_;
      ((com.spire.presentation.packages.sprvrx)(recoveredValue0)).clear();
      return;
   }

   private boolean spr_u2581__u2584_(com.spire.presentation.TextFont arg0) {
      if (arg0 == null) {
         return ((1 & 1) != 0);
      } else {
         java.lang.String recoveredValue0 = ((com.spire.presentation.TextFont)(arg0)).getFontName();
         boolean recoveredValue1 = com.spire.presentation.packages.sprraia.spr_u2551__u2540_((java.lang.String)(recoveredValue0));
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   private void spr_u2518__u2585_(com.spire.presentation.TextFont arg0, int arg1) {
      boolean recoveredValue0 = this.spr_u2581__u2584_((com.spire.presentation.TextFont)(arg0));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return;
      }
      java.lang.String recoveredValue1 = ((com.spire.presentation.TextFont)(arg0)).getFontName();
      java.lang.String recoveredValue2 = "B\u001a";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.sprejy.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      boolean recoveredValue4 = ((java.lang.String)(recoveredValue1)).contains((java.lang.CharSequence)(recoveredValue3));
      if (!((recoveredValue4 ? 1 : 0) == 0)) {
         return;
      }
      com.spire.presentation.packages.sprtyo recoveredValue5 = ((com.spire.presentation.packages.sprevx)(this)).spr_u201D_;
      java.lang.Integer recoveredValue6 = java.lang.Integer.valueOf((int)(arg1));
      boolean recoveredValue7 = ((com.spire.presentation.packages.sprtyo)(recoveredValue5)).spr_u215F__u00AC_((java.lang.Object)(recoveredValue6));
      if (!((recoveredValue7 ? 1 : 0) == 0)) {
         return;
      }
      com.spire.presentation.packages.sprtyo recoveredValue8 = ((com.spire.presentation.packages.sprevx)(this)).spr_u201D_;
      java.lang.Integer recoveredValue9 = java.lang.Integer.valueOf((int)(arg1));
      com.spire.presentation.packages.sprtyo recoveredValue10 = ((com.spire.presentation.packages.sprevx)(this)).spr_u201D_;
      int recoveredValue11 = ((com.spire.presentation.packages.sprtyo)(recoveredValue10)).size();
      java.lang.Integer recoveredValue12 = java.lang.Integer.valueOf((int)(recoveredValue11));
      ((com.spire.presentation.packages.sprtyo)(recoveredValue8)).spr_u257A__u00AC_((java.lang.Object)(recoveredValue9), (java.lang.Object)(recoveredValue12));
      return;
   }

   private boolean spr_u25CF__u2584_(int arg0, com.spire.presentation.TextFont arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         com.spire.presentation.packages.sprvrx recoveredValue4 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
         int recoveredValue5 = ((com.spire.presentation.packages.sprvrx)(recoveredValue4)).size();
         if (recoveredValue2 >= recoveredValue5) {
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprvrx recoveredValue6 = ((com.spire.presentation.packages.sprevx)(this)).spr_u2026_;
            java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprvrx)(recoveredValue6)).get((int)(recoveredValue1));
            com.spire.presentation.packages.sprcnx recoveredValue8 = (com.spire.presentation.packages.sprcnx)(recoveredValue7);
            com.spire.presentation.packages.sprcnx recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = com.spire.presentation.packages.sprevx.spr_u222B__u2585_((int)(arg0), (com.spire.presentation.packages.sprcnx)(recoveredValue9), (com.spire.presentation.TextFont)(arg1));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               int recoveredValue11 = recoveredValue1 + (1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue1 = recoveredValue12;
               recoveredValue2 = recoveredValue13;
               continue looprecoveredValue3;
            } else {
               return ((1 & 1) != 0);
            }
         }
      }
   }
}
