package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprttn {
   private spravp spr_u2018_;
   private spravp spr_u2020_;
   private spravp spr_u2026_;
   private spravp spr_u203C_ = new spravp();
   private spravp spr_u201D_ = new spravp();
   private sprgdo spr_u2031_;

   public sprswn spr_u2535__u250D_/* $VF was: spr┵┍ */(sprpln sprpln, sprgeja sprgeja) {
      sprswn sprswn;
      if ((sprswn = this.spr_u2031_.spr_u2154__u250D_/* $VF was: spr⅔┍ */().spr_u2535__u250D_/* $VF was: spr┵┍ */(sprpln, sprgeja)) != null) {
         this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprswn.spr_u2534__u00AC_/* $VF was: spr┴¬ */(), sprswn);
      }

      return sprswn;
   }

   public sprewn spr_u2023__u2511_/* $VF was: spr‣┑ */(sprhhp sprhhp, String s) {
      sprewn sprewn = this.spr_u2031_.spr_u2154__u250D_/* $VF was: spr⅔┍ */().spr_u2023__u2511_/* $VF was: spr‣┑ */(sprhhp, s);
      this.spr_u203C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprewn.spr_u2534__u00AC_/* $VF was: spr┴¬ */(), sprewn);
      return sprewn;
   }

   public void spr_u257A__u2511_/* $VF was: spr╺┑ */(spryjn spryjn) {
      spryjn.spr_u251B__u250A_/* $VF was: spr┛┊ */();
      this.spr_u253A__u2511_/* $VF was: spr┺┑ */(spryjn, sprmzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b>[\u0016@"), this.spr_u203C_);
      this.spr_u253A__u2511_/* $VF was: spr┺┑ */(spryjn, spruhm.spr_u2156__u201C_/* $VF was: spr⅖“ */("np T5E3N"), this.spr_u201D_);
      this.spr_u253A__u2511_/* $VF was: spr┺┑ */(spryjn, sprmzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wq\u0000@?g\fU\fQ"), this.spr_u2026_);
      this.spr_u253A__u2511_/* $VF was: spr┺┑ */(spryjn, spruhm.spr_u2156__u201C_/* $VF was: spr⅖“ */("nx\u000eB+E\"T"), this.spr_u2018_);
      this.spr_u253A__u2511_/* $VF was: spr┺┑ */(spryjn, sprmzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wg\u0010U\u001c]\u0016S"), this.spr_u2020_);
      spryjn.spr_u2502__u250B_/* $VF was: spr│┋ */();
   }

   public sprrin spr_u2546__u250D_/* $VF was: spr╆┍ */(byte[] abyte, sprtqo sprtqo) {
      sprrin sprrin = this.spr_u2031_.spr_u2154__u250D_/* $VF was: spr⅔┍ */().spr_u2546__u250D_/* $VF was: spr╆┍ */(abyte, sprtqo);
      this.spr_u2018_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprrin.spr_u2534__u00AC_/* $VF was: spr┴¬ */(), sprrin);
      return sprrin;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3 ^ 5;
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = (3 ^ 5) << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprfvn spr_u2519__u2511_/* $VF was: spr┙┑ */(float f, float f1) {
      sprfvn sprfvn = this.spr_u2031_.spr_u2154__u250D_/* $VF was: spr⅔┍ */().spr_u2519__u2511_/* $VF was: spr┙┑ */(f, f1);
      this.spr_u2026_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprfvn.spr_u2534__u00AC_/* $VF was: spr┴¬ */(), sprfvn);
      return sprfvn;
   }

   public boolean spr_u2523__u250D_/* $VF was: spr┣┍ */() {
      return this.spr_u203C_.size() > 0 || this.spr_u201D_.size() > 0 || this.spr_u2026_.size() > 0 || this.spr_u2018_.size() > 0 || this.spr_u2020_.size() > 0;
   }

   public sprewn spr_u215E__u250D_/* $VF was: spr⅞┍ */(sprhhp sprhhp) {
      return this.spr_u2023__u2511_/* $VF was: spr‣┑ */(sprhhp, null);
   }

   public sprttn(sprgdo sprgdo) {
      this.spr_u2026_ = new spravp();
      this.spr_u2018_ = new spravp();
      this.spr_u2020_ = new spravp();
      this.spr_u2031_ = sprgdo;
   }

   private void spr_u253A__u2511_(spryjn arg0, String arg1, spravp arg2) {
      if (arg2.size() != 0) {
         arg0.spr_u251D__u250B_(arg1);
         arg0.spr_u251B__u250A_();

         Iterator var4;
         for(Iterator var10000 = var4 = arg2.spr_u2517__u251F_().iterator(); var10000.hasNext(); var10000 = var4) {
            sprcq var6 = (sprcq)var4.next();
            String var10001 = spruhm.spr_u2156__u201C_("n[q]");
            Object[] var10002 = new Object[1];
            boolean var10004 = true;
            var10002[0] = var6.spr_u2534__u00AC_();
            arg0.spr_u2544__u250A_(sprraia.spr_u215C__u2031__uFEFF__u2014_(var10001, var10002), var6.spr_u2528__u00A9_());
         }

         arg0.spr_u2502__u250B_();
      }
   }
}
