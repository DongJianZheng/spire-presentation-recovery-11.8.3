package com.spire.presentation.packages;

public class sprhcl extends sprruk {
   @Override
   public void spr_u222C__u244A_/* $VF was: spr∬⑊ */(long i) {
      int j = (int)(i >>> 32);
      int k = (int)i;
      if (j != 0) {
         throw new IllegalStateException(
            sprjcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0000{\u0011b\u0004{T{\u001b/\u0006j\u0010z\u0017jTl\u001bz\u001a{\u0011}T\u007f\u0015|\u0000/\u000ej\u0006`Z")
         );
      }

      if ((this.spr_u203C_[12] & 4294967295L) >= (k & 4294967295L)) {
         this.spr_u203C_[12] = this.spr_u203C_[12] - k;
      } else {
         throw new IllegalStateException(
            sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0003\\\u0012E\u0007\\W\\\u0018\b\u0005M\u0013]\u0014MWK\u0018]\u0019\\\u0012ZWX\u0016[\u0003\b\rM\u0005GY")
         );
      }
   }

   @Override
   public void spr_u2030__uFE3C_/* $VF was: spr‰︼ */() {
      if (this.spr_u203C_[12] == 0) {
         throw new IllegalStateException(
            sprjcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0000{\u0011b\u0004{T{\u001b/\u0006j\u0010z\u0017jTl\u001bz\u001a{\u0011}T\u007f\u0015|\u0000/\u000ej\u0006`Z")
         );
      }

      this.spr_u203C_[12]--;
   }

   @Override
   public void spr_u2522__u244A_/* $VF was: spr┢⑊ */(long i) {
      int j = (int)(i >>> 32);
      int k = (int)i;
      if (j > 0) {
         throw new IllegalStateException(
            sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "I\u0003\\\u0012E\u0007\\W\\\u0018\b\u001eF\u0014Z\u0012I\u0004MWK\u0018]\u0019\\\u0012ZWX\u0016[\u0003\bEvD\u001aY"
            )
         );
      }

      int l = this.spr_u203C_[12];
      this.spr_u203C_[12] = this.spr_u203C_[12] + k;
      if (l != 0 && this.spr_u203C_[12] < l) {
         throw new IllegalStateException(
            sprjcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0000{\u0011b\u0004{T{\u001b/\u001da\u0017}\u0011n\u0007jTl\u001bz\u001a{\u0011}T\u007f\u0015|\u0000/FQG=Z")
         );
      }
   }

   @Override
   public void spr_u246B__uFE3C_/* $VF was: spr⑫︼ */() {
      this.spr_u203C_[12] = 0;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u001fI4@\u0016\u001fB\u001bN");
   }

   @Override
   public void spr_u06E9__uFE3C_/* $VF was: spr۩︼ */(byte[] abyte, byte[] abyte1) {
      if (abyte != null) {
         if (abyte.length != 32) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, this.spr_u2589_/* $VF was: spr▉ */())
                  .append(sprjcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("T}\u0011~\u0001f\u0006j\u0007/F:B/\u0016f\u0000/\u001fj\r"))
                  .toString()
            );
         }

         this.spr_u252C__u2449_/* $VF was: spr┬⑉ */(abyte.length, this.spr_u203C_, 0);
         sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte, 0, this.spr_u203C_, 4, 8);
      }

      sprpxe.spr_u322D__u20DF__u201D_/* $VF was: spr㈭⃟” */(abyte1, 0, this.spr_u203C_, 13, 3);
   }

   @Override
   public void spr_u2507__uFE3C_/* $VF was: spr┇︼ */(byte[] abyte) {
      sprwfl.spr_u2031__u06E9_/* $VF was: spr‱۩ */(this.spr_u201C_, this.spr_u203C_, this.spr_u2019_);
      sprpxe.spr_u2440__u201D_/* $VF was: spr⑀” */(this.spr_u2019_, abyte, 0);
   }

   @Override
   public long spr_u322D__u20DF__uFE3B_/* $VF was: spr㈭⃟︻ */() {
      return this.spr_u203C_[12] & 4294967295L;
   }

   @Override
   public void spr_u2018__uFE3C_/* $VF was: spr‘︼ */() {
      if (++this.spr_u203C_[12] == 0) {
         throw new IllegalStateException(
            sproxc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "I\u0003\\\u0012E\u0007\\W\\\u0018\b\u001eF\u0014Z\u0012I\u0004MWK\u0018]\u0019\\\u0012ZWX\u0016[\u0003\bEvD\u001aY"
            )
         );
      }
   }

   @Override
   public int spr_u00AE__uFE3C_/* $VF was: spr®︼ */() {
      return 12;
   }
}
