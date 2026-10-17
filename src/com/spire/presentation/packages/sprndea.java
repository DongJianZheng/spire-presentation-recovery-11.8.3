package com.spire.presentation.packages;

public class sprndea {
   public final boolean spr_u2122_;
   public final int spr_u2021_;
   public final boolean spr_u2022_;
   public final int spr_u00AE_;
   public final int spr_u00A9_;
   public final int spr_u2019_;
   public final int spr_u00B6_;
   public final boolean spr_u201C_;
   public final int spr_u2018_;
   public final int spr_u2020_;
   public final int spr_u2026_;
   private static final int spr_u203C_ = 1000000;
   public final boolean spr_u201D_;
   public final int spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("JHbBflmCl\u0005XFlIp\u0018"))
         .append(this.spr_u2021_)
         .append(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bzU5P)\u001a"))
         .append(this.spr_u2020_)
         .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t#GjQG@sQk\u0018"))
         .append(this.spr_u00AE_)
         .append(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bzD2F4I?K)\u001a"))
         .append(this.spr_u2019_)
         .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t#GjQpUSL{@o\u0018"))
         .append(this.spr_u00B6_)
         .append(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bzE#S?T\nN\"B6\u001a"))
         .append(this.spr_u00A9_)
         .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0005a\\w@pufWQJt\u0018"))
         .append(this.spr_u2026_)
         .append(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0007)F7W6B)w?U\bH-\u001a"))
         .append(this.spr_u2018_)
         .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t#VbHsIfVS@qwlRS\u0018"))
         .append(this.spr_u2031_)
         .append(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0007;K*O;\u001a"))
         .append(this.spr_u2122_)
         .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0005dWf\\pFbIf\u0018"))
         .append(this.spr_u201D_)
         .append(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u00073I>B\"B>\u001a"))
         .append(this.spr_u201C_)
         .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t#UbFh@g\u0018"))
         .append(this.spr_u2022_)
         .append("]")
         .toString();
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u2122_ ? 1231 : 1237);
      i = 31 * i + this.spr_u00AE_;
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + this.spr_u2021_;
      i = 31 * i + (this.spr_u201D_ ? 1231 : 1237);
      i = 31 * i + (this.spr_u201C_ ? 1231 : 1237);
      return 31 * i + this.spr_u2020_;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object == null) {
         return false;
      } else if (this.getClass() != object.getClass()) {
         return false;
      } else {
         sprndea sprndea = (sprndea)object;
         if (this.spr_u2122_ != sprndea.spr_u2122_) {
            return false;
         } else if (this.spr_u00AE_ != sprndea.spr_u00AE_) {
            return false;
         } else if (this.spr_u2019_ != sprndea.spr_u2019_) {
            return false;
         } else if (this.spr_u2021_ != sprndea.spr_u2021_) {
            return false;
         } else if (this.spr_u201D_ != sprndea.spr_u201D_) {
            return false;
         } else {
            return this.spr_u201C_ != sprndea.spr_u201C_ ? false : this.spr_u2020_ == sprndea.spr_u2020_;
         }
      }
   }

   public sprndea(int i, int j, int k, boolean l, boolean i1, boolean j1) {
      this.spr_u2021_ = i;
      this.spr_u2020_ = j;
      this.spr_u2122_ = (boolean)l;
      this.spr_u201C_ = (boolean)j1;
      this.spr_u201D_ = (boolean)i1;
      if (this.spr_u201D_ && j1) {
         throw new sprseea(sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("*F6B.S?\u0007;I>\u0007=U?^)D;K?\u0007;U?\u00077R.R;K6^zB\"D6R)N,B"));
      }

      this.spr_u2019_ = !i1 && !j1 ? (l ? 4 : 3) : (l ? 2 : 1);
      this.spr_u00AE_ = k;
      this.spr_u2022_ = k < 8;
      this.spr_u00B6_ = this.spr_u2019_ * this.spr_u00AE_;
      this.spr_u00A9_ = (this.spr_u00B6_ + 7) / 8;
      this.spr_u2026_ = (this.spr_u00B6_ * i + 7) / 8;
      this.spr_u2018_ = this.spr_u2019_ * this.spr_u2021_;
      this.spr_u2031_ = this.spr_u2022_ ? this.spr_u2026_ : this.spr_u2018_;
      switch (this.spr_u00AE_) {
         case 1:
         case 2:
         case 4:

            if (!this.spr_u201C_ && !this.spr_u201D_) {
               throw new sprseea(
                  new StringBuilder()
                     .insert(0, sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("lKo\\#LmAf]fA#Jq\u0005dWb\\pFbIf\u0005`Dm\u0005kDu@#GjQg@sQk\u0018"))
                     .append(this.spr_u00AE_)
                     .toString()
               );
            }
         case 8:
            break;
         case 16:
            if (this.spr_u201C_) {
               throw new sprseea(
                  new StringBuilder()
                     .insert(0, sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("3I>B\"B>\u00079F4\u0000.\u00072F,BzE3S>B*S2\u001a"))
                     .append(this.spr_u00AE_)
                     .toString()
               );
            }
            break;
         default:
            throw new sprseea(new StringBuilder().insert(0, sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("LmSbIjA#GjQg@sQk\u0018")).append(this.spr_u00AE_).toString());
      }

      if (i < 1 || i > 1000000) {
         throw new sprseea(
            new StringBuilder()
               .insert(0, sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("N4Q;K3CzD5K)\u001a"))
               .append(i)
               .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u001a<\u001a"))
               .toString()
         );
      } else if (j < 1 || j > 1000000) {
         throw new sprseea(
            new StringBuilder()
               .insert(0, sprzjh.spr_u2156__u201C_/* $VF was: spr⅖“ */("N4Q;K3CzU5P)\u001a"))
               .append(j)
               .append(sprjas.spr_u2156__u201C_/* $VF was: spr⅖“ */("#\u001a<\u001a"))
               .toString()
         );
      }
   }

   public sprndea(int i, int j, int k, boolean l) {
      this(i, j, k, (boolean)l, false, false);
   }
}
