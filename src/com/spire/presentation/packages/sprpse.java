package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprcme;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprope;
import java.io.IOException;
import java.util.Enumeration;

public class sprpse extends sprbne {
   public int spr_u2031_ = -1;

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      int i = this.spr_u2509__u222B_/* $VF was: spr┉∫ */();
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(i) + i;
   }

   public sprpse() {
   }

   public sprpse(spra[] aspra) {
      super(aspra);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope spropex = sprope.spr_u2582__u222B_/* $VF was: spr▂∫ */();
      int i = this.spr_u2509__u222B_/* $VF was: spr┉∫ */();
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(48);
      sprope.spr_u224B__u222B_/* $VF was: spr≋∫ */(i);

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         Object object = enumeration.nextElement();
         spropex.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */((spra)object);
      }
   }

   public sprpse(sprlre sprlre) {
      super(sprlre);
   }

   public sprpse(spra spra) {
      super(spra);
   }

   private /* synthetic */ int spr_u2509__u222B_() throws IOException {
        if (this.spr_u2031_ < 0) {
            Enumeration enumeration;
            int n = 0;
            Enumeration enumeration2 = enumeration = this.spr_u2532__u222B_();
            while (enumeration2.hasMoreElements()) {
                Object e = enumeration.nextElement();
                n += ((spra)e).spr_u201C_().spr_u253C__u201D_().spr_u201D__u2021_();
                enumeration2 = enumeration;
            }
            this.spr_u2031_ = n;
        }
        return this.spr_u2031_;
    }
}
