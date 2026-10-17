package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprsnb extends sprmqb {
   public int spr_u201D_;
   public int spr_u2031_;

   public sprsnb(int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
   }

   @Override
   public sprrlb spr_u2538__u203C_/* $VF was: spr┸‼ */(sprrlb sprrlb, BigInteger biginteger) {
      sprpib sprpibxx;
      sprpib sprpibx = this.spr_u252F__u203C_/* $VF was: spr┯‼ */(sprpibxx = sprrlb.spr_u00AC__u203C_/* $VF was: spr¬‼ */(), this.spr_u2031_);
      sprpib sprpibxx__local18_14 = this.spr_u252F__u203C_/* $VF was: spr┯‼ */(sprpibxx, this.spr_u201D_);
      int[] aint = sprotb.spr_u2581__u203C_/* $VF was: spr▁‼ */(biginteger);
      sprrlb sprrlbx = sprpibx.spr_u252D__u203C_/* $VF was: spr┭‼ */();
      sprrlb sprrlbxx = sprpibxx__local18_14.spr_u2528__u203C_/* $VF was: spr┨‼ */(sprrlb);
      byte b0 = 0;

      int i;
      for (int i1 = i = 0; i1 < aint.length; i1 = i) {
         int j;
         int k = (j = aint[i]) >> 16;
         int l;
         sprrlbxx = sprrlbxx.spr_u25D1__u203B_/* $VF was: spr◑※ */(l = b0 + (j & 65535));
         sprrlb sprrlbxxx = sprpibx.spr_u2528__u203C_/* $VF was: spr┨‼ */(sprrlbxx);
         if (k < 0) {
            sprrlbxxx = sprrlbxxx.spr_u00AE__u2030_/* $VF was: spr®‰ */();
         }

         sprrlb sprrlbxxxx = sprrlbx.spr_u2500__u203C_/* $VF was: spr─‼ */(sprrlbxxx);
         i++;
         sprrlbx = sprrlbxxxx;
         b0 = 1;
      }

      return sprpibxx__local18_14.spr_u2528__u203C_/* $VF was: spr┨‼ */(sprrlbx);
   }

   public sprsnb() {
      this(2, 4);
   }

   public sprpib spr_u252F__u203C_/* $VF was: spr┯‼ */(sprpib sprpib, int i) {
      if (sprpib.spr_u257C__u203C_/* $VF was: spr╼‼ */() == i) {
         return sprpib;
      } else if (!sprpib.spr_u244A__u203C_/* $VF was: spr⑊‼ */(i)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("sg_zTa^iDm\u0010{I{Dm]("))
               .append(i)
               .append(sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("2h}r2ugvbi`rwb2dk&fn{u2egtdc"))
               .toString()
         );
      } else {
         return sprpib.spr_u2042__u203C_/* $VF was: spr⁂‼ */().spr_u2546__u2030_/* $VF was: spr╆‰ */(i).spr_u2447__u203B_/* $VF was: spr⑇※ */();
      }
   }
}
