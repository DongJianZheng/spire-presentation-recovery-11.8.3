package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprcme;
import com.spire.presentation.packages.sprere;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprope;
import java.io.IOException;
import java.util.Enumeration;

public class sprnqe extends sprere {
   private int spr_u2031_ = -1;

   public sprnqe(spra[] aspra) {
      super(aspra, false);
   }

   public sprnqe(spra spra) {
      super(spra);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope spropex = sprope.spr_u00A9__u222B_/* $VF was: spr©∫ */();
      int i = this.spr_u2509__u222B_/* $VF was: spr┉∫ */();
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(49);
      sprope.spr_u224B__u222B_/* $VF was: spr≋∫ */(i);

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         Object object = enumeration.nextElement();
         spropex.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */((spra)object);
      }
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      int i = this.spr_u2509__u222B_/* $VF was: spr┉∫ */();
      return 1 + sprcme.spr_u252C__u222B_/* $VF was: spr┬∫ */(i) + i;
   }

   public sprnqe(sprlre sprlre) {
      super(sprlre, false);
   }

   public sprnqe() {
   }

   private /* synthetic */ int spr_u2509__u222B_() throws IOException {
        if (this.spr_u2031_ < 0) {
            Enumeration enumeration;
            int n = 0;
            Enumeration enumeration2 = enumeration = this.spr_u2532__u222B_();
            while (enumeration2.hasMoreElements()) {
                Object e = enumeration.nextElement();
                n += ((spra)e).spr_u201C_().spr_u06E9__u201D_().spr_u201D__u2021_();
                enumeration2 = enumeration;
            }
            this.spr_u2031_ = n;
        }
        return this.spr_u2031_;
    }
}
