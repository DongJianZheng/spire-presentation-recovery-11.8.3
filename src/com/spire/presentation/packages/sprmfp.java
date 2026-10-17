package com.spire.presentation.packages;

@sprtea
public class sprmfp {
   private int spr_u203C_;
   private int spr_u201D_;
   private sprcip spr_u2031_;

   public String spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprcip.spr_u2502__u2529_/* $VF was: spr│┩ */(this.spr_u2031_)[this.spr_u203C_];
   }

   @sprtea
   public sprmfp(sprcip sprcip) {
      this.spr_u2031_ = sprcip;
      this.spr_u201D_ = sprcip.spr_u251A__u2529_/* $VF was: spr┚┩ */(sprcip);
      this.spr_u203C_ = -1;
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();
      this.spr_u203C_ = -1;
   }

   public boolean spr_u258A__u00AC_/* $VF was: spr▊¬ */() {
      this.spr_u253B__u2521_/* $VF was: spr┻┡ */();

      while (++this.spr_u203C_ < sprcip.spr_u2031__u2529_/* $VF was: spr‱┩ */(this.spr_u2031_)) {
         if (sprcip.spr_u2523__u2521_/* $VF was: spr┣┡ */(this.spr_u2031_)[this.spr_u203C_] >= 0) {
            return true;
         }
      }

      this.spr_u203C_ = -1;
      return false;
   }

   public String spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_u2539__u2521_/* $VF was: spr┹┡ */();
      return sprcip.spr_u2102__u2521_/* $VF was: sprℂ┡ */(this.spr_u2031_)[this.spr_u203C_];
   }


   private /* synthetic */ void spr_u253B__u2521_() {
           sprmfp sprmfp2 = this;
           if (sprmfp2.spr_u201D_ != sprcip.spr_u251A__u2529_((sprcip)sprmfp2.spr_u2031_)) {
               throw new IllegalStateException(sprtsq.spr_u2156__u201C_((String)"<\u001a\rR\f\u001b\u000b\u0006\u0001\u001d\u0006\u0013\u001a\u000bH\u001a\t\u0001H\u0010\r\u0017\u0006R\u000b\u001a\t\u001c\u000f\u0017\f^H\u0006\u0000\u0017H\u0017\u0006\u0007\u0005\u0017\u001a\u0013\u001c\u001b\u0007\u001cH\u0011\t\u001cH\u001c\u0007\u0006H\u0002\u001a\u001d\u000b\u0017\r\u0016F"));
           }
       }


   private /* synthetic */ void spr_u2539__u2521_() {
           if (this.spr_u203C_ == -1) {
               throw new IllegalStateException(sprgpa.spr_u2156__u201C_((String)"\u001eM\u007fF1V2F-B+J0M\u007fP7L*O;\u0003=F\u007fP+B-W:G\u007fA:E0Q:\u0003>@<F,P6M8\u0003<V-Q:M+\u00034F&\u00030Q\u007fU>O*Fq"));
           }
       }
}
