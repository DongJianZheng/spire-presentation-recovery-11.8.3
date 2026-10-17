package com.spire.presentation.packages;


import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprnyq;
import com.spire.presentation.packages.spryhl;
import com.spire.presentation.packages.sprzdaa;
public class sprzfl extends spryhl {
   public sprzfl(spriil spriil) {
      this(256, spriil);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprzdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("1`#\u001bO")).append(this.spr_u2026_).toString();
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      this.spr_u250C__u244A_/* $VF was: spr┌⑊ */(2, 2);
      return super.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }

   public sprzfl() {
      this(256, spriil.spr_u2020_);
   }

   @Override
   public int spr_u2503__u244A_/* $VF was: spr┃⑊ */(byte[] abyte, int i, byte j, int k) {
      if (k >= 0 && k <= 7) {
         int l = j & (1 << k) - 1 | 2 << k;
         int i1;
         if ((i1 = k + 2) >= 8) {
            i1 -= 8;
            this.spr_u2524__u2449_/* $VF was: spr┤⑉ */((byte)l);
            l >>>= 8;
         }

         return super.spr_u2503__u244A_/* $VF was: spr┃⑊ */(abyte, i, (byte)l, i1);
      } else {
         throw new IllegalArgumentException(
            sprnyq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018\t^\u000bK\u0010^\u0015}\u0010K\n\u0018YR\fL\r\u001f\u001bZYV\u0017\u001f\rW\u001c\u001f\u000b^\u0017X\u001c\u001f\"\u000fU\b$"
            )
         );
      }
   }

   public sprzfl(int i) {
      super(spr_u2520__u2449_/* $VF was: spr┠⑉ */(i), spriil.spr_u2020_);
   }

   public sprzfl(int i, spriil spriil) {
      super(spr_u2520__u2449_/* $VF was: spr┠⑉ */(i), spriil);
   }

   public sprzfl(sprzfl sprzfl) {
      super(sprzfl);
   }

   private static /* synthetic */ int spr_u2520__u2449_(int arg0) {
        switch (arg0) {
            case 224: 
            case 256: 
            case 384: 
            case 512: {
                return arg0;
            }
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, sprzdaa.spr_u2156__u201C_((String)"\u000f\u0000A\u0016d\u0007F\u0005\\\n\u000fB")).append(arg0).append(sprnyq.spr_u2156__u201C_((String)"\u001f\u0017P\r\u001f\nJ\tO\u0016M\rZ\u001d\u001f\u001fP\u000b\u001f*w8\u0012J")).toString());
    }
}
