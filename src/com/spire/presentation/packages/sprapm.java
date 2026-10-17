package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprapm {
   private spravm spr_u00A7_;
   private static final int spr_u2046_ = 4;
   private spraem spr_u2122_;
   private static final int spr_u2021_ = 0;
   private static final int spr_u2022_ = 1;
   private sprhgm spr_u00AE_;
   private sprdcm spr_u00A9_;
   private static final int spr_u2019_ = 3;
   private sprnom spr_u00B6_;
   private static final int spr_u201C_ = 1;
   private static final int spr_u2018_ = 2;
   private BigInteger spr_u2020_;
   private final sprwum spr_u2026_;
   private spraem spr_u203C_;
   private int spr_u201D_ = 1;
   private spraem spr_u2031_;

   public void spr_u253D__u2501_/* $VF was: spr┽━ */(sprhgm sprhgm) {
      if (this.spr_u00A7_ != null) {
         throw new IllegalStateException(
            sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "Q\u0011\\\u001e]\u0004\u0012\u0013Z\u0011\\\u0017WPW\bF\u0015\\\u0003[\u001f\\\u0003\u0012\u0019\\PW\b[\u0003F\u0019\\\u0017\u00124d3a\"W\u0001G\u0015A\u0004{\u001eT\u001f@\u001dS\u0004[\u001f\\"
            )
         );
      }

      this.spr_u00AE_ = sprhgm;
   }

   public void spr_u251A__u2446_/* $VF was: spr┚⑆ */(sprigm sprigm) {
      this.spr_u252A__u2444_/* $VF was: spr┪⑄ */(new spraem(sprigm));
   }

   public spravm spr_u2535__u2013_/* $VF was: spr┵– */() {
      sprrvm sprrvm = new sprrvm(9);
      if (this.spr_u201D_ != 1) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u201D_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
      if (this.spr_u2020_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2020_));
      }

      if (this.spr_u00B6_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u00B6_);
      }

      int[] aint1 = new int[5];
      boolean flag = true;
      aint1[0] = 0;
      aint1[1] = 1;
      aint1[2] = 2;
      aint1[3] = 3;
      aint1[4] = 4;
      int[] aint = aint1;
      sprco[] asprco1 = new sprco[5];
      flag = true;
      asprco1[0] = this.spr_u2122_;
      asprco1[1] = this.spr_u00A9_;
      asprco1[2] = this.spr_u203C_;
      asprco1[3] = this.spr_u2031_;
      asprco1[4] = this.spr_u00AE_;
      sprco[] asprco = asprco1;

      int i;
      for (int k = i = 0; k < aint.length; k = ++i) {
         int j = aint[i];
         sprco sprco;
         if ((sprco = asprco[i]) != null) {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, j, sprco));
         }
      }

      return spravm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvm));
   }

   public sprapm(sprwum sprwum) {
      this.spr_u2026_ = sprwum;
   }

   public void spr_u2544__u2446_/* $VF was: spr╄⑆ */(sprigm sprigm) {
      this.spr_u25CF__u2444_/* $VF was: spr●⑄ */(new spraem(sprigm));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 3 << 1;
      int l1 = (3 ^ 5) << 3 ^ 5;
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

   public void spr_u2524__u2022_/* $VF was: spr┤• */(BigInteger biginteger) {
      sprapm sprapm;
      label15: {
         if (this.spr_u00A7_ != null) {
            if (this.spr_u00A7_.spr_u2587__u2013_/* $VF was: spr▇– */() == null) {
               sprapm = this;
               this.spr_u2020_ = biginteger;
               break label15;
            }

            byte[] abyte = this.spr_u00A7_.spr_u2587__u2013_/* $VF was: spr▇– */().toByteArray();
            byte[] abyte1 = sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger);
            byte[] abyte3 = new byte[abyte.length + abyte1.length];
            boolean flag = true;
            byte[] abyte2 = abyte3;
            System.arraycopy(abyte, 0, abyte2, 0, abyte.length);
            System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
            this.spr_u2020_ = new BigInteger(abyte2);
         }

         sprapm = this;
      }

      sprapm.spr_u2020_ = biginteger;
   }

   public sprapm(spravm spravm) {
      this.spr_u00A7_ = spravm;
      this.spr_u2026_ = spravm.spr_u252F__u21C6_/* $VF was: spr┯⇆ */();
      this.spr_u201D_ = spravm.spr_u201D_/* $VF was: spr” */();
      this.spr_u2020_ = spravm.spr_u2587__u2013_/* $VF was: spr▇– */();
      this.spr_u00B6_ = spravm.spr_u2154__u2031_/* $VF was: spr⅔‱ */();
      this.spr_u00A9_ = spravm.spr_u222D__u2022_/* $VF was: spr∭• */();
      this.spr_u203C_ = spravm.spr_u2547__u21C6_/* $VF was: spr╇⇆ */();
      this.spr_u2031_ = spravm.spr_u2533__u2022_/* $VF was: spr┳• */();
   }

   public void spr_u258B__u2500_/* $VF was: spr▋─ */(sprnom sprnom) {
      if (this.spr_u00A7_ != null) {
         throw new IllegalStateException(
            sprtgn.spr_u2156__u201C_/* $VF was: spr⅖“ */(",,!# 9o.',!**m=(>8*>;m;$\"(o$!m*5&>;$!*o\t\u0019\u000e\u001c\u001f*<:(<9\u0006#)\"= .9&\"!")
         );
      }

      this.spr_u00B6_ = sprnom;
   }

   public void spr_u2554__u21C7_/* $VF was: spr╔⇇ */(int i) {
      if (this.spr_u00A7_ != null) {
         throw new IllegalStateException(
            sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0013S\u001e\\\u001fFPQ\u0018S\u001eU\u0015\u0012\u0006W\u0002A\u0019]\u001e\u0012\u0019\\PW\b[\u0003F\u0019\\\u0017\u00124d3a\"W\u0001G\u0015A\u0004{\u001eT\u001f@\u001dS\u0004[\u001f\\"
            )
         );
      }

      this.spr_u201D_ = i;
   }

   public void spr_u215C__u2444_/* $VF was: spr⅜⑄ */(sprigm sprigm) {
      this.spr_u2589__u2500_/* $VF was: spr▉─ */(new spraem(sprigm));
   }

   public void spr_u06E9__u2501_/* $VF was: spr۩━ */(sprdcm sprdcm) {
      if (this.spr_u00A7_ != null) {
         throw new IllegalStateException(
            sprtgn.spr_u2156__u201C_/* $VF was: spr⅖“ */(",,!# 9o.',!**m=(>8*>;m?\"#$,4o$!m*5&>;$!*o\t\u0019\u000e\u001c\u001f*<:(<9\u0006#)\"= .9&\"!")
         );
      }

      this.spr_u00A9_ = sprdcm;
   }

   public void spr_u252A__u2444_/* $VF was: spr┪⑄ */(spraem spraem) {
      this.spr_u2031_ = spraem;
   }

   public void spr_u25CF__u2444_/* $VF was: spr●⑄ */(spraem spraem) {
      this.spr_u203C_ = spraem;
   }

   public void spr_u2589__u2500_/* $VF was: spr▉─ */(spraem spraem) {
      this.spr_u2122_ = spraem;
   }
}
