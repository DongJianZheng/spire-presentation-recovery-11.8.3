package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbvca;
import com.spire.presentation.packages.sprdbda;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprlcia;
import com.spire.presentation.packages.sprmija;
import com.spire.presentation.packages.sprmla;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sproxn;
import com.spire.presentation.packages.sprpdda;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprtba;
import com.spire.presentation.packages.sprtxc;
import com.spire.presentation.packages.sprudda;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxfd;
public class sprdwca implements sprmla {
   private int spr_uFE3B_;
   private byte[] spr_u203B_;
   private int spr_u00A7_;
   private final sprff spr_u2046_;
   private byte[] spr_u2122_;
   private final sprtba spr_u2021_;
   private boolean spr_u2022_;
   private byte[] spr_u00AE_;
   private sprnld spr_u00A9_;
   private byte[] spr_u2019_;
   private byte[] spr_u00B6_;
   private static final byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private static final int spr_u2020_ = 16;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private long spr_u2031_;

   public sprdwca(sprff sprff, sprtba sprtba) {
      if (sprff.spr_u257C_/* $VF was: spr╼ */() != 16) {
         String[] astring = new String[3];
         boolean flag = true;
         astring[0] = sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("+A8@-ZhZ-Y=A:M,\b?A<@hIhJ$G+Ch[!R-\b'Nh");
         astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(16);
         astring[2] = ".";
         throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }

      if (sprtba == null) {
         sprtba = new sprpdda();
      }

      this.spr_u2046_ = sprff;
      this.spr_u2021_ = sprtba;
   }

   static {
      byte[] abyte = new byte[16];
      boolean flag = true;
      spr_u201C_ = abyte;
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u2022_ ? i + this.spr_uFE3B_ + this.spr_u00A7_ : i + this.spr_uFE3B_ - this.spr_u00A7_;
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 16;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = this.spr_u2046_.spr_u2589_/* $VF was: spr▉ */();
      astring[1] = sproxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("^42>");
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      byte b0 = 0;

      int l;
      for (int i1 = l = 0; i1 != j; i1 = ++l) {
         this.spr_u2019_[this.spr_uFE3B_++] = abyte[i + l];
         if (this.spr_uFE3B_ == this.spr_u2019_.length) {
            this.spr_u00AC__u215B_/* $VF was: spr¬⅛ */(this.spr_u2019_, 16, abyte1, k + b0);
            if (!this.spr_u2022_) {
               sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
                  sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 16, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 0, this.spr_u00A7_
               );
            }

            int j1 = this.spr_u2019_.length;
            b0 += 16;
            this.spr_uFE3B_ = j1 - 16;
         }
      }

      return b0;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   public sprdwca(sprff sprff) {
      this(sprff, null);
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      return this.spr_u25A6__uFE3C_/* $VF was: spr▦︼ */((byte)i, abyte, j);
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      int j = this.spr_uFE3B_;
      if (!this.spr_u2022_) {
         if (j < this.spr_u00A7_) {
            throw new sprlcia(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("L)\\)\b<G'\b;@'Z<"));
         }

         j -= this.spr_u00A7_;
      }

      if (j > 0) {
         byte[] abyte9 = new byte[16];
         boolean flag1 = true;
         byte[] abyte1 = abyte9;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, j);
         this.spr_u00AC__u215B_/* $VF was: spr¬⅛ */(abyte9, j, abyte, i);
      }

