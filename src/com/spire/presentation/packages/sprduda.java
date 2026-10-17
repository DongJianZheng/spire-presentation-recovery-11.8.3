package com.spire.presentation.packages;

import java.awt.geom.PathIterator;

public class sprduda implements PathIterator {
   private float spr_u201C_;
   private final float spr_u2018_;
   private final PathIterator spr_u2020_;
   private float spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private final float spr_u2031_;

   @Override
   public int currentSegment(double[] adouble) {
      float[] afloat1 = new float[6];
      boolean flag = true;
      float[] afloat = afloat1;
      int i = this.currentSegment(afloat);

      int j;
      for (int k = j = 0; k < 6; k = j) {
         int l = j;
         double d0 = afloat[j];
         j++;
         adouble[l] = d0;
      }

      return i;
   }

   @Override
   public int getWindingRule() {
      return this.spr_u2020_.getWindingRule();
   }

   @Override
   public void next() {
      this.spr_u2020_.next();
   }

   @Override
   public int currentSegment(float[] afloat) {
      int i;
      byte b0;
      float[] afloat1;
      switch (i = this.spr_u2020_.currentSegment(afloat)) {
         case 0:
         case 1:

            b0 = 0;
            afloat1 = afloat;
            break;
         case 2:
            b0 = 2;
            afloat1 = afloat;
            break;
         case 3:
            b0 = 4;
            afloat1 = afloat;
            break;
         case 4:
            this.spr_u201D_ = this.spr_u201C_;
            this.spr_u203C_ = this.spr_u2026_;
            return i;
         default:
            throw new InternalError(sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0000{\u000bj\u0001n\u0000`\u0014l\n)\r|\u001c\u007f\u000b)\u001ap\u001el"));
      }

      float f = (float)Math.floor(afloat1[b0] + this.spr_u2031_) + this.spr_u2018_ - afloat[b0];
      float f1 = (float)Math.floor(afloat[b0 + 1] + this.spr_u2031_) + this.spr_u2018_ - afloat[b0 + 1];
      afloat[b0] += f;
      afloat[b0 + 1] = afloat[b0 + 1] + f1;
      sprduda sprduda;
      switch (i) {
         case 0:
            sprduda = this;


            this.spr_u201C_ = f;
            this.spr_u2026_ = f1;
            break;
         case 1:
         default:
            sprduda = this;
            break;
         case 2:
            afloat[0] += (this.spr_u201D_ + f) / 2.0F;
            afloat[1] += (this.spr_u203C_ + f1) / 2.0F;
            sprduda = this;
            break;
         case 3:
            afloat[0] += this.spr_u201D_;
            afloat[1] += this.spr_u203C_;
            afloat[2] += f;
            afloat[3] += f1;
            sprduda = this;
            break;
         case 4:
            throw new InternalError(sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("X8e#,#d?y<hpn5,8m>h<i4,5m\"`9i\"\""));
      }

      sprduda.spr_u201D_ = f;
      this.spr_u203C_ = f1;
      return i;
   }

   @Override
   public boolean isDone() {
      return this.spr_u2020_.isDone();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprduda(PathIterator pathiterator, sprjtda sprjtda) {
      this.spr_u2020_ = pathiterator;
      switch (sprntda.spr_u2031_[sprjtda.ordinal()]) {
         case 1:

            this.spr_u2031_ = this.spr_u2018_ = 0.25F;
            return;
         case 2:
            this.spr_u2031_ = 0.0F;
            this.spr_u2018_ = 0.5F;
            return;
         case 3:
            throw new InternalError(
               sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "HNG\u0001{\u0003h\u0002`\u0014`\u0000n>h\u001aa'}\u000b{\u000f}\u0001{Nz\u0006f\u001be\n)\u0000f\u001a)\flNj\u001cl\u000f}\u000bmN`\b)\u0000fNg\u0001{\u0003h\u0002`\u0014h\u001a`\u0001gN`\u001d)\fl\u0007g\t)\nf\u0000l"
               )
            );
         default:
            throw new InternalError(sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y>~5o?k>e*i4,>c\"a1`9v1x9c>,=c4i"));
      }
   }
}
