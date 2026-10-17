package com.spire.presentation.packages;

import java.util.Iterator;

public class sprisaa {
   public sprwvn spr_u201D_ = new sprwvn();
   public sprjkba spr_u2031_;

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2534_/* $VF was: spr┴ */(i).spr_u2022_ = null;
      this.spr_u201D_.remove(i);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public int spr_u2532__u3181_/* $VF was: spr┲ㆁ */(sprsqaa sprsqaa) throws sprdwaa {
      if (sprsqaa.spr_u2022_ != null) {
         throw new sprdwaa(sprtwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("J+z<?,z kxm9q?zv"));
      }

      sprsqaa.spr_u2022_ = this.spr_u2031_;
      int a = sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprsqaa);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      return a;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   public sprsqaa spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprsqaa)this.spr_u201D_.get(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprsqaa)a.next()).spr_u2022_ = null;
      }

      this.spr_u201D_.clear();
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      }
   }

   public void spr_u2339__u322E__u20DE_/* $VF was: spr⌹㈮⃞ */(int i, sprsqaa sprsqaa) throws sprdwaa {
      if (sprsqaa.spr_u2022_ != null) {
         throw new sprdwaa(sprgad.spr_u2156__u201C_/* $VF was: spr⅖“ */("?A\u000fVJF\u000fJ\u001e\u0012\u0018S\u0004U\u000f\u001c"));
      }

      sprsqaa.spr_u2022_ = this.spr_u2031_;
      this.spr_u201D_.add(i, sprsqaa);
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }
}
