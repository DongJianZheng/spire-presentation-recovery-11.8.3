package com.spire.presentation.packages;

import java.util.Iterator;

public class sprrmda extends sprmqda {
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private sprzgda spr_u2031_;

   public boolean spr_u25A4__u215C_/* $VF was: spr▤⅜ */() {
      return this.spr_u201D_;
   }

   public sprzgda spr_u2157__u215C_/* $VF was: spr⅗⅜ */() {
      return this.spr_u2031_;
   }

   public sprrmda(sprzgda sprzgda, int i, sprezha sprezha, boolean j, boolean k) {
      super(i);
      this.spr_u2031_ = sprzgda;
      this.spr_u201D_ = (boolean)j;
      this.spr_u203C_ = (boolean)k;
      spraxda spraxdax = new spraxda(sprezha.spr_u00AC__u222D__uFEFF__u2014_/* $VF was: spr¬∭﻿— */());
      this.spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u250F__u215B_/* $VF was: spr┏⅛ */(new sprpyda());
      this.spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u233B__u2021_/* $VF was: spr⌻‡ */().spr_u2594__u215C_/* $VF was: spr▔⅜ */(spraxdax);
      this.spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u257E__u215B_/* $VF was: spr╾⅛ */();
      sprpbea sprpbea = new sprpbea(sprprda.spr_u2013__u215E_/* $VF was: spr–⅞ */());
      int l;
      if (sprpbea.spr_u00B6__u215E_/* $VF was: spr¶⅞ */(spraxdax)) {
         for (int l1 = l = sprpbea.spr_u21A1__u21C6_/* $VF was: spr↡⇆ */().size() - 1; l1 > 0; l1 = l) {
            this.spr_u00A7__u215E_/* $VF was: spr§⅞ */()
               .spr_u233B__u2021_/* $VF was: spr⌻‡ */()
               .spr_u2594__u215C_/* $VF was: spr▔⅜ */(sprpbea.spr_u21A1__u21C6_/* $VF was: spr↡⇆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(l--));
         }
      }

      sprenda sprenda = this.spr_u00A7__u215E_/* $VF was: spr§⅞ */();
      int[] aint = new int[this.spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u233B__u2021_/* $VF was: spr⌻‡ */().size()];
      boolean flag = true;
      sprenda.spr_u00AC__u215C_/* $VF was: spr¬⅜ */(aint);

      for (int j1 = l = 0; j1 < this.spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u2512__uFE3B_/* $VF was: spr┒︻ */().length; j1 = l) {
         this.spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u2512__uFE3B_/* $VF was: spr┒︻ */()[l++] = 1;
      }

      sprpyda sprpyda;
      String[] astring1 = new String[(sprpyda = sprprda.spr_u25A5__u215D_/* $VF was: spr▥⅝ */()).size()];
      int k1 = 1;
      String[] astring = astring1;
      int i1 = 0;
      Iterator iterator;
      Iterator iterator1 = iterator = sprpyda.iterator();

      while (iterator1.hasNext()) {
         spraxda spraxdax__local55_18 = (spraxda)iterator.next();
         iterator1 = iterator;
         k1 = i1;
         String s = spraxdax__local55_18.spr_u2594__u215E_/* $VF was: spr▔⅞ */();
         i1++;
         astring[k1] = s;
      }

      this.spr_u00A7__u215E_/* $VF was: spr§⅞ */().spr_u2534__u215B_/* $VF was: spr┴⅛ */(astring);
   }

   public boolean spr_u2523__u215D_/* $VF was: spr┣⅝ */() {
      return this.spr_u203C_;
   }
}
