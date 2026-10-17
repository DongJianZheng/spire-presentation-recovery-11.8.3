package com.spire.presentation.packages;

import java.util.Iterator;

public class sprazx extends sprccy {
   public static final int spr_u201D_ = 4002;
   private sprvrx spr_u2031_ = new sprvrx();

   public void spr_u2500__u2588_/* $VF was: spr─█ */(sprvrx sprvrx) {
      this.spr_u2031_ = sprvrx;
   }

   public sprvrx spr_u215A__u2587_/* $VF was: spr⅚▇ */() {
      return this.spr_u2031_;
   }

   public sprazx(sprfgy sprfgy) {
      super(sprfgy);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4002);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((sprgcy)a.next()).spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja);
      }
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      if (this.spr_u2031_ == null) {
         return true;
      }

      if (this.spr_u2031_.size() < 1) {
         return true;
      }

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if ((((sprgcy)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2523__u2523_/* $VF was: spr┣┣ */() & 65535) != 0) {
            return false;
         }
      }

      return true;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int a;
      for (int j = a = this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */(); j > 5; j = a) {
         a -= 6;
         this.spr_u2031_.add(new sprgcy(sprujo));
      }
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return this.spr_u2031_.size() * 6;
   }
}