      byte[] abyte5 = new byte[16];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      spr_u232E__u215B_/* $VF was: spr⌮⅛ */(spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(this.spr_u203B_.length, 9) * 8L, abyte4, 0);
      spr_u232E__u215B_/* $VF was: spr⌮⅛ */(this.spr_u2031_ * 8L, abyte4, 8);
      sprudda.spr_u322F__u20E0__u2159_/* $VF was: spr㈯⃠⅙ */(this.spr_u00B6_, abyte4);
      this.spr_u2021_.spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(this.spr_u00B6_);
      byte[] abyte6 = new byte[16];
      boolean flag2 = true;
      byte[] abyte2 = abyte6;
      this.spr_u2046_.spr_u2543_/* $VF was: spr╃ */(this.spr_u00AE_, 0, abyte2, 0);
      sprudda.spr_u322F__u20E0__u2159_/* $VF was: spr㈯⃠⅙ */(abyte2, this.spr_u00B6_);
      int k = j;
      byte[] abyte8 = new byte[this.spr_u00A7_];
      boolean flag3 = true;
      this.spr_u2018_ = abyte8;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, this.spr_u00A7_);
      sprdwca sprdwca;
      if (this.spr_u2022_) {
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2018_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i + this.spr_uFE3B_, this.spr_u00A7_
         );
         sprdwca = this;
         k += this.spr_u00A7_;
      } else {
         byte[] abyte7 = new byte[this.spr_u00A7_];
         flag2 = true;
         byte[] abyte3 = abyte7;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2019_), j, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3), 0, this.spr_u00A7_);
         if (!sprbvca.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u2018_, abyte3)) {
            throw new sprlcia(
               sproxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u0010\u0010Q\u0010\u0019\u0016\u0012\u0018Q\u001a\u001fS60<S\u0017\u0012\u0018\u001f\u0014\u0017")
            );
         }

         sprdwca = this;
      }

      sprdwca.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(false);
      return k;
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u2018_);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2022_ = (boolean)i;
      this.spr_u2018_ = null;
      boolean flag2;
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprxfd.class)) {
         sprxfd sprxfd = (sprxfd)sprt;
         this.spr_u2026_ = sprxfd.spr_u2587__u2013_/* $VF was: spr▇– */();
         this.spr_u203B_ = sprxfd.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         int j;
         if ((j = sprxfd.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()) < 96 || j > 128 || j % 8 != 0) {
            String[] astring = new String[2];
            boolean flag4 = true;
            astring[0] = sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("a&^)D!Lh^)D=MhN'Zhe\tkh[!R-\u0012h");
            astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(j);
            throw new sprquha(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         }

         this.spr_u00A7_ = j / 8;
         this.spr_u00A9_ = sprxfd.spr_u2447_/* $VF was: spr⑇ */();
         flag2 = (boolean)i;
      } else {
         if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprnjd.class)) {
            throw new sprquha(
               sproxn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0018\u001d\u0007\u0012\u001d\u001a\u0015S\u0001\u0012\u0003\u0012\u001c\u0016\u0005\u0016\u0003\u0000Q\u0003\u0010\u0000\u0002\u0016\u0015S\u0005\u001cQ42>"
               )
            );
         }

         sprnjd sprnjdx;
         sprnjd sprnjdx__local201_17 = sprnjdx = (sprnjd)sprt;
         this.spr_u2026_ = sprnjdx__local201_17.spr_u252A_/* $VF was: spr┪ */();
         this.spr_u203B_ = null;
         this.spr_u00A7_ = 16;
         this.spr_u00A9_ = (sprnld)sprnjdx__local201_17.spr_u25D1_/* $VF was: spr◑ */();
         flag2 = (boolean)i;
      }

      int k = flag2 ? 16 : 16 + this.spr_u00A7_;
      byte[] abyte3 = new byte[k];
      boolean flag1 = true;
      this.spr_u2019_ = abyte3;
      if (this.spr_u2026_ != null && this.spr_u2026_.length >= 1) {
         if (this.spr_u203B_ == null) {
            byte[] abyte1 = new byte[0];
            boolean flag3 = true;
            this.spr_u203B_ = abyte1;
         }

         this.spr_u2046_.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u00A9_);
         byte[] abyte4 = new byte[16];
         boolean flag5 = true;
         this.spr_u201D_ = abyte4;
         this.spr_u2046_.spr_u2543_/* $VF was: spr╃ */(this.spr_u201D_, 0, this.spr_u201D_, 0);
         this.spr_u2021_.spr_u252F__uFEFF__u2014_/* $VF was: spr┯﻿— */(this.spr_u201D_);
         this.spr_u2122_ = this.spr_u25A6__u2446_/* $VF was: spr▦⑆ */(this.spr_u203B_);
         sprdwca sprdwca;
         if (this.spr_u2026_.length == 12) {
            abyte3 = new byte[16];
            flag1 = true;
            this.spr_u00AE_ = abyte3;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u00AE_), 0, this.spr_u2026_.length
            );
            sprdwca = this;
            this.spr_u00AE_[15] = 1;
         } else {
            this.spr_u00AE_ = this.spr_u25A6__u2446_/* $VF was: spr▦⑆ */(this.spr_u2026_);
            byte[] abyte2 = new byte[16];
            boolean flag = true;
            byte[] abyte = abyte2;
            spr_u232E__u215B_/* $VF was: spr⌮⅛ */(spresca.spr_u2019__u2158_/* $VF was: spr’⅘ */(this.spr_u2026_.length, 9) * 8L, abyte, 8);
            sprudda.spr_u322F__u20E0__u2159_/* $VF was: spr㈯⃠⅙ */(this.spr_u00AE_, abyte);
            sprdwca = this;
            this.spr_u2021_.spr_u2020__uFEFF__u2014_/* $VF was: spr†﻿— */(this.spr_u00AE_);
         }

         sprdwca.spr_u00B6_ = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u2122_);
         this.spr_u203C_ = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u00AE_);
         this.spr_uFE3B_ = 0;
         this.spr_u2031_ = 0L;
      } else {
         throw new sprquha(sprtxc.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u001e\b%];\\hJ-\b)\\hD-I;\\h\u0019hJ1\\-"));
      }
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return (i + this.spr_uFE3B_) / 16 * 16;
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      this.spr_u00B6_ = sprbvca.spr_u2535__u2158_(this.spr_u2122_);
      this.spr_u203C_ = sprbvca.spr_u2535__u2158_(this.spr_u00AE_);
      this.spr_uFE3B_ = 0;
      this.spr_u2031_ = 0L;
      if (this.spr_u2019_ != null) {
         sprvvja.spr_u246B__u2447__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(this.spr_u2019_), 0, this.spr_u2019_.length);
      }

      if (arg0) {
         this.spr_u2018_ = null;
      }

      this.spr_u2046_.spr_u2504_();
   }

   private static void spr_u232E__u215B_(long arg0, byte[] arg1, int arg2) {
      sprdbda.spr_u2543__u215A_(spresca.spr_u250C__u2158_(arg0 >> 32, 12), arg1, arg2);
      sprdbda.spr_u2543__u215A_(spresca.spr_u250C__u2158_(arg0, 12), arg1, arg2 + 4);
   }

   private /* synthetic */ void spr_u00AC__u215B_(byte[] arg0, int arg1, byte[] arg2, int arg3) {
        int n;
        int n2;
        byte[] byArray;
        int n3;
        int n4 = n3 = 15;
        while (n4 >= 12) {
            int n5 = n3--;
            this.spr_u203C_[n5] = (byte)(this.spr_u203C_[n5] + 1);
            if (spresca.spr_u232E__u2158_((Object)this.spr_u203C_[n5], (int)6) != 0) break;
            n4 = n3;
        }
        byte[] byArray2 = new byte[16];
        sprdwca sprdwca2 = this;
        this.spr_u2046_.spr_u2543_(sprdwca2.spr_u203C_, 0, byArray2, 0);
        if (sprdwca2.spr_u2022_) {
            int n6 = arg1;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)spr_u201C_), (int)n6, (sprvvja)sprvvja.spr_u2243__u2158_((Object)byArray2), (int)n6, (int)(16 - arg1));
            byArray = byArray2;
            n2 = arg1;
        } else {
            byArray = arg0;
            n2 = arg1;
        }
        int n7 = n = n2 - 1;
        while (n7 >= 0) {
            byArray2[n] = (byte)(spresca.spr_u232E__u2158_((Object)byArray2[n], (int)6) ^ spresca.spr_u232E__u2158_((Object)arg0[n], (int)6));
            int n8 = arg3 + n;
            byte by = byArray2[n];
            arg2[n8] = by;
            n7 = --n;
        }
        sprdwca sprdwca3 = this;
        sprudda.spr_u322F__u20E0__u2159_((byte[])sprdwca3.spr_u00B6_, (byte[])byArray);
        sprdwca3.spr_u2021_.spr_u2020__uFEFF__u2014_(this.spr_u00B6_);
        sprdwca3.spr_u2031_ += spresca.spr_u2019__u2158_((Object)arg1, (int)9);
    }

   private /* synthetic */ byte[] spr_u25A6__u2446_(byte[] arg0) {
        int n;
        byte[] byArray = new byte[16];
        int n2 = n = 0;
        while (n2 < arg0.length) {
            byte[] byArray2 = new byte[16];
            int n3 = sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(arg0.length - n), (int)16);
            sprvvja.spr_u2026__u2449__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)arg0), (int)n, (sprvvja)sprvvja.spr_u2243__u2158_((Object)byArray2), (int)0, (int)n3);
            sprudda.spr_u322F__u20E0__u2159_((byte[])byArray, (byte[])byArray2);
            this.spr_u2021_.spr_u2020__uFEFF__u2014_(byArray);
            n2 = n += 16;
        }
        return byArray;
    }

   private int spr_u25A6__uFE3C_(byte arg0, byte[] arg1, int arg2) {
      byte[] recoveredValue0 = this.spr_u2019_;
      int recoveredValue1 = this.spr_uFE3B_;
      int recoveredValue2 = (recoveredValue1 + 1);
      this.spr_uFE3B_ = recoveredValue2;
      recoveredValue0[recoveredValue1] = arg0;
      int recoveredValue3 = this.spr_uFE3B_;
      byte[] recoveredValue4 = this.spr_u2019_;
      int recoveredValue5 = recoveredValue4.length;
      if (recoveredValue3 != recoveredValue5) {
         return (int)(0);
      } else {
         byte[] recoveredValue6 = this.spr_u2019_;
         this.spr_u00AC__u215B_((byte[])(recoveredValue6), (int)(16), (byte[])(arg1), (int)(arg2));
         boolean recoveredValue7 = this.spr_u2022_;
         if ((recoveredValue7 ? 1 : 0) != 0) {
            byte[] recoveredValue8 = this.spr_u2019_;
            int recoveredValue9 = recoveredValue8.length;
            int recoveredValue10 = (recoveredValue9 - 16);
            this.spr_uFE3B_ = recoveredValue10;
            return (int)(16);
         } else {
            byte[] recoveredValue11 = this.spr_u2019_;
            com.spire.presentation.packages.sprvvja recoveredValue12 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue11));
            byte[] recoveredValue13 = this.spr_u2019_;
            com.spire.presentation.packages.sprvvja recoveredValue14 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue13));
            int recoveredValue15 = this.spr_u00A7_;
            com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue12), (int)(16), (com.spire.presentation.packages.sprvvja)(recoveredValue14), (int)(0), (int)(recoveredValue15));
            byte[] recoveredValue16 = this.spr_u2019_;
            int recoveredValue17 = recoveredValue16.length;
            int recoveredValue18 = (recoveredValue17 - 16);
            this.spr_uFE3B_ = recoveredValue18;
            return (int)(16);
         }
      }
   }
}
