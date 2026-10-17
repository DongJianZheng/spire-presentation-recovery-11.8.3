package com.spire.presentation.packages;


import com.spire.presentation.packages.spriil;
import com.spire.presentation.packages.sprlbd;
import com.spire.presentation.packages.sprnil;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrgl;
public class sproel extends sprnil {
   private static final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public int spr_u2511__u2013_(byte[] arg0, int arg1, int arg2) {
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sproel)(this)).spr_u2031_;
      if (recoveredValue0 == null) {
         int recoveredValue1 = super.spr_u2511__u2013_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return (int)(recoveredValue1);
      } else {
         boolean recoveredValue2 = ((com.spire.presentation.packages.spryhl)(this)).spr_u2031_;
         if ((recoveredValue2 ? 1 : 0) != 0) {
            long recoveredValue3 = (long)(arg2);
            long recoveredValue4 = (recoveredValue3 * 8L);
            ((com.spire.presentation.packages.sproel)(this)).spr_u2328__u06E9_((byte[])(arg0), (int)(arg1), (long)(recoveredValue4));
            return (int)(arg2);
         } else {
            ((com.spire.presentation.packages.sproel)(this)).spr_u250C__u244A_((int)(0), (int)(2));
            long recoveredValue5 = (long)(arg2);
            long recoveredValue6 = (recoveredValue5 * 8L);
            ((com.spire.presentation.packages.sproel)(this)).spr_u2328__u06E9_((byte[])(arg0), (int)(arg1), (long)(recoveredValue6));
            return (int)(arg2);
         }
      }
   }

   public sproel(sproel sproel) {
      super(sproel);
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(sproel.spr_u2031_);
   }

   static {
      byte[] abyte = new byte[100];
      boolean flag = true;
      spr_u201D_ = abyte;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder().insert(0, sprlbd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007%\f7\u000f3")).append(this.spr_u2026_).toString();
   }

   public sproel(int i, spriil spriil, byte[] abyte, byte[] abyte1) {
      super(i, spriil);
      if (abyte != null && abyte.length != 0 || abyte1 != null && abyte1.length != 0) {
         this.spr_u2031_ = sproze.spr_u2584__u201D_/* $VF was: spr▄” */(
            sprrgl.spr_u25CF__u2449_/* $VF was: spr●⑉ */(this.spr_u2020_ / 8), this.spr_u2026__u246B_/* $VF was: spr…⑫ */(abyte), this.spr_u2026__u246B_/* $VF was: spr…⑫ */(abyte1)
         );
         this.spr_u2046__u246B_/* $VF was: spr⁆⑫ */();
      } else {
         this.spr_u2031_ = null;
      }
   }

   public sproel(int i, byte[] abyte, byte[] abyte1) {
      this(i, spriil.spr_u2020_, abyte, abyte1);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      super.spr_u2504_/* $VF was: spr┄ */();
      if (this.spr_u2031_ != null) {
         this.spr_u2046__u246B_/* $VF was: spr⁆⑫ */();
      }
   }

   private /* synthetic */ byte[] spr_u2026__u246B_(byte[] arg0) {
        if (arg0 == null || arg0.length == 0) {
            return sprrgl.spr_u25CF__u2449_((long)0L);
        }
        return sproze.spr_u2339__u2021_((byte[])sprrgl.spr_u25CF__u2449_((long)((long)arg0.length * 8L)), (byte[])arg0);
    }

   private /* synthetic */ void spr_u2046__u246B_() {
        sproel sproel2 = this;
        int n = sproel2.spr_u2020_ / 8;
        sproel sproel3 = this;
        sproel3.spr_u2021__u244A_(sproel2.spr_u2031_, 0, sproel3.spr_u2031_.length);
        int n2 = this.spr_u2031_.length % n;
        if (n2 != 0) {
            int n3;
            int n4 = n3 = n - n2;
            while (n4 > spr_u201D_.length) {
                this.spr_u2021__u244A_(spr_u201D_, 0, spr_u201D_.length);
                n4 = n3 - spr_u201D_.length;
            }
            this.spr_u2021__u244A_(spr_u201D_, 0, n3);
        }
    }
}
