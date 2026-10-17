package com.spire.presentation.packages;

public class spruiea extends sprtmea {
   private int spr_u00B6_;
   private int spr_u2018_;
   private int spr_u2020_;
   public static final String spr_u2026_ = "sBIT";
   private int spr_u203C_;
   private int spr_u2031_;

   public void spr_u21AE__u2013__uFEFF__u2014_/* $VF was: spr↮–﻿— */(int i) {
      if (!super.spr_u2031_.spr_u201D_) {
         throw new sprseea(
            sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\u000b\u0003\u001cO\u0002\u001d\u0000\u0016\u0016\f\u0004\u0003\u0000O\f\u0002\u0004\b\u0000\u001cE\u001c\u0010\u001f\u0015\u0000\u0017\u001bE\u001b\r\u0006\u0016"
            )
         );
      }

      this.spr_u203C_ = i;
   }

   public void spr_u25A9__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▩﻿—﻿— */(int i, int j, int k) {
      if (super.spr_u2031_.spr_u201D_) {
         throw new sprseea(sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("9B:Uv^1NvC$\f$K4MvE;M1I%\f%Y&\\9^\"\f\"D?_"));
      }

      this.spr_u2031_ = i;
      this.spr_u2018_ = j;
      this.spr_u2020_ = k;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      sprpfea sprpfea = null;
      sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(this.spr_u251A__u222F_/* $VF was: spr┚∯ */(), true);
      if (super.spr_u2031_.spr_u201D_) {
         sprpfea.spr_u2031_[0] = (byte)this.spr_u203C_;
         if (super.spr_u2031_.spr_u2122_) {
            sprpfea.spr_u2031_[1] = (byte)this.spr_u00B6_;
            return sprpfea;
         }
      } else {
         sprpfea.spr_u2031_[0] = (byte)this.spr_u2031_;
         sprpfea.spr_u2031_[1] = (byte)this.spr_u2018_;
         sprpfea.spr_u2031_[2] = (byte)this.spr_u2020_;
         if (super.spr_u2031_.spr_u2122_) {
            sprpfea.spr_u2031_[3] = (byte)this.spr_u00B6_;
         }
      }

      return sprpfea;
   }

   public spruiea(sprndea sprndea) {
      super("sBIT", sprndea);
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      spruiea spruieax;
      spruiea spruieax__local62_15 = spruieax = (spruiea)sprwkea;
      this.spr_u203C_ = spruieax__local62_15.spr_u203C_;
      this.spr_u2031_ = spruieax__local62_15.spr_u2031_;
      this.spr_u2018_ = spruieax__local62_15.spr_u2018_;
      this.spr_u2020_ = spruieax__local62_15.spr_u2020_;
      this.spr_u00B6_ = spruieax__local62_15.spr_u00B6_;
   }

   public void spr_u2587__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▇﻿—﻿— */(int i) {
      if (!super.spr_u2031_.spr_u2122_) {
         throw new sprseea(
            sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u0001\t\u0016E\u0006\b\u000e\u0002\n\u0016O\u0012\u0006\u0011\u0007E\u000e\t\u001f\r\u000eE\u001c\u0010\u001f\u0015\u0000\u0017\u001bE\u001b\r\u0006\u0016"
            )
         );
      }

      this.spr_u00B6_ = i;
   }

   public int spr_u2031__u2013__uFEFF__u2014_/* $VF was: spr‱–﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u201D_;
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      int i = this.spr_u251A__u222F_/* $VF was: spr┚∯ */();
      boolean flag = super.spr_u2031_.spr_u2122_ && sprpfea.spr_u203C_ == i - 1;
      if (!flag && sprpfea.spr_u203C_ != i) {
         throw new sprseea(new StringBuilder().insert(0, sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("N7HvO>Y8Gv@3B1X>\f")).append(sprpfea).toString());
      }

      if (super.spr_u2031_.spr_u201D_) {
         this.spr_u203C_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 0);
         if (!flag && super.spr_u2031_.spr_u2122_) {
            this.spr_u00B6_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 1);
            return;
         }
      } else {
         this.spr_u2031_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 0);
         this.spr_u2018_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 1);
         this.spr_u2020_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 2);
         if (!flag && super.spr_u2031_.spr_u2122_) {
            this.spr_u00B6_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, 3);
         }
      }
   }

   public int spr_u322B__u20E1__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr㈫⃡﻿—﻿— */() {
      return this.spr_u2020_;
   }

   public int spr_u2103__u2013__uFEFF__u2014_/* $VF was: spr℃–﻿— */() {
      if (!super.spr_u2031_.spr_u2122_) {
         throw new sprseea(
            sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\n\u0001\t\u0016E\u0006\b\u000e\u0002\n\u0016O\u0012\u0006\u0011\u0007E\u000e\t\u001f\r\u000eE\u001c\u0010\u001f\u0015\u0000\u0017\u001bE\u001b\r\u0006\u0016"
            )
         );
      } else {
         return this.spr_u00B6_;
      }
   }

   public int spr_u2500__u2013__uFEFF__u2014_/* $VF was: spr─–﻿— */() {
      if (!super.spr_u2031_.spr_u201D_) {
         throw new sprseea(sprsrp.spr_u2156__u201C_/* $VF was: spr⅖“ */("9B:UvK$I/_5M:IvE;M1I%\f%Y&\\9^\"\f\"D?_"));
      } else {
         return this.spr_u203C_;
      }
   }

   public int[] spr_u00B6__u25A1_/* $VF was: spr¶□ */() {
      if (super.spr_u2031_.spr_u201D_) {
         throw new sprseea(
            sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0000\u000b\u0003\u001cO\u0017\b\u0007O\n\u001dE\u001d\u0002\r\u0004O\f\u0002\u0004\b\u0000\u001cE\u001c\u0010\u001f\u0015\u0000\u0017\u001bE\u001b\r\u0006\u0016"
            )
         );
      }

      int[] aint = new int[3];
      boolean flag = true;
      aint[0] = this.spr_u2031_;
      aint[1] = this.spr_u2018_;
      aint[2] = this.spr_u2020_;
      return aint;
   }

   public int spr_u2556__u2013__uFEFF__u2014_/* $VF was: spr╖–﻿— */() {
      return this.spr_u2018_;
   }

   private int spr_u251A__u222F_() {
      int var1 = super.spr_u2031_.spr_u201D_ ? 1 : 3;
      if (super.spr_u2031_.spr_u2122_) {
         ++var1;
      }

      return var1;
   }

   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = super.equals((java.lang.Object)(arg0));
      return recoveredValue0;
   }

   public int hashCode() {
      int recoveredValue0 = super.hashCode();
      return (int)(recoveredValue0);
   }

}
