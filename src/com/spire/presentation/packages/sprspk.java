package com.spire.presentation.packages;

public class sprspk implements sprhd<sprshk> {
   private final sprjfh spr_u2031_;

   public boolean spr_u233E__u2440_/* $VF was: spr⌾⑀ */(sprshk sprshk) {
      return sprshk.spr_u2529__u232D_/* $VF was: spr┩⌭ */().spr_u2530__u232C_/* $VF was: spr┰⌬ */() == 2
         ? sproze.spr_u2520__u201D_/* $VF was: spr┠” */(
            sprcih.spr_u2531__u201C_/* $VF was: spr┱“ */(sprshk.spr_u2529__u232D_/* $VF was: spr┩⌭ */().spr_u2529__u232D_/* $VF was: spr┩⌭ */())
               .spr_u3004__u2327_/* $VF was: spr〄⌧ */()
               .spr_u257C__u232D_/* $VF was: spr╼⌭ */(),
            this.spr_u2031_.spr_u257C__u232D_/* $VF was: spr╼⌭ */()
         )
         : false;
   }

   public sprspk(sprjfh sprjfh) {
      this.spr_u2031_ = sprjfh;
   }

   @Override
   public Object clone() {
      return this;
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         sprspk sprspk = (sprspk)object;
         return this.spr_u2031_ != null ? this.spr_u2031_.equals(sprspk.spr_u2031_) : sprspk.spr_u2031_ == null;
      } else {
         return false;
      }
   }

   public sprspk(byte[] abyte) {
      this(new sprjfh(abyte));
   }

   public boolean spr_u2021_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprshk recoveredValue0 = (com.spire.presentation.packages.sprshk)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprspk)(this)).spr_u233E__u2440_((com.spire.presentation.packages.sprshk)(recoveredValue0));
      return recoveredValue1;
   }

}
